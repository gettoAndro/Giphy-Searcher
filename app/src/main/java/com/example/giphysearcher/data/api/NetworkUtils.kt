package com.example.giphysearcher.data.api

import com.example.giphysearcher.domain.errors.NetworkException
import retrofit2.Response

fun <ResponseType, ResultType> Response<ResponseType>.toResult(
    mapper: (ResponseType) -> ResultType
): Result<ResultType> {
    return if (this.isSuccessful) {
        val responseBody = this.body()
        if (responseBody != null) {
            val data = mapper(responseBody)
            Result.success(data)
        } else {
            Result.failure(NetworkException.EmptyResponseException("Error: response body is null!"))
        }
    } else {
        Result.failure(NetworkException.RequestFailedException("Network error: ${message()}"))
    }
}

suspend fun <T, R> safeApiCall(
    call: suspend () -> Response<T>,
    mapper: (T) -> R
): Result<R> {
    return try {
        val response = call()
        response.toResult(mapper)
    } catch (e: Exception) {
        handleNetworkErrors(e)
    }
}

private fun handleNetworkErrors(e: Exception): Result<Nothing> = when (e) {
    is java.net.ConnectException,
    is java.net.UnknownHostException ->
        Result.failure(NetworkException.NoInternetConnectionException())
    is java.net.SocketTimeoutException ->
        Result.failure(NetworkException.TimeoutException("Request timed out"))
    else ->
        Result.failure(e)
}