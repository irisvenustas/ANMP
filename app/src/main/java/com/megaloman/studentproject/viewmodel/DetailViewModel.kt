package com.megaloman.studentproject.viewmodel
import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.megaloman.studentproject.model.Student

class DetailViewModel(application: Application): AndroidViewModel(application) {
    val studentLD = MutableLiveData<Student>() //ini bukan array list!!!
    val errorLD = MutableLiveData<Boolean>()
    val TAG:String = "Volley Tag"
    var queue: RequestQueue?= null
    fun fetch(student: Student) {
        queue = Volley.newRequestQueue(getApplication())
        val url = "https://www.jsonkeeper.com/b/LLMN"
//        val student1 = Student(
//            "16055", "Nonie", "1998/03/28", "5718444778", "http://dummyimage.com/75x100"
//                    + ".jpg/cc0000/ffffff"
//        )

        val stringRequest = StringRequest(Request.Method.GET, url,
            {},
            {
                Log.d("volley_status", it.message.toString())
            })
        stringRequest.tag = TAG
        queue?.add(stringRequest)
        studentLD.value = student
    }
}