data class Student (
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun getStudentResult(student: Student): String{
    return when (student.grade){
        in 9..10 -> "Sobresaliente"
        in 7..8 -> "Aprobado"
        in 0..6 -> "Reprobado"
        else -> "Nota invalida"
    }
    
}

fun main() {
    
    val student = Student(
        id = 1,
        name = "Sebastian",
        email = "smcabreral@gmail.com",
        grade = 6,
        isActive = true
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
    
    val student2 = Student(
        id = 2,
        name = "Juan",
        email = "juan@gmail.com",
        grade = 7,
        isActive = true
    )
    
    val student3 = Student(
        id = 3,
        name = "Lucas",
        email = "lucas@gmail.com",
        grade = 10,
        isActive = true
    )
    
    val students = listOf(student, student2, student3)
    println(students)
    for (student in students) {
        // println("la nota de ${student.name} es ${student.grade}")
        if(student.isActive) {
            println("la nota de ${student.name} es ${student.grade} - ${getStudentResult(student)}")
        }
    }
    
}


