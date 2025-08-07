package jp.ac.it_college.std.s24006.kotlin.ktor.examole
//メインの実行ファイル

import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

// Ktorのモジュールを定義
fun Application.module() {
    //セッションや認証の設定は先に読み込む
    configureSessions()
    configureAuthentication()

    configureRouting()
    configureContentNegotiation() //JSONライブラリの組み込みができる
    configureDatabase() //データベースの設定を行う
}
