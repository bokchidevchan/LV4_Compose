package com.bokchi.lv4_compose.data

import com.bokchi.lv4_compose.model.Email
import kotlinx.coroutines.delay

class EmailRepository {
    suspend fun getEmails(): List<Email> {
        delay(500)
        return listOf(
            Email("1", "회의 일정 변경", "내일 회의 일정을 다시 조정해야 할 것 같아요.", "이은정", "오후 3:00"),
            Email("2", "프로젝트 회의록", "오늘 회의 요약 파일을 첨부합니다.", "김진우", "오후 2:10"),
            Email("3", "팀 점심 회식", "이번주 금요일 점심 회식 있습니다!", "박민수", "오전 11:00"),
        )
    }

    suspend fun getEmail(id: String): Email {
        val emails = getEmails()
        return emails.first { it.id == id }
    }
}

