package oOOO0O0O.o00O0O00;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.Wja3o2vx62;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O000.OooO0OO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00o0.OooO00o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class OooO0o {
    public final boolean BsUTWEAMAI;
    public final MediaCodecInfo.CodecCapabilities DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final boolean R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final String eyd3OXAZgV;
    private final boolean isVideo;

    public OooO0o(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        this.DxDJysLV5r = codecCapabilities;
        this.cWbN6pumKk = z;
        this.BsUTWEAMAI = z2;
        this.R7N8DF4OVS = z3;
        this.isVideo = C1886Oooo00O.SJowARcXwM(str2);
    }

    public static boolean HISPj7KHQ7(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(C1919OooOo0o.R7N8DF4OVS(i, widthAlignment) * widthAlignment, C1919OooOo0o.R7N8DF4OVS(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r8) == false) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        if ("Nexus 10".equals(r1) == false) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00O0O00.OooO0o SJowARcXwM(java.lang.String r8, java.lang.String r9, java.lang.String r10, android.media.MediaCodecInfo.CodecCapabilities r11, boolean r12, boolean r13, boolean r14, boolean r15) {
        /*
            oOOO0O0O.o00O0O00.OooO0o r13 = new oOOO0O0O.o00O0O00.OooO0o
            r14 = 0
            r0 = 1
            if (r11 == 0) goto L_0x0039
            java.lang.String r1 = "adaptive-playback"
            boolean r1 = r11.isFeatureSupported(r1)
            if (r1 == 0) goto L_0x0039
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r2 = 22
            if (r1 > r2) goto L_0x0037
            java.lang.String r1 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            java.lang.String r2 = "ODROID-XU3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x0026
            java.lang.String r2 = "Nexus 10"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0037
        L_0x0026:
            java.lang.String r1 = "OMX.Exynos.AVC.Decoder"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0039
            java.lang.String r1 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r6 = r0
            goto L_0x003a
        L_0x0039:
            r6 = r14
        L_0x003a:
            r1 = 21
            if (r11 == 0) goto L_0x0048
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r2 < r1) goto L_0x0048
            java.lang.String r2 = "tunneled-playback"
            boolean r2 = r11.isFeatureSupported(r2)
        L_0x0048:
            if (r15 != 0) goto L_0x005b
            if (r11 == 0) goto L_0x0059
            int r15 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r15 < r1) goto L_0x0059
            java.lang.String r15 = "secure-playback"
            boolean r15 = r11.isFeatureSupported(r15)
            if (r15 == 0) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            r7 = r14
            goto L_0x005c
        L_0x005b:
            r7 = r0
        L_0x005c:
            r0 = r13
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooO0o.SJowARcXwM(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):oOOO0O0O.o00O0O00.OooO0o");
    }

    public final boolean BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        if (this.isVideo) {
            return this.BsUTWEAMAI;
        }
        Pair DxDJysLV5r2 = C2076OooOo0O.DxDJysLV5r(wja3o2vx62);
        return DxDJysLV5r2 != null && ((Integer) DxDJysLV5r2.first).intValue() == 42;
    }

    public final boolean DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        int i;
        String str = wja3o2vx62.OooO0o0;
        String str2 = this.Wja3o2vx62;
        boolean z = true;
        if (!(str2.equals(str) || str2.equals(C2076OooOo0O.Wja3o2vx62(wja3o2vx62))) || !eyd3OXAZgV(wja3o2vx62, true)) {
            return false;
        }
        if (this.isVideo) {
            int i2 = wja3o2vx62.OooOO0O;
            if (i2 > 0 && (i = wja3o2vx62.OooOO0o) > 0) {
                if (C1919OooOo0o.HISPj7KHQ7 >= 21) {
                    return R7N8DF4OVS(i2, i, (double) wja3o2vx62.OooOOO0);
                }
                if (i2 * i > C2076OooOo0O.OooO00o()) {
                    z = false;
                }
                if (!z) {
                    cWbN6pumKk("legacyFrameSize, " + i2 + "x" + i);
                }
            }
            return z;
        }
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        if (i3 < 21) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.DxDJysLV5r;
        int i4 = wja3o2vx62.OooOo00;
        if (i4 != -1) {
            if (codecCapabilities == null) {
                cWbN6pumKk("sampleRate.caps");
            } else {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    cWbN6pumKk("sampleRate.aCaps");
                } else if (!audioCapabilities.isSampleRateSupported(i4)) {
                    cWbN6pumKk("sampleRate.support, " + i4);
                }
            }
            return false;
        }
        int i5 = wja3o2vx62.OooOOoo;
        if (i5 == -1) {
            return true;
        }
        if (codecCapabilities == null) {
            cWbN6pumKk("channelCount.caps");
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                cWbN6pumKk("channelCount.aCaps");
            } else {
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((i3 < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
                    int i6 = MimeTypes.AUDIO_AC3.equals(str2) ? 6 : MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                    OooO.R7N8DF4OVS(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + this.HISPj7KHQ7 + ", [" + maxInputChannelCount + " to " + i6 + d9.i.e);
                    maxInputChannelCount = i6;
                }
                if (maxInputChannelCount >= i5) {
                    return true;
                }
                cWbN6pumKk("channelCount.support, " + i5);
            }
        }
        return false;
    }

    public final boolean R7N8DF4OVS(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.DxDJysLV5r;
        if (codecCapabilities == null) {
            cWbN6pumKk("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            cWbN6pumKk("sizeAndRate.vCaps");
            return false;
        }
        if (C1919OooOo0o.HISPj7KHQ7 >= 29) {
            int eyd3OXAZgV2 = OooO.eyd3OXAZgV(videoCapabilities, i, i2, d);
            if (eyd3OXAZgV2 == 2) {
                return true;
            }
            if (eyd3OXAZgV2 == 1) {
                StringBuilder BsUTWEAMAI2 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.cover, ", "x", "@");
                BsUTWEAMAI2.append(d);
                cWbN6pumKk(BsUTWEAMAI2.toString());
                return false;
            }
        }
        if (!HISPj7KHQ7(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.HISPj7KHQ7;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(C1919OooOo0o.Wja3o2vx62)) && HISPj7KHQ7(videoCapabilities, i2, i, d)) {
                    StringBuilder BsUTWEAMAI3 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.rotated, ", "x", "@");
                    BsUTWEAMAI3.append(d);
                    StringBuilder OooO0oo = OooOOO0.OooO0oo("AssumedSupport [", BsUTWEAMAI3.toString(), "] [", str, ", ");
                    OooO0oo.append(this.Wja3o2vx62);
                    OooO0oo.append("] [");
                    OooO0oo.append(C1919OooOo0o.BsUTWEAMAI);
                    OooO0oo.append(d9.i.e);
                    OooO.Wja3o2vx62(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, OooO0oo.toString());
                }
            }
            StringBuilder BsUTWEAMAI4 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.support, ", "x", "@");
            BsUTWEAMAI4.append(d);
            cWbN6pumKk(BsUTWEAMAI4.toString());
            return false;
        }
        return true;
    }

    public final OooO00o Wja3o2vx62(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        int i = !C1919OooOo0o.HISPj7KHQ7(wja3o2vx62.OooO0o0, wja3o2vx622.OooO0o0) ? 8 : 0;
        if (this.isVideo) {
            if (wja3o2vx62.OooOOO != wja3o2vx622.OooOOO) {
                i |= 1024;
            }
            if (!this.BsUTWEAMAI && !(wja3o2vx62.OooOO0O == wja3o2vx622.OooOO0O && wja3o2vx62.OooOO0o == wja3o2vx622.OooOO0o)) {
                i |= 512;
            }
            OooO0OO oooO0OO = wja3o2vx62.OooOOo;
            boolean R7N8DF4OVS2 = OooO0OO.R7N8DF4OVS(oooO0OO);
            OooO0OO oooO0OO2 = wja3o2vx622.OooOOo;
            if ((!R7N8DF4OVS2 || !OooO0OO.R7N8DF4OVS(oooO0OO2)) && !C1919OooOo0o.HISPj7KHQ7(oooO0OO, oooO0OO2)) {
                i |= 2048;
            }
            if (C1919OooOo0o.DxDJysLV5r.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.HISPj7KHQ7) && !wja3o2vx62.eyd3OXAZgV(wja3o2vx622)) {
                i |= 2;
            }
            if (i == 0) {
                return new OooO00o(this.HISPj7KHQ7, wja3o2vx62, wja3o2vx622, wja3o2vx62.eyd3OXAZgV(wja3o2vx622) ? 3 : 2, 0);
            }
        } else {
            if (wja3o2vx62.OooOOoo != wja3o2vx622.OooOOoo) {
                i |= 4096;
            }
            if (wja3o2vx62.OooOo00 != wja3o2vx622.OooOo00) {
                i |= 8192;
            }
            if (wja3o2vx62.OooOo0 != wja3o2vx622.OooOo0) {
                i |= 16384;
            }
            String str = this.Wja3o2vx62;
            if (i == 0 && MimeTypes.AUDIO_AAC.equals(str)) {
                Pair DxDJysLV5r2 = C2076OooOo0O.DxDJysLV5r(wja3o2vx62);
                Pair DxDJysLV5r3 = C2076OooOo0O.DxDJysLV5r(wja3o2vx622);
                if (!(DxDJysLV5r2 == null || DxDJysLV5r3 == null)) {
                    int intValue = ((Integer) DxDJysLV5r2.first).intValue();
                    int intValue2 = ((Integer) DxDJysLV5r3.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new OooO00o(this.HISPj7KHQ7, wja3o2vx62, wja3o2vx622, 3, 0);
                    }
                }
            }
            if (!wja3o2vx62.eyd3OXAZgV(wja3o2vx622)) {
                i |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str)) {
                i |= 2;
            }
            if (i == 0) {
                return new OooO00o(this.HISPj7KHQ7, wja3o2vx62, wja3o2vx622, 1, 0);
            }
        }
        return new OooO00o(this.HISPj7KHQ7, wja3o2vx62, wja3o2vx622, 0, i);
    }

    public final void cWbN6pumKk(String str) {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("NoSupport [", str, "] [");
        OooOOO0.append(this.HISPj7KHQ7);
        OooOOO0.append(", ");
        OooOOO0.append(this.Wja3o2vx62);
        OooOOO0.append("] [");
        OooOOO0.append(C1919OooOo0o.BsUTWEAMAI);
        OooOOO0.append(d9.i.e);
        OooO.Wja3o2vx62(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, OooOOO0.toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0063, code lost:
        r3 = r3.getVideoCapabilities();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean eyd3OXAZgV(androidx.media3.common.Wja3o2vx62 r13, boolean r14) {
        /*
            r12 = this;
            android.util.Pair r0 = oOOO0O0O.o00O0O00.C2076OooOo0O.DxDJysLV5r(r13)
            r1 = 1
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.Object r2 = r0.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.String r3 = "video/dolby-vision"
            java.lang.String r4 = r13.OooO0o0
            boolean r3 = r3.equals(r4)
            r4 = 0
            java.lang.String r5 = "video/hevc"
            r6 = 8
            r7 = 2
            java.lang.String r8 = r12.Wja3o2vx62
            if (r3 == 0) goto L_0x003d
            java.lang.String r3 = "video/avc"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L_0x0035
            r0 = r4
            r2 = r6
            goto L_0x003d
        L_0x0035:
            boolean r3 = r5.equals(r8)
            if (r3 == 0) goto L_0x003d
            r0 = r4
            r2 = r7
        L_0x003d:
            boolean r3 = r12.isVideo
            if (r3 != 0) goto L_0x0046
            r3 = 42
            if (r2 == r3) goto L_0x0046
            return r1
        L_0x0046:
            android.media.MediaCodecInfo$CodecCapabilities r3 = r12.DxDJysLV5r
            if (r3 == 0) goto L_0x004e
            android.media.MediaCodecInfo$CodecProfileLevel[] r9 = r3.profileLevels
            if (r9 != 0) goto L_0x0050
        L_0x004e:
            android.media.MediaCodecInfo$CodecProfileLevel[] r9 = new android.media.MediaCodecInfo.CodecProfileLevel[r4]
        L_0x0050:
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r11 = 23
            if (r10 > r11) goto L_0x00d3
            java.lang.String r10 = "video/x-vnd.on2.vp9"
            boolean r10 = r10.equals(r8)
            if (r10 == 0) goto L_0x00d3
            int r10 = r9.length
            if (r10 != 0) goto L_0x00d3
            if (r3 == 0) goto L_0x0078
            android.media.MediaCodecInfo$VideoCapabilities r3 = r3.getVideoCapabilities()
            if (r3 == 0) goto L_0x0078
            android.util.Range r3 = r3.getBitrateRange()
            java.lang.Comparable r3 = r3.getUpper()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L_0x0079
        L_0x0078:
            r3 = r4
        L_0x0079:
            r9 = 180000000(0xaba9500, float:1.7967196E-32)
            if (r3 < r9) goto L_0x0081
            r6 = 1024(0x400, float:1.435E-42)
            goto L_0x00c6
        L_0x0081:
            r9 = 120000000(0x7270e00, float:1.2567798E-34)
            if (r3 < r9) goto L_0x0089
            r6 = 512(0x200, float:7.175E-43)
            goto L_0x00c6
        L_0x0089:
            r9 = 60000000(0x3938700, float:8.670878E-37)
            if (r3 < r9) goto L_0x0091
            r6 = 256(0x100, float:3.59E-43)
            goto L_0x00c6
        L_0x0091:
            r9 = 30000000(0x1c9c380, float:7.411627E-38)
            if (r3 < r9) goto L_0x0099
            r6 = 128(0x80, float:1.794E-43)
            goto L_0x00c6
        L_0x0099:
            r9 = 18000000(0x112a880, float:2.6936858E-38)
            if (r3 < r9) goto L_0x00a1
            r6 = 64
            goto L_0x00c6
        L_0x00a1:
            r9 = 12000000(0xb71b00, float:1.6815582E-38)
            if (r3 < r9) goto L_0x00a9
            r6 = 32
            goto L_0x00c6
        L_0x00a9:
            r9 = 7200000(0x6ddd00, float:1.0089349E-38)
            if (r3 < r9) goto L_0x00b1
            r6 = 16
            goto L_0x00c6
        L_0x00b1:
            r9 = 3600000(0x36ee80, float:5.044674E-39)
            if (r3 < r9) goto L_0x00b7
            goto L_0x00c6
        L_0x00b7:
            r6 = 1800000(0x1b7740, float:2.522337E-39)
            if (r3 < r6) goto L_0x00be
            r6 = 4
            goto L_0x00c6
        L_0x00be:
            r6 = 800000(0xc3500, float:1.121039E-39)
            if (r3 < r6) goto L_0x00c5
            r6 = r7
            goto L_0x00c6
        L_0x00c5:
            r6 = r1
        L_0x00c6:
            android.media.MediaCodecInfo$CodecProfileLevel r3 = new android.media.MediaCodecInfo$CodecProfileLevel
            r3.<init>()
            r3.profile = r1
            r3.level = r6
            android.media.MediaCodecInfo$CodecProfileLevel[] r9 = new android.media.MediaCodecInfo.CodecProfileLevel[]{r3}
        L_0x00d3:
            int r3 = r9.length
            r6 = r4
        L_0x00d5:
            if (r6 >= r3) goto L_0x0102
            r10 = r9[r6]
            int r11 = r10.profile
            if (r11 != r2) goto L_0x00ff
            int r10 = r10.level
            if (r10 >= r0) goto L_0x00e3
            if (r14 != 0) goto L_0x00ff
        L_0x00e3:
            boolean r10 = r5.equals(r8)
            if (r10 == 0) goto L_0x00fe
            if (r7 != r2) goto L_0x00fe
            java.lang.String r10 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62
            java.lang.String r11 = "sailfish"
            boolean r11 = r11.equals(r10)
            if (r11 != 0) goto L_0x00ff
            java.lang.String r11 = "marlin"
            boolean r10 = r11.equals(r10)
            if (r10 == 0) goto L_0x00fe
            goto L_0x00ff
        L_0x00fe:
            return r1
        L_0x00ff:
            int r6 = r6 + 1
            goto L_0x00d5
        L_0x0102:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "codec.profileLevel, "
            r14.<init>(r0)
            java.lang.String r13 = r13.OooO00o
            r14.append(r13)
            java.lang.String r13 = ", "
            r14.append(r13)
            java.lang.String r13 = r12.eyd3OXAZgV
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r12.cWbN6pumKk(r13)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooO0o.eyd3OXAZgV(androidx.media3.common.Wja3o2vx62, boolean):boolean");
    }

    public final String toString() {
        return this.HISPj7KHQ7;
    }
}
