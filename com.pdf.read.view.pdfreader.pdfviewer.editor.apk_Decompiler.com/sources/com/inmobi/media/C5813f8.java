package com.inmobi.media;

/* renamed from: com.inmobi.media.f8  reason: case insensitive filesystem */
public abstract class C5813f8 {
    public static C5828g8 a() {
        synchronized (C5828g8.d) {
            C5828g8 g8Var = C5828g8.e;
            if (g8Var == null) {
                return new C5828g8();
            }
            C5828g8.e = g8Var.c;
            g8Var.c = null;
            C5828g8.f--;
            return g8Var;
        }
    }
}
