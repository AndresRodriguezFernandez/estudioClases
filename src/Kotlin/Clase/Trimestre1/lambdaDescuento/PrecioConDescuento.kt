package Kotlin.Clase.Trimestre1.lambdaDescuento

fun main(){
    val calculador = {precio: Double, descuento: Int ->
        if (descuento==0){
            precio
        }else{
            precio-(precio*descuento/100)
        }
    }

    var precio: Double
    print("Precio producto: ")
    precio = readln().trim().toDoubleOrNull() ?: -1.0
    if (precio < 0.0) {
        println("Los datos son incorrectos. Precio final: 0,00€")
    } else {
        var descuento: Int
        print("Descuento: ")
        descuento = readln().trim().toIntOrNull() ?: -1
        if (descuento < 0) {
            println("Los datos son incorrectos. Precio final: 0,00€")
        } else {
            println("Precio final: ${calculador(precio, descuento)}€")
        }
    }
}