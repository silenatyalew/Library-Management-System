package com.example.librarymanagementsystem.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.librarymanagementsystem.data.model.Book
import com.example.librarymanagementsystem.data.model.Member
import com.example.librarymanagementsystem.data.repository.LibraryRepository
import kotlin.concurrent.thread

class LibraryViewModel(
    private val repository: LibraryRepository = LibraryRepository()
) : ViewModel() {

    private val _books = MutableLiveData<List<Book>>()
    val books: LiveData<List<Book>> = _books

    private val _members = MutableLiveData<List<Member>>()
    val members: LiveData<List<Member>> = _members

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        loadBooks()
        loadMembers()
    }

    fun loadBooks() {
        _isLoading.postValue(true)
        thread {
            try {
                val list = repository.getBooks()
                _books.postValue(list)
                _isLoading.postValue(false)
            } catch (e: Exception) {
                _errorMessage.postValue(e.localizedMessage)
                _isLoading.postValue(false)
            }
        }
    }

    fun loadMembers() {
        thread {
            try {
                val list = repository.getMembers()
                _members.postValue(list)
            } catch (e: Exception) {
                _errorMessage.postValue(e.localizedMessage)
            }
        }
    }
}
