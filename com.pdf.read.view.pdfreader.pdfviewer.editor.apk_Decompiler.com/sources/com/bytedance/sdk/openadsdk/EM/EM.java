package com.bytedance.sdk.openadsdk.EM;

public class EM {
    public static String Is() {
        return "CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0 , channel INTEGER default 0)";
    }

    public static String vDE() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }
}
