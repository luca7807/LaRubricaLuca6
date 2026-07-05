package com.luca.larubricaluca6

import androidx.compose.runtime.mutableStateListOf

object ContactData {
    val contacts = mutableStateListOf(
        Contact(1, "Mario", "Rossi", "3331234567", "mario@email.it", "Via Roma 1, Milano", "Amico di Luca"),
        Contact(2, "Giulia", "Bianchi", "3387654321", "giulia@email.it", "Via Milano 10, Roma", "Collega lavoro"),
        Contact(3, "Luca", "Verdi", "3201112222", "luca@email.it", "Via Napoli 5, Torino", "Cugino")
    )
}