package jp.ac.it_college.std.s24006.kotlin.ktor.examole

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.auth.form
import io.ktor.server.auth.session
import io.ktor.server.response.respond
import jp.ac.it_college.std.s24006.kotlin.ktor.examole.model.UserSession

fun Application.configureAuthentication() {
    install(Authentication) {
        //フォームログイン(username,password)認証の設定
        form("auth-form") {
            userParamName = "email" //ログインフォームのユーザー名のパラメータ名を設定
            passwordParamName = "pass" //ログインフォームのパスワードのパラメータ名を設定

            //認証の検証ロジック
            //validateブロック内に書いた処理：フォームから送られてきたデータを認証する
            validate { credentials ->
                if (credentials.name == "user@example.com"
                    && credentials.password == "user@pass"
                ) {
                    UserIdPrincipal(credentials.name)
                } else {
                    null //認証に失敗した場合はnullを返す
                }
            }
            //認証失敗時の処理　
            challenge {
                //401 Unauthorizedを返す
                call.respond(HttpStatusCode.Unauthorized, "メールアドレスまたはパスワードが違います。")
            }
        }

        //セッション情報があるかないかを確認するための認証
        session<UserSession>("auth-session") {
            //セッション情報のチェック
            validate { session ->
                session
            }
            challenge {
                call.respond(
                    HttpStatusCode.Unauthorized,
                    "ログインしてください。"
                )
            }
        }
    }
}