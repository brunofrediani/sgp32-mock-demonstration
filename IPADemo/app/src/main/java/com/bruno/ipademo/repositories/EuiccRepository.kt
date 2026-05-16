package com.bruno.ipademo.repositories

import androidx.compose.runtime.mutableStateOf
import com.bruno.ipademo.models.EuiccState

object EuiccRepository {

    val state = mutableStateOf<EuiccState>(EuiccState.Idle)

    var eid: String = "89049032000000000001"

    var memoryRemaining = 85

    fun setIdle(){
        state.value = EuiccState.Idle
    }
    fun setDownloading(){
        state.value = EuiccState.Downloading
    }
    fun setSwitching(){
        state.value = EuiccState.Switching
    }
    fun setDeleting(){
        state.value = EuiccState.Deleting
    }
    fun setError(){
        state.value = EuiccState.Error
    }
}
