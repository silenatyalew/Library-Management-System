package com.example.librarymanagementsystem.data.repository

import com.example.librarymanagementsystem.data.model.Book
import com.example.librarymanagementsystem.data.model.Member
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class LibraryRepository(private val baseUrl: String = "http://10.0.2.2/library_api/") {

    fun getBooks(): List<Book> {
        val books = mutableListOf<Book>()
        try {
            val url = URL("${baseUrl}books.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    response.append(line)
                }
                reader.close()

                val jsonResponse = JSONObject(response.toString())
                val jsonArray = jsonResponse.optJSONArray("data") ?: JSONArray(response.toString())
                for (i in 0 until jsonArray.length()) {
                    val obj = jsonArray.getJSONObject(i)
                    books.add(
                        Book(
                            id = obj.optInt("id"),
                            title = obj.optString("title"),
                            author = obj.optString("author"),
                            isbn = obj.optString("isbn"),
                            quantity = obj.optInt("quantity", 1),
                            availableQuantity = obj.optInt("available_quantity", 1)
                        )
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return books
    }

    fun getMembers(): List<Member> {
        val members = mutableListOf<Member>()
        try {
            val url = URL("${baseUrl}members.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    response.append(line)
                }
                reader.close()

                val jsonResponse = JSONObject(response.toString())
                val jsonArray = jsonResponse.optJSONArray("data") ?: JSONArray(response.toString())
                for (i in 0 until jsonArray.length()) {
                    val obj = jsonArray.getJSONObject(i)
                    members.add(
                        Member(
                            id = obj.optInt("id"),
                            name = obj.optString("name"),
                            email = obj.optString("email"),
                            phone = obj.optString("phone")
                        )
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return members
    }
}
