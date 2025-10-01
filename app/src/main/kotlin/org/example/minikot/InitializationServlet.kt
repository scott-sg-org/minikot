package org.example.minikot

import java.io.IOException
import java.sql.Connection
import java.sql.ResultSet
import java.sql.SQLException
import java.sql.Statement
import javax.servlet.GenericServlet
import javax.servlet.ServletException
import javax.servlet.ServletRequest
import javax.servlet.ServletResponse
import org.apache.commons.dbcp2.BasicDataSource

class InitializationServlet : GenericServlet() {

    @Throws(ServletException::class, IOException::class)
    override fun service(req: ServletRequest, res: ServletResponse) {
        // null
    }

    @Throws(ServletException::class)
    override fun init() {
        // Create the in-memory db schema and load data
        // As simple as possible, but far from attractive
        var conn: Connection? = null
        var stmt: Statement? = null
        var rs: ResultSet? = null

        try {
            val ds = DataSource.instance.bds
            conn = ds.connection
            stmt = conn.createStatement()
            stmt.execute(
                "create table users (" +
                        "id number, " +
                        "name varchar(50), " +
                        "email varchar(100), " +
                        "password varchar(50), " +
                        "admin_role char(1))"
            )
            stmt.execute("insert into users values (1,'admin','admin@example.com','admin123','1')")
            stmt.execute("insert into users values (2,'standard','standard@example.com','user123','2')")
            stmt.execute("insert into users values (3,'guest','guest@example.com','guest','3')")

            rs = stmt.executeQuery("select * from users")
            while (rs.next()) {
                println(
                    "${rs.getInt(1)} ${rs.getString(2)} ${rs.getString(3)} ${rs.getString(4)} ${rs.getString(5)}"
                )
            }

        } catch (e: SQLException) {
            e.printStackTrace()
        } finally {
            try {
                rs?.close()
                stmt?.close()
                conn?.close()
            } catch (e: SQLException) {
                e.printStackTrace()
            }
        }
    }
}
