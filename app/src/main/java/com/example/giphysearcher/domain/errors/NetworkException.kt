package com.example.giphysearcher.domain.errors

sealed class NetworkException(message: String): AppException(message) {
    class RequestFailedException(message: String) : NetworkException(message)
    class EmptyResponseException(message: String) : NetworkException(message)
    class NoInternetConnectionException(message: String = "No internet connection"): NetworkException(message)
    class TimeoutException(message: String): NetworkException(message)
}