package com.naviable.controller;

import com.naviable.model.NavigationHistory;
import com.naviable.service.HistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping
    public ResponseEntity<List<NavigationHistory>> getHistory(
            @RequestParam(required = false) String q,
            @RequestParam(required = false, defaultValue = "all") String status) {
        return ResponseEntity.ok(historyService.getHistory(q, status));
    }

    @PostMapping
    public ResponseEntity<NavigationHistory> addHistory(@RequestBody NavigationHistory entry) {
        return ResponseEntity.ok(historyService.addEntry(entry));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearHistory() {
        historyService.clearAll();
        return ResponseEntity.noContent().build();
    }
}
