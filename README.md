# News Feed Simulator - Tugas Praktikum Minggu 2

**Mata Kuliah:** Pengembangan Aplikasi Mobile  
**Nama:** Muhammad Ridho Sandi Kurniawan  
**NIM:** 121140046  
**Pertemuan:** 2 - Advanced Kotlin, Coroutines, dan Flow

---

## Deskripsi Program

News Feed Simulator adalah aplikasi console berbasis Kotlin yang mendemonstrasikan penggunaan **Coroutines** dan **Flow** untuk simulasi feed berita real-time dengan fitur:

1. **Flow Generator** - Mensimulasikan berita baru setiap 2 detik
2. **Category Filter** - Filter berita berdasarkan kategori (TECHNOLOGY, SPORTS, dll)
3. **Data Transformation** - Transform data ke format display yang lebih readable
4. **StateFlow** - Tracking jumlah berita yang sudah dibaca secara reactive
5. **Async Operations** - Fetch detail berita secara parallel menggunakan async/await

---

## Fitur Utama

### 1. Flow untuk News Feed
```kotlin
fun newsFlow(): Flow<News> = flow {
    while (true) {
        delay(2000) // Emit berita baru setiap 2 detik
        emit(news)
    }
}
```

### 2. Filter Operator
```kotlin
fun filterByCategory(category: NewsCategory): Flow<News> {
    return newsFlow().filter { it.category == category }
}
```

### 3. Transform Operator
```kotlin
fun transformToDisplayFormat(): Flow<String> {
    return newsFlow().map { news ->
        // Format berita ke string yang readable
    }
}
```

### 4. StateFlow untuk State Management
```kotlin
private val _readNewsCount = MutableStateFlow(0)
val readNewsCount: StateFlow<Int> = _readNewsCount.asStateFlow()
```

### 5. Parallel Async Operations
```kotlin
val detailsDeferred = newsIds.map { id ->
    async { fetchNewsDetail(id) }
}
val details = detailsDeferred.awaitAll()
```

---

## Struktur Project
```
NewsFeedSimulator/
├── src/
│   └── main/
│       └── kotlin/
│           ├── Main.kt                 # Entry point program
│           ├── NewsFeedManager.kt      # Logic Flow & Coroutines
│           └── NewsModels.kt           # Data classes & Enums
├── images/
│   └── output_screenshot1.png         # Screenshot output program
├── build.gradle.kts
└── README.md
```

---

## Teknologi yang Digunakan

- **Kotlin** 1.9.0+
- **Kotlinx Coroutines** 1.8.0
    - `kotlinx-coroutines-core`
    - Flow, StateFlow, SharedFlow
    - async/await, launch
    - Dispatchers

---

## Cara Menjalankan Program

### Prerequisite
- JDK 11 atau lebih tinggi
- IntelliJ IDEA atau IDE lain yang support Kotlin

### Langkah-langkah:

1. **Clone repository**
```bash
   git clone https://github.com/121140046RidhoSandi/newsfeed-simulator.git
   cd NewsFeedSimulator
```

2. **Buka project di IntelliJ IDEA**
    - File → Open
    - Pilih folder `NewsFeedSimulator`

3. **Run program**
    - Buka file `Main.kt`
    - Klik kanan → Run 'MainKt'
    - Atau klik icon play di sebelah `fun main()`

4. **Output**

   Program akan menampilkan 5 demo:
    - Demo 1: Flow berita setiap 2 detik (5 berita)
    - Demo 2: Filter kategori TECHNOLOGY (3 berita)
    - Demo 3: Transform ke format display (3 berita)
    - Demo 4: Async fetch detail (5 berita parallel)
    - Demo 5: Filter + Transform sekaligus (2 berita SPORTS)

---

## Screenshot Output

![Program Output](images/output_screenshoot1.png)

**Deskripsi Output:**
- Program menampilkan 5 demo berbeda untuk menunjukkan fitur Coroutines dan Flow
- StateFlow mentrack total berita yang sudah dibaca secara real-time
- Async operation berhasil fetch 5 detail berita dalam waktu ~500ms (paralel)
- Setiap demo menunjukkan penggunaan operator Flow yang berbeda

---

## Konsep yang Diimplementasikan

### Coroutines
- `runBlocking` - Coroutine scope untuk main function
- `launch` - Fire-and-forget coroutine untuk StateFlow collector
- `async/await` - Parallel execution untuk fetch detail berita
- `delay` - Non-blocking delay untuk simulasi

### Flow
- `flow { }` - Cold flow builder
- `emit()` - Mengirim nilai ke flow
- `collect()` - Terminal operator untuk consume flow
- `filter()` - Intermediate operator untuk filtering
- `map()` - Intermediate operator untuk transformation
- `take()` - Limit jumlah item yang di-emit
- `onEach()` - Side effect untuk setiap item

### StateFlow
- `MutableStateFlow` - Hot flow untuk state yang mutable
- `asStateFlow()` - Expose sebagai read-only StateFlow
- Reactive updates - Collector otomatis mendapat update

---

## Pemenuhan Requirements Tugas

| Requirement | Status | Implementasi |
|-------------|--------|--------------|
| Flow mensimulasikan data berita setiap 2 detik | ✅ | `newsFlow()` dengan `delay(2000)` |
| Filter berita berdasarkan kategori | ✅ | `filterByCategory()` dengan operator `filter` |
| Transform data ke format display | ✅ | `transformToDisplayFormat()` dengan operator `map` |
| StateFlow untuk track jumlah berita dibaca | ✅ | `_readNewsCount` dengan `MutableStateFlow` |
| Coroutines untuk fetch detail async | ✅ | `async/await` untuk parallel execution |

---

## Pembelajaran

Dari tugas ini, saya mempelajari:

1. **Asynchronous Programming** dengan Coroutines yang lebih readable dibanding callback
2. **Reactive Programming** dengan Flow untuk handle stream data
3. **State Management** dengan StateFlow untuk track perubahan state
4. **Parallel Execution** dengan async/await untuk optimasi performa
5. **Operator Chaining** untuk transformasi data secara declarative

---

## Referensi

- [Kotlin Coroutines Guide](https://kotlinlang.org/docs/coroutines-guide.html)
- [Kotlin Flow Documentation](https://kotlinlang.org/docs/flow.html)
- Slide materi Pertemuan 2 - Advanced Kotlin, Coroutines, dan Flow

---

## Kontak

**Muhammad Ridho Sandi Kurniawan**  
NIM: 121140046  
Email: ridhosandi34@gmail.com  
GitHub: [121140046RidhoSandi](https://github.com/121140046RidhoSandi)