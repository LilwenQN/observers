package com.example.observers

interface Observable<T> {

    val observers :MutableList<Observer<T>>

    fun addObserver(o: Observer<T>) {
        observers.add(o)
    }

    fun notifyAll(data: T) {
        observers.forEach {
            it.observe(data)
        }
    }
}