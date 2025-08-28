//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main()
{
imprimirNombre()
    var n: Int = readLine()!!.toInt()
    fibonacci2(n)
        println("Valor para calcular el factorial: ")
        n=readLine()!!.toInt()
        var fac :Int= factorial(n)
        println("El factorial de ${n} es ${fac}")
            var n1 = 10
            var fibonacciSeries = fibonacciArray(n)
            println("Serie de Fibonacci de $n términos:")
            for (i in fibonacciSeries.indices) {
                println("Elemento en la posición [$i]: [${fibonacciSeries[i]}]")
            }
}
//Procedimientos
fun imprimirNombre ()
    {
    println("Marcelo Alexander")
    println("Procedimiento Basico")
    }
//Parametros
fun fibonacci2(n: Int) {
    var sem1: Int = 0
    var sem2: Int = 1
    var sem3: Int = 1
    for (i in 1..n)
    {
        println("Serie[${i}]: ${sem1}" )
        sem1 = sem2
        sem2 = sem3
        sem3 = sem1+sem2
    }
    println("Procedimiento con un parametro")
}
fun factorial(n: Int): Int {
   var fac: Int = 1
    for (i in 1..n){
        fac = fac * i
    }
    return fac
    println("Funcion con un parametro")
}
fun fibonacciArray(n1: Int): IntArray {
    if (n1 <= 0) return IntArray(0)
    val result = IntArray(n1)
    result[0] = 1
    if (n1 > 1) {
        result[1] = 1
    }
    for (i in 2 until n1) {
        result[i] = result[i - 1] + result[i - 2]
    }
    return result
}
