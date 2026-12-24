package com.example.vroom.data.dto

data class CarRespond(
    val message: String,
    val data: List<Car>
)

data class CarRespondById(
    val message: String,
    val data: CarDetail
)

data class Car(
    val Id: Int,
    val Name: String,
    val Brand: String,
    val RentalPrice: Double,
    val Images: List<String>,
    val Horsepower: String,
    val Gear: String,
    val description: String,
    val Seat: String,
    val stock: Int,
    val Type: String,
    val Logo: String
)

data class CarDetail(
    val id: Int,
    val name: String,
    val brand: String,
    val rental_price: Double,
    val images: List<String>,
    val horse_power: String,
    val gear: String,
    val description: String,
    val seat: String,
    val stock: Int,
    val type: String,
    val logo: String
)
data class BrandRespond(
    val id: Int,
    val name: String,
    val brand: String
)

data class Favorite(
    val username: String,
    val idCar: Int
)

data class ResponsePosFavorite(
    val message: String,
)

data class ResponseGetFavorite(
    val message: String,
    val data: List<ResponseFavorite>
)



data class ResponseFavorite(
    val username: String,
    val idCar: Int,
    val createAt: String,
    val name: String,
    val brand: String,
    val rental_price: Double,
    val images: List<String>,
    val horse_power: String,
    val gear: String,
    val description: String,
    val seat: String,
    val stock: Int,
    val logo: String
)