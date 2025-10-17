fun main(){
    println("Number 1")
    val result: weapon = weapon()
    result.ShowInfo()
    println()
    result.use()
    result.upgrade(4)
    result.ShowInfo()
    println()

    println("Number 2")
    println()
    val sd: Student = Student("Vasya", 20)
    sd.introduce()
    sd.haveBirthday()
    println()

    println("Number 3")
    println()
    val gp: Group = Group("ISP-231")
    val s1 = Student("Маша", 18)
    val s2 = Student("Петя", 19)

    gp.addStudent(s1)
    gp.addStudent(s2)

    gp.listStudents()
    gp.celebrateBirthdays()
    gp.listStudents()
    println()
    println("Number 4")
    println()
    val gmry: Geometry = Geometry()
    gmry.circleInfo(10.0)
    gmry.triangleInfo(2.0,3.0,4.0)
    gmry.rectangleInfo(4.0,5.0)


}