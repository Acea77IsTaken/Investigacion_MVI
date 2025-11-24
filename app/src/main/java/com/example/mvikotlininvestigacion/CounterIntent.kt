package com.example.mvikotlininvestigacion

sealed class CounterIntent {
    object Increment : CounterIntent()
    object Decrement : CounterIntent()
}
