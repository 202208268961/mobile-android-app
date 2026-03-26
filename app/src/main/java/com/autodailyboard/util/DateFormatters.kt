package com.autodailyboard.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))

fun Long.toBrazilianDate(): String = dateFormatter.format(Date(this))
