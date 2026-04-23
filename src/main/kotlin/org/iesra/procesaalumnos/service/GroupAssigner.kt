package org.iesra.procesaalumnos.service

import org.iesra.procesaalumnos.model.Student
import org.iesra.procesaalumnos.interfaces.IGroupAssigner

class GroupAssigner : IGroupAssigner {
    private val mapaGrupos = mutableMapOf<String, MutableList<Student>>()
    override val issues = mutableListOf<String>()

    override fun assignGroup(alumno: Student) {
        val deseado = alumno.grupoDeseado?.uppercase()?.trim()

        if (deseado != null && deseado != "" && (mapaGrupos[deseado]?.size ?: 0) < 5) {
            if (!mapaGrupos.containsKey(deseado)) {
                mapaGrupos[deseado] = mutableListOf()
            }
            mapaGrupos[deseado]!!.add(alumno)
            alumno.grupoFinal = deseado
        } else {
            var asignado = ""
            for (letra in 'A'..'Z') {
                val nombreLetra = letra.toString()
                val totalEnGrupo = mapaGrupos[nombreLetra]?.size ?: 0
                if (totalEnGrupo < 5) {
                    asignado = nombreLetra
                    break
                }
            }

            var motivo = ""
            if (deseado == null || deseado == "") {
                motivo = "grupo no informado"
            } else {
                motivo = "grupo $deseado lleno"
            }

            issues.add("archivo ${alumno.nombre}.txt: $motivo, asignado a $asignado")

            if (!mapaGrupos.containsKey(asignado)) {
                mapaGrupos[asignado] = mutableListOf()
            }
            mapaGrupos[asignado]!!.add(alumno)
            alumno.grupoFinal = asignado
        }
    }

    override fun getAllGroups(): Map<String, List<Student>> = mapaGrupos
}