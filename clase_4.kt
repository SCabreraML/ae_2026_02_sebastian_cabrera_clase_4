data class Student (
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)


fun main() {
    
    val student = Student(
        id = 1,
        name = "Sebastian",
        email = "smcabreral@gmail.com",
        grade = 4,
        isActive = false
    )
    println(student)
    if (student.isActive) {
        println("El estudiante ${student.name} esta activo")
    } else {
        println("El estudiante ${student.name} no esta activo")
    }
    
    val status: String = if(student.isActive) {
        "Activo"
    } else {
        "Inactivo"
    }
    println("El estudiante ${student.name} esta $status")
}


