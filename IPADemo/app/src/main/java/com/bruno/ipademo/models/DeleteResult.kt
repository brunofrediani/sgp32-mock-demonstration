package com.bruno.ipademo.models

sealed class DeleteResult {

    data object Success: DeleteResult()
    data object NotFound: DeleteResult()
    data object ActiveProfile: DeleteResult()
}
