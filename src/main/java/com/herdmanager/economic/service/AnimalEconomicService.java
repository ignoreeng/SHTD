package com.herdmanager.economic.service;

import com.herdmanager.economic.model.AnimalEconomics;
import com.herdmanager.domain.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Сервис расчета экономики животного.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnimalEconomicService {
    
    private final AnimalRepository animalRepository;
    private final MilkRecordRepository milkRecordRepository;
    private final TreatmentRepository treatmentRepository;
    private final InseminationRepository inseminationRepository;
    private final FeedConsumptionRepository feedConsumptionRepository;
    private final CalvingRepository calvingRepository;
    
    // Стандартные стоимости (в будущем должны браться из справочников)
    private static final BigDecimal MILK_PRICE_PER_LITER = BigDecimal.valueOf(35.0); // RUB
    private static final BigDecimal CALF_AVERAGE_PRICE = BigDecimal.valueOf(15000.0); // RUB
    private static final BigDecimal FEED_COST_PER_DAY = BigDecimal.valueOf(200.0); // RUB
    private static final BigDecimal INSEMINATION_COST = BigDecimal.valueOf(500.0); // RUB
    private static final BigDecimal TREATMENT_AVERAGE_COST = BigDecimal.valueOf(1500.0); // RUB
    private static final BigDecimal LABOR_COST_PER_DAY = BigDecimal.valueOf(100.0); // RUB
    
    /**
     * Расчет экономики для конкретного животного за период.
     */
    @Transactional(readOnly = true)
    public AnimalEconomics calculateAnimalEconomics(Long animalId, LocalDate startDate, LocalDate endDate) {
        log.info("Calculating economics for animal {} for period: {} - {}", animalId, startDate, endDate);
        
        long daysInPeriod = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        
        // ДОХОДЫ
        
        // Доход от молока
        BigDecimal milkIncome = calculateMilkIncome(animalId, startDate, endDate);
        
        // Доход от телят
        BigDecimal calfIncome = calculateCalfIncome(animalId, startDate, endDate);
        
        // Доход от реализации (если животное выбыло)
        BigDecimal saleIncome = calculateSaleIncome(animalId, startDate, endDate);
        
        BigDecimal totalIncome = milkIncome.add(calfIncome).add(saleIncome);
        
        // РАСХОДЫ
        
        // Стоимость кормов
        BigDecimal feedCost = BigDecimal.valueOf(daysInPeriod).multiply(FEED_COST_PER_DAY);
        
        // Стоимость лечения
        BigDecimal treatmentCost = calculateTreatmentCost(animalId, startDate, endDate);
        
        // Стоимость воспроизводства
        BigDecimal reproductionCost = calculateReproductionCost(animalId, startDate, endDate);
        
        // Стоимость труда
        BigDecimal laborCost = BigDecimal.valueOf(daysInPeriod).multiply(LABOR_COST_PER_DAY);
        
        // Прочие расходы
        BigDecimal otherCost = BigDecimal.ZERO; // TODO: Добавить амортизацию, коммунальные услуги
        
        BigDecimal totalCost = feedCost.add(treatmentCost).add(reproductionCost)
                .add(laborCost).add(otherCost);
        
        // РЕЗУЛЬТАТ
        
        BigDecimal grossProfit = totalIncome.subtract(totalCost);
        
        BigDecimal profitability = totalCost.compareTo(BigDecimal.ZERO) > 0
                ? grossProfit.multiply(BigDecimal.valueOf(100)).divide(totalCost, 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
        
        // Себестоимость литра молока
        BigDecimal totalMilkLiters = milkRecordRepository.sumMilkYield(animalId, startDate, endDate);
        BigDecimal milkCostPerLiter = totalMilkLiters.compareTo(BigDecimal.ZERO) > 0
                ? totalCost.divide(totalMilkLiters, 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
        
        // Убыток от длительного сервис-периода
        BigDecimal daysOpenLoss = calculateDaysOpenLoss(animalId);
        
        return AnimalEconomics.builder()
                .animalId(animalId)
                .startDate(startDate)
                .endDate(endDate)
                .milkIncome(milkIncome)
                .calfIncome(calfIncome)
                .saleIncome(saleIncome)
                .totalIncome(totalIncome)
                .feedCost(feedCost)
                .treatmentCost(treatmentCost)
                .reproductionCost(reproductionCost)
                .laborCost(laborCost)
                .otherCost(otherCost)
                .totalCost(totalCost)
                .grossProfit(grossProfit)
                .profitability(profitability)
                .milkCostPerLiter(milkCostPerLiter)
                .daysOpenLoss(daysOpenLoss)
                .build();
    }
    
    private BigDecimal calculateMilkIncome(Long animalId, LocalDate startDate, LocalDate endDate) {
        BigDecimal totalMilk = milkRecordRepository.sumMilkYield(animalId, startDate, endDate);
        return totalMilk.multiply(MILK_PRICE_PER_LITER);
    }
    
    private BigDecimal calculateCalfIncome(Long animalId, LocalDate startDate, LocalDate endDate) {
        Long calvesCount = calvingRepository.countCalvesByAnimalAndPeriod(animalId, startDate, endDate);
        return BigDecimal.valueOf(calvesCount).multiply(CALF_AVERAGE_PRICE);
    }
    
    private BigDecimal calculateSaleIncome(Long animalId, LocalDate startDate, LocalDate endDate) {
        // TODO: Проверить, было ли продано животное в этот период
        return BigDecimal.ZERO;
    }
    
    private BigDecimal calculateTreatmentCost(Long animalId, LocalDate startDate, LocalDate endDate) {
        Long treatmentsCount = treatmentRepository.countByAnimalAndPeriod(animalId, startDate, endDate);
        return BigDecimal.valueOf(treatmentsCount).multiply(TREATMENT_AVERAGE_COST);
    }
    
    private BigDecimal calculateReproductionCost(Long animalId, LocalDate startDate, LocalDate endDate) {
        Long inseminationsCount = inseminationRepository.countByAnimalAndPeriod(animalId, startDate, endDate);
        return BigDecimal.valueOf(inseminationsCount).multiply(INSEMINATION_COST);
    }
    
    private BigDecimal calculateDaysOpenLoss(Long animalId) {
        // TODO: Получить текущий Days Open для животного
        // Рассчитать убыток от превышения целевого показателя (120 дней)
        Integer daysOpen = animalRepository.getCurrentDaysOpen(animalId);
        
        if (daysOpen == null || daysOpen <= 120) {
            return BigDecimal.ZERO;
        }
        
        int excessDays = daysOpen - 120;
        // Примерный расчет: потеря молока + дополнительные затраты на кормление
        BigDecimal dailyLoss = BigDecimal.valueOf(300.0); // RUB per day
        return BigDecimal.valueOf(excessDays).multiply(dailyLoss);
    }
}
