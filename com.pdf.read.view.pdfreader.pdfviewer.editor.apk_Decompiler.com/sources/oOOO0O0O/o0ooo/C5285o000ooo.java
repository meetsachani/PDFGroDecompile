package oOOO0O0O.o0Ooo;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

/* renamed from: oOOO0O0O.o0Ooo.o000ooo  reason: case insensitive filesystem */
public final class C5285o000ooo implements C5368OooO0o {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5285o000ooo(int i) {
        this.o0000OO0 = i;
    }

    public final Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return Collections.unmodifiableMap((Map) obj);
            default:
                return Long.valueOf(((AtomicLong) obj).get());
        }
    }
}
