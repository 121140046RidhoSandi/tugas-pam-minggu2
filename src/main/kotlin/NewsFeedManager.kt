import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

class NewsFeedManager {

    private val _readNewsCount = MutableStateFlow(0)
    val readNewsCount: StateFlow<Int> = _readNewsCount.asStateFlow()

    private val newsTitles = listOf(
        "Breaking: New AI Technology Released" to NewsCategory.TECHNOLOGY,
        "Local Team Wins Championship" to NewsCategory.SPORTS,
        "Government Announces New Policy" to NewsCategory.POLITICS,
        "Celebrity Wedding of the Year" to NewsCategory.ENTERTAINMENT,
        "New Study on Healthy Living" to NewsCategory.HEALTH,
        "Smartphone Sales Hit Record High" to NewsCategory.TECHNOLOGY,
        "Olympic Athlete Breaks World Record" to NewsCategory.SPORTS,
        "Election Results Announced" to NewsCategory.POLITICS,
        "Blockbuster Movie Breaks Box Office" to NewsCategory.ENTERTAINMENT,
        "Vaccine Development Update" to NewsCategory.HEALTH
    )

    private var newsIdCounter = 1

    fun newsFlow(): Flow<News> = flow {
        while (true) {
            delay(2000) // 2 detik
            val randomNews = newsTitles.random()
            val news = News(
                id = newsIdCounter++,
                title = randomNews.first,
                category = randomNews.second,
                content = "Content for ${randomNews.first}. Lorem ipsum dolor sit amet."
            )
            emit(news)
        }
    }

    fun filterByCategory(category: NewsCategory): Flow<News> {
        return newsFlow()
            .filter { it.category == category }
    }

    fun transformToDisplayFormat(): Flow<String> {
        return newsFlow()
            .map { news ->
                """
            [${news.category}] ${news.title}
            ${news.content}
            ID: ${news.id} | Time: ${java.text.SimpleDateFormat("HH:mm:ss").format(news.timestamp)}
            """.trimIndent()
            }
    }

    suspend fun fetchNewsDetail(newsId: Int): NewsDetail {
        delay(500) // Simulasi network delay
        return NewsDetail(
            newsId = newsId,
            author = "Author ${Random.nextInt(1, 10)}",
            views = Random.nextInt(100, 10000),
            likes = Random.nextInt(10, 1000)
        )
    }

    fun markAsRead() {
        _readNewsCount.value++
    }

    fun filteredAndTransformedNews(category: NewsCategory): Flow<String> {
        return newsFlow()
            .filter { it.category == category }
            .map { news ->
                "[${news.category}] ${news.title} (ID: ${news.id})"
            }
    }
}