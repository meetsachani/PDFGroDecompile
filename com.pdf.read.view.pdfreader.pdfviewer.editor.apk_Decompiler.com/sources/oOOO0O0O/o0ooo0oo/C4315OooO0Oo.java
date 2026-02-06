package oOOO0O0O.o0OOo0oO;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o0OOo0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0oo.C4347HISPj7KHQ7;
import oOOO0O0O.o0OOoO.C4351R7N8DF4OVS;
import oOOO0O0O.o0OOoO0.C4358eyd3OXAZgV;
import oOOO0O0O.o0OOoO00.C4360DxDJysLV5r;
import oOOO0O0O.o0OOoO0O.C4369Wja3o2vx62;
import oOOO0O0O.o0OOoO0o.C4372HISPj7KHQ7;
import oOOO0O0O.o0OOoOO.C4376DxDJysLV5r;
import oOOO0O0O.o0OOoOOO.C4390OooO0Oo;
import oOOO0O0O.o0OOoOOO.C4393OooO0oO;
import oOOO0O0O.o0OOoOo.C4407BsUTWEAMAI;
import oOOO0O0O.o0OOoOo.C4409HISPj7KHQ7;
import oOOO0O0O.o0OOoOo.C4433OooOo0o;
import oOOO0O0O.o0OOoOo.C4441Oooo000;
import oOOO0O0O.o0OOoOo.C4451eyd3OXAZgV;
import oOOO0O0O.o0OOoo0.C4468DxDJysLV5r;

/* renamed from: oOOO0O0O.o0OOo0oO.OooO0Oo  reason: case insensitive filesystem */
public final class C4315OooO0Oo implements C4311OooO {
    private static final int[] DEFAULT_EXTRACTOR_ORDER = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};
    private static final C4314OooO0OO FLAC_EXTENSION_LOADER = new C4314OooO0OO(new R7N8DF4OVS(20));
    private static final C4314OooO0OO MIDI_EXTENSION_LOADER = new C4314OooO0OO(new R7N8DF4OVS(21));
    private int adtsFlags;
    private int amrFlags;
    private boolean constantBitrateSeekingAlwaysEnabled;
    private boolean constantBitrateSeekingEnabled;
    private int flacFlags;
    private int fragmentedMp4Flags;
    private int matroskaFlags;
    private int mp3Flags;
    private int mp4Flags;
    private int tsFlags;
    private int tsMode = 1;
    private int tsTimestampSearchBytes = 112800;

    public final void HISPj7KHQ7(int i, ArrayList arrayList) {
        int i2 = 2;
        switch (i) {
            case 0:
                arrayList.add(new C4409HISPj7KHQ7());
                return;
            case 1:
                arrayList.add(new C4451eyd3OXAZgV());
                return;
            case 2:
                boolean z = this.adtsFlags | this.constantBitrateSeekingEnabled;
                if (!this.constantBitrateSeekingAlwaysEnabled) {
                    i2 = 0;
                }
                arrayList.add(new C4407BsUTWEAMAI(i2 | z ? 1 : 0));
                return;
            case 3:
                boolean z2 = this.amrFlags | this.constantBitrateSeekingEnabled;
                if (!this.constantBitrateSeekingAlwaysEnabled) {
                    i2 = 0;
                }
                arrayList.add(new C4347HISPj7KHQ7(i2 | z2 ? 1 : 0));
                return;
            case 4:
                C4316OooO0o HISPj7KHQ7 = FLAC_EXTENSION_LOADER.HISPj7KHQ7(Integer.valueOf(this.flacFlags));
                if (HISPj7KHQ7 != null) {
                    arrayList.add(HISPj7KHQ7);
                    return;
                } else {
                    arrayList.add(new C4358eyd3OXAZgV(this.flacFlags));
                    return;
                }
            case 5:
                arrayList.add(new C4369Wja3o2vx62());
                return;
            case 6:
                arrayList.add(new C4351R7N8DF4OVS(this.matroskaFlags));
                return;
            case 7:
                boolean z3 = this.mp3Flags | this.constantBitrateSeekingEnabled;
                if (!this.constantBitrateSeekingAlwaysEnabled) {
                    i2 = 0;
                }
                arrayList.add(new C4376DxDJysLV5r(i2 | z3 ? 1 : 0));
                return;
            case 8:
                arrayList.add(new C4390OooO0Oo(this.fragmentedMp4Flags));
                arrayList.add(new C4393OooO0oO(this.mp4Flags));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new C4433OooOo0o());
                return;
            case 11:
                arrayList.add(new C4441Oooo000(this.tsMode, this.tsFlags, this.tsTimestampSearchBytes));
                return;
            case 12:
                arrayList.add(new C4468DxDJysLV5r());
                return;
            case 14:
                arrayList.add(new C4372HISPj7KHQ7());
                return;
            case 15:
                C4316OooO0o HISPj7KHQ72 = MIDI_EXTENSION_LOADER.HISPj7KHQ7(new Object[0]);
                if (HISPj7KHQ72 != null) {
                    arrayList.add(HISPj7KHQ72);
                    return;
                }
                return;
            case 16:
                arrayList.add(new C4360DxDJysLV5r());
                return;
            default:
                return;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01af, code lost:
        if (r5.equals("video/mp2t") == false) goto L_0x007a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x01f6 A[SYNTHETIC, Splitter:B:126:0x01f6] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b A[Catch:{ all -> 0x0213 }] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0207 A[Catch:{ all -> 0x0213 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized oOOO0O0O.o0OOo0oO.C4316OooO0o[] Wja3o2vx62(android.net.Uri r18, java.util.Map r19) {
        /*
            r17 = this;
            r1 = r17
            r7 = 10
            r8 = 9
            r9 = 8
            r10 = 7
            r11 = 6
            r12 = 5
            r13 = 4
            r14 = 3
            r15 = 2
            r0 = -1
            r2 = 0
            r16 = 1
            monitor-enter(r17)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0213 }
            int[] r4 = DEFAULT_EXTRACTOR_ORDER     // Catch:{ all -> 0x0213 }
            int r5 = r4.length     // Catch:{ all -> 0x0213 }
            r3.<init>(r5)     // Catch:{ all -> 0x0213 }
            java.lang.String r5 = "Content-Type"
            r6 = r19
            java.lang.Object r5 = r6.get(r5)     // Catch:{ all -> 0x0213 }
            java.util.List r5 = (java.util.List) r5     // Catch:{ all -> 0x0213 }
            if (r5 == 0) goto L_0x0035
            boolean r6 = r5.isEmpty()     // Catch:{ all -> 0x0213 }
            if (r6 == 0) goto L_0x002e
            goto L_0x0035
        L_0x002e:
            java.lang.Object r5 = r5.get(r2)     // Catch:{ all -> 0x0213 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0213 }
            goto L_0x0036
        L_0x0035:
            r5 = 0
        L_0x0036:
            if (r5 != 0) goto L_0x003b
        L_0x0038:
            r7 = r0
            goto L_0x01f4
        L_0x003b:
            int r6 = oOOO0O0O.o0Oo0Oo.OooOo00.HISPj7KHQ7     // Catch:{ all -> 0x0213 }
            int r6 = r5.hashCode()
            switch(r6) {
                case -1007807498: goto L_0x005d;
                case -586683234: goto L_0x0051;
                case 187090231: goto L_0x0046;
                default: goto L_0x0044;
            }
        L_0x0044:
            r6 = r0
            goto L_0x0067
        L_0x0046:
            java.lang.String r6 = "audio/mp3"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x004f
            goto L_0x0044
        L_0x004f:
            r6 = r15
            goto L_0x0067
        L_0x0051:
            java.lang.String r6 = "audio/x-wav"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x005a
            goto L_0x0044
        L_0x005a:
            r6 = r16
            goto L_0x0067
        L_0x005d:
            java.lang.String r6 = "audio/x-flac"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0066
            goto L_0x0044
        L_0x0066:
            r6 = r2
        L_0x0067:
            switch(r6) {
                case 0: goto L_0x0071;
                case 1: goto L_0x006e;
                case 2: goto L_0x006b;
                default: goto L_0x006a;
            }
        L_0x006a:
            goto L_0x0073
        L_0x006b:
            java.lang.String r5 = "audio/mpeg"
            goto L_0x0073
        L_0x006e:
            java.lang.String r5 = "audio/wav"
            goto L_0x0073
        L_0x0071:
            java.lang.String r5 = "audio/flac"
        L_0x0073:
            int r6 = r5.hashCode()
            switch(r6) {
                case -2123537834: goto L_0x01c0;
                case -1662384011: goto L_0x01b3;
                case -1662384007: goto L_0x01a9;
                case -1662095187: goto L_0x019d;
                case -1606874997: goto L_0x0191;
                case -1487394660: goto L_0x0185;
                case -1248337486: goto L_0x0179;
                case -1079884372: goto L_0x016d;
                case -1004728940: goto L_0x0160;
                case -387023398: goto L_0x0153;
                case -43467528: goto L_0x0146;
                case 13915911: goto L_0x0138;
                case 187078296: goto L_0x012a;
                case 187078297: goto L_0x011c;
                case 187078669: goto L_0x010e;
                case 187090232: goto L_0x0100;
                case 187091926: goto L_0x00f2;
                case 187099443: goto L_0x00e5;
                case 1331848029: goto L_0x00d8;
                case 1503095341: goto L_0x00cb;
                case 1504578661: goto L_0x00be;
                case 1504619009: goto L_0x00b1;
                case 1504824762: goto L_0x00a4;
                case 1504831518: goto L_0x0097;
                case 1505118770: goto L_0x008a;
                case 2039520277: goto L_0x007d;
                default: goto L_0x007a;
            }
        L_0x007a:
            r15 = r0
            goto L_0x01cb
        L_0x007d:
            java.lang.String r6 = "video/x-matroska"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0086
            goto L_0x007a
        L_0x0086:
            r15 = 25
            goto L_0x01cb
        L_0x008a:
            java.lang.String r6 = "audio/webm"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0093
            goto L_0x007a
        L_0x0093:
            r15 = 24
            goto L_0x01cb
        L_0x0097:
            java.lang.String r6 = "audio/mpeg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00a0
            goto L_0x007a
        L_0x00a0:
            r15 = 23
            goto L_0x01cb
        L_0x00a4:
            java.lang.String r6 = "audio/midi"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00ad
            goto L_0x007a
        L_0x00ad:
            r15 = 22
            goto L_0x01cb
        L_0x00b1:
            java.lang.String r6 = "audio/flac"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00ba
            goto L_0x007a
        L_0x00ba:
            r15 = 21
            goto L_0x01cb
        L_0x00be:
            java.lang.String r6 = "audio/eac3"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00c7
            goto L_0x007a
        L_0x00c7:
            r15 = 20
            goto L_0x01cb
        L_0x00cb:
            java.lang.String r6 = "audio/3gpp"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00d4
            goto L_0x007a
        L_0x00d4:
            r15 = 19
            goto L_0x01cb
        L_0x00d8:
            java.lang.String r6 = "video/mp4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00e1
            goto L_0x007a
        L_0x00e1:
            r15 = 18
            goto L_0x01cb
        L_0x00e5:
            java.lang.String r6 = "audio/wav"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00ee
            goto L_0x007a
        L_0x00ee:
            r15 = 17
            goto L_0x01cb
        L_0x00f2:
            java.lang.String r6 = "audio/ogg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00fc
            goto L_0x007a
        L_0x00fc:
            r15 = 16
            goto L_0x01cb
        L_0x0100:
            java.lang.String r6 = "audio/mp4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x010a
            goto L_0x007a
        L_0x010a:
            r15 = 15
            goto L_0x01cb
        L_0x010e:
            java.lang.String r6 = "audio/amr"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0118
            goto L_0x007a
        L_0x0118:
            r15 = 14
            goto L_0x01cb
        L_0x011c:
            java.lang.String r6 = "audio/ac4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0126
            goto L_0x007a
        L_0x0126:
            r15 = 13
            goto L_0x01cb
        L_0x012a:
            java.lang.String r6 = "audio/ac3"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0134
            goto L_0x007a
        L_0x0134:
            r15 = 12
            goto L_0x01cb
        L_0x0138:
            java.lang.String r6 = "video/x-flv"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0142
            goto L_0x007a
        L_0x0142:
            r15 = 11
            goto L_0x01cb
        L_0x0146:
            java.lang.String r6 = "application/webm"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0150
            goto L_0x007a
        L_0x0150:
            r15 = r7
            goto L_0x01cb
        L_0x0153:
            java.lang.String r6 = "audio/x-matroska"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x015d
            goto L_0x007a
        L_0x015d:
            r15 = r8
            goto L_0x01cb
        L_0x0160:
            java.lang.String r6 = "text/vtt"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x016a
            goto L_0x007a
        L_0x016a:
            r15 = r9
            goto L_0x01cb
        L_0x016d:
            java.lang.String r6 = "video/x-msvideo"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0177
            goto L_0x007a
        L_0x0177:
            r15 = r10
            goto L_0x01cb
        L_0x0179:
            java.lang.String r6 = "application/mp4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0183
            goto L_0x007a
        L_0x0183:
            r15 = r11
            goto L_0x01cb
        L_0x0185:
            java.lang.String r6 = "image/jpeg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x018f
            goto L_0x007a
        L_0x018f:
            r15 = r12
            goto L_0x01cb
        L_0x0191:
            java.lang.String r6 = "audio/amr-wb"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x019b
            goto L_0x007a
        L_0x019b:
            r15 = r13
            goto L_0x01cb
        L_0x019d:
            java.lang.String r6 = "video/webm"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01a7
            goto L_0x007a
        L_0x01a7:
            r15 = r14
            goto L_0x01cb
        L_0x01a9:
            java.lang.String r6 = "video/mp2t"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01cb
            goto L_0x007a
        L_0x01b3:
            java.lang.String r6 = "video/mp2p"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01bd
            goto L_0x007a
        L_0x01bd:
            r15 = r16
            goto L_0x01cb
        L_0x01c0:
            java.lang.String r6 = "audio/eac3-joc"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01ca
            goto L_0x007a
        L_0x01ca:
            r15 = r2
        L_0x01cb:
            switch(r15) {
                case 0: goto L_0x01f3;
                case 1: goto L_0x01f4;
                case 2: goto L_0x01f0;
                case 3: goto L_0x01ee;
                case 4: goto L_0x01ec;
                case 5: goto L_0x01e9;
                case 6: goto L_0x01e7;
                case 7: goto L_0x01e4;
                case 8: goto L_0x01e1;
                case 9: goto L_0x01ee;
                case 10: goto L_0x01ee;
                case 11: goto L_0x01df;
                case 12: goto L_0x01f3;
                case 13: goto L_0x01dc;
                case 14: goto L_0x01ec;
                case 15: goto L_0x01e7;
                case 16: goto L_0x01da;
                case 17: goto L_0x01d7;
                case 18: goto L_0x01e7;
                case 19: goto L_0x01ec;
                case 20: goto L_0x01f3;
                case 21: goto L_0x01d5;
                case 22: goto L_0x01d2;
                case 23: goto L_0x01d0;
                case 24: goto L_0x01ee;
                case 25: goto L_0x01ee;
                default: goto L_0x01ce;
            }
        L_0x01ce:
            goto L_0x0038
        L_0x01d0:
            r7 = r10
            goto L_0x01f4
        L_0x01d2:
            r7 = 15
            goto L_0x01f4
        L_0x01d5:
            r7 = r13
            goto L_0x01f4
        L_0x01d7:
            r7 = 12
            goto L_0x01f4
        L_0x01da:
            r7 = r8
            goto L_0x01f4
        L_0x01dc:
            r7 = r16
            goto L_0x01f4
        L_0x01df:
            r7 = r12
            goto L_0x01f4
        L_0x01e1:
            r7 = 13
            goto L_0x01f4
        L_0x01e4:
            r7 = 16
            goto L_0x01f4
        L_0x01e7:
            r7 = r9
            goto L_0x01f4
        L_0x01e9:
            r7 = 14
            goto L_0x01f4
        L_0x01ec:
            r7 = r14
            goto L_0x01f4
        L_0x01ee:
            r7 = r11
            goto L_0x01f4
        L_0x01f0:
            r7 = 11
            goto L_0x01f4
        L_0x01f3:
            r7 = r2
        L_0x01f4:
            if (r7 == r0) goto L_0x01f9
            r1.HISPj7KHQ7(r7, r3)     // Catch:{ all -> 0x0213 }
        L_0x01f9:
            int r5 = oOOO0O0O.o0Oo0Oo.OooO0OO.HISPj7KHQ7(r18)     // Catch:{ all -> 0x0213 }
            if (r5 == r0) goto L_0x0204
            if (r5 == r7) goto L_0x0204
            r1.HISPj7KHQ7(r5, r3)     // Catch:{ all -> 0x0213 }
        L_0x0204:
            int r0 = r4.length     // Catch:{ all -> 0x0213 }
        L_0x0205:
            if (r2 >= r0) goto L_0x0215
            r6 = r4[r2]     // Catch:{ all -> 0x0213 }
            if (r6 == r7) goto L_0x0210
            if (r6 == r5) goto L_0x0210
            r1.HISPj7KHQ7(r6, r3)     // Catch:{ all -> 0x0213 }
        L_0x0210:
            int r2 = r2 + 1
            goto L_0x0205
        L_0x0213:
            r0 = move-exception
            goto L_0x0223
        L_0x0215:
            int r0 = r3.size()     // Catch:{ all -> 0x0213 }
            oOOO0O0O.o0OOo0oO.OooO0o[] r0 = new oOOO0O0O.o0OOo0oO.C4316OooO0o[r0]     // Catch:{ all -> 0x0213 }
            java.lang.Object[] r0 = r3.toArray(r0)     // Catch:{ all -> 0x0213 }
            oOOO0O0O.o0OOo0oO.OooO0o[] r0 = (oOOO0O0O.o0OOo0oO.C4316OooO0o[]) r0     // Catch:{ all -> 0x0213 }
            monitor-exit(r17)
            return r0
        L_0x0223:
            monitor-exit(r17)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0oO.C4315OooO0Oo.Wja3o2vx62(android.net.Uri, java.util.Map):oOOO0O0O.o0OOo0oO.OooO0o[]");
    }

    public final synchronized C4316OooO0o[] createExtractors() {
        return Wja3o2vx62(Uri.EMPTY, new HashMap());
    }
}
