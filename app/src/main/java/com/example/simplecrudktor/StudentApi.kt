package com.example.simplecrudktor

import io.ktor.client.call.body
import io.ktor.client.request.forms.submitForm
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.Parameters
import io.ktor.http.contentType

class StudentApi {

    suspend fun addStudent(student: Student): ApiResponse {
        return KtorClientProvider.client.post("${Constants.BASE_URL}/add_student.php") {
            contentType(ContentType.Application.Json)
            setBody(student)
        }.body()
    }

    suspend fun searchStudent(query: String): List<Student> {
        return KtorClientProvider.client.get("${Constants.BASE_URL}/search_student.php") {
            parameter("query", query)
        }.body()
    }

    suspend fun updateStudent(id: Int, student: Student): ApiResponse {
        return KtorClientProvider.client.post("${Constants.BASE_URL}/update_student.php") {
            contentType(ContentType.Application.Json)
            setBody(student.copy(id = id))
        }.body()
    }

    suspend fun deleteStudent(id: Int): ApiResponse {
        return KtorClientProvider.client.submitForm(
            url = "${Constants.BASE_URL}/delete_student.php",
            formParameters = Parameters.build {
                append("id", id.toString())
            }
        ).body()
    }
}