package com.example.vroom.data.api

import com.example.vroom.data.dto.BrandRespond
import com.example.vroom.data.dto.Car
import com.example.vroom.data.dto.CarDetail
import com.example.vroom.data.dto.CarRespond
import com.example.vroom.data.dto.CarRespondById
import com.example.vroom.data.dto.Favorite
import com.example.vroom.data.dto.GoogleLoginRequest
import com.example.vroom.data.dto.LoginRequest
import com.example.vroom.data.dto.LoginRespond
import com.example.vroom.data.dto.Payment
import com.example.vroom.data.dto.RequestBooking
import com.example.vroom.data.dto.RequestPaymentType
import com.example.vroom.data.dto.RespondBooking
import com.example.vroom.data.dto.RespondBookinglist
import com.example.vroom.data.dto.RespondPayment
import com.example.vroom.data.dto.RespondUser
import com.example.vroom.data.dto.ResponseFavorite
import com.example.vroom.data.dto.ResponseGetFavorite
import com.example.vroom.data.dto.ResponsePosFavorite
import com.example.vroom.data.dto.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): LoginRespond

    @GET("/car")
    suspend fun getCar(
        @Header("Authorization") token: String,
        @Query("page_size") page_size: Int,   // Akan jadi ?pageSize=10
        @Query("page") page: Int
    ): CarRespond

    @GET("/car/{id}")
    suspend fun getCarById(
        @Header("Authorization") token: String,
        @Path("id") carId : Int
    ): CarRespondById

    @GET("/logo")
    suspend fun getLogo(
        @Header("Authorization") token: String,
    ): CarRespond

    @GET("/user")
    suspend fun GetUser(
        @Header("Authorization") token: String,
    ): RespondUser

    @POST("user/favorite")
    suspend fun PostFavorite(
        @Header("Authorization") token: String,
        @Body fav: Favorite
    ): ResponsePosFavorite

    @GET("user/favorite")
    suspend fun GetFavorite(
        @Header("Authorization") token: String
    ): ResponseGetFavorite

    @POST("booking/proses-checkout")
    suspend fun PostProsesCheckout(
        @Header("Authorization") token: String,
        @Body respond: RequestBooking
    ): RespondBooking

    @POST("/booking/payment/{idOrder}")
    suspend fun ProsesPaymentQr (
        @Header("Authorization") token: String,
        @Path("idOrder") idOrder: Long,
        @Body paymentType: RequestPaymentType
    ): Payment
    @POST("OauthLogin")
    suspend fun GoogleLogin(
        @Body req: GoogleLoginRequest
    ): LoginRespond

    @GET("booking/all")
    suspend fun GetBookingAll(
        @Header("Authorization") token: String
    ): RespondBookinglist

    @GET("user")
    suspend fun GetProfileUser(
        @Header("Authorization") token: String
    ): User
}

