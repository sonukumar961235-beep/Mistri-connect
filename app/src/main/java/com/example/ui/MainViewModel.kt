package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppRepository
import com.example.data.JobEntity
import com.example.data.WorkerEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val repository: AppRepository) : ViewModel() {
    val allWorkers: StateFlow<List<WorkerEntity>> = repository.allWorkers.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val featuredWorkers: StateFlow<List<WorkerEntity>> = repository.featuredWorkers.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val allJobs: StateFlow<List<JobEntity>> = repository.allJobs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addJob(job: JobEntity) {
        viewModelScope.launch {
            repository.insertJob(job)
        }
    }

    fun initDummyData() {
        viewModelScope.launch {
            if (repository.allWorkers.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList()).value.isEmpty()) {
                val workers = listOf(
                    WorkerEntity(name = "Rajesh Kumar", category = "Mason", rating = 4.8, wage = "₹800/day", distance = "2.5 km away", isFeatured = true),
                    WorkerEntity(name = "Suresh Plumber", category = "Plumber", rating = 4.5, wage = "₹600/day", distance = "1.2 km away", isFeatured = false),
                    WorkerEntity(name = "Vikash Electrician", category = "Electrician", rating = 4.9, wage = "₹700/day", distance = "3.0 km away", isFeatured = true),
                    WorkerEntity(name = "Amit Painter", category = "Painter", rating = 4.2, wage = "₹500/day", distance = "4.5 km away", isFeatured = false),
                    WorkerEntity(name = "Deepak Carpenter", category = "Carpenter", rating = 4.7, wage = "₹900/day", distance = "1.0 km away", isFeatured = true)
                )
                repository.insertWorkers(workers)
            }
        }
    }
}

class MainViewModelFactory(private val repository: AppRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
