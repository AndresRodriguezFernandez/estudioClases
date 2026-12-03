package Kotlin.Clase.Trimestre1.reservasHotel

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

fun main(){
    var fechaActual = LocalDate.now()

    try{
        //entrada
        println("Introduce la fecha de entrada: ")
        print("Día: ")
        val dia = readln().toInt()
        print("Mes: ")
        val mes = readln().toInt()
        print("Año: ")
        val annio = readln().toInt()
        var fechaEntrada = LocalDate.of(annio, mes, dia)
        if (fechaEntrada < fechaActual){
            println("Las fecha de entrada es anterior a la actual.")
        }else{
            //salida
            println()
            println("Introduce la fecha de salida: ")
            print("Día: ")
            val diaSalida = readln().toInt()
            print("Mes: ")
            val mesSalida = readln().toInt()
            print("Año: ")
            val anioSalida = readln().toInt()
            var fechaSalida = LocalDate.of(anioSalida, mesSalida, diaSalida)
            if (fechaSalida < fechaEntrada){
                println("La fecha de salida es anterior a la fecha de entrada.")
            }else{
                //resultados
                println("Fecha actual: ${fechaActual.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}")
                println("Fecha de entrada: ${fechaEntrada.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}")
                println("Fecha de salida: ${fechaSalida.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}")
                println("Número de noches de la reserva: ${
                    ChronoUnit.DAYS.between(fechaEntrada, fechaSalida)}")
                val fechaCancelacion = fechaEntrada.minusDays(7)
                if (fechaCancelacion < fechaActual){
                    println("Ya no se puede cancelar la reserva.")
                }else{
                    println("Fecha límite de cancelación: ${fechaCancelacion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}")
                }
            }
        }
    }catch(e: Exception){
        println("Datos no introducidos correctamente")
    }
}