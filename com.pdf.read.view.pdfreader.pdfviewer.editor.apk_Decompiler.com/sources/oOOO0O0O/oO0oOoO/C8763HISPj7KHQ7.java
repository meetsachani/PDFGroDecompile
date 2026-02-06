package oOOO0O0O.oO0oooO;

import java.util.concurrent.ThreadFactory;
import okhttp3.internal.Util;

/* renamed from: oOOO0O0O.oO0oooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C8763HISPj7KHQ7 implements ThreadFactory {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ String o0000OO0;

    public /* synthetic */ C8763HISPj7KHQ7(String str, boolean z) {
        this.o0000OO0 = str;
        this.o0000OO = z;
    }

    public final Thread newThread(Runnable runnable) {
        return Util.m4592threadFactory$lambda1(this.o0000OO0, this.o0000OO, runnable);
    }
}
