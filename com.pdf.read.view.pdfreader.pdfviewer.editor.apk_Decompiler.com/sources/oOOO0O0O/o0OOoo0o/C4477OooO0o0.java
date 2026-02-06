package oOOO0O0O.o0OOoo0O;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o0.OooO00o;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOoo0O.OooO0o0  reason: case insensitive filesystem */
public final class C4477OooO0o0 {
    private static final int COVERAGE_RESULT_NO = 1;
    private static final int COVERAGE_RESULT_NO_EMPTY_LIST = 0;
    private static final int COVERAGE_RESULT_YES = 2;
    public final boolean BsUTWEAMAI;
    public final MediaCodecInfo.CodecCapabilities DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final boolean R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final String eyd3OXAZgV;
    private final boolean isVideo;

    public C4477OooO0o0(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        this.DxDJysLV5r = codecCapabilities;
        this.cWbN6pumKk = z;
        this.BsUTWEAMAI = z2;
        this.R7N8DF4OVS = z3;
        this.isVideo = OooOo00.OyIbF7L6XB(str2);
    }

    public static boolean HISPj7KHQ7(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(C4650Oooo0o0.cWbN6pumKk(i, widthAlignment) * widthAlignment, C4650Oooo0o0.cWbN6pumKk(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        if ("Nexus 10".equals(r1) == false) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r8) == false) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OOoo0O.C4477OooO0o0 cWbN6pumKk(java.lang.String r8, java.lang.String r9, java.lang.String r10, android.media.MediaCodecInfo.CodecCapabilities r11, boolean r12, boolean r13, boolean r14, boolean r15) {
        /*
            oOOO0O0O.o0OOoo0O.OooO0o0 r13 = new oOOO0O0O.o0OOoo0O.OooO0o0
            r14 = 0
            r0 = 1
            if (r11 == 0) goto L_0x003d
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r2 = 19
            if (r1 < r2) goto L_0x003d
            java.lang.String r2 = "adaptive-playback"
            boolean r2 = r11.isFeatureSupported(r2)
            if (r2 == 0) goto L_0x003d
            r2 = 22
            if (r1 > r2) goto L_0x003b
            java.lang.String r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r2 = "ODROID-XU3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x002a
            java.lang.String r2 = "Nexus 10"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x003b
        L_0x002a:
            java.lang.String r1 = "OMX.Exynos.AVC.Decoder"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x003d
            java.lang.String r1 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r6 = r0
            goto L_0x003e
        L_0x003d:
            r6 = r14
        L_0x003e:
            r1 = 21
            if (r11 == 0) goto L_0x004c
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r2 < r1) goto L_0x004c
            java.lang.String r2 = "tunneled-playback"
            boolean r2 = r11.isFeatureSupported(r2)
        L_0x004c:
            if (r15 != 0) goto L_0x005f
            if (r11 == 0) goto L_0x005d
            int r15 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r15 < r1) goto L_0x005d
            java.lang.String r15 = "secure-playback"
            boolean r15 = r11.isFeatureSupported(r15)
            if (r15 == 0) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r7 = r14
            goto L_0x0060
        L_0x005f:
            r7 = r0
        L_0x0060:
            r0 = r13
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4477OooO0o0.cWbN6pumKk(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):oOOO0O0O.o0OOoo0O.OooO0o0");
    }

    public final boolean BsUTWEAMAI(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.DxDJysLV5r;
        if (codecCapabilities == null) {
            R7N8DF4OVS("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            R7N8DF4OVS("sizeAndRate.vCaps");
            return false;
        }
        if (C4650Oooo0o0.HISPj7KHQ7 >= 29) {
            int HISPj7KHQ72 = C4476OooO0Oo.HISPj7KHQ7(videoCapabilities, i, i2, d);
            if (HISPj7KHQ72 == 2) {
                return true;
            }
            if (HISPj7KHQ72 == 1) {
                StringBuilder BsUTWEAMAI2 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.cover, ", "x", "@");
                BsUTWEAMAI2.append(d);
                R7N8DF4OVS(BsUTWEAMAI2.toString());
                return false;
            }
        }
        if (!HISPj7KHQ7(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.HISPj7KHQ7;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(C4650Oooo0o0.Wja3o2vx62)) && HISPj7KHQ7(videoCapabilities, i2, i, d)) {
                    StringBuilder BsUTWEAMAI3 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.rotated, ", "x", "@");
                    BsUTWEAMAI3.append(d);
                    StringBuilder OooO0oo = OooOOO0.OooO0oo("AssumedSupport [", BsUTWEAMAI3.toString(), "] [", str, ", ");
                    OooO0oo.append(this.Wja3o2vx62);
                    OooO0oo.append("] [");
                    OooO0oo.append(C4650Oooo0o0.BsUTWEAMAI);
                    OooO0oo.append(d9.i.e);
                    C4632OooOOOo.Wja3o2vx62(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, OooO0oo.toString());
                }
            }
            StringBuilder BsUTWEAMAI4 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.support, ", "x", "@");
            BsUTWEAMAI4.append(d);
            R7N8DF4OVS(BsUTWEAMAI4.toString());
            return false;
        }
        return true;
    }

    public final boolean DxDJysLV5r(Oooo000 oooo000) {
        if (this.isVideo) {
            return this.BsUTWEAMAI;
        }
        Pair DxDJysLV5r2 = OooOOOO.DxDJysLV5r(oooo000);
        return DxDJysLV5r2 != null && ((Integer) DxDJysLV5r2.first).intValue() == 42;
    }

    public final void R7N8DF4OVS(String str) {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("NoSupport [", str, "] [");
        OooOOO0.append(this.HISPj7KHQ7);
        OooOOO0.append(", ");
        OooOOO0.append(this.Wja3o2vx62);
        OooOOO0.append("] [");
        OooOOO0.append(C4650Oooo0o0.BsUTWEAMAI);
        OooOOO0.append(d9.i.e);
        C4632OooOOOo.Wja3o2vx62(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, OooOOO0.toString());
    }

    public final OooO00o Wja3o2vx62(Oooo000 oooo000, Oooo000 oooo0002) {
        int i = !C4650Oooo0o0.HISPj7KHQ7(oooo000.o0000oO0, oooo0002.o0000oO0) ? 8 : 0;
        if (this.isVideo) {
            if (oooo000.o000O0o != oooo0002.o000O0o) {
                i |= 1024;
            }
            if (!this.BsUTWEAMAI && !(oooo000.o000 == oooo0002.o000 && oooo000.o000O000 == oooo0002.o000O000)) {
                i |= 512;
            }
            if (!C4650Oooo0o0.HISPj7KHQ7(oooo000.o000O00, oooo0002.o000O00)) {
                i |= 2048;
            }
            if (C4650Oooo0o0.DxDJysLV5r.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.HISPj7KHQ7) && !oooo000.eyd3OXAZgV(oooo0002)) {
                i |= 2;
            }
            if (i == 0) {
                return new OooO00o(this.HISPj7KHQ7, oooo000, oooo0002, oooo000.eyd3OXAZgV(oooo0002) ? 3 : 2, 0);
            }
        } else {
            if (oooo000.o000O00O != oooo0002.o000O00O) {
                i |= 4096;
            }
            if (oooo000.o000O0 != oooo0002.o000O0) {
                i |= 8192;
            }
            if (oooo000.o000O0Oo != oooo0002.o000O0Oo) {
                i |= 16384;
            }
            String str = this.Wja3o2vx62;
            if (i == 0 && MimeTypes.AUDIO_AAC.equals(str)) {
                Pair DxDJysLV5r2 = OooOOOO.DxDJysLV5r(oooo000);
                Pair DxDJysLV5r3 = OooOOOO.DxDJysLV5r(oooo0002);
                if (!(DxDJysLV5r2 == null || DxDJysLV5r3 == null)) {
                    int intValue = ((Integer) DxDJysLV5r2.first).intValue();
                    int intValue2 = ((Integer) DxDJysLV5r3.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new OooO00o(this.HISPj7KHQ7, oooo000, oooo0002, 3, 0);
                    }
                }
            }
            if (!oooo000.eyd3OXAZgV(oooo0002)) {
                i |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str)) {
                i |= 2;
            }
            if (i == 0) {
                return new OooO00o(this.HISPj7KHQ7, oooo000, oooo0002, 1, 0);
            }
        }
        return new OooO00o(this.HISPj7KHQ7, oooo000, oooo0002, 0, i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0083, code lost:
        r10 = r5.getVideoCapabilities();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean eyd3OXAZgV(oOOO0O0O.o0OOo0O.Oooo000 r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = r1.o0000oO0
            java.lang.String r3 = r0.Wja3o2vx62
            boolean r2 = r3.equals(r2)
            r4 = 0
            if (r2 != 0) goto L_0x001b
            java.lang.String r2 = oOOO0O0O.o0OOoo0O.OooOOOO.Wja3o2vx62(r17)
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            return r4
        L_0x001b:
            r2 = 1
            android.media.MediaCodecInfo$CodecCapabilities r5 = r0.DxDJysLV5r
            java.lang.String r7 = r1.o0000o0O
            if (r7 != 0) goto L_0x0024
            goto L_0x011d
        L_0x0024:
            android.util.Pair r8 = oOOO0O0O.o0OOoo0O.OooOOOO.DxDJysLV5r(r17)
            if (r8 != 0) goto L_0x002c
            goto L_0x011d
        L_0x002c:
            java.lang.Object r9 = r8.first
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.second
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.String r10 = "video/dolby-vision"
            java.lang.String r11 = r1.o0000oO0
            boolean r10 = r10.equals(r11)
            java.lang.String r11 = "video/hevc"
            r12 = 8
            r13 = 2
            if (r10 == 0) goto L_0x005e
            java.lang.String r10 = "video/avc"
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L_0x0056
            r8 = r4
            r9 = r12
            goto L_0x005e
        L_0x0056:
            boolean r10 = r11.equals(r3)
            if (r10 == 0) goto L_0x005e
            r8 = r4
            r9 = r13
        L_0x005e:
            boolean r10 = r0.isVideo
            if (r10 != 0) goto L_0x0068
            r10 = 42
            if (r9 == r10) goto L_0x0068
            goto L_0x011d
        L_0x0068:
            if (r5 == 0) goto L_0x006e
            android.media.MediaCodecInfo$CodecProfileLevel[] r10 = r5.profileLevels
            if (r10 != 0) goto L_0x0070
        L_0x006e:
            android.media.MediaCodecInfo$CodecProfileLevel[] r10 = new android.media.MediaCodecInfo.CodecProfileLevel[r4]
        L_0x0070:
            int r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r15 = 23
            if (r14 > r15) goto L_0x00f3
            java.lang.String r14 = "video/x-vnd.on2.vp9"
            boolean r14 = r14.equals(r3)
            if (r14 == 0) goto L_0x00f3
            int r14 = r10.length
            if (r14 != 0) goto L_0x00f3
            if (r5 == 0) goto L_0x0098
            android.media.MediaCodecInfo$VideoCapabilities r10 = r5.getVideoCapabilities()
            if (r10 == 0) goto L_0x0098
            android.util.Range r10 = r10.getBitrateRange()
            java.lang.Comparable r10 = r10.getUpper()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            goto L_0x0099
        L_0x0098:
            r10 = r4
        L_0x0099:
            r14 = 180000000(0xaba9500, float:1.7967196E-32)
            if (r10 < r14) goto L_0x00a1
            r12 = 1024(0x400, float:1.435E-42)
            goto L_0x00e6
        L_0x00a1:
            r14 = 120000000(0x7270e00, float:1.2567798E-34)
            if (r10 < r14) goto L_0x00a9
            r12 = 512(0x200, float:7.175E-43)
            goto L_0x00e6
        L_0x00a9:
            r14 = 60000000(0x3938700, float:8.670878E-37)
            if (r10 < r14) goto L_0x00b1
            r12 = 256(0x100, float:3.59E-43)
            goto L_0x00e6
        L_0x00b1:
            r14 = 30000000(0x1c9c380, float:7.411627E-38)
            if (r10 < r14) goto L_0x00b9
            r12 = 128(0x80, float:1.794E-43)
            goto L_0x00e6
        L_0x00b9:
            r14 = 18000000(0x112a880, float:2.6936858E-38)
            if (r10 < r14) goto L_0x00c1
            r12 = 64
            goto L_0x00e6
        L_0x00c1:
            r14 = 12000000(0xb71b00, float:1.6815582E-38)
            if (r10 < r14) goto L_0x00c9
            r12 = 32
            goto L_0x00e6
        L_0x00c9:
            r14 = 7200000(0x6ddd00, float:1.0089349E-38)
            if (r10 < r14) goto L_0x00d1
            r12 = 16
            goto L_0x00e6
        L_0x00d1:
            r14 = 3600000(0x36ee80, float:5.044674E-39)
            if (r10 < r14) goto L_0x00d7
            goto L_0x00e6
        L_0x00d7:
            r12 = 1800000(0x1b7740, float:2.522337E-39)
            if (r10 < r12) goto L_0x00de
            r12 = 4
            goto L_0x00e6
        L_0x00de:
            r12 = 800000(0xc3500, float:1.121039E-39)
            if (r10 < r12) goto L_0x00e5
            r12 = r13
            goto L_0x00e6
        L_0x00e5:
            r12 = r2
        L_0x00e6:
            android.media.MediaCodecInfo$CodecProfileLevel r10 = new android.media.MediaCodecInfo$CodecProfileLevel
            r10.<init>()
            r10.profile = r2
            r10.level = r12
            android.media.MediaCodecInfo$CodecProfileLevel[] r10 = new android.media.MediaCodecInfo.CodecProfileLevel[]{r10}
        L_0x00f3:
            int r12 = r10.length
            r14 = r4
        L_0x00f5:
            if (r14 >= r12) goto L_0x0273
            r15 = r10[r14]
            int r6 = r15.profile
            if (r6 != r9) goto L_0x026f
            int r6 = r15.level
            if (r6 < r8) goto L_0x026f
            boolean r6 = r11.equals(r3)
            if (r6 == 0) goto L_0x011d
            if (r13 != r9) goto L_0x011d
            java.lang.String r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62
            java.lang.String r15 = "sailfish"
            boolean r15 = r15.equals(r6)
            if (r15 != 0) goto L_0x026f
            java.lang.String r15 = "marlin"
            boolean r6 = r15.equals(r6)
            if (r6 == 0) goto L_0x011d
            goto L_0x026f
        L_0x011d:
            boolean r6 = r0.isVideo
            r7 = 21
            if (r6 == 0) goto L_0x015e
            int r3 = r1.o000
            if (r3 <= 0) goto L_0x015d
            int r5 = r1.o000O000
            if (r5 > 0) goto L_0x012c
            goto L_0x015d
        L_0x012c:
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r6 < r7) goto L_0x0138
            float r1 = r1.o000OoO
            double r1 = (double) r1
            boolean r1 = r0.BsUTWEAMAI(r3, r5, r1)
            return r1
        L_0x0138:
            int r1 = r3 * r5
            int r6 = oOOO0O0O.o0OOoo0O.OooOOOO.OyIbF7L6XB()
            if (r1 > r6) goto L_0x0141
            r4 = r2
        L_0x0141:
            if (r4 != 0) goto L_0x015c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "legacyFrameSize, "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = "x"
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.R7N8DF4OVS(r1)
        L_0x015c:
            return r4
        L_0x015d:
            return r2
        L_0x015e:
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r6 < r7) goto L_0x026d
            r7 = -1
            int r8 = r1.o000O0
            if (r8 == r7) goto L_0x0196
            if (r5 != 0) goto L_0x0170
            java.lang.String r1 = "sampleRate.caps"
            r0.R7N8DF4OVS(r1)
            goto L_0x026e
        L_0x0170:
            android.media.MediaCodecInfo$AudioCapabilities r9 = r5.getAudioCapabilities()
            if (r9 != 0) goto L_0x017d
            java.lang.String r1 = "sampleRate.aCaps"
            r0.R7N8DF4OVS(r1)
            goto L_0x026e
        L_0x017d:
            boolean r9 = r9.isSampleRateSupported(r8)
            if (r9 != 0) goto L_0x0196
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "sampleRate.support, "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.R7N8DF4OVS(r1)
            goto L_0x026e
        L_0x0196:
            int r1 = r1.o000O00O
            if (r1 == r7) goto L_0x026d
            if (r5 != 0) goto L_0x01a3
            java.lang.String r1 = "channelCount.caps"
            r0.R7N8DF4OVS(r1)
            goto L_0x026e
        L_0x01a3:
            android.media.MediaCodecInfo$AudioCapabilities r5 = r5.getAudioCapabilities()
            if (r5 != 0) goto L_0x01b0
            java.lang.String r1 = "channelCount.aCaps"
            r0.R7N8DF4OVS(r1)
            goto L_0x026e
        L_0x01b0:
            int r5 = r5.getMaxInputChannelCount()
            if (r5 > r2) goto L_0x0259
            r7 = 26
            if (r6 < r7) goto L_0x01be
            if (r5 <= 0) goto L_0x01be
            goto L_0x0259
        L_0x01be:
            java.lang.String r6 = "audio/mpeg"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/3gpp"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/amr-wb"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/mp4a-latm"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/vorbis"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/opus"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/raw"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/flac"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/g711-alaw"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/g711-mlaw"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x0259
            java.lang.String r6 = "audio/gsm"
            boolean r6 = r6.equals(r3)
            if (r6 == 0) goto L_0x0217
            goto L_0x0259
        L_0x0217:
            java.lang.String r6 = "audio/ac3"
            boolean r6 = r6.equals(r3)
            if (r6 == 0) goto L_0x0221
            r6 = 6
            goto L_0x022e
        L_0x0221:
            java.lang.String r6 = "audio/eac3"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L_0x022c
            r6 = 16
            goto L_0x022e
        L_0x022c:
            r6 = 30
        L_0x022e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "AssumedMaxChannelAdjustment: "
            r3.<init>(r7)
            java.lang.String r7 = r0.HISPj7KHQ7
            r3.append(r7)
            java.lang.String r7 = ", ["
            r3.append(r7)
            r3.append(r5)
            java.lang.String r5 = " to "
            r3.append(r5)
            r3.append(r6)
            java.lang.String r5 = "]"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "MediaCodecInfo"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r5, r3)
            r5 = r6
        L_0x0259:
            if (r5 >= r1) goto L_0x026d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "channelCount.support, "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.R7N8DF4OVS(r1)
            goto L_0x026e
        L_0x026d:
            r4 = r2
        L_0x026e:
            return r4
        L_0x026f:
            int r14 = r14 + 1
            goto L_0x00f5
        L_0x0273:
            java.lang.String r1 = "codec.profileLevel, "
            java.lang.String r2 = ", "
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r1, r7, r2)
            java.lang.String r2 = r0.eyd3OXAZgV
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.R7N8DF4OVS(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4477OooO0o0.eyd3OXAZgV(oOOO0O0O.o0OOo0O.Oooo000):boolean");
    }

    public final String toString() {
        return this.HISPj7KHQ7;
    }
}
