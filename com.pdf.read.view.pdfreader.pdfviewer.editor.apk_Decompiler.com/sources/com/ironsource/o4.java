package com.ironsource;

import android.os.Looper;
import android.util.Log;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class o4 {
    @NotNull
    public static final a a = new a((C8263OyIbF7L6XB) null);

    public static final class a {
        private a() {
        }

        public final void a() {
            if (C8255OooO0o0.OooO0o(Looper.myLooper(), Looper.getMainLooper())) {
                Log.e("AssertThread", "ALERT UI THREAD: " + Thread.currentThread().getStackTrace()[4].getMethodName());
            }
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final void a() {
        a.a();
    }
}
