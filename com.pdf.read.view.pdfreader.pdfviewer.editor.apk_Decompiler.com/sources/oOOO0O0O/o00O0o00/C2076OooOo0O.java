package oOOO0O0O.o00O0O00;

import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.Wja3o2vx62;
import com.artifex.mupdf.fitz.PDFWidget;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O0O00.OooOo0O  reason: case insensitive filesystem */
public abstract class C2076OooOo0O {
    private static final String CODEC_ID_AV01 = "av01";
    private static final String CODEC_ID_AVC1 = "avc1";
    private static final String CODEC_ID_AVC2 = "avc2";
    private static final String CODEC_ID_HEV1 = "hev1";
    private static final String CODEC_ID_HVC1 = "hvc1";
    private static final String CODEC_ID_MP4A = "mp4a";
    private static final String CODEC_ID_VP09 = "vp09";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Pattern PROFILE_PATTERN = Pattern.compile("^\\D?(\\d+)$");
    private static final String TAG = "MediaCodecUtil";
    private static final HashMap<C2072OooOOo, List<OooO0o>> decoderInfosCache = new HashMap<>();
    private static int maxH264DecodableFrameSize = -1;

    public static synchronized List BsUTWEAMAI(String str, boolean z, boolean z2) {
        synchronized (C2076OooOo0O.class) {
            try {
                C2072OooOOo oooOOo = new C2072OooOOo(str, z, z2);
                HashMap<C2072OooOOo, List<OooO0o>> hashMap = decoderInfosCache;
                List list = hashMap.get(oooOOo);
                if (list != null) {
                    return list;
                }
                int i = C1919OooOo0o.HISPj7KHQ7;
                ArrayList R7N8DF4OVS = R7N8DF4OVS(oooOOo, i >= 21 ? new OooOo00(z, z2) : new C1303OooOO0o(22));
                if (z && R7N8DF4OVS.isEmpty() && 21 <= i && i <= 23) {
                    R7N8DF4OVS = R7N8DF4OVS(oooOOo, new C1303OooOO0o(22));
                    if (!R7N8DF4OVS.isEmpty()) {
                        OooO.R7N8DF4OVS(TAG, "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((OooO0o) R7N8DF4OVS.get(0)).HISPj7KHQ7);
                    }
                }
                HISPj7KHQ7(str, R7N8DF4OVS);
                ImmutableList copyOf = ImmutableList.copyOf(R7N8DF4OVS);
                hashMap.put(oooOOo, copyOf);
                return copyOf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:459:0x0723, code lost:
        r0 = r0.eyd3OXAZgV;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ee, code lost:
        r9 = r7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0314  */
    /* JADX WARNING: Removed duplicated region for block: B:412:0x066e  */
    /* JADX WARNING: Removed duplicated region for block: B:413:0x0675  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair DxDJysLV5r(androidx.media3.common.Wja3o2vx62 r25) {
        /*
            r0 = r25
            java.lang.String r1 = "05"
            java.lang.String r2 = "04"
            java.lang.String r3 = "03"
            java.lang.String r4 = "02"
            java.lang.String r5 = "01"
            r6 = 16
            r13 = 8
            r16 = 5
            r7 = 3
            r8 = 1
            r15 = 4
            java.lang.String r10 = r0.OooO00o
            r17 = 0
            if (r10 != 0) goto L_0x001c
            return r17
        L_0x001c:
            java.lang.String r14 = "\\."
            java.lang.String[] r10 = r10.split(r14)
            java.lang.String r14 = "video/dolby-vision"
            java.lang.String r12 = r0.OooO0o0
            boolean r12 = r14.equals(r12)
            r14 = 1024(0x400, float:1.435E-42)
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 4096(0x1000, float:5.74E-42)
            r20 = 512(0x200, float:7.175E-43)
            r21 = 256(0x100, float:3.59E-43)
            r22 = 128(0x80, float:1.794E-43)
            r23 = 64
            r24 = 32
            java.lang.String r11 = "MediaCodecUtil"
            java.lang.String r9 = r0.OooO00o
            if (r12 == 0) goto L_0x0224
            int r0 = r10.length
            java.lang.String r12 = "Ignoring malformed Dolby Vision codec string: "
            if (r0 >= r7) goto L_0x004a
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r12, r9, r11)
            goto L_0x0223
        L_0x004a:
            java.util.regex.Pattern r0 = PROFILE_PATTERN
            r7 = r10[r8]
            java.util.regex.Matcher r0 = r0.matcher(r7)
            boolean r7 = r0.matches()
            if (r7 != 0) goto L_0x005d
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r12, r9, r11)
            goto L_0x0223
        L_0x005d:
            java.lang.String r0 = r0.group(r8)
            if (r0 != 0) goto L_0x0068
        L_0x0063:
            r9 = r17
        L_0x0065:
            r7 = 2
            goto L_0x0124
        L_0x0068:
            int r7 = r0.hashCode()
            switch(r7) {
                case 1536: goto L_0x00db;
                case 1537: goto L_0x00d2;
                case 1538: goto L_0x00c9;
                case 1539: goto L_0x00c0;
                case 1540: goto L_0x00b7;
                case 1541: goto L_0x00ad;
                case 1542: goto L_0x00a2;
                case 1543: goto L_0x0097;
                case 1544: goto L_0x008c;
                case 1545: goto L_0x007f;
                case 1567: goto L_0x0072;
                default: goto L_0x006f;
            }
        L_0x006f:
            r7 = -1
            goto L_0x00e5
        L_0x0072:
            java.lang.String r7 = "10"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x007b
            goto L_0x006f
        L_0x007b:
            r7 = 10
            goto L_0x00e5
        L_0x007f:
            java.lang.String r7 = "09"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x0088
            goto L_0x006f
        L_0x0088:
            r7 = 9
            goto L_0x00e5
        L_0x008c:
            java.lang.String r7 = "08"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x0095
            goto L_0x006f
        L_0x0095:
            r7 = r13
            goto L_0x00e5
        L_0x0097:
            java.lang.String r7 = "07"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x00a0
            goto L_0x006f
        L_0x00a0:
            r7 = 7
            goto L_0x00e5
        L_0x00a2:
            java.lang.String r7 = "06"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x00ab
            goto L_0x006f
        L_0x00ab:
            r7 = 6
            goto L_0x00e5
        L_0x00ad:
            boolean r7 = r0.equals(r1)
            if (r7 != 0) goto L_0x00b4
            goto L_0x006f
        L_0x00b4:
            r7 = r16
            goto L_0x00e5
        L_0x00b7:
            boolean r7 = r0.equals(r2)
            if (r7 != 0) goto L_0x00be
            goto L_0x006f
        L_0x00be:
            r7 = r15
            goto L_0x00e5
        L_0x00c0:
            boolean r7 = r0.equals(r3)
            if (r7 != 0) goto L_0x00c7
            goto L_0x006f
        L_0x00c7:
            r7 = 3
            goto L_0x00e5
        L_0x00c9:
            boolean r7 = r0.equals(r4)
            if (r7 != 0) goto L_0x00d0
            goto L_0x006f
        L_0x00d0:
            r7 = 2
            goto L_0x00e5
        L_0x00d2:
            boolean r7 = r0.equals(r5)
            if (r7 != 0) goto L_0x00d9
            goto L_0x006f
        L_0x00d9:
            r7 = r8
            goto L_0x00e5
        L_0x00db:
            java.lang.String r7 = "00"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x00e4
            goto L_0x006f
        L_0x00e4:
            r7 = 0
        L_0x00e5:
            switch(r7) {
                case 0: goto L_0x011f;
                case 1: goto L_0x0119;
                case 2: goto L_0x0114;
                case 3: goto L_0x010f;
                case 4: goto L_0x010a;
                case 5: goto L_0x0105;
                case 6: goto L_0x0100;
                case 7: goto L_0x00fb;
                case 8: goto L_0x00f6;
                case 9: goto L_0x00f1;
                case 10: goto L_0x00ea;
                default: goto L_0x00e8;
            }
        L_0x00e8:
            goto L_0x0063
        L_0x00ea:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)
        L_0x00ee:
            r9 = r7
            goto L_0x0065
        L_0x00f1:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r20)
            goto L_0x00ee
        L_0x00f6:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r21)
            goto L_0x00ee
        L_0x00fb:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r22)
            goto L_0x00ee
        L_0x0100:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)
            goto L_0x00ee
        L_0x0105:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r24)
            goto L_0x00ee
        L_0x010a:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            goto L_0x00ee
        L_0x010f:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            goto L_0x00ee
        L_0x0114:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r15)
            goto L_0x00ee
        L_0x0119:
            r7 = 2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            goto L_0x0124
        L_0x011f:
            r7 = 2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
        L_0x0124:
            if (r9 != 0) goto L_0x012d
            java.lang.String r1 = "Unknown Dolby Vision profile string: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r1, r0, r11)
            goto L_0x0223
        L_0x012d:
            r0 = r10[r7]
            if (r0 != 0) goto L_0x0135
        L_0x0131:
            r1 = r17
            goto L_0x0214
        L_0x0135:
            int r7 = r0.hashCode()
            switch(r7) {
                case 1537: goto L_0x01c5;
                case 1538: goto L_0x01bb;
                case 1539: goto L_0x01b2;
                case 1540: goto L_0x01a9;
                case 1541: goto L_0x01a0;
                case 1542: goto L_0x0194;
                case 1543: goto L_0x0189;
                case 1544: goto L_0x017e;
                case 1545: goto L_0x0173;
                case 1567: goto L_0x0166;
                case 1568: goto L_0x0159;
                case 1569: goto L_0x014c;
                case 1570: goto L_0x013f;
                default: goto L_0x013c;
            }
        L_0x013c:
            r10 = -1
            goto L_0x01ce
        L_0x013f:
            java.lang.String r1 = "13"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0148
            goto L_0x013c
        L_0x0148:
            r10 = 12
            goto L_0x01ce
        L_0x014c:
            java.lang.String r1 = "12"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0155
            goto L_0x013c
        L_0x0155:
            r10 = 11
            goto L_0x01ce
        L_0x0159:
            java.lang.String r1 = "11"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0162
            goto L_0x013c
        L_0x0162:
            r10 = 10
            goto L_0x01ce
        L_0x0166:
            java.lang.String r1 = "10"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x016f
            goto L_0x013c
        L_0x016f:
            r10 = 9
            goto L_0x01ce
        L_0x0173:
            java.lang.String r1 = "09"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x017c
            goto L_0x013c
        L_0x017c:
            r10 = r13
            goto L_0x01ce
        L_0x017e:
            java.lang.String r1 = "08"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0187
            goto L_0x013c
        L_0x0187:
            r10 = 7
            goto L_0x01ce
        L_0x0189:
            java.lang.String r1 = "07"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0192
            goto L_0x013c
        L_0x0192:
            r10 = 6
            goto L_0x01ce
        L_0x0194:
            java.lang.String r1 = "06"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x019d
            goto L_0x013c
        L_0x019d:
            r10 = r16
            goto L_0x01ce
        L_0x01a0:
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x01a7
            goto L_0x013c
        L_0x01a7:
            r10 = r15
            goto L_0x01ce
        L_0x01a9:
            boolean r1 = r0.equals(r2)
            if (r1 != 0) goto L_0x01b0
            goto L_0x013c
        L_0x01b0:
            r10 = 3
            goto L_0x01ce
        L_0x01b2:
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto L_0x01b9
            goto L_0x013c
        L_0x01b9:
            r10 = 2
            goto L_0x01ce
        L_0x01bb:
            boolean r1 = r0.equals(r4)
            if (r1 != 0) goto L_0x01c3
            goto L_0x013c
        L_0x01c3:
            r10 = r8
            goto L_0x01ce
        L_0x01c5:
            boolean r1 = r0.equals(r5)
            if (r1 != 0) goto L_0x01cd
            goto L_0x013c
        L_0x01cd:
            r10 = 0
        L_0x01ce:
            switch(r10) {
                case 0: goto L_0x0210;
                case 1: goto L_0x020a;
                case 2: goto L_0x0205;
                case 3: goto L_0x0200;
                case 4: goto L_0x01fb;
                case 5: goto L_0x01f6;
                case 6: goto L_0x01f1;
                case 7: goto L_0x01ec;
                case 8: goto L_0x01e7;
                case 9: goto L_0x01e2;
                case 10: goto L_0x01dd;
                case 11: goto L_0x01d8;
                case 12: goto L_0x01d3;
                default: goto L_0x01d1;
            }
        L_0x01d1:
            goto L_0x0131
        L_0x01d3:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
            goto L_0x0214
        L_0x01d8:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            goto L_0x0214
        L_0x01dd:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            goto L_0x0214
        L_0x01e2:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r20)
            goto L_0x0214
        L_0x01e7:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r21)
            goto L_0x0214
        L_0x01ec:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)
            goto L_0x0214
        L_0x01f1:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r23)
            goto L_0x0214
        L_0x01f6:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r24)
            goto L_0x0214
        L_0x01fb:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            goto L_0x0214
        L_0x0200:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            goto L_0x0214
        L_0x0205:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            goto L_0x0214
        L_0x020a:
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0214
        L_0x0210:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
        L_0x0214:
            if (r1 != 0) goto L_0x021c
            java.lang.String r1 = "Unknown Dolby Vision level string: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r1, r0, r11)
            goto L_0x0223
        L_0x021c:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r9, r1)
            r17 = r0
        L_0x0223:
            return r17
        L_0x0224:
            r1 = 0
            r2 = r10[r1]
            r2.getClass()
            r1 = 65536(0x10000, float:9.18355E-41)
            r3 = 8192(0x2000, float:1.14794E-41)
            int r4 = r2.hashCode()
            switch(r4) {
                case 3004662: goto L_0x027a;
                case 3006243: goto L_0x026f;
                case 3006244: goto L_0x0264;
                case 3199032: goto L_0x0259;
                case 3214780: goto L_0x024e;
                case 3356560: goto L_0x0242;
                case 3624515: goto L_0x0237;
                default: goto L_0x0235;
            }
        L_0x0235:
            r2 = -1
            goto L_0x0284
        L_0x0237:
            java.lang.String r4 = "vp09"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0240
            goto L_0x0235
        L_0x0240:
            r2 = 6
            goto L_0x0284
        L_0x0242:
            java.lang.String r4 = "mp4a"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x024b
            goto L_0x0235
        L_0x024b:
            r2 = r16
            goto L_0x0284
        L_0x024e:
            java.lang.String r4 = "hvc1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0257
            goto L_0x0235
        L_0x0257:
            r2 = r15
            goto L_0x0284
        L_0x0259:
            java.lang.String r4 = "hev1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0262
            goto L_0x0235
        L_0x0262:
            r2 = 3
            goto L_0x0284
        L_0x0264:
            java.lang.String r4 = "avc2"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x026d
            goto L_0x0235
        L_0x026d:
            r2 = 2
            goto L_0x0284
        L_0x026f:
            java.lang.String r4 = "avc1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0278
            goto L_0x0235
        L_0x0278:
            r2 = r8
            goto L_0x0284
        L_0x027a:
            java.lang.String r4 = "av01"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0283
            goto L_0x0235
        L_0x0283:
            r2 = 0
        L_0x0284:
            switch(r2) {
                case 0: goto L_0x06d9;
                case 1: goto L_0x05fb;
                case 2: goto L_0x05fb;
                case 3: goto L_0x0394;
                case 4: goto L_0x0394;
                case 5: goto L_0x0328;
                case 6: goto L_0x0288;
                default: goto L_0x0287;
            }
        L_0x0287:
            return r17
        L_0x0288:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed VP9 codec string: "
            r2 = 3
            if (r0 >= r2) goto L_0x0293
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r1, r9, r11)
            goto L_0x0327
        L_0x0293:
            r0 = r10[r8]     // Catch:{ NumberFormatException -> 0x0324 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0324 }
            r2 = 2
            r4 = r10[r2]     // Catch:{ NumberFormatException -> 0x0324 }
            int r1 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x0324 }
            if (r0 == 0) goto L_0x02b2
            if (r0 == r8) goto L_0x02b0
            if (r0 == r2) goto L_0x02ae
            r2 = 3
            if (r0 == r2) goto L_0x02ac
            r2 = -1
        L_0x02aa:
            r4 = -1
            goto L_0x02b4
        L_0x02ac:
            r2 = r13
            goto L_0x02aa
        L_0x02ae:
            r2 = r15
            goto L_0x02aa
        L_0x02b0:
            r2 = 2
            goto L_0x02aa
        L_0x02b2:
            r2 = r8
            goto L_0x02aa
        L_0x02b4:
            if (r2 != r4) goto L_0x02bd
            java.lang.String r1 = "Unknown VP9 profile: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r0, r1, r11)
            goto L_0x0327
        L_0x02bd:
            r0 = 10
            if (r1 == r0) goto L_0x030a
            r4 = 11
            if (r1 == r4) goto L_0x0307
            r0 = 20
            if (r1 == r0) goto L_0x0305
            r0 = 21
            if (r1 == r0) goto L_0x0303
            r0 = 30
            if (r1 == r0) goto L_0x02ec
            r0 = 31
            if (r1 == r0) goto L_0x0300
            r0 = 40
            if (r1 == r0) goto L_0x02fd
            r0 = 41
            if (r1 == r0) goto L_0x02fa
            r0 = 50
            if (r1 == r0) goto L_0x02f7
            r0 = 51
            if (r1 == r0) goto L_0x02f4
            switch(r1) {
                case 60: goto L_0x02f1;
                case 61: goto L_0x02ee;
                case 62: goto L_0x02eb;
                default: goto L_0x02e8;
            }
        L_0x02e8:
            r0 = -1
            r6 = -1
            goto L_0x030c
        L_0x02eb:
            r6 = r3
        L_0x02ec:
            r0 = -1
            goto L_0x030c
        L_0x02ee:
            r6 = r19
            goto L_0x02ec
        L_0x02f1:
            r6 = r18
            goto L_0x02ec
        L_0x02f4:
            r6 = r20
            goto L_0x02ec
        L_0x02f7:
            r6 = r21
            goto L_0x02ec
        L_0x02fa:
            r6 = r22
            goto L_0x02ec
        L_0x02fd:
            r6 = r23
            goto L_0x02ec
        L_0x0300:
            r6 = r24
            goto L_0x02ec
        L_0x0303:
            r6 = r13
            goto L_0x02ec
        L_0x0305:
            r6 = r15
            goto L_0x02ec
        L_0x0307:
            r0 = -1
            r6 = 2
            goto L_0x030c
        L_0x030a:
            r6 = r8
            goto L_0x02ec
        L_0x030c:
            if (r6 != r0) goto L_0x0314
            java.lang.String r0 = "Unknown VP9 level: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r1, r0, r11)
            goto L_0x0327
        L_0x0314:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.<init>(r1, r2)
            r17 = r0
            goto L_0x0327
        L_0x0324:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r1, r9, r11)
        L_0x0327:
            return r17
        L_0x0328:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed MP4A codec string: "
            r2 = 3
            if (r0 == r2) goto L_0x0333
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r1, r9, r11)
            goto L_0x0393
        L_0x0333:
            r0 = r10[r8]     // Catch:{ NumberFormatException -> 0x0390 }
            int r0 = java.lang.Integer.parseInt(r0, r6)     // Catch:{ NumberFormatException -> 0x0390 }
            java.lang.String r0 = oOOO0O0O.o00O000.C1886Oooo00O.Wja3o2vx62(r0)     // Catch:{ NumberFormatException -> 0x0390 }
            java.lang.String r2 = "audio/mp4a-latm"
            boolean r0 = r2.equals(r0)     // Catch:{ NumberFormatException -> 0x0390 }
            if (r0 == 0) goto L_0x0393
            r0 = 2
            r2 = r10[r0]     // Catch:{ NumberFormatException -> 0x0390 }
            int r0 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x0390 }
            r2 = 17
            if (r0 == r2) goto L_0x036f
            r5 = 20
            if (r0 == r5) goto L_0x037b
            r2 = 23
            if (r0 == r2) goto L_0x036f
            r2 = 29
            if (r0 == r2) goto L_0x036f
            r2 = 39
            if (r0 == r2) goto L_0x036f
            r2 = 42
            if (r0 == r2) goto L_0x036f
            switch(r0) {
                case 1: goto L_0x0379;
                case 2: goto L_0x0376;
                case 3: goto L_0x0373;
                case 4: goto L_0x0371;
                case 5: goto L_0x036d;
                case 6: goto L_0x036a;
                default: goto L_0x0367;
            }     // Catch:{ NumberFormatException -> 0x0390 }
        L_0x0367:
            r0 = -1
            r2 = -1
            goto L_0x037d
        L_0x036a:
            r0 = -1
            r2 = 6
            goto L_0x037d
        L_0x036d:
            r2 = r16
        L_0x036f:
            r0 = -1
            goto L_0x037d
        L_0x0371:
            r2 = r15
            goto L_0x036f
        L_0x0373:
            r0 = -1
            r2 = 3
            goto L_0x037d
        L_0x0376:
            r0 = -1
            r2 = 2
            goto L_0x037d
        L_0x0379:
            r2 = r8
            goto L_0x036f
        L_0x037b:
            r2 = r5
            goto L_0x036f
        L_0x037d:
            if (r2 == r0) goto L_0x0393
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x0390 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x0390 }
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x0390 }
            r0.<init>(r2, r3)     // Catch:{ NumberFormatException -> 0x0390 }
            r17 = r0
            goto L_0x0393
        L_0x0390:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r1, r9, r11)
        L_0x0393:
            return r17
        L_0x0394:
            r4 = 11
            r5 = 20
            int r2 = r10.length
            java.lang.String r7 = "Ignoring malformed HEVC codec string: "
            if (r2 >= r15) goto L_0x03a2
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r7, r9, r11)
            goto L_0x05fa
        L_0x03a2:
            java.util.regex.Pattern r2 = PROFILE_PATTERN
            r12 = r10[r8]
            java.util.regex.Matcher r2 = r2.matcher(r12)
            boolean r12 = r2.matches()
            if (r12 != 0) goto L_0x03b5
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r7, r9, r11)
            goto L_0x05fa
        L_0x03b5:
            java.lang.String r2 = r2.group(r8)
            java.lang.String r7 = "1"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L_0x03c4
            r0 = r8
        L_0x03c2:
            r2 = 3
            goto L_0x03da
        L_0x03c4:
            java.lang.String r7 = "2"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L_0x05f5
            oOOO0O0O.o00O000.OooO0OO r0 = r0.OooOOo
            if (r0 == 0) goto L_0x03d8
            int r0 = r0.eyd3OXAZgV
            r2 = 6
            if (r0 != r2) goto L_0x03d8
            r0 = r19
            goto L_0x03c2
        L_0x03d8:
            r0 = 2
            goto L_0x03c2
        L_0x03da:
            r7 = r10[r2]
            if (r7 != 0) goto L_0x03e2
        L_0x03de:
            r1 = r17
            goto L_0x05e1
        L_0x03e2:
            int r2 = r7.hashCode()
            switch(r2) {
                case 70821: goto L_0x052f;
                case 70914: goto L_0x0523;
                case 70917: goto L_0x0517;
                case 71007: goto L_0x050b;
                case 71010: goto L_0x04ff;
                case 74665: goto L_0x04f2;
                case 74758: goto L_0x04e6;
                case 74761: goto L_0x04da;
                case 74851: goto L_0x04cd;
                case 74854: goto L_0x04bf;
                case 2193639: goto L_0x04b1;
                case 2193642: goto L_0x04a4;
                case 2193732: goto L_0x0496;
                case 2193735: goto L_0x0488;
                case 2193738: goto L_0x047a;
                case 2193825: goto L_0x046c;
                case 2193828: goto L_0x0460;
                case 2193831: goto L_0x0453;
                case 2312803: goto L_0x0446;
                case 2312806: goto L_0x0439;
                case 2312896: goto L_0x042d;
                case 2312899: goto L_0x0420;
                case 2312902: goto L_0x0413;
                case 2312989: goto L_0x0406;
                case 2312992: goto L_0x03f9;
                case 2312995: goto L_0x03ec;
                default: goto L_0x03e9;
            }
        L_0x03e9:
            r9 = -1
            goto L_0x053a
        L_0x03ec:
            java.lang.String r2 = "L186"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x03f5
            goto L_0x03e9
        L_0x03f5:
            r9 = 25
            goto L_0x053a
        L_0x03f9:
            java.lang.String r2 = "L183"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0402
            goto L_0x03e9
        L_0x0402:
            r9 = 24
            goto L_0x053a
        L_0x0406:
            java.lang.String r2 = "L180"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x040f
            goto L_0x03e9
        L_0x040f:
            r9 = 23
            goto L_0x053a
        L_0x0413:
            java.lang.String r2 = "L156"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x041c
            goto L_0x03e9
        L_0x041c:
            r9 = 22
            goto L_0x053a
        L_0x0420:
            java.lang.String r2 = "L153"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0429
            goto L_0x03e9
        L_0x0429:
            r9 = 21
            goto L_0x053a
        L_0x042d:
            java.lang.String r2 = "L150"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0436
            goto L_0x03e9
        L_0x0436:
            r9 = r5
            goto L_0x053a
        L_0x0439:
            java.lang.String r2 = "L123"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0442
            goto L_0x03e9
        L_0x0442:
            r9 = 19
            goto L_0x053a
        L_0x0446:
            java.lang.String r2 = "L120"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x044f
            goto L_0x03e9
        L_0x044f:
            r9 = 18
            goto L_0x053a
        L_0x0453:
            java.lang.String r2 = "H186"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x045c
            goto L_0x03e9
        L_0x045c:
            r9 = 17
            goto L_0x053a
        L_0x0460:
            java.lang.String r2 = "H183"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0469
            goto L_0x03e9
        L_0x0469:
            r9 = r6
            goto L_0x053a
        L_0x046c:
            java.lang.String r2 = "H180"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0476
            goto L_0x03e9
        L_0x0476:
            r9 = 15
            goto L_0x053a
        L_0x047a:
            java.lang.String r2 = "H156"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0484
            goto L_0x03e9
        L_0x0484:
            r9 = 14
            goto L_0x053a
        L_0x0488:
            java.lang.String r2 = "H153"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0492
            goto L_0x03e9
        L_0x0492:
            r9 = 13
            goto L_0x053a
        L_0x0496:
            java.lang.String r2 = "H150"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04a0
            goto L_0x03e9
        L_0x04a0:
            r9 = 12
            goto L_0x053a
        L_0x04a4:
            java.lang.String r2 = "H123"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04ae
            goto L_0x03e9
        L_0x04ae:
            r9 = r4
            goto L_0x053a
        L_0x04b1:
            java.lang.String r2 = "H120"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04bb
            goto L_0x03e9
        L_0x04bb:
            r9 = 10
            goto L_0x053a
        L_0x04bf:
            java.lang.String r2 = "L93"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04c9
            goto L_0x03e9
        L_0x04c9:
            r9 = 9
            goto L_0x053a
        L_0x04cd:
            java.lang.String r2 = "L90"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04d7
            goto L_0x03e9
        L_0x04d7:
            r9 = r13
            goto L_0x053a
        L_0x04da:
            java.lang.String r2 = "L63"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04e4
            goto L_0x03e9
        L_0x04e4:
            r9 = 7
            goto L_0x053a
        L_0x04e6:
            java.lang.String r2 = "L60"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04f0
            goto L_0x03e9
        L_0x04f0:
            r9 = 6
            goto L_0x053a
        L_0x04f2:
            java.lang.String r2 = "L30"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x04fc
            goto L_0x03e9
        L_0x04fc:
            r9 = r16
            goto L_0x053a
        L_0x04ff:
            java.lang.String r2 = "H93"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0509
            goto L_0x03e9
        L_0x0509:
            r9 = r15
            goto L_0x053a
        L_0x050b:
            java.lang.String r2 = "H90"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0515
            goto L_0x03e9
        L_0x0515:
            r9 = 3
            goto L_0x053a
        L_0x0517:
            java.lang.String r2 = "H63"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0521
            goto L_0x03e9
        L_0x0521:
            r9 = 2
            goto L_0x053a
        L_0x0523:
            java.lang.String r2 = "H60"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x052d
            goto L_0x03e9
        L_0x052d:
            r9 = r8
            goto L_0x053a
        L_0x052f:
            java.lang.String r2 = "H30"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0539
            goto L_0x03e9
        L_0x0539:
            r9 = 0
        L_0x053a:
            switch(r9) {
                case 0: goto L_0x05dc;
                case 1: goto L_0x05d7;
                case 2: goto L_0x05d2;
                case 3: goto L_0x05cd;
                case 4: goto L_0x05c8;
                case 5: goto L_0x05c3;
                case 6: goto L_0x05be;
                case 7: goto L_0x05b9;
                case 8: goto L_0x05b4;
                case 9: goto L_0x05af;
                case 10: goto L_0x05aa;
                case 11: goto L_0x05a5;
                case 12: goto L_0x059d;
                case 13: goto L_0x0596;
                case 14: goto L_0x058f;
                case 15: goto L_0x0588;
                case 16: goto L_0x0581;
                case 17: goto L_0x0579;
                case 18: goto L_0x0573;
                case 19: goto L_0x056d;
                case 20: goto L_0x0565;
                case 21: goto L_0x055f;
                case 22: goto L_0x0557;
                case 23: goto L_0x054f;
                case 24: goto L_0x0547;
                case 25: goto L_0x053f;
                default: goto L_0x053d;
            }
        L_0x053d:
            goto L_0x03de
        L_0x053f:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x0547:
            r1 = 4194304(0x400000, float:5.877472E-39)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x054f:
            r1 = 1048576(0x100000, float:1.469368E-39)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x0557:
            r1 = 262144(0x40000, float:3.67342E-40)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x055f:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x0565:
            r2 = 16384(0x4000, float:2.2959E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x05e1
        L_0x056d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
            goto L_0x05e1
        L_0x0573:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            goto L_0x05e1
        L_0x0579:
            r1 = 33554432(0x2000000, float:9.403955E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x0581:
            r1 = 8388608(0x800000, float:1.17549435E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x0588:
            r1 = 2097152(0x200000, float:2.938736E-39)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x058f:
            r1 = 524288(0x80000, float:7.34684E-40)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x0596:
            r1 = 131072(0x20000, float:1.83671E-40)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x05e1
        L_0x059d:
            r4 = 32768(0x8000, float:4.5918E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            goto L_0x05e1
        L_0x05a5:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            goto L_0x05e1
        L_0x05aa:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            goto L_0x05e1
        L_0x05af:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r21)
            goto L_0x05e1
        L_0x05b4:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r23)
            goto L_0x05e1
        L_0x05b9:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            goto L_0x05e1
        L_0x05be:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            goto L_0x05e1
        L_0x05c3:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            goto L_0x05e1
        L_0x05c8:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r20)
            goto L_0x05e1
        L_0x05cd:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)
            goto L_0x05e1
        L_0x05d2:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r24)
            goto L_0x05e1
        L_0x05d7:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            goto L_0x05e1
        L_0x05dc:
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x05e1:
            if (r1 != 0) goto L_0x05e9
            java.lang.String r0 = "Unknown HEVC level string: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r0, r7, r11)
            goto L_0x05fa
        L_0x05e9:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0, r1)
            r17 = r2
            goto L_0x05fa
        L_0x05f5:
            java.lang.String r0 = "Unknown HEVC profile string: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r0, r2, r11)
        L_0x05fa:
            return r17
        L_0x05fb:
            r2 = 16384(0x4000, float:2.2959E-41)
            r4 = 32768(0x8000, float:4.5918E-41)
            int r0 = r10.length
            java.lang.String r5 = "Ignoring malformed AVC codec string: "
            r7 = 2
            if (r0 >= r7) goto L_0x060b
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r5, r9, r11)
            goto L_0x06d8
        L_0x060b:
            r0 = r10[r8]     // Catch:{ NumberFormatException -> 0x06d5 }
            int r0 = r0.length()     // Catch:{ NumberFormatException -> 0x06d5 }
            r12 = 6
            if (r0 != r12) goto L_0x062a
            r0 = r10[r8]     // Catch:{ NumberFormatException -> 0x06d5 }
            r12 = 0
            java.lang.String r0 = r0.substring(r12, r7)     // Catch:{ NumberFormatException -> 0x06d5 }
            int r0 = java.lang.Integer.parseInt(r0, r6)     // Catch:{ NumberFormatException -> 0x06d5 }
            r7 = r10[r8]     // Catch:{ NumberFormatException -> 0x06d5 }
            java.lang.String r7 = r7.substring(r15)     // Catch:{ NumberFormatException -> 0x06d5 }
            int r5 = java.lang.Integer.parseInt(r7, r6)     // Catch:{ NumberFormatException -> 0x06d5 }
            goto L_0x063b
        L_0x062a:
            int r0 = r10.length     // Catch:{ NumberFormatException -> 0x06d5 }
            r7 = 3
            if (r0 < r7) goto L_0x06c5
            r0 = r10[r8]     // Catch:{ NumberFormatException -> 0x06d5 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x06d5 }
            r7 = 2
            r10 = r10[r7]     // Catch:{ NumberFormatException -> 0x06d5 }
            int r5 = java.lang.Integer.parseInt(r10)     // Catch:{ NumberFormatException -> 0x06d5 }
        L_0x063b:
            r7 = 66
            if (r0 == r7) goto L_0x066a
            r7 = 77
            if (r0 == r7) goto L_0x0667
            r7 = 88
            if (r0 == r7) goto L_0x0665
            r7 = 100
            if (r0 == r7) goto L_0x0663
            r7 = 110(0x6e, float:1.54E-43)
            if (r0 == r7) goto L_0x0661
            r7 = 122(0x7a, float:1.71E-43)
            if (r0 == r7) goto L_0x065e
            r7 = 244(0xf4, float:3.42E-43)
            if (r0 == r7) goto L_0x065a
            r7 = -1
            r9 = -1
            goto L_0x066c
        L_0x065a:
            r9 = r23
        L_0x065c:
            r7 = -1
            goto L_0x066c
        L_0x065e:
            r9 = r24
            goto L_0x065c
        L_0x0661:
            r9 = r6
            goto L_0x065c
        L_0x0663:
            r9 = r13
            goto L_0x065c
        L_0x0665:
            r9 = r15
            goto L_0x065c
        L_0x0667:
            r7 = -1
            r9 = 2
            goto L_0x066c
        L_0x066a:
            r9 = r8
            goto L_0x065c
        L_0x066c:
            if (r9 != r7) goto L_0x0675
            java.lang.String r1 = "Unknown AVC profile: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r0, r1, r11)
            goto L_0x06d8
        L_0x0675:
            switch(r5) {
                case 10: goto L_0x06ab;
                case 11: goto L_0x06a9;
                case 12: goto L_0x06a7;
                case 13: goto L_0x0688;
                default: goto L_0x0678;
            }
        L_0x0678:
            switch(r5) {
                case 20: goto L_0x06a4;
                case 21: goto L_0x06a1;
                case 22: goto L_0x069e;
                default: goto L_0x067b;
            }
        L_0x067b:
            switch(r5) {
                case 30: goto L_0x069b;
                case 31: goto L_0x0698;
                case 32: goto L_0x0696;
                default: goto L_0x067e;
            }
        L_0x067e:
            switch(r5) {
                case 40: goto L_0x0693;
                case 41: goto L_0x0690;
                case 42: goto L_0x068e;
                default: goto L_0x0681;
            }
        L_0x0681:
            switch(r5) {
                case 50: goto L_0x068c;
                case 51: goto L_0x068a;
                case 52: goto L_0x0687;
                default: goto L_0x0684;
            }
        L_0x0684:
            r0 = -1
            r6 = -1
            goto L_0x06ad
        L_0x0687:
            r6 = r1
        L_0x0688:
            r0 = -1
            goto L_0x06ad
        L_0x068a:
            r6 = r4
            goto L_0x0688
        L_0x068c:
            r6 = r2
            goto L_0x0688
        L_0x068e:
            r6 = r3
            goto L_0x0688
        L_0x0690:
            r6 = r19
            goto L_0x0688
        L_0x0693:
            r6 = r18
            goto L_0x0688
        L_0x0696:
            r6 = r14
            goto L_0x0688
        L_0x0698:
            r6 = r20
            goto L_0x0688
        L_0x069b:
            r6 = r21
            goto L_0x0688
        L_0x069e:
            r6 = r22
            goto L_0x0688
        L_0x06a1:
            r6 = r23
            goto L_0x0688
        L_0x06a4:
            r6 = r24
            goto L_0x0688
        L_0x06a7:
            r6 = r13
            goto L_0x0688
        L_0x06a9:
            r6 = r15
            goto L_0x0688
        L_0x06ab:
            r6 = r8
            goto L_0x0688
        L_0x06ad:
            if (r6 != r0) goto L_0x06b5
            java.lang.String r0 = "Unknown AVC level: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r5, r0, r11)
            goto L_0x06d8
        L_0x06b5:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.<init>(r1, r2)
            r17 = r0
            goto L_0x06d8
        L_0x06c5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x06d5 }
            r0.<init>(r5)     // Catch:{ NumberFormatException -> 0x06d5 }
            r0.append(r9)     // Catch:{ NumberFormatException -> 0x06d5 }
            java.lang.String r0 = r0.toString()     // Catch:{ NumberFormatException -> 0x06d5 }
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r11, r0)     // Catch:{ NumberFormatException -> 0x06d5 }
            goto L_0x06d8
        L_0x06d5:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r5, r9, r11)
        L_0x06d8:
            return r17
        L_0x06d9:
            r2 = 16384(0x4000, float:2.2959E-41)
            r4 = 32768(0x8000, float:4.5918E-41)
            int r5 = r10.length
            java.lang.String r7 = "Ignoring malformed AV1 codec string: "
            if (r5 >= r15) goto L_0x06e8
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r7, r9, r11)
            goto L_0x0793
        L_0x06e8:
            r5 = r10[r8]     // Catch:{ NumberFormatException -> 0x0790 }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x0790 }
            r12 = 2
            r1 = r10[r12]     // Catch:{ NumberFormatException -> 0x0790 }
            r2 = 0
            java.lang.String r1 = r1.substring(r2, r12)     // Catch:{ NumberFormatException -> 0x0790 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0790 }
            r2 = 3
            r2 = r10[r2]     // Catch:{ NumberFormatException -> 0x0790 }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x0790 }
            if (r5 == 0) goto L_0x070a
            java.lang.String r0 = "Unknown AV1 profile: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r5, r0, r11)
            goto L_0x0793
        L_0x070a:
            if (r2 == r13) goto L_0x0717
            r5 = 10
            if (r2 == r5) goto L_0x0717
            java.lang.String r0 = "Unknown AV1 bit depth: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r2, r0, r11)
            goto L_0x0793
        L_0x0717:
            if (r2 != r13) goto L_0x071b
            r7 = r8
            goto L_0x072f
        L_0x071b:
            oOOO0O0O.o00O000.OooO0OO r0 = r0.OooOOo
            if (r0 == 0) goto L_0x072e
            byte[] r2 = r0.DxDJysLV5r
            if (r2 != 0) goto L_0x072b
            int r0 = r0.eyd3OXAZgV
            r2 = 7
            if (r0 == r2) goto L_0x072b
            r2 = 6
            if (r0 != r2) goto L_0x072e
        L_0x072b:
            r7 = r19
            goto L_0x072f
        L_0x072e:
            r7 = r12
        L_0x072f:
            switch(r1) {
                case 0: goto L_0x0776;
                case 1: goto L_0x0774;
                case 2: goto L_0x0772;
                case 3: goto L_0x0770;
                case 4: goto L_0x0738;
                case 5: goto L_0x076d;
                case 6: goto L_0x076a;
                case 7: goto L_0x0767;
                case 8: goto L_0x0764;
                case 9: goto L_0x0761;
                case 10: goto L_0x075f;
                case 11: goto L_0x075c;
                case 12: goto L_0x0759;
                case 13: goto L_0x0757;
                case 14: goto L_0x0753;
                case 15: goto L_0x0751;
                case 16: goto L_0x074d;
                case 17: goto L_0x074a;
                case 18: goto L_0x0747;
                case 19: goto L_0x0744;
                case 20: goto L_0x0741;
                case 21: goto L_0x073e;
                case 22: goto L_0x073b;
                case 23: goto L_0x0736;
                default: goto L_0x0732;
            }
        L_0x0732:
            r0 = -1
            r6 = -1
            goto L_0x0778
        L_0x0736:
            r6 = 8388608(0x800000, float:1.17549435E-38)
        L_0x0738:
            r0 = -1
            goto L_0x0778
        L_0x073b:
            r6 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x0738
        L_0x073e:
            r6 = 2097152(0x200000, float:2.938736E-39)
            goto L_0x0738
        L_0x0741:
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x0738
        L_0x0744:
            r6 = 524288(0x80000, float:7.34684E-40)
            goto L_0x0738
        L_0x0747:
            r6 = 262144(0x40000, float:3.67342E-40)
            goto L_0x0738
        L_0x074a:
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L_0x0738
        L_0x074d:
            r0 = -1
            r6 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0778
        L_0x0751:
            r6 = r4
            goto L_0x0738
        L_0x0753:
            r0 = -1
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0778
        L_0x0757:
            r6 = r3
            goto L_0x0738
        L_0x0759:
            r6 = r19
            goto L_0x0738
        L_0x075c:
            r6 = r18
            goto L_0x0738
        L_0x075f:
            r6 = r14
            goto L_0x0738
        L_0x0761:
            r6 = r20
            goto L_0x0738
        L_0x0764:
            r6 = r21
            goto L_0x0738
        L_0x0767:
            r6 = r22
            goto L_0x0738
        L_0x076a:
            r6 = r23
            goto L_0x0738
        L_0x076d:
            r6 = r24
            goto L_0x0738
        L_0x0770:
            r6 = r13
            goto L_0x0738
        L_0x0772:
            r6 = r15
            goto L_0x0738
        L_0x0774:
            r6 = r12
            goto L_0x0738
        L_0x0776:
            r6 = r8
            goto L_0x0738
        L_0x0778:
            if (r6 != r0) goto L_0x0780
            java.lang.String r0 = "Unknown AV1 level: "
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r1, r0, r11)
            goto L_0x0793
        L_0x0780:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.<init>(r1, r2)
            r17 = r0
            goto L_0x0793
        L_0x0790:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO(r7, r9, r11)
        L_0x0793:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.C2076OooOo0O.DxDJysLV5r(androidx.media3.common.Wja3o2vx62):android.util.Pair");
    }

    public static void HISPj7KHQ7(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (C1919OooOo0o.HISPj7KHQ7 < 26 && C1919OooOo0o.Wja3o2vx62.equals("R9") && arrayList.size() == 1 && ((OooO0o) arrayList.get(0)).HISPj7KHQ7.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(OooO0o.SJowARcXwM("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, (MediaCodecInfo.CodecCapabilities) null, false, true, false, false));
            }
            Collections.sort(arrayList, new C2071OooOOOo(new C1956SJowARcXwM(18), 0));
        }
        int i = C1919OooOo0o.HISPj7KHQ7;
        if (i < 21 && arrayList.size() > 1) {
            String str2 = ((OooO0o) arrayList.get(0)).HISPj7KHQ7;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new C2071OooOOOo(new C1956SJowARcXwM(19), 0));
            }
        }
        if (i < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((OooO0o) arrayList.get(0)).HISPj7KHQ7)) {
            arrayList.add((OooO0o) arrayList.remove(0));
        }
    }

    public static int OooO00o() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i;
        if (maxH264DecodableFrameSize == -1) {
            int i2 = 0;
            List BsUTWEAMAI = BsUTWEAMAI(MimeTypes.VIDEO_H264, false, false);
            OooO0o oooO0o = BsUTWEAMAI.isEmpty() ? null : (OooO0o) BsUTWEAMAI.get(0);
            if (oooO0o != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = oooO0o.DxDJysLV5r;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = codecProfileLevelArr[i2].level;
                    if (i4 != 1 && i4 != 2) {
                        switch (i4) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                break;
                            case 64:
                                i = 202752;
                                break;
                            case 128:
                            case 256:
                                i = 414720;
                                break;
                            case 512:
                                i = 921600;
                                break;
                            case 1024:
                                i = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i = 2097152;
                                break;
                            case 8192:
                                i = 2228224;
                                break;
                            case 16384:
                                i = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case PDFWidget.PDF_CH_FIELD_IS_SORT:
                                i = 35651584;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                    } else {
                        i = 25344;
                    }
                    i3 = Math.max(i, i3);
                    i2++;
                }
                i2 = Math.max(i3, C1919OooOo0o.HISPj7KHQ7 >= 21 ? 345600 : 172800);
            }
            maxH264DecodableFrameSize = i2;
        }
        return maxH264DecodableFrameSize;
    }

    public static boolean OyIbF7L6XB(MediaCodecInfo mediaCodecInfo, String str) {
        if (C1919OooOo0o.HISPj7KHQ7 >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (MimeTypes.BASE_TYPE_AUDIO.equals(C1886Oooo00O.DxDJysLV5r(str))) {
            return true;
        }
        String eyd3OXAZgV = C5362HISPj7KHQ7.eyd3OXAZgV(mediaCodecInfo.getName());
        if (eyd3OXAZgV.startsWith("arc.")) {
            return false;
        }
        if (eyd3OXAZgV.startsWith("omx.google.") || eyd3OXAZgV.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((!eyd3OXAZgV.startsWith("omx.sec.") || !eyd3OXAZgV.contains(".sw.")) && !eyd3OXAZgV.equals("omx.qcom.video.decoder.hevcswvdec") && !eyd3OXAZgV.startsWith("c2.android.") && !eyd3OXAZgV.startsWith("c2.google.")) {
            return !eyd3OXAZgV.startsWith("omx.") && !eyd3OXAZgV.startsWith("c2.");
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:73:0x0127 A[SYNTHETIC, Splitter:B:73:0x0127] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0152 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList R7N8DF4OVS(oOOO0O0O.o00O0O00.C2072OooOOo r23, oOOO0O0O.o00O0O00.C2074OooOOoo r24) {
        /*
            r1 = r23
            r2 = r24
            java.lang.String r3 = "secure-playback"
            java.lang.String r4 = "tunneled-playback"
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x0150 }
            r5.<init>()     // Catch:{ Exception -> 0x0150 }
            java.lang.String r14 = r1.HISPj7KHQ7     // Catch:{ Exception -> 0x0150 }
            int r15 = r24.getCodecCount()     // Catch:{ Exception -> 0x0150 }
            boolean r13 = r24.secureDecodersExplicit()     // Catch:{ Exception -> 0x0150 }
            r16 = 0
            r12 = r16
        L_0x001b:
            if (r12 >= r15) goto L_0x0176
            android.media.MediaCodecInfo r0 = r2.getCodecInfoAt(r12)     // Catch:{ Exception -> 0x0150 }
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ Exception -> 0x0150 }
            r7 = 29
            if (r6 < r7) goto L_0x0033
            boolean r8 = r0.isAlias()     // Catch:{ Exception -> 0x0150 }
            if (r8 == 0) goto L_0x0033
        L_0x002d:
            r18 = r12
            r22 = r13
            goto L_0x0146
        L_0x0033:
            java.lang.String r11 = r0.getName()     // Catch:{ Exception -> 0x0150 }
            boolean r8 = SJowARcXwM(r0, r11, r13, r14)     // Catch:{ Exception -> 0x0150 }
            if (r8 != 0) goto L_0x003e
            goto L_0x002d
        L_0x003e:
            java.lang.String r10 = eyd3OXAZgV(r0, r11, r14)     // Catch:{ Exception -> 0x0150 }
            if (r10 != 0) goto L_0x0045
            goto L_0x002d
        L_0x0045:
            android.media.MediaCodecInfo$CodecCapabilities r9 = r0.getCapabilitiesForType(r10)     // Catch:{ Exception -> 0x0117 }
            boolean r8 = r2.HISPj7KHQ7(r4, r10, r9)     // Catch:{ Exception -> 0x0117 }
            boolean r17 = r2.eyd3OXAZgV(r4, r9)     // Catch:{ Exception -> 0x0117 }
            boolean r7 = r1.eyd3OXAZgV     // Catch:{ Exception -> 0x0117 }
            if (r7 != 0) goto L_0x0057
            if (r17 != 0) goto L_0x002d
        L_0x0057:
            if (r7 == 0) goto L_0x005c
            if (r8 != 0) goto L_0x005c
            goto L_0x002d
        L_0x005c:
            boolean r7 = r2.HISPj7KHQ7(r3, r10, r9)     // Catch:{ Exception -> 0x0117 }
            boolean r8 = r2.eyd3OXAZgV(r3, r9)     // Catch:{ Exception -> 0x0117 }
            boolean r2 = r1.Wja3o2vx62
            if (r2 != 0) goto L_0x006a
            if (r8 != 0) goto L_0x002d
        L_0x006a:
            if (r2 == 0) goto L_0x006f
            if (r7 != 0) goto L_0x006f
            goto L_0x002d
        L_0x006f:
            r8 = 29
            if (r6 < r8) goto L_0x007c
            boolean r8 = r0.isHardwareAccelerated()     // Catch:{ Exception -> 0x0117 }
            r19 = r8
            r17 = 1
            goto L_0x0086
        L_0x007c:
            boolean r8 = OyIbF7L6XB(r0, r14)     // Catch:{ Exception -> 0x0117 }
            r17 = 1
            r8 = r8 ^ 1
            r19 = r8
        L_0x0086:
            boolean r20 = OyIbF7L6XB(r0, r14)     // Catch:{ Exception -> 0x0117 }
            r8 = 29
            if (r6 < r8) goto L_0x0093
            boolean r0 = r0.isVendor()     // Catch:{ Exception -> 0x0117 }
            goto L_0x00b9
        L_0x0093:
            java.lang.String r0 = r0.getName()     // Catch:{ Exception -> 0x0117 }
            java.lang.String r0 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r0)     // Catch:{ Exception -> 0x0117 }
            java.lang.String r6 = "omx.google."
            boolean r6 = r0.startsWith(r6)     // Catch:{ Exception -> 0x0117 }
            if (r6 != 0) goto L_0x00b6
            java.lang.String r6 = "c2.android."
            boolean r6 = r0.startsWith(r6)     // Catch:{ Exception -> 0x0117 }
            if (r6 != 0) goto L_0x00b6
            java.lang.String r6 = "c2.google."
            boolean r0 = r0.startsWith(r6)     // Catch:{ Exception -> 0x0117 }
            if (r0 != 0) goto L_0x00b6
            r8 = r17
            goto L_0x00b8
        L_0x00b6:
            r8 = r16
        L_0x00b8:
            r0 = r8
        L_0x00b9:
            if (r13 == 0) goto L_0x00bd
            if (r2 == r7) goto L_0x00c1
        L_0x00bd:
            if (r13 != 0) goto L_0x00e0
            if (r2 != 0) goto L_0x00e0
        L_0x00c1:
            r2 = 0
            r6 = r11
            r7 = r14
            r8 = r10
            r17 = r10
            r10 = r19
            r21 = r11
            r11 = r20
            r18 = r12
            r12 = r0
            r22 = r13
            r13 = r2
            oOOO0O0O.o00O0O00.OooO0o r0 = oOOO0O0O.o00O0O00.OooO0o.SJowARcXwM(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x00dc }
            r5.add(r0)     // Catch:{ Exception -> 0x00dc }
            goto L_0x0146
        L_0x00dc:
            r0 = move-exception
            r1 = r21
            goto L_0x011f
        L_0x00e0:
            r17 = r10
            r21 = r11
            r18 = r12
            r22 = r13
            if (r22 != 0) goto L_0x0146
            if (r7 == 0) goto L_0x0146
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00dc }
            r2.<init>()     // Catch:{ Exception -> 0x00dc }
            r13 = r21
            r2.append(r13)     // Catch:{ Exception -> 0x0114 }
            java.lang.String r6 = ".secure"
            r2.append(r6)     // Catch:{ Exception -> 0x0114 }
            java.lang.String r6 = r2.toString()     // Catch:{ Exception -> 0x0114 }
            r2 = 1
            r7 = r14
            r8 = r17
            r10 = r19
            r11 = r20
            r12 = r0
            r1 = r13
            r13 = r2
            oOOO0O0O.o00O0O00.OooO0o r0 = oOOO0O0O.o00O0O00.OooO0o.SJowARcXwM(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x0112 }
            r5.add(r0)     // Catch:{ Exception -> 0x0112 }
            return r5
        L_0x0112:
            r0 = move-exception
            goto L_0x011f
        L_0x0114:
            r0 = move-exception
            r1 = r13
            goto L_0x011f
        L_0x0117:
            r0 = move-exception
            r17 = r10
            r1 = r11
            r18 = r12
            r22 = r13
        L_0x011f:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ Exception -> 0x0150 }
            r6 = 23
            java.lang.String r7 = "MediaCodecUtil"
            if (r2 > r6) goto L_0x0152
            boolean r2 = r5.isEmpty()     // Catch:{ Exception -> 0x0150 }
            if (r2 != 0) goto L_0x0152
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0150 }
            r0.<init>()     // Catch:{ Exception -> 0x0150 }
            java.lang.String r2 = "Skipping codec "
            r0.append(r2)     // Catch:{ Exception -> 0x0150 }
            r0.append(r1)     // Catch:{ Exception -> 0x0150 }
            java.lang.String r1 = " (failed to query capabilities)"
            r0.append(r1)     // Catch:{ Exception -> 0x0150 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0150 }
            oOOO0O0O.o00O00O.OooO.eyd3OXAZgV(r7, r0)     // Catch:{ Exception -> 0x0150 }
        L_0x0146:
            int r12 = r18 + 1
            r1 = r23
            r2 = r24
            r13 = r22
            goto L_0x001b
        L_0x0150:
            r0 = move-exception
            goto L_0x0177
        L_0x0152:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0150 }
            r2.<init>()     // Catch:{ Exception -> 0x0150 }
            java.lang.String r3 = "Failed to query codec "
            r2.append(r3)     // Catch:{ Exception -> 0x0150 }
            r2.append(r1)     // Catch:{ Exception -> 0x0150 }
            java.lang.String r1 = " ("
            r2.append(r1)     // Catch:{ Exception -> 0x0150 }
            r1 = r17
            r2.append(r1)     // Catch:{ Exception -> 0x0150 }
            java.lang.String r1 = ")"
            r2.append(r1)     // Catch:{ Exception -> 0x0150 }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x0150 }
            oOOO0O0O.o00O00O.OooO.eyd3OXAZgV(r7, r1)     // Catch:{ Exception -> 0x0150 }
            throw r0     // Catch:{ Exception -> 0x0150 }
        L_0x0176:
            return r5
        L_0x0177:
            androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException r1 = new androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException
            r2 = 0
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.C2076OooOo0O.R7N8DF4OVS(oOOO0O0O.o00O0O00.OooOOo, oOOO0O0O.o00O0O00.OooOOoo):java.util.ArrayList");
    }

    public static boolean SJowARcXwM(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = C1919OooOo0o.HISPj7KHQ7;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C1919OooOo0o.eyd3OXAZgV))) {
            String str3 = C1919OooOo0o.Wja3o2vx62;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C1919OooOo0o.eyd3OXAZgV)) {
            String str4 = C1919OooOo0o.Wja3o2vx62;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i != 19 || !C1919OooOo0o.Wja3o2vx62.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return i > 23 || !MimeTypes.AUDIO_E_AC3_JOC.equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    public static String Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        Pair DxDJysLV5r;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(wja3o2vx62.OooO0o0)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!"video/dolby-vision".equals(wja3o2vx62.OooO0o0) || (DxDJysLV5r = DxDJysLV5r(wja3o2vx62)) == null) {
            return null;
        }
        int intValue = ((Integer) DxDJysLV5r.first).intValue();
        if (intValue == 16 || intValue == 256) {
            return MimeTypes.VIDEO_H265;
        }
        if (intValue == 512) {
            return MimeTypes.VIDEO_H264;
        }
        if (intValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static ImmutableList cWbN6pumKk(OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62, boolean z, boolean z2) {
        Iterable iterable;
        String str = wja3o2vx62.OooO0o0;
        C1956SJowARcXwM sJowARcXwM = (C1956SJowARcXwM) oooOOOO;
        sJowARcXwM.getClass();
        List BsUTWEAMAI = BsUTWEAMAI(str, z, z2);
        String Wja3o2vx62 = Wja3o2vx62(wja3o2vx62);
        if (Wja3o2vx62 == null) {
            iterable = ImmutableList.of();
        } else {
            sJowARcXwM.getClass();
            iterable = BsUTWEAMAI(Wja3o2vx62, z, z2);
        }
        o00O0O builder = ImmutableList.builder();
        builder.OooooOo(BsUTWEAMAI);
        builder.OooooOo(iterable);
        return builder.OoooooO();
    }

    public static String eyd3OXAZgV(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        } else if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        } else {
            if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
                return "audio/x-lg-flac";
            }
            if (!str2.equals(MimeTypes.AUDIO_AC3) || !"OMX.lge.ac3.decoder".equals(str)) {
                return null;
            }
            return "audio/lg-ac3";
        }
    }
}
