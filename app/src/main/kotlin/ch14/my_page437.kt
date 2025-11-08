// Код написан исключительно с целью продемонстрировать,
// что suspend-функции могут быть вызваны ТОЛЬКО из suspend-функций
// и продемонстрировать появление в крайнем левом столбце значка разрыва потока
// ("стрелки, перечеркнутой змейкой") для вызываемых suspend-функций
package ch14

suspend fun login() = println("login")
suspend fun loadUserData() = println("loadUserData")
fun showData() = println("showData")
suspend fun showUserInfo() {
    login()
    loadUserData()
    showData()
}

suspend fun main(){
    showUserInfo()
}
/*
login
loadUserData
showData
 */