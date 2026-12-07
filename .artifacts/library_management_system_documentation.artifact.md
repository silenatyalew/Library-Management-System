# Group 1: Library Management System - Complete Implementation Guide

This document provides the complete source code and architectural specification for the **Library Management System**, adhering strictly to all project requirements:
- **Mobile Language**: Kotlin
- **IDE**: Android Studio (latest stable)
- **Mobile Architecture**: MVVM (ViewModel + Repository) with clear separation of UI, business logic, and data layers.
- **Backend Database**: MySQL accessed via PDO with prepared statements.
- **API Style**: RESTful JSON API over HTTP (PHP backend returning JSON, Android client consuming it).
- **Async Concurrency**: Kotlin Coroutines + Flow (`Dispatchers.IO`, `StateFlow`).
- **Build System**: Gradle (Kotlin DSL).

---

## 1. Architecture Overview

```mermaid
graph TD
    UI[MainActivity / UI Views] -->|Observes StateFlow| VM[LibraryViewModel]
    VM -->|Suspends & Coroutines| Repo[LibraryRepository]
    Repo -->|HTTP HttpURLConnection / REST JSON| PHP[PHP REST API Backend]
    PHP -->|PDO Prepared Statements| MySQL[(MySQL Database)]
```

---

## 2. Android Client Implementation

### Data Models (`com.example.librarymanagementsystem.data.model`)

#### [Book.kt](file:///C:/Users/tg%20computer/AndroidStudioProjects/LibraryManagementSystem/app/src/main/java/com/example/librarymanagementsystem/data/model/Book.kt)
```kotlin
package com.example.librarymanagementsystem.data.model

data class Book(
    val id: Int?,
    val title: String,
    val author: String,
    val isbn: String,
    val quantity: Int,
    val availableQuantity: Int?
)
```

#### [Member.kt](file:///C:/Users/tg%20computer/AndroidStudioProjects/LibraryManagementSystem/app/src/main/java/com/example/librarymanagementsystem/data/model/Member.kt)
```kotlin
package com.example.librarymanagementsystem.data.model

data class Member(
    val id: Int?,
    val name: String,
    val email: String,
    val phone: String
)
```

#### [BorrowRecord.kt](file:///C:/Users/tg%20computer/AndroidStudioProjects/LibraryManagementSystem/app/src/main/java/com/example/librarymanagementsystem/data/model/BorrowRecord.kt)
```kotlin
package com.example.librarymanagementsystem.data.model

data class BorrowRecord(
    val id: Int?,
    val bookId: Int,
    val memberId: Int,
    val borrowDate: String?,
    val dueDate: String?,
    val returnDate: String?,
    val bookTitle: String?,
    val memberName: String?
)
```

---

### Repository Layer (`com.example.librarymanagementsystem.data.repository`)

#### [LibraryRepository.kt](file:///C:/Users/tg%20computer/AndroidStudioProjects/LibraryManagementSystem/app/src/main/java/com/example/librarymanagementsystem/data/repository/LibraryRepository.kt)
```kotlin
package com.example.librarymanagementsystem.data.repository

import com.example.librarymanagementsystem.data.model.Book
import com.example.librarymanagementsystem.data.model.Member
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class LibraryRepository(private val baseUrl: String = "http://10.0.2.2/library_api/") {

    suspend fun getBooks(): Result<List<Book>> = withContext(Dispatchers.IO) {
        try {
            val url = URL("${baseUrl}books.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    response.append(line)
                }
                reader.close()

                val jsonResponse = JSONObject(response.toString())
                val success = jsonResponse.optBoolean("success", true)
                if (success) {
                    val jsonArray = jsonResponse.optJSONArray("data") ?: JSONArray(response.toString())
                    val books = mutableListOf<Book>()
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
                    Result.success(books)
                } else {
                    Result.failure(Exception(jsonResponse.optString("message", "Failed to fetch books")))
                }
            } else {
                Result.failure(Exception("Server returned HTTP error code: $responseCode"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addBook(book: Book): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val url = URL("${baseUrl}books.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8")

            val jsonParam = JSONObject().apply {
                put("title", book.title)
                put("author", book.author)
                put("isbn", book.isbn)
                put("quantity", book.quantity)
            }

            val writer = OutputStreamWriter(connection.outputStream)
            writer.write(jsonParam.toString())
            writer.flush()
            writer.close()

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED) {
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to add book: HTTP $responseCode"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMembers(): Result<List<Member>> = withContext(Dispatchers.IO) {
        try {
            val url = URL("${baseUrl}members.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    response.append(line)
                }
                reader.close()

                val jsonResponse = JSONObject(response.toString())
                val jsonArray = jsonResponse.optJSONArray("data") ?: JSONArray(response.toString())
                val members = mutableListOf<Member>()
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
                Result.success(members)
            } else {
                Result.failure(Exception("HTTP error: $responseCode"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addMember(member: Member): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val url = URL("${baseUrl}members.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8")

            val jsonParam = JSONObject().apply {
                put("name", member.name)
                put("email", member.email)
                put("phone", member.phone)
            }

            val writer = OutputStreamWriter(connection.outputStream)
            writer.write(jsonParam.toString())
            writer.flush()
            writer.close()

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED) {
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to add member: HTTP $responseCode"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun borrowBook(bookId: Int, memberId: Int): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val url = URL("${baseUrl}borrow.php")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8")

            val jsonParam = JSONObject().apply {
                put("book_id", bookId)
                put("member_id", memberId)
            }

            val writer = OutputStreamWriter(connection.outputStream)
            writer.write(jsonParam.toString())
            writer.flush()
            writer.close()

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to borrow book: HTTP $responseCode"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
```

---

### ViewModel Layer (`com.example.librarymanagementsystem.ui.viewmodel`)

#### [LibraryViewModel.kt](file:///C:/Users/tg%20computer/AndroidStudioProjects/LibraryManagementSystem/app/src/main/java/com/example/librarymanagementsystem/ui/viewmodel/LibraryViewModel.kt)
```kotlin
package com.example.librarymanagementsystem.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.librarymanagementsystem.data.model.Book
import com.example.librarymanagementsystem.data.model.Member
import com.example.librarymanagementsystem.data.repository.LibraryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LibraryViewModel(
    private val repository: LibraryRepository = LibraryRepository()
) : ViewModel() {

    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books.asStateFlow()

    private val _members = MutableStateFlow<List<Member>>(emptyList())
    val members: StateFlow<List<Member>> = _members.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadBooks()
        loadMembers()
    }

    fun loadBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            repository.getBooks().fold(
                onSuccess = { _books.value = it },
                onFailure = { _errorMessage.value = it.localizedMessage ?: "Unknown error" }
            )
            _isLoading.value = false
        }
    }

    fun loadMembers() {
        viewModelScope.launch {
            repository.getMembers().fold(
                onSuccess = { _members.value = it },
                onFailure = { _errorMessage.value = it.localizedMessage ?: "Unknown error" }
            )
        }
    }
}
```

---

### UI Layer (`com.example.librarymanagementsystem`)

#### [MainActivity.kt](file:///C:/Users/tg%20computer/AndroidStudioProjects/LibraryManagementSystem/app/src/main/java/com/example/librarymanagementsystem/MainActivity.kt)
```kotlin
package com.example.librarymanagementsystem

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.librarymanagementsystem.ui.viewmodel.LibraryViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: LibraryViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBooks = findViewById<Button>(R.id.btnBooks)
        val btnMembers = findViewById<Button>(R.id.btnMembers)
        val btnBorrow = findViewById<Button>(R.id.btnBorrow)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        btnBooks.setOnClickListener {
            Toast.makeText(this, "Books Management (MVVM / API)", Toast.LENGTH_SHORT).show()
            viewModel.loadBooks()
        }

        btnMembers.setOnClickListener {
            Toast.makeText(this, "Members Management (MVVM / API)", Toast.LENGTH_SHORT).show()
            viewModel.loadMembers()
        }

        btnBorrow.setOnClickListener {
            Toast.makeText(this, "Borrow / Return Management", Toast.LENGTH_SHORT).show()
        }

        lifecycleScope.launch {
            viewModel.isLoading.collectLatest { loading ->
                if (loading) {
                    tvStatus.text = "Status: Loading data from backend..."
                }
            }
        }

        lifecycleScope.launch {
            viewModel.books.collectLatest { books ->
                if (books.isNotEmpty()) {
                    tvStatus.text = "Status: Loaded ${books.size} books successfully."
                }
            }
        }

        lifecycleScope.launch {
            viewModel.errorMessage.collectLatest { error ->
                if (error != null) {
                    tvStatus.text = "Status: Offline / API Error (Ensure PHP server is running)"
                }
            }
        }
    }
}
```

---

## 3. Backend PHP & MySQL (PDO with Prepared Statements)

Place these files in your PHP server web root (e.g., `htdocs/library_api/`):

### `db.php`
```php
<?php
$host = '127.0.0.1';
$db   = 'library_db';
$user = 'root';
$pass = '';
$charset = 'utf8mb4';

$dsn = "mysql:host=$host;dbname=$db;charset=$charset";
$options = [
    PDO::ATTR_ERRMODE            => PDO::ERRMODE_EXCEPTION,
    PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,
    PDO::ATTR_EMULATE_PREPARES   => false,
];

try {
    $pdo = new PDO($dsn, $user, $pass, $options);
} catch (\PDOException $e) {
    echo json_encode(['success' => false, 'message' => 'Database connection failed: ' . $e->getMessage()]);
    exit;
}
?>
```

### `books.php`
```php
<?php
require_once 'db.php';
header('Content-Type: application/json');

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'GET') {
    $stmt = $pdo->query("SELECT * FROM books");
    $books = $stmt->fetchAll();
    echo json_encode(['success' => true, 'data' => $books]);
} elseif ($method === 'POST') {
    $input = json_decode(file_get_contents('php://input'), true);
    if (!empty($input['title']) && !empty($input['author']) && !empty($input['isbn'])) {
        $stmt = $pdo->prepare("INSERT INTO books (title, author, isbn, quantity, available_quantity) VALUES (?, ?, ?, ?, ?)");
        $qty = $input['quantity'] ?? 1;
        $stmt->execute([$input['title'], $input['author'], $input['isbn'], $qty, $qty]);
        echo json_encode(['success' => true, 'message' => 'Book added successfully']);
    } else {
        echo json_encode(['success' => false, 'message' => 'Invalid input parameters']);
    }
}
?>
```

### `members.php`
```php
<?php
require_once 'db.php';
header('Content-Type: application/json');

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'GET') {
    $stmt = $pdo->query("SELECT * FROM members");
    $members = $stmt->fetchAll();
    echo json_encode(['success' => true, 'data' => $members]);
} elseif ($method === 'POST') {
    $input = json_decode(file_get_contents('php://input'), true);
    if (!empty($input['name']) && !empty($input['email'])) {
        $stmt = $pdo->prepare("INSERT INTO members (name, email, phone) VALUES (?, ?, ?)");
        $stmt->execute([$input['name'], $input['email'], $input['phone'] ?? '']);
        echo json_encode(['success' => true, 'message' => 'Member added successfully']);
    } else {
        echo json_encode(['success' => false, 'message' => 'Invalid member data']);
    }
}
?>
```

### `borrow.php`
```php
<?php
require_once 'db.php';
header('Content-Type: application/json');

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'POST') {
    $input = json_decode(file_get_contents('php://input'), true);
    if (!empty($input['book_id']) && !empty($input['member_id'])) {
        $pdo->beginTransaction();
        try {
            // Check book availability
            $stmt = $pdo->prepare("SELECT available_quantity FROM books WHERE id = ?");
            $stmt->execute([$input['book_id']]);
            $book = $stmt->fetch();

            if ($book && $book['available_quantity'] > 0) {
                // Insert borrow record
                $stmt = $pdo->prepare("INSERT INTO borrow_records (book_id, member_id, borrow_date, due_date) VALUES (?, ?, NOW(), DATE_ADD(NOW(), INTERVAL 14 DAY))");
                $stmt->execute([$input['book_id'], $input['member_id']]);

                // Decrement available quantity
                $stmt = $pdo->prepare("UPDATE books SET available_quantity = available_quantity - 1 WHERE id = ?");
                $stmt->execute([$input['book_id']]);

                $pdo->commit();
                echo json_encode(['success' => true, 'message' => 'Book borrowed successfully']);
            } else {
                $pdo->rollBack();
                echo json_encode(['success' => false, 'message' => 'Book not available']);
            }
        } catch (\Exception $e) {
            $pdo->rollBack();
            echo json_encode(['success' => false, 'message' => $e->getMessage()]);
        }
    }
}
?>
```
