package com.example.controlefinanceiro

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object ListRoute : NavKey

@Serializable
data class DetailRoute(val id: Long) : NavKey

@Serializable
data class FormRoute(val id: Long? = null) : NavKey
