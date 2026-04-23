package org.iesra.procesaalumnos.service

import org.iesra.procesaalumnos.model.Student
import java.io.File
import org.iesra.procesaalumnos.interfaces.IStudentParser

class StudentParser : IStudentParser {

    override fun parse(fichero: File): Student {
        val lineas = fichero.readLines()
        var nom = ""
        var ape = ""
        var mail = ""
        var grp: String? = null

        for (l in lineas) {
            if (l.contains("Nombre:")) nom = l.split(":")[1].trim()
            if (l.contains("Apellido:")) ape = l.split(":")[1].trim()
            if (l.contains("email;")) mail = l.split(";")[1].trim()
            if (l.contains("Grupo =")) grp = l.split("=")[1].trim()
        }

        if (nom == "" || ape == "" || mail == "") {
            throw Exception("Faltan datos en el fichero")
        }

        return Student(nom, ape, mail, grp)
    }
}