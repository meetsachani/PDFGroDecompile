package oOOO0O0O.oO0O00o0;

import io.ktor.client.plugins.OyIbF7L6XB;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O00o0.OooOo0o  reason: case insensitive filesystem */
public final class C7690OooOo0o {
    public static final OyIbF7L6XB HISPj7KHQ7 = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("TimeoutPlugin");
    /* access modifiers changed from: private */
    @Nullable
    public final Long connectTimeoutMillis;
    /* access modifiers changed from: private */
    @Nullable
    public final Long requestTimeoutMillis;
    /* access modifiers changed from: private */
    @Nullable
    public final Long socketTimeoutMillis;

    public C7690OooOo0o(Long l, Long l2, Long l3) {
        this.requestTimeoutMillis = l;
        this.connectTimeoutMillis = l2;
        this.socketTimeoutMillis = l3;
    }

    public static final boolean BsUTWEAMAI(C7690OooOo0o oooOo0o) {
        return (oooOo0o.requestTimeoutMillis == null && oooOo0o.connectTimeoutMillis == null && oooOo0o.socketTimeoutMillis == null) ? false : true;
    }
}
