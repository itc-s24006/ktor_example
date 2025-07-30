package jp.ac.it_college.std.s24006.kotlin.ktor.examole

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing { //Controllerのようなもの
        get("/") {
            //レスポンスを返すときはCall関数を使う (Springのreturn)
            call.respondText("Hello Ktor!")
        }

        /*パスパラメータを受け取るルーティング
        Springの@RequestMappingと同じ*/
        get("/hello/{name}") {
            val name = call.parameters["name"] //パラメータを取得
            call.respondText("Hello $name!")
        }

        //クエリパラメータを受け取るルーティング ?=◯◯のやつ
        get("/hello") {
            val name = call.request.queryParameters["name"] //クエリパラメータを取得
            call.respondText("(qs) Hello $name!")
        }
    }
}
