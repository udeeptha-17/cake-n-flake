package com.verdina.config;

import java.sql.Connection;
import java.sql.Statement;

public final class DatabaseInitializer {

    private DatabaseInitializer() {
    }

    public static void initialize() {

        try (
                Connection connection =
                        DatabaseManager.getConnection();

                Statement statement =
                        connection.createStatement()
        ) {

            createProductsTable(statement);

            createExpensesTable(statement);

        } catch (Exception ex) {

            ex.printStackTrace();

            throw new RuntimeException(
                    "Database initialization failed",
                    ex);
        }
    }

    private static void createProductsTable(
            Statement statement) throws Exception {

        statement.execute(
                """
                        CREATE TABLE IF NOT EXISTS products(
                        
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                        
                            name TEXT NOT NULL,
                        
                            category TEXT NOT NULL,
                        
                            selling_price REAL NOT NULL,
                        
                            cost_price REAL NOT NULL,
                        
                            stock_quantity INTEGER NOT NULL,
                        
                            active INTEGER DEFAULT 1
                        
                        )
                        """
        );
    }

    private static void createExpensesTable(
            Statement statement) throws Exception {

        statement.execute(
                """
                        CREATE TABLE IF NOT EXISTS expenses(
                        
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                        
                            name TEXT NOT NULL,
                        
                            category TEXT NOT NULL,
                        
                            amount REAL NOT NULL,
                        
                            expense_date TEXT NOT NULL,
                        
                            notes TEXT
                        
                        )
                        """
        );
    }
}