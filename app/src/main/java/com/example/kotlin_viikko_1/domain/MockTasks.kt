package com.example.kotlin_viikko_1.domain

val mockTasks = listOf(
    Task(
        id = 1,
        title = "Osta ruokaa",
        description = "Maito ja leipä",
        priority = 1,
        dueDate = "2026-01-10",
        done = false
    ),
    Task(
        id = 2,
        title = "Tee Android-harjoitus",
        description = "Compose-tehtävä",
        priority = 2,
        dueDate = "2026-01-11",
        done = false
    ),
    Task(
        id = 3,
        title = "Siivoa",
        description = "Imuroi ja vie roskat",
        priority = 3,
        dueDate = "2026-01-09",
        done = true
    ),
    Task(
        id = 4,
        title = "Käy lenkillä",
        description = "30 min kevyt lenkki",
        priority = 2,
        dueDate = "2026-01-13",
        done = false
    ),
    Task(
        id = 5,
        title = "Lue kirjaa",
        description = "20 sivua",
        priority = 4,
        dueDate = "2026-01-14",
        done = false
    )
)