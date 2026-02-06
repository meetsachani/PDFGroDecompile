package com.dropbox.core;

import oOOO0O0O.o0O0o0O.OooO0OO;

public class f extends h {
    private final OooO0OO a;

    public f(String str, OooO0OO oooO0OO, String str2) {
        super(str, str2);
        this.a = oooO0OO;
    }

    public static String a(String str, OooO0OO oooO0OO, Object obj) {
        StringBuilder sb = new StringBuilder("Exception in ");
        sb.append(str);
        if (obj != null) {
            sb.append(": ");
            sb.append(obj);
        }
        if (oooO0OO != null) {
            sb.append(" (user message: ");
            sb.append(oooO0OO);
            sb.append(")");
        }
        return sb.toString();
    }
}
