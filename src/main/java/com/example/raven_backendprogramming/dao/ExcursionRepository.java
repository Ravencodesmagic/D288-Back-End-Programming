package com.example.raven_backendprogramming.dao;

import com.example.raven_backendprogramming.entities.Excursion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin("http://localhost:4200")
public interface ExcursionRepository extends JpaRepository<Excursion, Long> {

    @Query("SELECT e FROM Excursion e WHERE e.excursion_title = :title AND e.vacation.id = :vacationId")
    Excursion findByExcursionTitleAndVacationId(
            @Param("title") String title,
            @Param("vacationId") Long vacationId
    );
}

