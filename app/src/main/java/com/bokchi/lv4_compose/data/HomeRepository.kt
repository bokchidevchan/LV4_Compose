package com.bokchi.lv4_compose.data

import com.bokchi.lv4_compose.model.Banner
import com.bokchi.lv4_compose.model.Email
import com.bokchi.lv4_compose.model.Notice
import kotlinx.coroutines.delay

object HomeRepository {

    // 캐시 데이터
    private var cachedBanners: List<Banner>? = null
    private var cachedEmails: List<Email>? = null
    private var cachedNotices: List<Notice>? = null

    // 캐시 시간
    private var cacheTimestamp: Long? = null
    private const val CACHE_DURATION_MS = 10_000L

    // 캐시 유효성 체크 함수
    private fun <T> getValidCacheOrNull(forceRefresh: Boolean, cache: T?): T? {
        return if (!forceRefresh && !isCacheExpired()) cache else null
    }

    // 캐시 만료 여부 확인
    private fun isCacheExpired(): Boolean {
        val now = System.currentTimeMillis()
        val last = cacheTimestamp ?: return true
        return (now - last) > CACHE_DURATION_MS
    }

    suspend fun fetchBanners(forceRefresh: Boolean = false): List<Banner> {
        getValidCacheOrNull(forceRefresh, cachedBanners)?.let { return it }

        delay(1000)
        val data = listOf(
            Banner(1, "https://picsum.photos/800/300?random=1", "우리팀 주간 리포트"),
            Banner(2, "https://picsum.photos/800/300?random=2", "메일 생산성 향상 팁"),
            Banner(3, "https://picsum.photos/800/300?random=3", "SignalMail AI 기능 소개")
        )
        cachedBanners = data
        updateCacheTime()
        return data
    }

    suspend fun fetchPopularEmails(forceRefresh: Boolean = false): List<Email> {
        getValidCacheOrNull(forceRefresh, cachedEmails)?.let { return it }

        delay(1200)
        val data = listOf(
            Email(1, "우리팀 소식 📨", "이번 주 회의록과 팀 목표 요약입니다."),
            Email(2, "Google 개발자 뉴스레터 🚀", "Compose Multiplatform 정식 출시 소식!"),
            Email(3, "Android Weekly 🧩", "최신 Compose Tips와 Kotlin 업데이트."),
            Email(4, "GitHub 알림 ⚙️", "새로운 Pull Request가 등록되었습니다."),
            Email(5, "Notion 업데이트 ✨", "새로운 AI 도우미 기능이 추가되었습니다.")
        )
        cachedEmails = data
        updateCacheTime()
        return data
    }

    suspend fun fetchNotices(forceRefresh: Boolean = false): List<Notice> {
        getValidCacheOrNull(forceRefresh, cachedNotices)?.let { return it }

        delay(800)
        val data = listOf(
            Notice(1, "서비스 점검 안내", "6월 10일 02:00~04:00 서비스 점검이 있습니다."),
            Notice(2, "신규 기능 출시", "메일 자동 분류 기능이 추가되었습니다.")
        )
        cachedNotices = data
        updateCacheTime()
        return data
    }

    // 캐시 전체 초기화
    fun clearCache() {
        cachedBanners = null
        cachedEmails = null
        cachedNotices = null
        cacheTimestamp = null
    }

    // 캐시 시간 갱신
    private fun updateCacheTime() {
        cacheTimestamp = System.currentTimeMillis()
    }
}
