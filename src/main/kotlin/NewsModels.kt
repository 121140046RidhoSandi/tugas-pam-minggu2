enum class NewsCategory {
    TECHNOLOGY,
    SPORTS,
    POLITICS,
    ENTERTAINMENT,
    HEALTH
}

data class News(
    val id: Int,
    val title: String,
    val category: NewsCategory,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class NewsDetail(
    val newsId: Int,
    val author: String,
    val views: Int,
    val likes: Int
)