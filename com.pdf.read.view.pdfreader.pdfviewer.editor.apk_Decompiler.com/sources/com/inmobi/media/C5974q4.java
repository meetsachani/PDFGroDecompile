package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: com.inmobi.media.q4  reason: case insensitive filesystem */
public abstract class C5974q4 {
    public static final boolean a(String str) {
        return str == null || OooOO0.o0000ooO(str).toString().length() == 0 || (!C8337OooOOo0.o0ooOOo(str, "http://", false) && !C8337OooOOo0.o0ooOOo(str, "https://", false));
    }

    public static final void a(Thread thread, String str) {
        C8255OooO0o0.OooOOO0(thread, "<this>");
        C8255OooO0o0.OooOOO0(str, "name");
        try {
            thread.start();
        } catch (InternalError e) {
            e.toString();
        }
    }
}
