package com.google.android.gms.internal.ads;

public class zzff {
    public final int zzd;

    public /* synthetic */ zzff(int i, zzfe zzfe) {
        this.zzd = i;
    }

    public static String zze(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    public String toString() {
        return zze(this.zzd);
    }
}
