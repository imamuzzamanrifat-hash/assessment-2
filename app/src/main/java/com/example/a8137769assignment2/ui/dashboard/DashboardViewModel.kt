package com.example.a8137769assignment2.ui.dashboard


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a8137769assignment2.data.model.DashboardEntity
import com.example.a8137769assignment2.data.repository.DashboardRepository
import com.example.a8137769assignment2.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: DashboardRepository
) : ViewModel() {

    // Private state flow that can be modified within the ViewModel
    private val _dashboardState = MutableStateFlow<Resource<List<DashboardEntity>>>(Resource.Loading())

    // Public, read-only state flow for the UI to observe
    val dashboardState: StateFlow<Resource<List<DashboardEntity>>> = _dashboardState

    // Automatically fetch data when the ViewModel is created


     fun fetchDashboardData() {
        viewModelScope.launch {
            _dashboardState.value = Resource.Loading() // Set state to loading
            val result = repository.getDashboardData() // Fetch data from repository
            _dashboardState.value = result // Update state with the result
        }
    }
}