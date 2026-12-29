package com.naz.love_calculator.service;

import com.naz.love_calculator.entity.LoveCalculation;
import com.naz.love_calculator.repository.LoveRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
public class LoveService {
    private final LoveRepository loveRepository;

    public LoveService(LoveRepository loveRepository) {
        this.loveRepository = loveRepository;
    }

    public LoveCalculation calculateLove(String firstName, String secondName) {

        // Convert both names to lowercase consistently.
        String first = firstName.trim().toLowerCase(Locale.ROOT);
        String second = secondName.trim().toLowerCase(Locale.ROOT);

        String names;

        // Make the calculation order-independent.
        if (first.compareTo(second) <= 0) {
            names = first + ":" + second;
        } else {
            names = second + ":" + first;
        }

        // Generate a score between 0 and 100.
        int score = Math.floorMod(names.hashCode(), 101);

        String message;

        if (score >= 80) {
            message = "A beautiful match!";
        } else if (score >= 60) {
            message = "Great potential!";
        } else if (score >= 40) {
            message = "There is room to grow!";
        } else {
            message = "Love takes work!";
        }

        LoveCalculation calculation =
                new LoveCalculation(firstName, secondName, score, message);

        return loveRepository.save(calculation);
    }

    public List<LoveCalculation> getAllCalculations() {
        return loveRepository.findAll();
    }

    public LoveCalculation getCalculationById(Long id) {
        return loveRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Love calculation not found with ID: " + id
                ));
    }
}
