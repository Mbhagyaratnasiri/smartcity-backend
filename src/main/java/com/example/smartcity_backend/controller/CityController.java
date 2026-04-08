package com.example.smartcity_backend.controller;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class CityController {

    private final Map<Long, City> cities = Collections.synchronizedMap(new LinkedHashMap<>());
    private final Map<Long, Report> reports = Collections.synchronizedMap(new LinkedHashMap<>());
    private final List<AiAction> aiActions = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong cityIdCounter = new AtomicLong(1);
    private final AtomicLong reportIdCounter = new AtomicLong(1);
    private final AtomicLong actionIdCounter = new AtomicLong(1);

    public CityController() {
        cities.put(cityIdCounter.get(), new City(cityIdCounter.getAndIncrement(), "Vijayawada", 1000000));
        cities.put(cityIdCounter.get(), new City(cityIdCounter.getAndIncrement(), "Hyderabad", 12000000));
        cities.put(cityIdCounter.get(), new City(cityIdCounter.getAndIncrement(), "Bangalore", 8500000));

        aiActions.add(new AiAction(actionIdCounter.getAndIncrement(), "Traffic", "Optimize traffic light timings", "Downtown", "active", Instant.now().toString()));
        aiActions.add(new AiAction(actionIdCounter.getAndIncrement(), "Waste Management", "Dispatch waste collection trucks", "Residential Area", "scheduled", Instant.now().toString()));
        aiActions.add(new AiAction(actionIdCounter.getAndIncrement(), "Water Supply", "Inspect neighborhood pipelines", "Suburb", "pending", Instant.now().toString()));
    }

    @GetMapping({"", "/"})
    public Map<String, Object> apiStatus() {
        return Map.of(
                "status", "ok",
                "version", "1.0",
                "endpoints", List.of("/cities", "/reports", "/ai/analyze-report", "/ai-actions", "/login")
        );
    }

    @GetMapping("/cities")
    public List<City> getCities() {
        return new ArrayList<>(cities.values());
    }

    @PostMapping("/cities")
    public City addCity(@RequestBody City city) {
        long id = cityIdCounter.getAndIncrement();
        City created = new City(id, city.getName(), city.getPopulation());
        cities.put(id, created);
        return created;
    }

    @PutMapping("/cities/{id}")
    public ResponseEntity<City> updateCity(@PathVariable Long id, @RequestBody City city) {
        City existing = cities.get(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        existing.setName(city.getName());
        existing.setPopulation(city.getPopulation());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/cities/{id}")
    public ResponseEntity<Void> deleteCity(@PathVariable Long id) {
        if (cities.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports")
    public List<Report> getReports() {
        return new ArrayList<>(reports.values());
    }

    @PostMapping("/reports")
    public Report addReport(@RequestBody Report report) {
        long id = reportIdCounter.getAndIncrement();
        Report created = new Report(id, report.getCityId(), report.getTitle(), report.getDescription(), report.getContact(), report.getStatus() == null || report.getStatus().isBlank() ? "open" : report.getStatus());
        reports.put(id, created);
        return created;
    }

    @PutMapping("/reports/{id}")
    public ResponseEntity<Report> updateReport(@PathVariable Long id, @RequestBody Report report) {
        Report existing = reports.get(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        existing.setTitle(report.getTitle());
        existing.setDescription(report.getDescription());
        existing.setStatus(report.getStatus());
        existing.setContact(report.getContact());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/reports/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        if (reports.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/ai/analyze-report")
    public Map<String, String> analyzeReport(@RequestBody Map<String, String> body) {
        String description = Optional.ofNullable(body.get("description")).orElse("").toLowerCase();
        String category = description.contains("traffic") ? "Traffic" : description.contains("water") ? "Water" : "General";
        String priority = description.contains("urgent") ? "High" : "Medium";
        String suggestion = "Review the issue and notify the relevant city department.";
        if ("Traffic" .equals(category)) {
            suggestion = "Send additional traffic patrols and adjust signal timing.";
        } else if ("Water".equals(category)) {
            suggestion = "Run a water pressure check and inspect pipes.";
        }
        if ("High".equals(priority)) {
            suggestion += " Mark this as urgent.";
        }
        return Map.of(
                "category", category,
                "priority", priority,
                "suggestion", suggestion
        );
    }

    @GetMapping("/ai-actions")
    public List<AiAction> getAiActions() {
        if (aiActions.size() < 5) {
            updateAiActions();
        }
        return new ArrayList<>(aiActions);
    }

    private void updateAiActions() {
        aiActions.add(new AiAction(actionIdCounter.getAndIncrement(), "Inspection", "Review the latest report", "Central District", "active", Instant.now().toString()));
    }

    public static class City {
        private Long id;
        private String name;
        private Integer population;

        public City() {}

        public City(Long id, String name, Integer population) {
            this.id = id;
            this.name = name;
            this.population = population;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getPopulation() {
            return population;
        }

        public void setPopulation(Integer population) {
            this.population = population;
        }
    }

    public static class Report {
        private Long id;
        private Long cityId;
        private String title;
        private String description;
        private String contact;
        private String status;

        public Report() {}

        public Report(Long id, Long cityId, String title, String description, String contact, String status) {
            this.id = id;
            this.cityId = cityId;
            this.title = title;
            this.description = description;
            this.contact = contact;
            this.status = status;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getCityId() {
            return cityId;
        }

        public void setCityId(Long cityId) {
            this.cityId = cityId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    public static class AiAction {
        private Long id;
        private String type;
        private String action;
        private String location;
        private String status;
        private String timestamp;

        public AiAction() {}

        public AiAction(Long id, String type, String action, String location, String status, String timestamp) {
            this.id = id;
            this.type = type;
            this.action = action;
            this.location = location;
            this.status = status;
            this.timestamp = timestamp;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(String timestamp) {
            this.timestamp = timestamp;
        }
    }
}