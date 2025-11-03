package tw.edu.pu.csim.tcyang.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.IntSize
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MoleViewModel : ViewModel() {

    var offsetX by mutableStateOf(0)
        private set

    var offsetY by mutableStateOf(0)
        private set

    var maxX by mutableStateOf(0)
        private set

    var maxY by mutableStateOf(0)
        private set

    var counter by mutableStateOf(0L)
        private set

    var stay by mutableLongStateOf(0)
        private set

    var gameOver by mutableStateOf(false)
        private set

    fun getArea(gameSize: IntSize, moleSize: Int) {
        val margin = 16
        maxX = gameSize.width - moleSize - margin
        maxY = gameSize.height - moleSize - margin
    }

    fun moveMole() {
        if (!gameOver) {
            val margin = 16
            val newX = (margin..maxX).random()
            val newY = (margin..maxY).random()

            offsetX = newX.coerceIn(margin, maxX)
            offsetY = newY.coerceIn(margin, maxY)
        }
    }

    fun incrementCounter() {
        if (!gameOver) {
            counter++
        }
    }
    fun startCounting() {
        viewModelScope.launch {
            while (!gameOver) {
                delay(1000L)
                stay++
                if (stay >= 60) {
                    gameOver = true
                    break
                }
                moveMole()
            }
        }
    }
}

