package org.example.minikot

import org.apache.commons.dbcp2.BasicDataSource

class DataSource constructor() {

    var bds: BasicDataSource = BasicDataSource().apply {
        driverClassName = DRIVER_CLASS_NAME
        url = DB_URL
        username = DB_USER
        password = DB_PASSWORD
        initialSize = CONN_POOL_SIZE
    }

    companion object {
        private const val DRIVER_CLASS_NAME = "org.h2.Driver"
        private const val DB_URL = "jdbc:h2:mem:test;INIT=CREATE SCHEMA IF NOT EXISTS TEST\\;SET SCHEMA TEST"
        private const val DB_USER = "sa"
        private const val DB_PASSWORD = ""
        private const val CONN_POOL_SIZE = 5

        val instance: DataSource by lazy { DataSource() }
    }
}
