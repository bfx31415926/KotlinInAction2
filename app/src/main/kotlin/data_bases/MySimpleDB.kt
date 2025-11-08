package data_bases

import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet
import java.sql.Statement

class DatabaseHelper {

    private val url = "jdbc:sqlite:sample.db" // Путь к моей базе данных

    init {
        createNewDatabase()
        createTable()
    }

    private fun createNewDatabase() {
        try {
            DriverManager.getConnection(url)
            println("База данных создана.")
        } catch (e: Exception) {
            println(e.message)
        }
    }

    private fun createTable() {
        val sql = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL
            );
        """.trimIndent()

        executeUpdate(sql)
    }

    fun insertUser(name: String) {
        val sql = "INSERT INTO users(name) VALUES('$name');"
        executeUpdate(sql)
    }

    fun readUsers() {
        val sql = "SELECT * FROM users;"
        val connection = DriverManager.getConnection(url)

        try {
            val statement: Statement = connection.createStatement()
            val resultSet: ResultSet = statement.executeQuery(sql)

            while (resultSet.next()) {
                println("ID: ${resultSet.getInt("id")}, Name: ${resultSet.getString("name")}")
            }
        } catch (e: Exception) {
            println(e.message)
        } finally {
            connection.close()
        }
    }

    private fun executeUpdate(sql: String) {
        val connection = DriverManager.getConnection(url)

        try {
            val statement: Statement = connection.createStatement()
            statement.executeUpdate(sql)
        } catch (e: Exception) {
            println(e.message)
        } finally {
            connection.close()
        }
    }
}

fun main() {
    val dbHelper = DatabaseHelper()

    // Вставка пользователей
    dbHelper.insertUser("Алиса")
    dbHelper.insertUser("Bob")

    // Чтение пользователей
    dbHelper.readUsers()
}
