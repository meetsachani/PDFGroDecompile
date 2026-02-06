package com.ping.abis.client.json.gson;

final class GsonGenerator$StringNumber extends Number {
    private static final long serialVersionUID = 1;
    private final String encodedValue;

    public GsonGenerator$StringNumber(String str) {
        this.encodedValue = str;
    }

    public double doubleValue() {
        return 0.0d;
    }

    public float floatValue() {
        return 0.0f;
    }

    public int intValue() {
        return 0;
    }

    public long longValue() {
        return 0;
    }

    public String toString() {
        return this.encodedValue;
    }
}
