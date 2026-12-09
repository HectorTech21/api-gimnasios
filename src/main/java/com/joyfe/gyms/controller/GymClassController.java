package com.joyfe.gyms.controller;

import com.joyfe.gyms.dto.GymClassRequest;
import com.joyfe.gyms.dto.GymClassResponse;
import com.joyfe.gyms.dto.SpotsChange;
import com.joyfe.gyms.model.Level;
import com.joyfe.gyms.service.GymClassService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/classes")
public class GymClassController {

    private final GymClassService gymClassService;

    public GymClassController(GymClassService gymClassService) {
        this.gymClassService = gymClassService;
    }

    // GET /api/v1/classes?level=BEGINNER&gymId=1 (los dos filtros son opcionales)
    @GetMapping
    public List<GymClassResponse> findAll(@RequestParam(required = false) Level level,
                                          @RequestParam(required = false) Long gymId) {
        return gymClassService.findAll(level, gymId);
    }

    @GetMapping("/{id}")
    public GymClassResponse findById(@PathVariable Long id) {
        return gymClassService.findById(id);
    }

    @PostMapping
    public ResponseEntity<GymClassResponse> create(@RequestBody GymClassRequest request) {
        GymClassResponse created = gymClassService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public GymClassResponse replace(@PathVariable Long id, @RequestBody GymClassRequest request) {
        return gymClassService.replace(id, request);
    }

    // PATCH /api/v1/classes/1/spots  {"spots": 20}
    @PatchMapping("/{id}/spots")
    public GymClassResponse changeSpots(@PathVariable Long id, @RequestBody SpotsChange change) {
        return gymClassService.changeSpots(id, change);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        gymClassService.delete(id);
    }
}
