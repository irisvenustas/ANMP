package com.megaloman.studentproject.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Student(
    var id:String,
    @SerializedName("student_name") //untuk memberikan nama alias. @ sendiri adalah bentuk dari annotation
    var name:String,
    @SerializedName("birth_of_date")
    var bod:String,
    var phone:String,
    @SerializedName("photo_url")
    var photoUrl:String
):Serializable