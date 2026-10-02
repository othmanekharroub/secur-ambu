package com.example.securambu

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class AmbulanceViewModel : ViewModel() {

    private val repository = AmbulanceRepository()

    private val _ambulances = MutableLiveData<List<AmbulanceData>>()
    val ambulances: LiveData<List<AmbulanceData>> = _ambulances

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun fetchAmbulances(lat: Double, lng: Double) {
        viewModelScope.launch {
            _loading.value = true
            val result = repository.getAmbulancesNearby(lat, lng)
            _ambulances.value = result
            _loading.value = false
        }
    }
}