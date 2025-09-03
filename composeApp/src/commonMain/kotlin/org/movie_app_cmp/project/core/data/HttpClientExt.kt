package org.movie_app_cmp.project.core.data

import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.ensureActive
import kotlin.coroutines.coroutineContext
import org.movie_app_cmp.project.core.domain.DataError


suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
): org.movie_app_cmp.project.core.domain.Result<T, DataError.Remote> {
    val response = try {
        execute()
    } catch (e: SocketTimeoutException) {
        return org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.REQUEST_TIMEOUT)
    } catch (e: UnresolvedAddressException) {
        return org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.NO_INTERNET)
    } catch (e: Exception) {
        println(e)
        coroutineContext.ensureActive()
        return org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.UNKNOWN)
    }
    return responseToResult(response)
}



suspend inline fun <reified T> responseToResult(
    response: HttpResponse
): org.movie_app_cmp.project.core.domain.Result<T, DataError.Remote> {

    println(response.status.value)
    return when(response.status.value) {
        in 200..299 -> {
            try {
                org.movie_app_cmp.project.core.domain.Result.Success(response.body<T>())
            } catch (e: Exception) {
                org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.SERIALIZATION_ERROR)
            }
        }
        408 -> {
            org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        }
        429 -> {
            org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.TOO_MANY_REQUEST)
        }
        in 500..599 -> {
            org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.SERVER_ERROR)
        }
        else -> org.movie_app_cmp.project.core.domain.Result.Error(DataError.Remote.UNKNOWN)
    }

}