package com.sample.androidfundamental1.data.repository

import com.sample.androidfundamental1.data.model.Event
import com.sample.androidfundamental1.data.remote.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class EventRepository(private val apiService: ApiService) {
    
    suspend fun getUpcomingEvents(limit: Int? = null): Result<List<Event>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getEvents(active = 1, limit = limit)
                if (!response.error) {
                    Result.success(response.listEvents)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getFinishedEvents(limit: Int? = null): Result<List<Event>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getEvents(active = 0, limit = limit)
                if (!response.error) {
                    Result.success(response.listEvents)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun searchEvents(keyword: String): Result<List<Event>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.searchEvents(keyword = keyword)
                if (!response.error) {
                    Result.success(response.listEvents)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getEventDetail(id: Int): Result<Event> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getEventDetail(id)
                if (!response.error) {
                    Result.success(response.event)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    companion object {
        @Volatile
        private var instance: EventRepository? = null
        
        fun getInstance(apiService: ApiService): EventRepository =
            instance ?: synchronized(this) {
                instance ?: EventRepository(apiService).also { instance = it }
            }
    }
}
