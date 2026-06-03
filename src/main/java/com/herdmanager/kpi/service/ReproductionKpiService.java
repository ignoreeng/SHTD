package com.herdmanager.kpi.service;

import com.herdmanager.kpi.model.ReproductionKpi;
import com.herdmanager.domain.repository.AnimalRepository;
import com.herdmanager.domain.repository.InseminationRepository;
import com.herdmanager.domain.repository.PregnancyRepository;
import com.herdmanager.domain.repository.CalvingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Сервис расчета KPI воспроизводства.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ReproductionKpiService {
    
    private final AnimalRepository animalRepository;
    private final InseminationRepository inseminationRepository;
    private final PregnancyRepository pregnancyRepository;
    private final CalvingRepository calvingRepository;
    
    /**
     * Расчет всех KPI воспроизводства за период.
     */
    @Transactional(readOnly = true)
    public ReproductionKpi calculateReproductionKpi(LocalDate startDate, LocalDate endDate) {
        log.info("Calculating reproduction KPI for period: {} - {}", startDate, endDate);
        
        // Получаем данные из репозиториев
        Integer totalHerdSize = animalRepository.countActiveAnimals();
        Integer milkingHerdSize = animalRepository.countMilkingAnimals();
        Integer pregnantCount = pregnancyRepository.countPregnantAnimals(endDate);
        Integer openCount = animalRepository.countOpenAnimals(endDate);
        
        // Количество осеменений за период
        Long inseminationsCount = inseminationRepository.countByDateRange(startDate, endDate);
        
        // Количество успешных осеменений (приведших к стельности)
        Long successfulInseminations = pregnancyRepository.countConfirmedByInseminationPeriod(startDate, endDate);
        
        // Количество выявленных охот
        Long heatsDetected = inseminationRepository.countHeatDetections(startDate, endDate);
        
        // Расчет Days Open (среднее количество дней яловости)
        Integer daysOpen = calculateAverageDaysOpen();
        
        // Расчет Calving Interval (средний межотельный период)
        Integer calvingInterval = calculateAverageCalvingInterval(startDate, endDate);
        
        // Расчет Pregnancy Rate
        BigDecimal pregnancyRate = calculatePercentage(successfulInseminations, inseminationsCount);
        
        // Расчет Conception Rate
        BigDecimal conceptionRate = pregnancyRate; // Для упрощения считаем аналогично
        
        // Расчет Heat Detection Rate
        BigDecimal heatDetectionRate = calculatePercentage(heatsDetected, Long.valueOf(milkingHerdSize));
        
        // Расчет Service Rate
        BigDecimal serviceRate = calculatePercentage(inseminationsCount, Long.valueOf(milkingHerdSize));
        
        // Расчет Pregnancy Loss Rate
        BigDecimal pregnancyLossRate = calculatePregnancyLossRate(startDate, endDate);
        
        // Расчет Services Per Conception
        BigDecimal servicesPerConception = successfulInseminations > 0 
                ? BigDecimal.valueOf(inseminationsCount).divide(BigDecimal.valueOf(successfulInseminations), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
        
        // Расчет Age At First Calving
        Integer ageAtFirstCalving = calculateAverageAgeAtFirstCalving();
        
        return ReproductionKpi.builder()
                .startDate(startDate)
                .endDate(endDate)
                .pregnancyRate(pregnancyRate)
                .conceptionRate(conceptionRate)
                .heatDetectionRate(heatDetectionRate)
                .serviceRate(serviceRate)
                .daysOpen(daysOpen)
                .calvingInterval(calvingInterval)
                .pregnancyLossRate(pregnancyLossRate)
                .servicesPerConception(servicesPerConception)
                .ageAtFirstCalving(ageAtFirstCalving)
                .totalHerdSize(totalHerdSize)
                .milkingHerdSize(milkingHerdSize)
                .pregnantCount(pregnantCount)
                .openCount(openCount)
                .build();
    }
    
    private BigDecimal calculatePercentage(Long numerator, Long denominator) {
        if (denominator == null || denominator == 0) {
            return BigDecimal.ZERO;
        }
        return BigDecimal.valueOf(numerator)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(denominator), 2, RoundingMode.HALF_UP);
    }
    
    private Integer calculateAverageDaysOpen() {
        // TODO: Реализовать расчет среднего количества дней яловости
        return animalRepository.calculateAverageDaysOpen();
    }
    
    private Integer calculateAverageCalvingInterval(LocalDate startDate, LocalDate endDate) {
        // TODO: Реализовать расчет среднего межотельного периода
        List<LocalDate> calvingDates = calvingRepository.findCalvingDatesInRange(startDate, endDate);
        if (calvingDates.size() < 2) {
            return 0;
        }
        
        long totalDays = 0;
        for (int i = 1; i < calvingDates.size(); i++) {
            totalDays += ChronoUnit.DAYS.between(calvingDates.get(i-1), calvingDates.get(i));
        }
        
        return (int) (totalDays / (calvingDates.size() - 1));
    }
    
    private BigDecimal calculatePregnancyLossRate(LocalDate startDate, LocalDate endDate) {
        // TODO: Реализовать расчет процента потерь стельности
        Long confirmedPregnancies = pregnancyRepository.countConfirmedPregnancies(startDate, endDate);
        Long lostPregnancies = pregnancyRepository.countLostPregnancies(startDate, endDate);
        
        if (confirmedPregnancies == 0) {
            return BigDecimal.ZERO;
        }
        
        return BigDecimal.valueOf(lostPregnancies)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(confirmedPregnancies), 2, RoundingMode.HALF_UP);
    }
    
    private Integer calculateAverageAgeAtFirstCalving() {
        // TODO: Реализовать расчет среднего возраста первого отела
        return animalRepository.calculateAverageAgeAtFirstCalving();
    }
}
