package com.example.siakadapp.api;

import com.example.siakadapp.model.Student;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("e7090c8231ff9b9bb132")
    Call<List<Student>> getStudents();
}
