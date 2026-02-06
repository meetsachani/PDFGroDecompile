package oOOO0O0O.o00O0OoO;

import android.net.Uri;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o00O0Ooo.C2220HISPj7KHQ7;
import oOOO0O0O.o00O0o.C2221HISPj7KHQ7;
import oOOO0O0O.o00O0o0.C2222HISPj7KHQ7;
import oOOO0O0O.o00O0o00.C2224DxDJysLV5r;
import oOOO0O0O.o00O0o0O.eyd3OXAZgV;
import oOOO0O0O.o00O0o0o.C2234Wja3o2vx62;
import oOOO0O0O.o00O0oO.C2236HISPj7KHQ7;
import oOOO0O0O.o00OO0O.C2247OooO0oO;
import oOOO0O0O.o00OO0O.OooOO0O;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00OO0o0.C2275HISPj7KHQ7;
import oOOO0O0O.o00OOO.C2308OooOoO;
import oOOO0O0O.o00OOO.DxDJysLV5r;
import oOOO0O0O.o00OOO.HISPj7KHQ7;
import oOOO0O0O.o00OOO.Oooo0;
import oOOO0O0O.o00OOO.R7N8DF4OVS;
import oOOO0O0O.o00OOO.SJowARcXwM;
import oOOO0O0O.o00oOOo.C3115HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O0OoO.OooOO0O  reason: case insensitive filesystem */
public final class C2180OooOO0O implements C2188OooOOoo {
    private static final int[] DEFAULT_EXTRACTOR_ORDER = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final C2179OooOO0 FLAC_EXTENSION_LOADER = new C2179OooOO0(new C1956SJowARcXwM(21));
    private static final C2179OooOO0 MIDI_EXTENSION_LOADER = new C2179OooOO0(new C1956SJowARcXwM(22));
    private int adtsFlags;
    private int amrFlags;
    private boolean constantBitrateSeekingAlwaysEnabled;
    private boolean constantBitrateSeekingEnabled;
    private int flacFlags;
    private int fragmentedMp4Flags;
    private int jpegFlags;
    private int matroskaFlags;
    private int mp3Flags;
    private int mp4Flags;
    private C2263OooO0o subtitleParserFactory = new Object();
    private boolean textTrackTranscodingEnabled = true;
    private int tsFlags;
    private int tsMode = 1;
    private ImmutableList<Wja3o2vx62> tsSubtitleFormats;
    private int tsTimestampSearchBytes = 112800;

    public final synchronized void BsUTWEAMAI() {
        this.jpegFlags = 1;
    }

    public final void DxDJysLV5r(boolean z) {
        synchronized (this) {
            this.textTrackTranscodingEnabled = z;
        }
    }

    public final void HISPj7KHQ7(int i, ArrayList arrayList) {
        int i2 = 2;
        int i3 = 0;
        switch (i) {
            case 0:
                arrayList.add(new HISPj7KHQ7());
                return;
            case 1:
                arrayList.add(new DxDJysLV5r());
                return;
            case 2:
                boolean z = this.adtsFlags | this.constantBitrateSeekingEnabled;
                if (!this.constantBitrateSeekingAlwaysEnabled) {
                    i2 = 0;
                }
                arrayList.add(new R7N8DF4OVS(i2 | z ? 1 : 0));
                return;
            case 3:
                boolean z2 = this.amrFlags | this.constantBitrateSeekingEnabled;
                if (!this.constantBitrateSeekingAlwaysEnabled) {
                    i2 = 0;
                }
                arrayList.add(new C2220HISPj7KHQ7(i2 | z2 ? 1 : 0));
                return;
            case 4:
                C2185OooOOOo HISPj7KHQ7 = FLAC_EXTENSION_LOADER.HISPj7KHQ7(Integer.valueOf(this.flacFlags));
                if (HISPj7KHQ7 != null) {
                    arrayList.add(HISPj7KHQ7);
                    return;
                } else {
                    arrayList.add(new eyd3OXAZgV(this.flacFlags));
                    return;
                }
            case 5:
                arrayList.add(new C2234Wja3o2vx62());
                return;
            case 6:
                C2263OooO0o oooO0o = this.subtitleParserFactory;
                int i4 = this.matroskaFlags;
                if (this.textTrackTranscodingEnabled) {
                    i2 = 0;
                }
                arrayList.add(new oOOO0O0O.o00OO0.R7N8DF4OVS(i2 | i4, oooO0o));
                return;
            case 7:
                boolean z3 = this.mp3Flags | this.constantBitrateSeekingEnabled;
                if (!this.constantBitrateSeekingAlwaysEnabled) {
                    i2 = 0;
                }
                arrayList.add(new oOOO0O0O.o00OO0O0.DxDJysLV5r(i2 | z3 ? 1 : 0));
                return;
            case 8:
                arrayList.add(new C2247OooO0oO(this.fragmentedMp4Flags | (this.textTrackTranscodingEnabled ? 0 : 32), this.subtitleParserFactory));
                C2263OooO0o oooO0o2 = this.subtitleParserFactory;
                int i5 = this.mp4Flags;
                if (!this.textTrackTranscodingEnabled) {
                    i3 = 16;
                }
                arrayList.add(new OooOO0O(i3 | i5, oooO0o2));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new C2308OooOoO());
                return;
            case 11:
                if (this.tsSubtitleFormats == null) {
                    this.tsSubtitleFormats = ImmutableList.of();
                }
                arrayList.add(new Oooo0(this.tsMode, this.textTrackTranscodingEnabled ^ true ? 1 : 0, this.subtitleParserFactory, new C1918OooOo0O(0), new SJowARcXwM(this.tsFlags, this.tsSubtitleFormats), this.tsTimestampSearchBytes));
                return;
            case 12:
                arrayList.add(new oOOO0O0O.o00OOOO0.DxDJysLV5r());
                return;
            case 14:
                arrayList.add(new C2236HISPj7KHQ7(this.jpegFlags));
                return;
            case 15:
                C2185OooOOOo HISPj7KHQ72 = MIDI_EXTENSION_LOADER.HISPj7KHQ7(new Object[0]);
                if (HISPj7KHQ72 != null) {
                    arrayList.add(HISPj7KHQ72);
                    return;
                }
                return;
            case 16:
                arrayList.add(new C2224DxDJysLV5r(this.textTrackTranscodingEnabled ^ true ? 1 : 0, this.subtitleParserFactory));
                return;
            case 17:
                arrayList.add(new C2275HISPj7KHQ7());
                return;
            case 18:
                arrayList.add(new oOOO0O0O.o00OOOO.HISPj7KHQ7());
                return;
            case 19:
                arrayList.add(new C2222HISPj7KHQ7());
                return;
            case 20:
                int i6 = this.mp4Flags;
                if ((i6 & 2) == 0 && (i6 & 4) == 0) {
                    arrayList.add(new C2221HISPj7KHQ7());
                    return;
                }
                return;
            case 21:
                arrayList.add(new C3115HISPj7KHQ7());
                return;
            default:
                return;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0048 A[Catch:{ all -> 0x0253 }] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0235 A[SYNTHETIC, Splitter:B:134:0x0235] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0247 A[Catch:{ all -> 0x0253 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0261 A[Catch:{ all -> 0x0253 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized oOOO0O0O.o00O0OoO.C2185OooOOOo[] Wja3o2vx62(android.net.Uri r22, java.util.Map r23) {
        /*
            r21 = this;
            r1 = r21
            r7 = 15
            r8 = 14
            r9 = 13
            r10 = 12
            r11 = 11
            r12 = 10
            r13 = 9
            r14 = 8
            r15 = 7
            r16 = 6
            r17 = 5
            r18 = 4
            r19 = 3
            r0 = -1
            r2 = 0
            r20 = 1
            monitor-enter(r21)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0253 }
            int[] r4 = DEFAULT_EXTRACTOR_ORDER     // Catch:{ all -> 0x0253 }
            int r5 = r4.length     // Catch:{ all -> 0x0253 }
            r3.<init>(r5)     // Catch:{ all -> 0x0253 }
            java.lang.String r5 = "Content-Type"
            r6 = r23
            java.lang.Object r5 = r6.get(r5)     // Catch:{ all -> 0x0253 }
            java.util.List r5 = (java.util.List) r5     // Catch:{ all -> 0x0253 }
            if (r5 == 0) goto L_0x0042
            boolean r6 = r5.isEmpty()     // Catch:{ all -> 0x0253 }
            if (r6 == 0) goto L_0x003b
            goto L_0x0042
        L_0x003b:
            java.lang.Object r5 = r5.get(r2)     // Catch:{ all -> 0x0253 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0253 }
            goto L_0x0043
        L_0x0042:
            r5 = 0
        L_0x0043:
            if (r5 != 0) goto L_0x0048
        L_0x0045:
            r7 = r0
            goto L_0x0233
        L_0x0048:
            java.lang.String r5 = oOOO0O0O.o00O000.C1886Oooo00O.OyIbF7L6XB(r5)     // Catch:{ all -> 0x0253 }
            r5.getClass()     // Catch:{ all -> 0x0253 }
            int r6 = r5.hashCode()
            switch(r6) {
                case -2123537834: goto L_0x01f1;
                case -1662384011: goto L_0x01e4;
                case -1662384007: goto L_0x01d8;
                case -1662095187: goto L_0x01cb;
                case -1606874997: goto L_0x01be;
                case -1487656890: goto L_0x01b1;
                case -1487464693: goto L_0x01a4;
                case -1487464690: goto L_0x0198;
                case -1487394660: goto L_0x018b;
                case -1487018032: goto L_0x017e;
                case -1248337486: goto L_0x0171;
                case -1079884372: goto L_0x0164;
                case -1004728940: goto L_0x0157;
                case -879272239: goto L_0x014a;
                case -879258763: goto L_0x013d;
                case -387023398: goto L_0x0130;
                case -43467528: goto L_0x0122;
                case 13915911: goto L_0x0114;
                case 187078296: goto L_0x0106;
                case 187078297: goto L_0x00f8;
                case 187078669: goto L_0x00ea;
                case 187090232: goto L_0x00dc;
                case 187091926: goto L_0x00ce;
                case 187099443: goto L_0x00c1;
                case 1331848029: goto L_0x00b4;
                case 1503095341: goto L_0x00a7;
                case 1504578661: goto L_0x009a;
                case 1504619009: goto L_0x008d;
                case 1504824762: goto L_0x0080;
                case 1504831518: goto L_0x0073;
                case 1505118770: goto L_0x0066;
                case 2039520277: goto L_0x0059;
                default: goto L_0x0056;
            }
        L_0x0056:
            r5 = r0
            goto L_0x01fc
        L_0x0059:
            java.lang.String r6 = "video/x-matroska"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0062
            goto L_0x0056
        L_0x0062:
            r5 = 31
            goto L_0x01fc
        L_0x0066:
            java.lang.String r6 = "audio/webm"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x006f
            goto L_0x0056
        L_0x006f:
            r5 = 30
            goto L_0x01fc
        L_0x0073:
            java.lang.String r6 = "audio/mpeg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x007c
            goto L_0x0056
        L_0x007c:
            r5 = 29
            goto L_0x01fc
        L_0x0080:
            java.lang.String r6 = "audio/midi"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0089
            goto L_0x0056
        L_0x0089:
            r5 = 28
            goto L_0x01fc
        L_0x008d:
            java.lang.String r6 = "audio/flac"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0096
            goto L_0x0056
        L_0x0096:
            r5 = 27
            goto L_0x01fc
        L_0x009a:
            java.lang.String r6 = "audio/eac3"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00a3
            goto L_0x0056
        L_0x00a3:
            r5 = 26
            goto L_0x01fc
        L_0x00a7:
            java.lang.String r6 = "audio/3gpp"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00b0
            goto L_0x0056
        L_0x00b0:
            r5 = 25
            goto L_0x01fc
        L_0x00b4:
            java.lang.String r6 = "video/mp4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00bd
            goto L_0x0056
        L_0x00bd:
            r5 = 24
            goto L_0x01fc
        L_0x00c1:
            java.lang.String r6 = "audio/wav"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00ca
            goto L_0x0056
        L_0x00ca:
            r5 = 23
            goto L_0x01fc
        L_0x00ce:
            java.lang.String r6 = "audio/ogg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00d8
            goto L_0x0056
        L_0x00d8:
            r5 = 22
            goto L_0x01fc
        L_0x00dc:
            java.lang.String r6 = "audio/mp4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00e6
            goto L_0x0056
        L_0x00e6:
            r5 = 21
            goto L_0x01fc
        L_0x00ea:
            java.lang.String r6 = "audio/amr"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00f4
            goto L_0x0056
        L_0x00f4:
            r5 = 20
            goto L_0x01fc
        L_0x00f8:
            java.lang.String r6 = "audio/ac4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0102
            goto L_0x0056
        L_0x0102:
            r5 = 19
            goto L_0x01fc
        L_0x0106:
            java.lang.String r6 = "audio/ac3"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0110
            goto L_0x0056
        L_0x0110:
            r5 = 18
            goto L_0x01fc
        L_0x0114:
            java.lang.String r6 = "video/x-flv"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x011e
            goto L_0x0056
        L_0x011e:
            r5 = 17
            goto L_0x01fc
        L_0x0122:
            java.lang.String r6 = "application/webm"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x012c
            goto L_0x0056
        L_0x012c:
            r5 = 16
            goto L_0x01fc
        L_0x0130:
            java.lang.String r6 = "audio/x-matroska"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x013a
            goto L_0x0056
        L_0x013a:
            r5 = r7
            goto L_0x01fc
        L_0x013d:
            java.lang.String r6 = "image/png"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0147
            goto L_0x0056
        L_0x0147:
            r5 = r8
            goto L_0x01fc
        L_0x014a:
            java.lang.String r6 = "image/bmp"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0154
            goto L_0x0056
        L_0x0154:
            r5 = r9
            goto L_0x01fc
        L_0x0157:
            java.lang.String r6 = "text/vtt"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0161
            goto L_0x0056
        L_0x0161:
            r5 = r10
            goto L_0x01fc
        L_0x0164:
            java.lang.String r6 = "video/x-msvideo"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x016e
            goto L_0x0056
        L_0x016e:
            r5 = r11
            goto L_0x01fc
        L_0x0171:
            java.lang.String r6 = "application/mp4"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x017b
            goto L_0x0056
        L_0x017b:
            r5 = r12
            goto L_0x01fc
        L_0x017e:
            java.lang.String r6 = "image/webp"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0188
            goto L_0x0056
        L_0x0188:
            r5 = r13
            goto L_0x01fc
        L_0x018b:
            java.lang.String r6 = "image/jpeg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0195
            goto L_0x0056
        L_0x0195:
            r5 = r14
            goto L_0x01fc
        L_0x0198:
            java.lang.String r6 = "image/heif"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01a2
            goto L_0x0056
        L_0x01a2:
            r5 = r15
            goto L_0x01fc
        L_0x01a4:
            java.lang.String r6 = "image/heic"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01ae
            goto L_0x0056
        L_0x01ae:
            r5 = r16
            goto L_0x01fc
        L_0x01b1:
            java.lang.String r6 = "image/avif"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01bb
            goto L_0x0056
        L_0x01bb:
            r5 = r17
            goto L_0x01fc
        L_0x01be:
            java.lang.String r6 = "audio/amr-wb"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01c8
            goto L_0x0056
        L_0x01c8:
            r5 = r18
            goto L_0x01fc
        L_0x01cb:
            java.lang.String r6 = "video/webm"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01d5
            goto L_0x0056
        L_0x01d5:
            r5 = r19
            goto L_0x01fc
        L_0x01d8:
            java.lang.String r6 = "video/mp2t"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01e2
            goto L_0x0056
        L_0x01e2:
            r5 = 2
            goto L_0x01fc
        L_0x01e4:
            java.lang.String r6 = "video/mp2p"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01ee
            goto L_0x0056
        L_0x01ee:
            r5 = r20
            goto L_0x01fc
        L_0x01f1:
            java.lang.String r6 = "audio/eac3-joc"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01fb
            goto L_0x0056
        L_0x01fb:
            r5 = r2
        L_0x01fc:
            switch(r5) {
                case 0: goto L_0x0232;
                case 1: goto L_0x0230;
                case 2: goto L_0x022e;
                case 3: goto L_0x022b;
                case 4: goto L_0x0228;
                case 5: goto L_0x0225;
                case 6: goto L_0x0222;
                case 7: goto L_0x0222;
                case 8: goto L_0x0220;
                case 9: goto L_0x021d;
                case 10: goto L_0x021b;
                case 11: goto L_0x0218;
                case 12: goto L_0x0216;
                case 13: goto L_0x0213;
                case 14: goto L_0x0210;
                case 15: goto L_0x022b;
                case 16: goto L_0x022b;
                case 17: goto L_0x020d;
                case 18: goto L_0x0232;
                case 19: goto L_0x020a;
                case 20: goto L_0x0228;
                case 21: goto L_0x021b;
                case 22: goto L_0x0208;
                case 23: goto L_0x0206;
                case 24: goto L_0x021b;
                case 25: goto L_0x0228;
                case 26: goto L_0x0232;
                case 27: goto L_0x0203;
                case 28: goto L_0x0233;
                case 29: goto L_0x0201;
                case 30: goto L_0x022b;
                case 31: goto L_0x022b;
                default: goto L_0x01ff;
            }
        L_0x01ff:
            goto L_0x0045
        L_0x0201:
            r7 = r15
            goto L_0x0233
        L_0x0203:
            r7 = r18
            goto L_0x0233
        L_0x0206:
            r7 = r10
            goto L_0x0233
        L_0x0208:
            r7 = r13
            goto L_0x0233
        L_0x020a:
            r7 = r20
            goto L_0x0233
        L_0x020d:
            r7 = r17
            goto L_0x0233
        L_0x0210:
            r7 = 17
            goto L_0x0233
        L_0x0213:
            r7 = 19
            goto L_0x0233
        L_0x0216:
            r7 = r9
            goto L_0x0233
        L_0x0218:
            r7 = 16
            goto L_0x0233
        L_0x021b:
            r7 = r14
            goto L_0x0233
        L_0x021d:
            r7 = 18
            goto L_0x0233
        L_0x0220:
            r7 = r8
            goto L_0x0233
        L_0x0222:
            r7 = 20
            goto L_0x0233
        L_0x0225:
            r7 = 21
            goto L_0x0233
        L_0x0228:
            r7 = r19
            goto L_0x0233
        L_0x022b:
            r7 = r16
            goto L_0x0233
        L_0x022e:
            r7 = r11
            goto L_0x0233
        L_0x0230:
            r7 = r12
            goto L_0x0233
        L_0x0232:
            r7 = r2
        L_0x0233:
            if (r7 == r0) goto L_0x0238
            r1.HISPj7KHQ7(r7, r3)     // Catch:{ all -> 0x0253 }
        L_0x0238:
            int r5 = oOOO0O0O.o00O000.C1869OooO0oo.HISPj7KHQ7(r22)     // Catch:{ all -> 0x0253 }
            if (r5 == r0) goto L_0x0243
            if (r5 == r7) goto L_0x0243
            r1.HISPj7KHQ7(r5, r3)     // Catch:{ all -> 0x0253 }
        L_0x0243:
            int r0 = r4.length     // Catch:{ all -> 0x0253 }
            r6 = r2
        L_0x0245:
            if (r6 >= r0) goto L_0x0255
            r8 = r4[r6]     // Catch:{ all -> 0x0253 }
            if (r8 == r7) goto L_0x0250
            if (r8 == r5) goto L_0x0250
            r1.HISPj7KHQ7(r8, r3)     // Catch:{ all -> 0x0253 }
        L_0x0250:
            int r6 = r6 + 1
            goto L_0x0245
        L_0x0253:
            r0 = move-exception
            goto L_0x02a2
        L_0x0255:
            int r0 = r3.size()     // Catch:{ all -> 0x0253 }
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]     // Catch:{ all -> 0x0253 }
        L_0x025b:
            int r4 = r3.size()     // Catch:{ all -> 0x0253 }
            if (r2 >= r4) goto L_0x02a0
            java.lang.Object r4 = r3.get(r2)     // Catch:{ all -> 0x0253 }
            oOOO0O0O.o00O0OoO.OooOOOo r4 = (oOOO0O0O.o00O0OoO.C2185OooOOOo) r4     // Catch:{ all -> 0x0253 }
            boolean r5 = r1.textTrackTranscodingEnabled     // Catch:{ all -> 0x0253 }
            if (r5 == 0) goto L_0x029b
            oOOO0O0O.o00O0OoO.OooOOOo r5 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0253 }
            boolean r5 = r5 instanceof oOOO0O0O.o00OO0O.C2247OooO0oO     // Catch:{ all -> 0x0253 }
            if (r5 != 0) goto L_0x029b
            oOOO0O0O.o00O0OoO.OooOOOo r5 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0253 }
            boolean r5 = r5 instanceof oOOO0O0O.o00OO0O.OooOO0O     // Catch:{ all -> 0x0253 }
            if (r5 != 0) goto L_0x029b
            oOOO0O0O.o00O0OoO.OooOOOo r5 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0253 }
            boolean r5 = r5 instanceof oOOO0O0O.o00OOO.Oooo0     // Catch:{ all -> 0x0253 }
            if (r5 != 0) goto L_0x029b
            oOOO0O0O.o00O0OoO.OooOOOo r5 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0253 }
            boolean r5 = r5 instanceof oOOO0O0O.o00O0o00.C2224DxDJysLV5r     // Catch:{ all -> 0x0253 }
            if (r5 != 0) goto L_0x029b
            oOOO0O0O.o00O0OoO.OooOOOo r5 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0253 }
            boolean r5 = r5 instanceof oOOO0O0O.o00OO0.R7N8DF4OVS     // Catch:{ all -> 0x0253 }
            if (r5 != 0) goto L_0x029b
            oOOO0O0O.o00OO0o.OooO r5 = new oOOO0O0O.o00OO0o.OooO     // Catch:{ all -> 0x0253 }
            oOOO0O0O.o00OO0o.OooO0o r6 = r1.subtitleParserFactory     // Catch:{ all -> 0x0253 }
            r5.<init>(r4, r6)     // Catch:{ all -> 0x0253 }
            r4 = r5
        L_0x029b:
            r0[r2] = r4     // Catch:{ all -> 0x0253 }
            int r2 = r2 + 1
            goto L_0x025b
        L_0x02a0:
            monitor-exit(r21)
            return r0
        L_0x02a2:
            monitor-exit(r21)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OoO.C2180OooOO0O.Wja3o2vx62(android.net.Uri, java.util.Map):oOOO0O0O.o00O0OoO.OooOOOo[]");
    }

    public final synchronized C2185OooOOOo[] createExtractors() {
        return Wja3o2vx62(Uri.EMPTY, new HashMap());
    }

    public final void eyd3OXAZgV(C2263OooO0o oooO0o) {
        synchronized (this) {
            this.subtitleParserFactory = oooO0o;
        }
    }
}
