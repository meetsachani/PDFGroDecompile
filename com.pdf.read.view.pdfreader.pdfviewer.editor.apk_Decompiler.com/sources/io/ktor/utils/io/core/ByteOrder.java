package io.ktor.utils.io.core;

import oOOO0O0O.oO0O0ooO.C7746eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public enum ByteOrder {
    BIG_ENDIAN(r1),
    LITTLE_ENDIAN(r3);
    
    @NotNull
    public static final C7746eyd3OXAZgV Companion = null;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: native  reason: not valid java name */
    public static final ByteOrder f3146native = null;
    @NotNull
    private final java.nio.ByteOrder nioOrder;

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, oOOO0O0O.oO0O0ooO.eyd3OXAZgV] */
    static {
        ByteOrder byteOrder;
        java.nio.ByteOrder byteOrder2;
        ByteOrder byteOrder3;
        Companion = new Object();
        java.nio.ByteOrder nativeOrder = java.nio.ByteOrder.nativeOrder();
        C8255OooO0o0.OooOO0o(nativeOrder, "nativeOrder()");
        if (nativeOrder != byteOrder2) {
            byteOrder = byteOrder3;
        }
        f3146native = byteOrder;
    }

    private ByteOrder(java.nio.ByteOrder byteOrder) {
        this.nioOrder = byteOrder;
    }

    @NotNull
    public final java.nio.ByteOrder getNioOrder() {
        return this.nioOrder;
    }
}
