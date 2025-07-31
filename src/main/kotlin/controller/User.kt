package jp.ac.it_college.std.s24006.kotlin.ktor.examole.controller

import io.ktor.http.HttpStatusCode
import io.ktor.resources.Resource
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.principal
import io.ktor.server.resources.*
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.sessions.sessions
import io.ktor.server.sessions.set
import jp.ac.it_college.std.s24006.kotlin.ktor.examole.model.UserSession

fun Route.userRoute() {
    authenticate("auth-form") { //認証を必要とするルート
        post<User.Login> { params ->
            val principal = call.principal<UserIdPrincipal>()
                ?: return@post call.respond(HttpStatusCode.Unauthorized) //postに関するreturn
            call.sessions.set(UserSession(12, principal.name)) //セッションにユーザー情報を保存
            call.respondText("Hello ${principal.name}")
        }
    }

    authenticate("auth-session") {
        //ここのgetは、server.resources.getのget
        get<User.Id> { params ->
            val id = params.id
            call.respondText("id = $id")
        }

        get<User.Detail.Id> { params ->
            val id = params.id
            call.respondText("detail id = $id")
        }
    }

}

@Resource("/user")
class User {
    @Resource("/login")
    class Login(val parent: User = User())


    @Resource("/{id}")
    class Id(val parent: User = User(), val id: Long) //第一引数は親クラスリソースを指定する

    @Resource("/detail")
    class Detail(val parent: User = User()) {
        @Resource("/{id}")
        class Id(val parent: Detail, val id: Long)
    }
}