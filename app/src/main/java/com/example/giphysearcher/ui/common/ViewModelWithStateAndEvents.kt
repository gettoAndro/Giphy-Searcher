package com.example.giphysearcher.ui.common

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

open class ViewModelWithStateAndEvents<State, Event>(
    private val savedStateHandle: SavedStateHandle,
    val stateOnInit: State,
    val stateKey: String = "state"
): ViewModel() {

    protected var stateValue: State
        set(value) {
            savedStateHandle[stateKey] = value
        }
        get() {
            return savedStateHandle.get<State>(stateKey)!!
        }

    val state = savedStateHandle.getStateFlow(stateKey, stateOnInit)
    private val _event = Channel<Event>()
    val event = _event.receiveAsFlow()

    protected inline fun setState(reducer: State.() -> State) {
        stateValue = stateValue.reducer()
    }

    protected fun sendEvent(event: Event) {
        viewModelScope.launch {
            _event.send(event)
        }
    }

}