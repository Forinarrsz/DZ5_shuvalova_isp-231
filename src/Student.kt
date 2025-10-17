class Student(var name: String, var age: Int) {
    init {
        println("Студент создан")}
    fun introduce(){
    println("Меня зовут ${name}, мне ${age} лет/год.")
}
    fun haveBirthday(){
        age += 1
        println("Теперь студенту ${age} лет/год")
    }

}