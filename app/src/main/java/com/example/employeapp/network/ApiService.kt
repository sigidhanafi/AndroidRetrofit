package com.example.employeapp.network

import com.example.employeapp.model.CreateEmployeeRequest
import com.example.employeapp.model.EmployeeDetailResponse
import com.example.employeapp.model.EmployeeResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    // handle endpoint base url + /get employees
    @GET("employees")
    fun getAllEmployes(): Call<EmployeeResponse>

    @GET("employee/{id}")
    fun getAllEmployeDetail(
        @Path("id") id: Int
    ): Call<EmployeeDetailResponse>

    @POST("create")
    fun createEmployee(
        @Body body: CreateEmployeeRequest
    ): Call<EmployeeDetailResponse>
}