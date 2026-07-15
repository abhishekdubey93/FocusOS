package com.abhi.focusos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.abhi.focusos.data.SubjectDatabase
import com.abhi.focusos.data.SubjectRepository
import com.abhi.focusos.model.Subject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val dao =
        SubjectDatabase.getDatabase(application).subjectDao()

    private val repository =
        SubjectRepository(dao)

    val subjects =
        repository.allSubjects.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addSubject(
        name: String,
        duration: String
    ) {

        viewModelScope.launch {

            repository.insert(
                Subject(
                    name = name,
                    duration = duration
                )
            )

        }

    }

    fun deleteSubject(
        subject: Subject
    ) {

        viewModelScope.launch {

            repository.delete(subject)

        }

    }

    fun updateSubject(
        subject: Subject
    ) {

        viewModelScope.launch {

            repository.update(subject)

        }

    }

}

