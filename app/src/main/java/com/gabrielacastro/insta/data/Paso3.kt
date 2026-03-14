package com.gabrielacastro.insta.data

import com.gabrielacastro.insta.model.Post
import com.gabrielacastro.insta.model.Story


object DataSource {
    fun gePosts(): List<Post> = listOf(
        Post(
            id = 1,
            username = "android_developer",
            profileImageUrl = "https://picsum.photos/seed/user1/200/200",
            imageUrl = "https://picsum.photos/seed/post1/200/200",
            likes = 1_204,
            caption = "Explorando Jetpack Compose #Android#Kotlin"
        ),
        Post(
            id = 2,
            username = "kotlin_ninja",
            profileImageUrl = "https://picsum.photos/seed/user2/200/200",
            imageUrl = "https://picsum.photos/seed/post2/200/200",
            likes = 847,
            caption = "Data classes son la mejor feature de kotlin",
            isLiked = true
        ),
        Post(
            id = 3,
            username = "compose_ui",
            profileImageUrl = "https://picsum.photos/seed/user3/200/200",
            imageUrl = "https://picsum.photos/seed/post3/200/200",
            likes = 3_456,
            caption = "Material3 + compose = Combinacion perfecta"
        ),
        Post(
            id = 4,
            username = "google_devs",
            profileImageUrl = "https://picsum.photos/seed/user4/200/200",
            imageUrl = "https://picsum.photos/seed/post4/200/200",
            likes = 12_891,
            caption = "Android 15 trae increibles mejoras de performance!"
        ),
        Post(
            id = 5,
            username = "mobile_craft",
            profileImageUrl = "https://picsum.photos/seed/user5/200/200",
            imageUrl = "https://picsum.photos/seed/post5/200/200",
            likes = 629,
            caption = "LazyColumn vs RecyclerView: ¿Cual prefieres?"
        ),
        Post(
            id = 6,
            username = "ux_android",
            profileImageUrl = "https://picsum.photos/seed/user6/200/200",
            imageUrl = "https://picsum.photos/seed/post6/200/200",
            likes = 2_103,
            caption = "Animaciones fluidas con animate*AsState"
        ),
        Post(
            id = 7,
            username = "dev_colombia",
            profileImageUrl = "https://picsum.photos/seed/user7/200/200",
            imageUrl = "https://picsum.photos/seed/post7/200/200",
            likes = 445,
            caption = "Coil hace super facil cargar imagenes en Compose"
        ),
        Post(
            id = 8,
            username = "_moviles2026",
            profileImageUrl = "https://picsum.photos/seed/user8/200/200",
            imageUrl = "https://picsum.photos/seed/post8/200/200",
            likes = 887,
            caption = "Me encanta la clase de moviles"
        ),
        Post(
            id = 9,
            username = "unab_bga",
            profileImageUrl = "https://picsum.photos/seed/user9/200/200",
            imageUrl = "https://picsum.photos/seed/post9/200/200",
            likes = 1_856,
            caption = "Ingenieria de sistemas en la unab es lo mejor!"
        ),
        Post(
            id = 10,
            username = "android2026",
            profileImageUrl = "https://picsum.photos/seed/10/200/200",
            imageUrl = "https://picsum.photos/seed/post10/200/200",
            likes = 978,
            caption = "Amo Android Studio!"
        )

    )
    fun getStories(): List<Story> = listOf(
        Story(1, "Tu historia", "", hasSeen = false),
        Story(2, "android_dev", "https://picsum.photos/seed/s2/200/200"),
        Story(3, "kotlin_dev","https://picsum.photos/seed/s3/200/200"),
        Story(4,"google_io","https://picsum.photos/seed/s4/200/200"),
        Story(5,"_moviles2026","https://picsum.photos/seed/s5/200/200"),
        Story(6,"unab_bga","https://picsum.photos/seed/s6/200/200"),
        Story(7,"android2026","https://picsum.photos/seed/s7/200/200")
    )
}