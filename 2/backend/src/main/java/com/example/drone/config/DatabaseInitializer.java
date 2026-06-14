
package com.example.drone.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            
            String droneTable = "CREATE TABLE IF NOT EXISTS drone (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "model VARCHAR(100) NOT NULL," +
                    "name VARCHAR(100) NOT NULL," +
                    "max_altitude INTEGER NOT NULL," +
                    "max_speed INTEGER NOT NULL," +
                    "flight_duration INTEGER NOT NULL," +
                    "status VARCHAR(20) NOT NULL DEFAULT '可用'," +
                    "manufacturer VARCHAR(100)," +
                    "category VARCHAR(50)," +
                    "weight VARCHAR(20)," +
                    "payload VARCHAR(20)," +
                    "description TEXT," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.execute(droneTable);

            String userTable = "CREATE TABLE IF NOT EXISTS user (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username VARCHAR(50) NOT NULL UNIQUE," +
                    "password VARCHAR(255) NOT NULL," +
                    "salt VARCHAR(255) NOT NULL," +
                    "role VARCHAR(20) DEFAULT 'admin'," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.execute(userTable);

        } catch (Exception e) {
            System.err.println("数据库初始化失败: " + e.getMessage());
        }
    }
}
