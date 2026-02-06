package com.google.android.gms.internal.ads;

import oOOO0O0O.o000ooo0.OooOOO0;

final class zzfux extends zzfuw {
    private final char zza;

    public zzfux(char c) {
        this.zza = c;
    }

    public final String toString() {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        int i = this.zza;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        return OooOOO0.OooO00o("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }

    public final boolean zzb(char c) {
        return c == this.zza;
    }
}
