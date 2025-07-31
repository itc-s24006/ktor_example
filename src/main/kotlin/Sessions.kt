package jp.ac.it_college.std.s24006.kotlin.ktor.examole

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.sessions.SessionStorageMemory
import io.ktor.server.sessions.Sessions
import io.ktor.server.sessions.cookie
import io.ktor.server.sessions.maxAge
import jp.ac.it_college.std.s24006.kotlin.ktor.examole.model.UserSession
import kotlin.time.Duration.Companion.hours // 1時間のDuration(期間)を定義するためにkotlin.timeパッケージをインポート
import kotlin.time.Duration.Companion.minutes

//設定ファイル

fun Application.configureSessions() {
    install(Sessions) {
        //セッションの設定　SessionStorageMemoryはメモリ上にセッションを保存する
        cookie<UserSession>("user_session", SessionStorageMemory()) {
            cookie.path = "/" //クッキーのパスを設定
            cookie.maxAge = 1.hours + 30.minutes //クッキーの有効期限を1時間30分に設定
        }
    }
}