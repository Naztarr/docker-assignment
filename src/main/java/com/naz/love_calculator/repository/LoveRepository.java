package com.naz.love_calculator.repository;

import com.naz.love_calculator.entity.LoveCalculation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoveRepository extends JpaRepository<LoveCalculation, Long> {

}
