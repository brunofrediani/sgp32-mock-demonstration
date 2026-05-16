package com.bruno.ipademo.models

sealed class EuiccState {

    data object Idle: EuiccState()
    data object Busy: EuiccState()
    data object Downloading: EuiccState()
    data object Installing: EuiccState()
    data object Switching: EuiccState()
    data object Deleting: EuiccState()
    data object Error: EuiccState()
}
