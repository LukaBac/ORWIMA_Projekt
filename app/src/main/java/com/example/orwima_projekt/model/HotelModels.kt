package com.example.orwima_projekt.model

data class Room(
    val id: Int,
    val name: String,
    val category: String,
    val pricePerNight: Int,
    val capacity: Int,
    val description: String,
    val isAvailable: Boolean = true
)

data class HotelInfo(
    val name: String,
    val location: String,
    val rating: Double,
    val checkIn: String,
    val checkOut: String,
    val description: String
)

val mockHotelInfo = HotelInfo(
    name = "Hotel Baćani",
    location = "Osijek",
    rating = 4.8,
    checkIn = "14:00",
    checkOut = "10:00",
    description = "Mock opis"
)

val mockRooms = listOf(
    Room(1, "Standard Dvokrevetna", "Standard", 110, 2, "Udobna soba s bračnim krevetom i pogledom na park."),
    Room(2, "Superior s balkonom", "Superior", 145, 2, "Prostrana soba s balkonom i djelomičnim pogledom na more."),
    Room(3, "Deluxe Sea View", "Deluxe", 190, 2, "Luksuzna soba s panoramskim pogledom na more."),
    Room(4, "Obiteljski apartman", "Apartman", 240, 4, "Dvije spavaće sobe, dnevni boravak i terasa.", isAvailable = false),
    Room(5, "Executive Suite", "Apartman", 310, 3, "Vrhunski apartman s jacuzzijem i doručkom u sobi.")
)