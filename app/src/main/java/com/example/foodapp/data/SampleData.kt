package com.example.foodapp.data

import com.example.foodapp.model.Category
import com.example.foodapp.model.Restaurant
import com.example.foodapp.model.Food

object SampleData {
    val categories = listOf(
        Category("Fast Food", "https://i.imgur.com/EZg1m0q.png"),
        Category("Chinese", "https://i.imgur.com/jmA9WQp.png"),
        Category("Italian", "https://i.imgur.com/0w3hQsj.png"),
        Category("Mexican", "https://i.imgur.com/6DqWcQy.png"),
        Category("Desserts", "https://i.imgur.com/F0zqfQZ.png"),
        Category("Healthy", "https://i.imgur.com/3c3z8Fk.png")
    )
    val restaurants = listOf(
        Restaurant("Burger King", "https://upload.wikimedia.org/wikipedia/commons/c/cc/Burger_King_2020.svg"),
        Restaurant("McDonald's", "https://upload.wikimedia.org/wikipedia/commons/5/5f/McDonald%27s_Golden_Arches.svg"),
        Restaurant("KFC", "https://upload.wikimedia.org/wikipedia/commons/5/56/KFC_logo.svg"),
        Restaurant("Dairy Queen", "dairy-queen-logo.jpg"),
        Restaurant("starbucks", "logo-starbucks.jpg.webp")
    )
    val foods = listOf(
        Food("Whopper", 4.5, 99.8, "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop"),
        Food("Chicken Fries", 4.3, 59.8, "https://images.unsplash.com/photo-1553621042-f6e147245754?q=80&w=800&auto=format&fit=crop"),
        Food("Big Mac", 4.6, 79.8, "https://images.unsplash.com/photo-1561758033-d89a9ad46330?q=80&w=800&auto=format&fit=crop"),
        Food("McFlurry", 4.7, 49.8, "https://images.unsplash.com/photo-1505252585461-04db1eb84625?q=80&w=800&auto=format&fit=crop"),
        Food("Pepperoni Pizza", 4.8, 89.9, "https://images.unsplash.com/photo-1548365328-8b8490ee8511?q=80&w=800&auto=format&fit=crop"),
        Food("Sub Italiano", 4.2, 45.5, "https://images.unsplash.com/photo-1601050690597-9f0e3b39c7f6?q=80&w=800&auto=format&fit=crop")
    )
}
