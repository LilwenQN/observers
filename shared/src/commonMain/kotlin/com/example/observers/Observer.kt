package com.example.observers

fun interface Observer<T> {
    fun observe(data: T)
}