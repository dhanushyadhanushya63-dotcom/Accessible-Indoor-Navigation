package com.naviable.repository;

import com.naviable.model.NavigationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NavigationHistoryRepository extends JpaRepository<NavigationHistory, Long> {
    List<NavigationHistory> findAllByOrderByIdDesc();
}
