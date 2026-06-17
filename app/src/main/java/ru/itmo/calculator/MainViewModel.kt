package ru.itmo.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.itmo.calculator.expression.Expressions

class MainViewModel: ViewModel() {

    private val state =  MutableStateFlow(DataState())

    fun uiState() = state.asStateFlow()

    fun onClickEquals(value: String) {
        val text = value
            .replace(",", ".")
            .replace("ln", "l")
            .replace("log", "g")

        try {
            val result = Expressions()
                .define("X", state.value.x)
                .define("Y", state.value.y)
                .define("Z", state.value.z)
                .eval(text).toString().replace(".", ",")

            state.update { it.copy(result = "$value = $result") }

        } catch (e: Exception) {
            state.update { it.copy(result = e.message ?: "") }
        }
    }

    fun onClickX(value: String) {
        state.update { it.copy(x = value.toDouble()) }
    }

    fun onClickY(value: String) {
        state.update { it.copy(y = value.toDouble()) }
    }

    fun onClickZ(value: String) {
        state.update { it.copy(z = value.toDouble()) }
    }

    fun onClickNumber(value: String) {
        state.update { it.copy(result = "${it.result}$value") }
    }

    fun clear() {
        state.update { it.copy(result = "") }
    }
}

data class DataState(
    val result: String = "",
    val x: Double = 0.0,
    val y: Double = 0.0,
    val z: Double = 0.0
)
