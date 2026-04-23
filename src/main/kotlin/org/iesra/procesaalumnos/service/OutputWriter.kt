package org.iesra.procesaalumnos.service

import org.iesra.procesaalumnos.model.Student
import java.io.File
import java.nio.file.Path

class OutputWriter {

    fun writeFiles(nombreGrupo: String, listaAlumnos: List<Student>, gruposMap: Map<String, List<Student>>, ruta: Path) {
        // Escribir el CSV
        val f1 = ruta.resolve("$nombreGrupo-correos.csv").toFile()
        var contenidoCsv = "nombre|apellidos|email|email2\n"
        for (a in listaAlumnos) {
            contenidoCsv += "${a.nombre}|${a.apellidos}|${a.emailOriginal}|${a.correoNuevo}\n"
        }
        f1.writeText(contenidoCsv)

        // Escribir los Grupos
        val f2 = ruta.resolve("$nombreGrupo-grupos.txt").toFile()
        var contenidoTxt = ""
        for (entrada in gruposMap.toSortedMap()) {
            contenidoTxt += "[Grupo-${entrada.key}]\n"
            for (alum in entrada.value) {
                contenidoTxt += "    -${alum.nombre} ${alum.apellidos}\n"
            }
            contenidoTxt += "\n"
        }
        f2.writeText(contenidoTxt)
    }
}