package com.joyfe.gyms.controller;

import com.joyfe.gyms.dto.CapacityChange;
import com.joyfe.gyms.dto.GymClassResponse;
import com.joyfe.gyms.dto.GymRequest;
import com.joyfe.gyms.dto.GymResponse;
import com.joyfe.gyms.dto.GymStatsResponse;
import com.joyfe.gyms.dto.Open24hChange;
import com.joyfe.gyms.service.GymService;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

// Solo HTTP: lee la petición, llama al servicio y construye la respuesta.
// No conoce los repositorios ni los mappers.
@RestController
@RequestMapping("/api/v1/gyms")
public class GymController {

    private final GymService gymService;

    public GymController(GymService gymService) {
        this.gymService = gymService;
    }

    @GetMapping
    public List<GymResponse> findAll() {
        return gymService.findAll();
    }

    // Si no existe, el servicio lanza GymNotFoundException y Spring responde 404
    @GetMapping("/{id}")
    public GymResponse findById(@PathVariable Long id) {
        return gymService.findById(id);
    }

    @GetMapping("/{id}/classes")
    public List<GymClassResponse> classes(@PathVariable Long id) {
        return gymService.classesOf(id);
    }

    @GetMapping("/{id}/stats")
    public GymStatsResponse stats(@PathVariable Long id) {
        return gymService.stats(id);
    }

    // 201 con la cabecera Location apuntando al gimnasio nuevo
    @PostMapping
    public ResponseEntity<GymResponse> create(@RequestBody GymRequest request) {
        GymResponse created = gymService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public GymResponse replace(@PathVariable Long id, @RequestBody GymRequest request) {
        return gymService.replace(id, request);
    }

    // PATCH /api/v1/gyms/1/capacity  {"capacity": 150}
    @PatchMapping("/{id}/capacity")
    public GymResponse changeCapacity(@PathVariable Long id, @RequestBody CapacityChange change) {
        return gymService.changeCapacity(id, change);
    }

    // PATCH /api/v1/gyms/1/open24h  {"open24h": true}
    @PatchMapping("/{id}/open24h")
    public GymResponse changeOpen24h(@PathVariable Long id, @RequestBody Open24hChange change) {
        return gymService.changeOpen24h(id, change);
    }

    // Sin ResponseEntity: @ResponseStatus fija el código cuando el método termina bien
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        gymService.delete(id);
    }
}
