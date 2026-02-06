package oOOO0O0O.o00O0O00;

/* renamed from: oOOO0O0O.o00O0O00.OooO0oo  reason: case insensitive filesystem */
public abstract class C2069OooO0oo {
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c8 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int HISPj7KHQ7(android.media.MediaCodecInfo.VideoCapabilities r2, int r3, int r4, double r5) {
        /*
            java.util.List r2 = r2.getSupportedPerformancePoints()
            r0 = 0
            if (r2 == 0) goto L_0x00ca
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x000f
            goto L_0x00ca
        L_0x000f:
            oOOO0O0O.o000Oooo.o00Ooo.OooO0O0()
            int r5 = (int) r5
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r3 = oOOO0O0O.o00O0O00.C2068OooO0oO.cWbN6pumKk(r3, r4, r5)
            r4 = r0
        L_0x0018:
            int r5 = r2.size()
            r6 = 1
            if (r4 >= r5) goto L_0x0032
            java.lang.Object r5 = r2.get(r4)
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r5 = oOOO0O0O.o000Oooo.o00Ooo.DxDJysLV5r(r5)
            boolean r5 = r5.covers(r3)
            if (r5 == 0) goto L_0x002f
            r2 = 2
            goto L_0x0033
        L_0x002f:
            int r4 = r4 + 1
            goto L_0x0018
        L_0x0032:
            r2 = r6
        L_0x0033:
            if (r2 != r6) goto L_0x00c9
            java.lang.Boolean r3 = oOOO0O0O.o00O0O00.OooO.shouldIgnorePerformancePoints
            if (r3 != 0) goto L_0x00c9
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r4 = 35
            if (r3 < r4) goto L_0x0044
        L_0x0041:
            r6 = r0
            goto L_0x00b7
        L_0x0044:
            oOOO0O0O.o00O000.OooOO0O r3 = new oOOO0O0O.o00O000.OooOO0O     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            r3.<init>()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            java.lang.String r4 = "video/avc"
            r3.OooooOo(r4)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            androidx.media3.common.Wja3o2vx62 r4 = new androidx.media3.common.Wja3o2vx62     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            r4.<init>(r3)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            java.lang.String r3 = r4.OooO0o0     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r3 == 0) goto L_0x00b7
            oOOO0O0O.o00O00o.SJowARcXwM r3 = oOOO0O0O.o00O0O00.OooOOOO.OooO0O0     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            com.google.common.collect.ImmutableList r3 = oOOO0O0O.o00O0O00.C2076OooOo0O.cWbN6pumKk(r3, r4, r0, r0)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            r4 = r0
        L_0x005e:
            int r5 = r3.size()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r4 >= r5) goto L_0x00b7
            java.lang.Object r5 = r3.get(r4)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            oOOO0O0O.o00O0O00.OooO0o r5 = (oOOO0O0O.o00O0O00.OooO0o) r5     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$CodecCapabilities r5 = r5.DxDJysLV5r     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r5 == 0) goto L_0x00b4
            java.lang.Object r5 = r3.get(r4)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            oOOO0O0O.o00O0O00.OooO0o r5 = (oOOO0O0O.o00O0O00.OooO0o) r5     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$CodecCapabilities r5 = r5.DxDJysLV5r     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$VideoCapabilities r5 = r5.getVideoCapabilities()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r5 == 0) goto L_0x00b4
            java.lang.Object r5 = r3.get(r4)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            oOOO0O0O.o00O0O00.OooO0o r5 = (oOOO0O0O.o00O0O00.OooO0o) r5     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$CodecCapabilities r5 = r5.DxDJysLV5r     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$VideoCapabilities r5 = r5.getVideoCapabilities()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            java.util.List r5 = r5.getSupportedPerformancePoints()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r5 == 0) goto L_0x00b4
            boolean r1 = r5.isEmpty()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r1 != 0) goto L_0x00b4
            oOOO0O0O.o000Oooo.o00Ooo.OooO0O0()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r3 = oOOO0O0O.o000Oooo.o00Ooo.eyd3OXAZgV()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            r4 = r0
        L_0x009c:
            int r1 = r5.size()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r4 >= r1) goto L_0x00b7
            java.lang.Object r1 = r5.get(r4)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r1 = oOOO0O0O.o000Oooo.o00Ooo.DxDJysLV5r(r1)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            boolean r1 = r1.covers(r3)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x00b7 }
            if (r1 == 0) goto L_0x00b1
            goto L_0x0041
        L_0x00b1:
            int r4 = r4 + 1
            goto L_0x009c
        L_0x00b4:
            int r4 = r4 + 1
            goto L_0x005e
        L_0x00b7:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            oOOO0O0O.o00O0O00.OooO.shouldIgnorePerformancePoints = r3
            java.lang.Boolean r3 = oOOO0O0O.o00O0O00.OooO.shouldIgnorePerformancePoints
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x00c9
            return r0
        L_0x00c9:
            return r2
        L_0x00ca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.C2069OooO0oo.HISPj7KHQ7(android.media.MediaCodecInfo$VideoCapabilities, int, int, double):int");
    }
}
