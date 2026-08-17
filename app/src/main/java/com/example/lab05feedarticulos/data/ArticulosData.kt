package com.example.lab05feedarticulos.data

import com.example.lab05feedarticulos.model.Article

val articulos = listOf(
    Article(
        author = "Valentina Mazariegos",
        title = "Cómo hacer ejercicio desde casa",
        excerpt = "Consejos sencillos para motivarte y hacer ejercicio todos los días desde casa",
        readingMinutes = 5,
        date = "14 ago",
        isAuthorFollowed = true,
        isFeatured = true
    ),
    Article(
        author = "Diego Villatoro",
        title = "La importancia de dormir",
        excerpt = "Por qué dormir y recuperar energía puede mejorar tu rendimiento.",
        readingMinutes = 6,
        date = "5 ago",
        isAuthorFollowed = false,
        isFeatured = false
    ),
    Article(
        author = "Ana Escobar",
        title = "La importancia de comer sano",
        excerpt = "La comida puede impactar más de lo que creemos.",
        readingMinutes = 4,
        date = "2 ago",
        isAuthorFollowed = true,
        isFeatured = false
    )
)