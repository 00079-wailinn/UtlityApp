package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class TimerViewModel(
    private val repository: QuoteRepository = QuoteRepository()
) : ViewModel() {

    var timerDurationMinutes by mutableIntStateOf(25)
        private set

    var timeLeftSeconds by mutableIntStateOf(25 * 60)
        private set

    var isRunning by mutableStateOf(false)
        private set

    private var timerJob: Job? = null

    var quoteText by mutableStateOf("Tap refresh for a motivational quote")
        private set

    var quoteAuthor by mutableStateOf("")
        private set

    var isLoadingQuote by mutableStateOf(false)
        private set

    fun startTimer() {
        if (isRunning) return
        isRunning = true
        timerJob = viewModelScope.launch {
            while (timeLeftSeconds > 0 && isRunning) {
                delay(1000L)
                timeLeftSeconds -= 1
            }
            isRunning = false
        }
    }

    fun pauseTimer() {
        isRunning = false
        timerJob?.cancel()
    }

    fun resetTimer() {
        pauseTimer()
        timeLeftSeconds = timerDurationMinutes * 60
    }

    fun setTimerDuration(minutes: Int) {
        timerDurationMinutes = minutes
        resetTimer()
    }

    fun fetchQuote() {
        viewModelScope.launch {
            isLoadingQuote = true
            try {
                val quote = repository.getRandomQuote()
                quoteText = quote.content
                quoteAuthor = "— ${quote.author}"
            } catch (e: Exception) {
                quoteText = "Couldn't load quote. Check your connection."
                quoteAuthor = ""
            } finally {
                isLoadingQuote = false
            }
        }
    }

    fun formattedTime(): String {
        val minutes = timeLeftSeconds / 60
        val seconds = timeLeftSeconds % 60
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
    }
}