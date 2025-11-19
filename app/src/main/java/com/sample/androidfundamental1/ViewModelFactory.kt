package com.sample.androidfundamental1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sample.androidfundamental1.data.remote.ApiConfig
import com.sample.androidfundamental1.data.repository.EventRepository
import com.sample.androidfundamental1.ui.detail.DetailViewModel
import com.sample.androidfundamental1.ui.finished.FinishedViewModel
import com.sample.androidfundamental1.ui.home.HomeViewModel
import com.sample.androidfundamental1.ui.search.SearchViewModel
import com.sample.androidfundamental1.ui.upcoming.UpcomingViewModel

class ViewModelFactory private constructor(
    private val eventRepository: EventRepository
) : ViewModelProvider.NewInstanceFactory() {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(eventRepository) as T
            }
            modelClass.isAssignableFrom(UpcomingViewModel::class.java) -> {
                UpcomingViewModel(eventRepository) as T
            }
            modelClass.isAssignableFrom(FinishedViewModel::class.java) -> {
                FinishedViewModel(eventRepository) as T
            }
            modelClass.isAssignableFrom(SearchViewModel::class.java) -> {
                SearchViewModel(eventRepository) as T
            }
            modelClass.isAssignableFrom(DetailViewModel::class.java) -> {
                DetailViewModel(eventRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
    
    companion object {
        @Volatile
        private var instance: ViewModelFactory? = null
        
        fun getInstance(): ViewModelFactory =
            instance ?: synchronized(this) {
                instance ?: ViewModelFactory(
                    EventRepository.getInstance(ApiConfig.getApiService())
                ).also { instance = it }
            }
    }
}
