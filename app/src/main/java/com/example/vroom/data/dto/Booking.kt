package com.example.vroom.data.dto

import android.R
import com.google.gson.annotations.SerializedName

data class RequestBooking(
    val pickupDate: String,
    val dropDate: String,
    @SerializedName("id_Car") val id_Car: Int,
    @SerializedName("username") val username: String? = null
)

data class RespondBooking(
    val message: String,
    val data: Booking
)

data class RespondBookinglist(
    val message: String,
    val data: List<Booking>
)

data class Payment(
    val message: String,
    val data: RespondPayment
)

data class RequestPaymentType(
    @SerializedName("payment_type") val paymentType: String,
    @SerializedName("pick_up_date") val pickupDate: String,
    @SerializedName("drop_date") val dropDate: String,
    @SerializedName("id_Car") val idCar: Int
)

data class Action(
    @SerializedName("name") val name: String? = null,
    @SerializedName("method") val method: String? = null,
    @SerializedName("url") val url: String? = null
)

data class RespondPayment(
    @SerializedName("status_code") val statusCode: String? = null,
    @SerializedName("status_message") val statusMessage: String? = null,
    @SerializedName("transaction_id") val transactionId: String? = null,
    @SerializedName("order_id") val orderId: String? = null,
    @SerializedName("merchant_id") val merchantId: String? = null,
    @SerializedName("gross_amount") val grossAmount: String? = null,
    @SerializedName("currency") val currency: String? = null,
    @SerializedName("payment_type") val paymentType: String? = null,
    @SerializedName("transaction_time") val transactionTime: String? = null,
    @SerializedName("transaction_status") val transactionStatus: String? = null,
    @SerializedName("fraud_status") val fraudStatus: String? = null,
    @SerializedName("actions") val action: List<Action>? = null,
    @SerializedName("qr_string") val qrString: String? = null,
    @SerializedName("expiry_time") val expiryTime: String? = null
)

data class Booking(
    val IdOrder: Long,
    val PickupDate: String,
    val DropDate: String,
    val IdCar: Int,
    val Username: String,
    val Days: Int,
    val Discount: Int,
    val Tax: Int,
    val Status: String,
    val CreateAt: String,
    val TotalRentalPrice: Double,
    val GrandTotal: Double
)