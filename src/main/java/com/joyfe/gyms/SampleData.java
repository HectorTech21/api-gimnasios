package com.joyfe.gyms;

import com.joyfe.gyms.model.Gym;
import com.joyfe.gyms.model.GymClass;
import com.joyfe.gyms.model.GymType;
import com.joyfe.gyms.model.Level;
import com.joyfe.gyms.repository.GymClassRepository;
import com.joyfe.gyms.repository.GymRepository;

import java.time.LocalDate;

// Datos de prueba: 5 gimnasios y 8 clases. Los id los da el repositorio con nextId().
// El gimnasio 5 no tiene clases, para poder probar el DELETE con 204.
public final class SampleData {

    private SampleData() {
    }

    public static void load(GymRepository gyms, GymClassRepository classes) {
        gyms.save(new Gym(gyms.nextId(), "Gimnasio Centro", 120, GymType.BASIC, true));         // 1
        gyms.save(new Gym(gyms.nextId(), "Iron Box Parla", 40, GymType.CROSSFIT, false));       // 2
        gyms.save(new Gym(gyms.nextId(), "Premium Fit Getafe", 200, GymType.PREMIUM, true));    // 3
        gyms.save(new Gym(gyms.nextId(), "Fuenlabrada Sport", 80, GymType.BASIC, false));       // 4
        gyms.save(new Gym(gyms.nextId(), "Pinto Wellness", 150, GymType.PREMIUM, false));       // 5, sin clases

        classes.save(new GymClass(classes.nextId(), "Yoga", 20, LocalDate.of(2026, 12, 14), Level.BEGINNER, 1L));
        classes.save(new GymClass(classes.nextId(), "Spinning", 25, LocalDate.of(2026, 12, 15), Level.MEDIUM, 1L));
        classes.save(new GymClass(classes.nextId(), "Pilates", 15, LocalDate.of(2026, 12, 16), Level.BEGINNER, 1L));
        classes.save(new GymClass(classes.nextId(), "WOD", 12, LocalDate.of(2026, 12, 14), Level.ADVANCED, 2L));
        classes.save(new GymClass(classes.nextId(), "Halterofilia", 10, LocalDate.of(2026, 12, 17), Level.MEDIUM, 2L));
        classes.save(new GymClass(classes.nextId(), "Body Pump", 30, LocalDate.of(2026, 12, 18), Level.MEDIUM, 3L));
        classes.save(new GymClass(classes.nextId(), "Zumba", 35, LocalDate.of(2026, 12, 19), Level.BEGINNER, 3L));
        classes.save(new GymClass(classes.nextId(), "Boxeo", 16, LocalDate.of(2026, 12, 21), Level.ADVANCED, 4L));
    }
}
