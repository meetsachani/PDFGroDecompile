package com.bytedance.sdk.component.utils;

public class sWS {
    private static String Eq = "";
    private static boolean Is = false;
    private static int vDE = 4;

    public static boolean EM() {
        return Is;
    }

    public static void Eq() {
        Is = false;
        Is(7);
    }

    public static void Is(String str) {
        Eq = str;
    }

    public static void vDE() {
        Is = true;
        Is(3);
    }

    public static void Is(int i) {
        vDE = i;
    }

    public static boolean Is() {
        return vDE <= 3;
    }
}
