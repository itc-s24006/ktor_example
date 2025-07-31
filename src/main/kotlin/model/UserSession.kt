package jp.ac.it_college.std.s24006.kotlin.ktor.examole.model

import kotlinx.serialization.Serializable

@Serializable
data class UserSession(
    val id: Long,
    val email: String,
)
