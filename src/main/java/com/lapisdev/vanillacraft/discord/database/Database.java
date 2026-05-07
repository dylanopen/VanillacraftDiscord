package com.lapisdev.vanillacraft.discord.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class Database {
    public static Connection conn;

    public static void init() {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = java.sql.DriverManager.getConnection("jdbc:sqlite:vanillacraft-discord.db");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void close() {
        try {
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void execute(String template, List<SqlParam> params) {
        try {
            String
            PreparedStatement statement = conn.prepareStatement(template);

            for (int i = 0; i < params.size(); i++) {
                SqlParam param = params.get(i);
                switch (param.type) {
                    case STRING -> statement.setString(i + 1, (String) param.value);
                    case INT -> statement.setInt(i + 1, (Integer) param.value);
                    case LONG -> statement.setLong(i + 1, (Long) param.value);
                    case BOOLEAN -> statement.setBoolean(i + 1, (Boolean) param.value);
                    case FLOAT -> statement.setFloat(i + 1, (Float) param.value);
                    case DOUBLE -> statement.setDouble(i + 1, (Double) param.value);
                    case BYTE -> statement.setByte(i + 1, (Byte) param.value);
                    case SHORT -> statement.setShort(i + 1, (Short) param.value);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {
        init();
    }
}
