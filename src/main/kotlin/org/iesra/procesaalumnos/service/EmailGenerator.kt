package org.iesra.procesaalumnos.service

import org.iesra.procesaalumnos.model.Student
import org.iesra.procesaalumnos.interfaces.IEmailGenerator

class EmailGenerator : IEmailGenerator {

    override fun generate(alumno: Student): String {
        val apellidoLimpio = alumno.apellidos.trim()
        val listaPalabras = apellidoLimpio.split(" ")

        var apellidoParaEmail = ""
        if (listaPalabras.size > 1) {
            apellidoParaEmail = listaPalabras[1].lowercase()
        } else {
            apellidoParaEmail = listaPalabras[0].lowercase()
        }

        val letra1 = alumno.nombre.trim().lowercase()[0]

        var letraExtra = ""
        if (apellidoParaEmail.length > 1) {
            letraExtra = apellidoParaEmail[1].toString()
        }

        return "$letra1$apellidoParaEmail$letraExtra@iesrafaelalberti.es"
    }
}