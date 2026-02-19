import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    println("NEWS FEED SIMULATOR - Tugas Praktikum Minggu 2")
    println("=".repeat(60))
    println()

    val newsManager = NewsFeedManager()

    // Launch coroutine untuk monitor read count (StateFlow)
    launch {
        newsManager.readNewsCount.collect { count ->
            println("Total berita dibaca: $count")
        }
    }

    println("DEMO 1: Flow berita baru setiap 2 detik (5 berita)")
    println("-".repeat(60))

    // 1. Flow yang mensimulasikan berita baru setiap 2 detik
    newsManager.newsFlow()
        .take(5)
        .onEach { news ->
            println("Berita baru: [${news.category}] ${news.title}")
            newsManager.markAsRead()
        }
        .collect()

    println()
    println("DEMO 2: Filter berita kategori TECHNOLOGY (3 berita)")
    println("-".repeat(60))

    // 2. Filter berita berdasarkan kategori
    newsManager.filterByCategory(NewsCategory.TECHNOLOGY)
        .take(3)
        .onEach { news ->
            println("TECH: ${news.title}")
            newsManager.markAsRead()
        }
        .collect()

    println()
    println("DEMO 3: Transform data ke format display (3 berita)")
    println("-".repeat(60))

    // 3. Transform data menjadi format yang ditampilkan
    newsManager.transformToDisplayFormat()
        .take(3)
        .onEach { formattedNews ->
            println(formattedNews)
            println()
            newsManager.markAsRead()
        }
        .collect()

    println("DEMO 4: Fetch detail berita secara async (parallel)")
    println("-".repeat(60))

    // 5. Coroutines untuk mengambil detail berita secara async
    val newsIds = listOf(1, 2, 3, 4, 5)

    val startTime = System.currentTimeMillis()

    // Fetch details secara PARALLEL dengan async
    val detailsDeferred = newsIds.map { id ->
        async {
            newsManager.fetchNewsDetail(id)
        }
    }

    // Tunggu semua hasil dengan await
    val details = detailsDeferred.awaitAll()

    val endTime = System.currentTimeMillis()

    details.forEach { detail ->
        println("News ID: ${detail.newsId}")
        println("   Author: ${detail.author}")
        println("   Views: ${detail.views} | Likes: ${detail.likes}")
        println()
    }

    println("Waktu eksekusi async: ${endTime - startTime}ms (paralel)")

    println()
    println("DEMO 5: Filter + Transform sekaligus (SPORTS, 2 berita)")
    println("-".repeat(60))

    // Kombinasi filter dan transform
    newsManager.filteredAndTransformedNews(NewsCategory.SPORTS)
        .take(2)
        .collect { println(it) }

    println()
    println("=".repeat(60))
    println("Program selesai!")
}