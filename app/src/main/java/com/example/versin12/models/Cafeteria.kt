package com.example.versin12.models

class Cafeteria(
    var name: String,
    var city: String,
    var category: String,
    var phone: String,
    var image: String
) {
    override fun toString(): String {
        return "Cafeteria(name='$name', city='$city', category='$category', phone='$phone', image='$image')"
    }
}