package jp.ac.it_college.std.s24006.kotlin.ktor.examole

import io.ktor.server.application.Application
import org.jetbrains.exposed.v1.jdbc.Database

// データベースの設定を行う(データベース接続の初期化など)
fun Application.configureDatabase() {
     Database.connect(
         url = environment.config.property("database.url").getString(),
         driver = environment.config.property("database.driver").getString(),
         user = environment.config.property("database.user").getString(),
         password = environment.config.property("database.password").getString()
     )


}