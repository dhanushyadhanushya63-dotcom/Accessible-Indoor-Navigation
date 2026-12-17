package com.naviable.service;

import com.naviable.model.NavigationHistory;
import com.naviable.repository.NavigationHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Handles reading, filtering, logging, and clearing indoor navigation journey history.
 */
@Service
public class HistoryService {

    private final NavigationHistoryRepository historyRepository;

    public HistoryService(NavigationHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public List<NavigationHistory> getHistory(String query, String statusFilter) {
        List<NavigationHistory> all = historyRepository.findAllByOrderByIdDesc();
        return all.stream()
                .filter(item -> matchesQuery(item, query))
                .filter(item -> matchesStatus(item, statusFilter))
                .toList();
    }

    public NavigationHistory addEntry(NavigationHistory entry) {
        return historyRepository.save(entry);
    }

    public void clearAll() {
        historyRepository.deleteAll();
    }

    private boolean matchesQuery(NavigationHistory item, String query) {
        if (query == null || query.isBlank()) return true;
        String q = query.toLowerCase().trim();
        return item.getFrom().toLowerCase().contains(q)
                || item.getTo().toLowerCase().contains(q)
                || item.getMode().toLowerCase().contains(q);
    }

    private boolean matchesStatus(NavigationHistory item, String statusFilter) {
        if (statusFilter == null || statusFilter.isBlank() || "all".equalsIgnoreCase(statusFilter)) {
            return true;
        }
        return switch (statusFilter.toLowerCase()) {
            case "rerouted" -> item.getStatus().contains("Rerouted");
            case "completed" -> "Completed".equalsIgnoreCase(item.getStatus());
            case "wheelchair" -> item.getMode().contains("Wheelchair");
            default -> true;
        };
    }
}
