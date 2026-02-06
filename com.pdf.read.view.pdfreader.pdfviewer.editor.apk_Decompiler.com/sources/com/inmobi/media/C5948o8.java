package com.inmobi.media;

import android.media.MediaMetadataRetriever;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.o8  reason: case insensitive filesystem */
public final class C5948o8 {
    public final long a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4550b;
    public final String c;
    public final P7 d;

    public C5948o8(long j, long j2, String str, P7 p7) {
        C8255OooO0o0.OooOOO0(str, "referencedAssetId");
        C8255OooO0o0.OooOOO0(p7, "nativeDataModel");
        this.a = j;
        this.f4550b = j2;
        this.c = str;
        this.d = p7;
    }

    public final long a() {
        long j = this.a;
        D7 m = this.d.m(this.c);
        try {
            if (m instanceof C8) {
                C5893kd d2 = ((C8) m).d();
                String b2 = d2 != null ? ((C5878jd) d2).b() : null;
                if (b2 != null) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(b2);
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    j += (long) ((((double) this.f4550b) / 100.0d) * ((double) ((extractMetadata != null ? Long.parseLong(extractMetadata) : 0) / ((long) 1000))));
                    mediaMetadataRetriever.release();
                }
            }
        } catch (Exception unused) {
        }
        return Math.max(j, 0);
    }
}
