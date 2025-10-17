import kotlin.math.PI
class Geometry {
    fun rectangleInfo(width: Double, height: Double) {
        val perimeter = 2 * (width + height)
        val area = width * height
        println("Прямоугольник: Периметр = $perimeter, Площадь = $area")
    }


    fun circleInfo(radius: Double) {
        val circumference = 2 * PI * radius
        val area = PI * radius * radius
        println("Круг: Длина окружности = $circumference, Площадь = $area")
    }

    fun triangleInfo(a: Double, b: Double, c: Double) {
        val sides = listOf(a, b, c).sorted()
        val h = sides[2]
        val c1 = sides[0]
        val c2 = sides[1]
        val p = a+b+c

        println("Периметр треугольника: $p")


        if (h * h == c1 * c1 + c2 * c2) {
            println("Прямоугольный")

        } else {
            println("Не прямоугольный")
        }


    }
}