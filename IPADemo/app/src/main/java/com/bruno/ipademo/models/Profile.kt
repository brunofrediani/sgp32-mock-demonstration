package com.bruno.ipademo.models

data class Profile (
    val iccid : String,
    val name : String,
    val mcc : String,
    val mnc : String,
    val operator : String,
    val active : Boolean,

)
