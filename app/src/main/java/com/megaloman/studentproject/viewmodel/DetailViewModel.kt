package com.megaloman.studentproject.viewmodel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.megaloman.studentproject.model.Student

class DetailViewModel: ViewModel() {
    val studentLD = MutableLiveData<Student>() //ini bukan array list!!!

    fun fetch(student: Student) {
//        val student1 = Student(
//            "16055", "Nonie", "1998/03/28", "5718444778", "http://dummyimage.com/75x100"
//                    + ".jpg/cc0000/ffffff"
//        )
        studentLD.value = student
    }
}