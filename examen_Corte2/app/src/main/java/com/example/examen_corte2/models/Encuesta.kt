package com.example.examen_corte2.models
import kotlinx.serialization.Serializable

@Serializable
data class Encuesta (
    val id: Long? = null,
    val frecuencia: Int,
    val calidad_audio: Int,
    val atencion: Int,
    val higiene: Int,
    val sala: Int,
    val fecha: String? = null
)