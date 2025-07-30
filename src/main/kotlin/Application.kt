package jp.ac.it_college.std.s24006.kotlin.ktor.examole
//メインの実行ファイル

import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

// Ktorのモジュールを定義
fun Application.module() {
    configureRouting()
}
