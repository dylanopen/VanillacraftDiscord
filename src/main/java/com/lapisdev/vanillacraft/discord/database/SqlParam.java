package com.lapisdev.vanillacraft.discord.database;

public class SqlParam {
    public String name;
    public SqlParamType type;
    public Object value;

    public SqlParam(String name, SqlParamType type, Object value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }
}
