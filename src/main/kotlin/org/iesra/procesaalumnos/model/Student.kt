package org.iesra.procesaalumnos.model

data class Student(
    val nombre: String,
    val apellidos: String,
    val emailOriginal: String,
    var grupoDeseado: String? = null,
    var grupoFinal: String? = null,
    var correoNuevo: String? = null
)