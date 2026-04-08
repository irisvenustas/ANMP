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
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.megaloman.studentproject.model.Student

class ListViewModel(application: Application): AndroidViewModel(application) { //sekarang pakai constructor
    val studentsLD = MutableLiveData<ArrayList<Student>>()
    val errorLD = MutableLiveData<Boolean>()
    val loadingLD = MutableLiveData<Boolean>()
    val TAG = "volleyTag"
    private var queue: RequestQueue ?= null

    fun refresh() {
        loadingLD.value = true            // progress bar start muncul
        errorLD.value = false    // tidak ada error

        //harusnya volley
        queue = Volley.newRequestQueue(getApplication())
        val url = "https://www.jsonkeeper.com/b/LLMW"
        val stringRequest = StringRequest(Request.Method.GET, url,
            {
                //volley success
                //it nya gson string
                loadingLD.value = false
                Log.d("showvolley", it)
                val sType = object : TypeToken<List<Student>>() { }.type
                val result = Gson().fromJson<List<Student>>(it, sType)
                studentsLD.value = result as ArrayList<Student>?
                loadingLD.value = false

                Log.d("showvoley", result.toString())




            },
            {
                //volley error
                Log.e("showvolley", it.toString())
                errorLD.value = true
                loadingLD.value = false
            })
        queue?.add(stringRequest)

//        studentsLD.value = arrayListOf(
//            Student(
//                "16055", "Nonie", "1998/03/28", "5718444778", "http://dummyimage.com/75x100"
//                        + ".jpg/cc0000/ffffff"
//            ),
//            Student(
//                "13312", "Rich", "1994/12/14", "3925444073", "http://dummyimage.com/75x100" +
//                        ".jpg/5fa2dd/ffffff"
//            ),
//            Student(
//                "11204", "Dinny", "1994/10/07", "6827808747",
//                "http://dummyimage.com/75x100.jpg/5fa2dd/ffffff1"
//            )
//        )

        loadingLD.value = false
    }

    override fun onCleared() {
        super.onCleared()
        //harus hapus semua proses yang berjalan di background thread, kalo ga bisa memory leak
        queue?.cancelAll(TAG)
    }

}

