class Group(val groupName: String) {
    private val students = mutableListOf<Student>()

    init {
        println("Группа ${groupName} создана")
    }

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun listStudents() {
        for (student in students) {
            println("${student.name}, ${student.age} лет")
        }
    }

    fun celebrateBirthdays() {
        for (student in students) {
            student.haveBirthday()
        }
    }
}