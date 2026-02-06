package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodecInfo;
import android.util.Pair;
import com.artifex.mupdf.fitz.PDFWidget;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import oOOO0O0O.o00O0O00.C2071OooOOOo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

public abstract class OooOOOO {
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
    private static final HashMap<OooOO0O, List<C4477OooO0o0>> decoderInfosCache = new HashMap<>();
    private static int maxH264DecodableFrameSize = -1;

    public static synchronized List BsUTWEAMAI(String str, boolean z, boolean z2) {
        synchronized (OooOOOO.class) {
            try {
                OooOO0O oooOO0O = new OooOO0O(str, z, z2);
                HashMap<OooOO0O, List<C4477OooO0o0>> hashMap = decoderInfosCache;
                List list = hashMap.get(oooOO0O);
                if (list != null) {
                    return list;
                }
                int i = C4650Oooo0o0.HISPj7KHQ7;
                ArrayList R7N8DF4OVS = R7N8DF4OVS(oooOO0O, i >= 21 ? new OooOOO0(z, z2) : new C4456OooO0O0(1));
                if (z && R7N8DF4OVS.isEmpty() && 21 <= i && i <= 23) {
                    R7N8DF4OVS = R7N8DF4OVS(oooOO0O, new C4456OooO0O0(1));
                    if (!R7N8DF4OVS.isEmpty()) {
                        C4632OooOOOo.R7N8DF4OVS(TAG, "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((C4477OooO0o0) R7N8DF4OVS.get(0)).HISPj7KHQ7);
                    }
                }
                HISPj7KHQ7(str, R7N8DF4OVS);
                ImmutableList copyOf = ImmutableList.copyOf(R7N8DF4OVS);
                hashMap.put(oooOO0O, copyOf);
                return copyOf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x047f, code lost:
        if (r10.equals("H123") == false) goto L_0x03c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x0483, code lost:
        r18 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:336:0x0518, code lost:
        switch(r18) {
            case 0: goto L_0x05bc;
            case 1: goto L_0x05b7;
            case 2: goto L_0x05b2;
            case 3: goto L_0x05ad;
            case 4: goto L_0x05a8;
            case 5: goto L_0x05a3;
            case 6: goto L_0x059e;
            case 7: goto L_0x0599;
            case 8: goto L_0x0594;
            case 9: goto L_0x058f;
            case 10: goto L_0x058a;
            case 11: goto L_0x0585;
            case 12: goto L_0x057d;
            case 13: goto L_0x0576;
            case 14: goto L_0x056f;
            case 15: goto L_0x0568;
            case 16: goto L_0x0561;
            case 17: goto L_0x0559;
            case 18: goto L_0x0551;
            case 19: goto L_0x054b;
            case 20: goto L_0x0543;
            case 21: goto L_0x053d;
            case 22: goto L_0x0535;
            case 23: goto L_0x052d;
            case 24: goto L_0x0525;
            case 25: goto L_0x051d;
            default: goto L_0x051b;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x051d, code lost:
        r0 = 16777216;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:338:0x0525, code lost:
        r0 = java.lang.Integer.valueOf(com.itextpdf.text.pdf.PdfFormField.FF_DONOTSPELLCHECK);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:339:0x052d, code lost:
        r0 = 1048576;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:340:0x0535, code lost:
        r0 = 262144;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x053d, code lost:
        r0 = 65536;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:0x0543, code lost:
        r0 = 16384;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:343:0x054b, code lost:
        r0 = 4096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:344:0x0551, code lost:
        r0 = 1024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:345:0x0559, code lost:
        r0 = 33554432;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:346:0x0561, code lost:
        r0 = java.lang.Integer.valueOf(com.itextpdf.text.pdf.PdfFormField.FF_DONOTSCROLL);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:347:0x0568, code lost:
        r0 = 2097152;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:348:0x056f, code lost:
        r0 = java.lang.Integer.valueOf(com.artifex.mupdf.fitz.PDFWidget.PDF_CH_FIELD_IS_SORT);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:349:0x0576, code lost:
        r0 = 131072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:350:0x057d, code lost:
        r0 = 32768;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:351:0x0585, code lost:
        r0 = 8192;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:352:0x058a, code lost:
        r0 = 2048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:353:0x058f, code lost:
        r0 = 256;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:354:0x0594, code lost:
        r0 = 64;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:355:0x0599, code lost:
        r0 = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x059e, code lost:
        r0 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:357:0x05a3, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:358:0x05a8, code lost:
        r0 = 512;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x05ad, code lost:
        r0 = 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:360:0x05b2, code lost:
        r0 = 32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:361:0x05b7, code lost:
        r0 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:362:0x05bc, code lost:
        r0 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:447:0x06ff, code lost:
        r0 = r0.o0000OOO;
     */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0363 A[Catch:{ NumberFormatException -> 0x0374 }] */
    /* JADX WARNING: Removed duplicated region for block: B:497:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair DxDJysLV5r(oOOO0O0O.o0OOo0O.Oooo000 r26) {
        /*
            r0 = r26
            java.lang.String r1 = "05"
            java.lang.String r2 = "04"
            java.lang.String r3 = "03"
            java.lang.String r4 = "02"
            java.lang.String r5 = "01"
            r6 = 16
            r14 = 8
            r16 = 5
            r15 = 3
            r7 = 1
            r8 = 4
            r9 = 2
            java.lang.String r10 = r0.o0000o0O
            r17 = 0
            if (r10 != 0) goto L_0x001d
            return r17
        L_0x001d:
            java.lang.String r12 = "\\."
            java.lang.String[] r10 = r10.split(r12)
            java.lang.String r12 = "video/dolby-vision"
            java.lang.String r13 = r0.o0000oO0
            boolean r12 = r12.equals(r13)
            r19 = 2048(0x800, float:2.87E-42)
            r20 = 4096(0x1000, float:5.74E-42)
            r21 = 512(0x200, float:7.175E-43)
            r22 = 256(0x100, float:3.59E-43)
            r23 = 128(0x80, float:1.794E-43)
            r24 = 64
            r25 = 32
            java.lang.String r11 = "MediaCodecUtil"
            java.lang.String r13 = r0.o0000o0O
            if (r12 == 0) goto L_0x020c
            int r0 = r10.length
            java.lang.String r12 = "Ignoring malformed Dolby Vision codec string: "
            if (r0 >= r15) goto L_0x0049
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r12, r13, r11)
            goto L_0x020b
        L_0x0049:
            java.util.regex.Pattern r0 = PROFILE_PATTERN
            r15 = r10[r7]
            java.util.regex.Matcher r0 = r0.matcher(r15)
            boolean r15 = r0.matches()
            if (r15 != 0) goto L_0x005c
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r12, r13, r11)
            goto L_0x020b
        L_0x005c:
            java.lang.String r0 = r0.group(r7)
            if (r0 != 0) goto L_0x0066
        L_0x0062:
            r12 = r17
            goto L_0x010b
        L_0x0066:
            int r12 = r0.hashCode()
            switch(r12) {
                case 1536: goto L_0x00cc;
                case 1537: goto L_0x00c3;
                case 1538: goto L_0x00ba;
                case 1539: goto L_0x00b1;
                case 1540: goto L_0x00a8;
                case 1541: goto L_0x009e;
                case 1542: goto L_0x0093;
                case 1543: goto L_0x0088;
                case 1544: goto L_0x007d;
                case 1545: goto L_0x0070;
                default: goto L_0x006d;
            }
        L_0x006d:
            r12 = -1
            goto L_0x00d6
        L_0x0070:
            java.lang.String r12 = "09"
            boolean r12 = r0.equals(r12)
            if (r12 != 0) goto L_0x0079
            goto L_0x006d
        L_0x0079:
            r12 = 9
            goto L_0x00d6
        L_0x007d:
            java.lang.String r12 = "08"
            boolean r12 = r0.equals(r12)
            if (r12 != 0) goto L_0x0086
            goto L_0x006d
        L_0x0086:
            r12 = r14
            goto L_0x00d6
        L_0x0088:
            java.lang.String r12 = "07"
            boolean r12 = r0.equals(r12)
            if (r12 != 0) goto L_0x0091
            goto L_0x006d
        L_0x0091:
            r12 = 7
            goto L_0x00d6
        L_0x0093:
            java.lang.String r12 = "06"
            boolean r12 = r0.equals(r12)
            if (r12 != 0) goto L_0x009c
            goto L_0x006d
        L_0x009c:
            r12 = 6
            goto L_0x00d6
        L_0x009e:
            boolean r12 = r0.equals(r1)
            if (r12 != 0) goto L_0x00a5
            goto L_0x006d
        L_0x00a5:
            r12 = r16
            goto L_0x00d6
        L_0x00a8:
            boolean r12 = r0.equals(r2)
            if (r12 != 0) goto L_0x00af
            goto L_0x006d
        L_0x00af:
            r12 = r8
            goto L_0x00d6
        L_0x00b1:
            boolean r12 = r0.equals(r3)
            if (r12 != 0) goto L_0x00b8
            goto L_0x006d
        L_0x00b8:
            r12 = 3
            goto L_0x00d6
        L_0x00ba:
            boolean r12 = r0.equals(r4)
            if (r12 != 0) goto L_0x00c1
            goto L_0x006d
        L_0x00c1:
            r12 = r9
            goto L_0x00d6
        L_0x00c3:
            boolean r12 = r0.equals(r5)
            if (r12 != 0) goto L_0x00ca
            goto L_0x006d
        L_0x00ca:
            r12 = r7
            goto L_0x00d6
        L_0x00cc:
            java.lang.String r12 = "00"
            boolean r12 = r0.equals(r12)
            if (r12 != 0) goto L_0x00d5
            goto L_0x006d
        L_0x00d5:
            r12 = 0
        L_0x00d6:
            switch(r12) {
                case 0: goto L_0x0107;
                case 1: goto L_0x0102;
                case 2: goto L_0x00fd;
                case 3: goto L_0x00f8;
                case 4: goto L_0x00f3;
                case 5: goto L_0x00ee;
                case 6: goto L_0x00e9;
                case 7: goto L_0x00e4;
                case 8: goto L_0x00df;
                case 9: goto L_0x00da;
                default: goto L_0x00d9;
            }
        L_0x00d9:
            goto L_0x0062
        L_0x00da:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r21)
            goto L_0x010b
        L_0x00df:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r22)
            goto L_0x010b
        L_0x00e4:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r23)
            goto L_0x010b
        L_0x00e9:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r24)
            goto L_0x010b
        L_0x00ee:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r25)
            goto L_0x010b
        L_0x00f3:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
            goto L_0x010b
        L_0x00f8:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            goto L_0x010b
        L_0x00fd:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            goto L_0x010b
        L_0x0102:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            goto L_0x010b
        L_0x0107:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
        L_0x010b:
            if (r12 != 0) goto L_0x0114
            java.lang.String r1 = "Unknown Dolby Vision profile string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r0, r11)
            goto L_0x020b
        L_0x0114:
            r0 = r10[r9]
            if (r0 != 0) goto L_0x011c
        L_0x0118:
            r1 = r17
            goto L_0x01fc
        L_0x011c:
            int r10 = r0.hashCode()
            switch(r10) {
                case 1537: goto L_0x01ac;
                case 1538: goto L_0x01a2;
                case 1539: goto L_0x0199;
                case 1540: goto L_0x0190;
                case 1541: goto L_0x0187;
                case 1542: goto L_0x017b;
                case 1543: goto L_0x0170;
                case 1544: goto L_0x0165;
                case 1545: goto L_0x015a;
                case 1567: goto L_0x014d;
                case 1568: goto L_0x0140;
                case 1569: goto L_0x0133;
                case 1570: goto L_0x0126;
                default: goto L_0x0123;
            }
        L_0x0123:
            r10 = -1
            goto L_0x01b5
        L_0x0126:
            java.lang.String r1 = "13"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x012f
            goto L_0x0123
        L_0x012f:
            r10 = 12
            goto L_0x01b5
        L_0x0133:
            java.lang.String r1 = "12"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x013c
            goto L_0x0123
        L_0x013c:
            r10 = 11
            goto L_0x01b5
        L_0x0140:
            java.lang.String r1 = "11"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0149
            goto L_0x0123
        L_0x0149:
            r10 = 10
            goto L_0x01b5
        L_0x014d:
            java.lang.String r1 = "10"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0156
            goto L_0x0123
        L_0x0156:
            r10 = 9
            goto L_0x01b5
        L_0x015a:
            java.lang.String r1 = "09"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0163
            goto L_0x0123
        L_0x0163:
            r10 = r14
            goto L_0x01b5
        L_0x0165:
            java.lang.String r1 = "08"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x016e
            goto L_0x0123
        L_0x016e:
            r10 = 7
            goto L_0x01b5
        L_0x0170:
            java.lang.String r1 = "07"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0179
            goto L_0x0123
        L_0x0179:
            r10 = 6
            goto L_0x01b5
        L_0x017b:
            java.lang.String r1 = "06"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0184
            goto L_0x0123
        L_0x0184:
            r10 = r16
            goto L_0x01b5
        L_0x0187:
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x018e
            goto L_0x0123
        L_0x018e:
            r10 = r8
            goto L_0x01b5
        L_0x0190:
            boolean r1 = r0.equals(r2)
            if (r1 != 0) goto L_0x0197
            goto L_0x0123
        L_0x0197:
            r10 = 3
            goto L_0x01b5
        L_0x0199:
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto L_0x01a0
            goto L_0x0123
        L_0x01a0:
            r10 = r9
            goto L_0x01b5
        L_0x01a2:
            boolean r1 = r0.equals(r4)
            if (r1 != 0) goto L_0x01aa
            goto L_0x0123
        L_0x01aa:
            r10 = r7
            goto L_0x01b5
        L_0x01ac:
            boolean r1 = r0.equals(r5)
            if (r1 != 0) goto L_0x01b4
            goto L_0x0123
        L_0x01b4:
            r10 = 0
        L_0x01b5:
            switch(r10) {
                case 0: goto L_0x01f8;
                case 1: goto L_0x01f3;
                case 2: goto L_0x01ee;
                case 3: goto L_0x01e9;
                case 4: goto L_0x01e4;
                case 5: goto L_0x01df;
                case 6: goto L_0x01da;
                case 7: goto L_0x01d5;
                case 8: goto L_0x01d0;
                case 9: goto L_0x01cb;
                case 10: goto L_0x01c4;
                case 11: goto L_0x01bf;
                case 12: goto L_0x01ba;
                default: goto L_0x01b8;
            }
        L_0x01b8:
            goto L_0x0118
        L_0x01ba:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r20)
            goto L_0x01fc
        L_0x01bf:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
            goto L_0x01fc
        L_0x01c4:
            r1 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x01fc
        L_0x01cb:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r21)
            goto L_0x01fc
        L_0x01d0:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)
            goto L_0x01fc
        L_0x01d5:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r23)
            goto L_0x01fc
        L_0x01da:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r24)
            goto L_0x01fc
        L_0x01df:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r25)
            goto L_0x01fc
        L_0x01e4:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            goto L_0x01fc
        L_0x01e9:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            goto L_0x01fc
        L_0x01ee:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            goto L_0x01fc
        L_0x01f3:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            goto L_0x01fc
        L_0x01f8:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
        L_0x01fc:
            if (r1 != 0) goto L_0x0204
            java.lang.String r1 = "Unknown Dolby Vision level string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r0, r11)
            goto L_0x020b
        L_0x0204:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r12, r1)
            r17 = r0
        L_0x020b:
            return r17
        L_0x020c:
            r1 = 0
            r2 = r10[r1]
            r2.getClass()
            r1 = 65536(0x10000, float:9.18355E-41)
            r3 = 8192(0x2000, float:1.14794E-41)
            int r4 = r2.hashCode()
            switch(r4) {
                case 3004662: goto L_0x0262;
                case 3006243: goto L_0x0257;
                case 3006244: goto L_0x024c;
                case 3199032: goto L_0x0241;
                case 3214780: goto L_0x0236;
                case 3356560: goto L_0x022a;
                case 3624515: goto L_0x021f;
                default: goto L_0x021d;
            }
        L_0x021d:
            r2 = -1
            goto L_0x026c
        L_0x021f:
            java.lang.String r4 = "vp09"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0228
            goto L_0x021d
        L_0x0228:
            r2 = 6
            goto L_0x026c
        L_0x022a:
            java.lang.String r4 = "mp4a"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0233
            goto L_0x021d
        L_0x0233:
            r2 = r16
            goto L_0x026c
        L_0x0236:
            java.lang.String r4 = "hvc1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x023f
            goto L_0x021d
        L_0x023f:
            r2 = r8
            goto L_0x026c
        L_0x0241:
            java.lang.String r4 = "hev1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x024a
            goto L_0x021d
        L_0x024a:
            r2 = 3
            goto L_0x026c
        L_0x024c:
            java.lang.String r4 = "avc2"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0255
            goto L_0x021d
        L_0x0255:
            r2 = r9
            goto L_0x026c
        L_0x0257:
            java.lang.String r4 = "avc1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0260
            goto L_0x021d
        L_0x0260:
            r2 = r7
            goto L_0x026c
        L_0x0262:
            java.lang.String r4 = "av01"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x026b
            goto L_0x021d
        L_0x026b:
            r2 = 0
        L_0x026c:
            switch(r2) {
                case 0: goto L_0x06b4;
                case 1: goto L_0x05da;
                case 2: goto L_0x05da;
                case 3: goto L_0x0378;
                case 4: goto L_0x0378;
                case 5: goto L_0x030e;
                case 6: goto L_0x0270;
                default: goto L_0x026f;
            }
        L_0x026f:
            return r17
        L_0x0270:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed VP9 codec string: "
            r2 = 3
            if (r0 >= r2) goto L_0x027b
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r13, r11)
            goto L_0x030d
        L_0x027b:
            r0 = r10[r7]     // Catch:{ NumberFormatException -> 0x030a }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x030a }
            r2 = r10[r9]     // Catch:{ NumberFormatException -> 0x030a }
            int r1 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x030a }
            if (r0 == 0) goto L_0x0299
            if (r0 == r7) goto L_0x0297
            if (r0 == r9) goto L_0x0295
            r2 = 3
            if (r0 == r2) goto L_0x0293
            r2 = -1
        L_0x0291:
            r4 = -1
            goto L_0x029b
        L_0x0293:
            r2 = r14
            goto L_0x0291
        L_0x0295:
            r2 = r8
            goto L_0x0291
        L_0x0297:
            r2 = r9
            goto L_0x0291
        L_0x0299:
            r2 = r7
            goto L_0x0291
        L_0x029b:
            if (r2 != r4) goto L_0x02a4
            java.lang.String r1 = "Unknown VP9 profile: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r0, r1, r11)
            goto L_0x030d
        L_0x02a4:
            r0 = 10
            if (r1 == r0) goto L_0x02f0
            r0 = 11
            if (r1 == r0) goto L_0x02ee
            r0 = 20
            if (r1 == r0) goto L_0x02ec
            r0 = 21
            if (r1 == r0) goto L_0x02ea
            r0 = 30
            if (r1 == r0) goto L_0x02d3
            r0 = 31
            if (r1 == r0) goto L_0x02e7
            r0 = 40
            if (r1 == r0) goto L_0x02e4
            r0 = 41
            if (r1 == r0) goto L_0x02e1
            r0 = 50
            if (r1 == r0) goto L_0x02de
            r0 = 51
            if (r1 == r0) goto L_0x02db
            switch(r1) {
                case 60: goto L_0x02d8;
                case 61: goto L_0x02d5;
                case 62: goto L_0x02d2;
                default: goto L_0x02cf;
            }
        L_0x02cf:
            r0 = -1
            r6 = -1
            goto L_0x02f2
        L_0x02d2:
            r6 = r3
        L_0x02d3:
            r0 = -1
            goto L_0x02f2
        L_0x02d5:
            r6 = r20
            goto L_0x02d3
        L_0x02d8:
            r6 = r19
            goto L_0x02d3
        L_0x02db:
            r6 = r21
            goto L_0x02d3
        L_0x02de:
            r6 = r22
            goto L_0x02d3
        L_0x02e1:
            r6 = r23
            goto L_0x02d3
        L_0x02e4:
            r6 = r24
            goto L_0x02d3
        L_0x02e7:
            r6 = r25
            goto L_0x02d3
        L_0x02ea:
            r6 = r14
            goto L_0x02d3
        L_0x02ec:
            r6 = r8
            goto L_0x02d3
        L_0x02ee:
            r6 = r9
            goto L_0x02d3
        L_0x02f0:
            r6 = r7
            goto L_0x02d3
        L_0x02f2:
            if (r6 != r0) goto L_0x02fa
            java.lang.String r0 = "Unknown VP9 level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r1, r0, r11)
            goto L_0x030d
        L_0x02fa:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.<init>(r1, r2)
            r17 = r0
            goto L_0x030d
        L_0x030a:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r13, r11)
        L_0x030d:
            return r17
        L_0x030e:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed MP4A codec string: "
            r2 = 3
            if (r0 == r2) goto L_0x0319
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r13, r11)
            goto L_0x0377
        L_0x0319:
            r0 = r10[r7]     // Catch:{ NumberFormatException -> 0x0374 }
            int r0 = java.lang.Integer.parseInt(r0, r6)     // Catch:{ NumberFormatException -> 0x0374 }
            java.lang.String r0 = oOOO0O0O.o0Oo0Oo.OooOo00.eyd3OXAZgV(r0)     // Catch:{ NumberFormatException -> 0x0374 }
            java.lang.String r2 = "audio/mp4a-latm"
            boolean r0 = r2.equals(r0)     // Catch:{ NumberFormatException -> 0x0374 }
            if (r0 == 0) goto L_0x0377
            r0 = r10[r9]     // Catch:{ NumberFormatException -> 0x0374 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0374 }
            r2 = 17
            if (r0 == r2) goto L_0x035d
            r4 = 20
            if (r0 == r4) goto L_0x035f
            r2 = 23
            if (r0 == r2) goto L_0x035d
            r2 = 29
            if (r0 == r2) goto L_0x035d
            r2 = 39
            if (r0 == r2) goto L_0x035d
            r2 = 42
            if (r0 == r2) goto L_0x035d
            switch(r0) {
                case 1: goto L_0x035b;
                case 2: goto L_0x0354;
                case 3: goto L_0x0358;
                case 4: goto L_0x0356;
                case 5: goto L_0x0352;
                case 6: goto L_0x034f;
                default: goto L_0x034c;
            }     // Catch:{ NumberFormatException -> 0x0374 }
        L_0x034c:
            r0 = -1
            r9 = -1
            goto L_0x0361
        L_0x034f:
            r0 = -1
            r9 = 6
            goto L_0x0361
        L_0x0352:
            r9 = r16
        L_0x0354:
            r0 = -1
            goto L_0x0361
        L_0x0356:
            r9 = r8
            goto L_0x0354
        L_0x0358:
            r0 = -1
            r9 = 3
            goto L_0x0361
        L_0x035b:
            r9 = r7
            goto L_0x0354
        L_0x035d:
            r9 = r2
            goto L_0x0354
        L_0x035f:
            r9 = r4
            goto L_0x0354
        L_0x0361:
            if (r9 == r0) goto L_0x0377
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x0374 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ NumberFormatException -> 0x0374 }
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x0374 }
            r0.<init>(r2, r3)     // Catch:{ NumberFormatException -> 0x0374 }
            r17 = r0
            goto L_0x0377
        L_0x0374:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r13, r11)
        L_0x0377:
            return r17
        L_0x0378:
            r0 = 11
            r4 = 20
            int r2 = r10.length
            java.lang.String r5 = "Ignoring malformed HEVC codec string: "
            if (r2 >= r8) goto L_0x0386
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r5, r13, r11)
            goto L_0x05d9
        L_0x0386:
            java.util.regex.Pattern r2 = PROFILE_PATTERN
            r12 = r10[r7]
            java.util.regex.Matcher r2 = r2.matcher(r12)
            boolean r12 = r2.matches()
            if (r12 != 0) goto L_0x0399
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r5, r13, r11)
            goto L_0x05d9
        L_0x0399:
            java.lang.String r2 = r2.group(r7)
            java.lang.String r5 = "1"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x03a8
            r2 = r7
        L_0x03a6:
            r5 = 3
            goto L_0x03b2
        L_0x03a8:
            java.lang.String r5 = "2"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x05d4
            r2 = r9
            goto L_0x03a6
        L_0x03b2:
            r10 = r10[r5]
            if (r10 != 0) goto L_0x03ba
        L_0x03b6:
            r0 = r17
            goto L_0x05c0
        L_0x03ba:
            int r5 = r10.hashCode()
            switch(r5) {
                case 70821: goto L_0x050c;
                case 70914: goto L_0x04ff;
                case 70917: goto L_0x04f2;
                case 71007: goto L_0x04e5;
                case 71010: goto L_0x04d8;
                case 74665: goto L_0x04cb;
                case 74758: goto L_0x04be;
                case 74761: goto L_0x04b1;
                case 74851: goto L_0x04a3;
                case 74854: goto L_0x0495;
                case 2193639: goto L_0x0487;
                case 2193642: goto L_0x0479;
                case 2193732: goto L_0x046c;
                case 2193735: goto L_0x045f;
                case 2193738: goto L_0x0452;
                case 2193825: goto L_0x0445;
                case 2193828: goto L_0x0438;
                case 2193831: goto L_0x042c;
                case 2312803: goto L_0x0420;
                case 2312806: goto L_0x0413;
                case 2312896: goto L_0x0406;
                case 2312899: goto L_0x03f9;
                case 2312902: goto L_0x03ec;
                case 2312989: goto L_0x03df;
                case 2312992: goto L_0x03d2;
                case 2312995: goto L_0x03c5;
                default: goto L_0x03c1;
            }
        L_0x03c1:
            r18 = -1
            goto L_0x0518
        L_0x03c5:
            java.lang.String r0 = "L186"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x03ce
            goto L_0x03c1
        L_0x03ce:
            r0 = 25
            goto L_0x0483
        L_0x03d2:
            java.lang.String r0 = "L183"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x03db
            goto L_0x03c1
        L_0x03db:
            r0 = 24
            goto L_0x0483
        L_0x03df:
            java.lang.String r0 = "L180"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x03e8
            goto L_0x03c1
        L_0x03e8:
            r0 = 23
            goto L_0x0483
        L_0x03ec:
            java.lang.String r0 = "L156"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x03f5
            goto L_0x03c1
        L_0x03f5:
            r0 = 22
            goto L_0x0483
        L_0x03f9:
            java.lang.String r0 = "L153"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0402
            goto L_0x03c1
        L_0x0402:
            r0 = 21
            goto L_0x0483
        L_0x0406:
            java.lang.String r0 = "L150"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x040f
            goto L_0x03c1
        L_0x040f:
            r18 = r4
            goto L_0x0518
        L_0x0413:
            java.lang.String r0 = "L123"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x041c
            goto L_0x03c1
        L_0x041c:
            r0 = 19
            goto L_0x0483
        L_0x0420:
            java.lang.String r0 = "L120"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0429
            goto L_0x03c1
        L_0x0429:
            r0 = 18
            goto L_0x0483
        L_0x042c:
            java.lang.String r0 = "H186"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0435
            goto L_0x03c1
        L_0x0435:
            r0 = 17
            goto L_0x0483
        L_0x0438:
            java.lang.String r0 = "H183"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0441
            goto L_0x03c1
        L_0x0441:
            r18 = r6
            goto L_0x0518
        L_0x0445:
            java.lang.String r0 = "H180"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x044f
            goto L_0x03c1
        L_0x044f:
            r0 = 15
            goto L_0x0483
        L_0x0452:
            java.lang.String r0 = "H156"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x045c
            goto L_0x03c1
        L_0x045c:
            r0 = 14
            goto L_0x0483
        L_0x045f:
            java.lang.String r0 = "H153"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0469
            goto L_0x03c1
        L_0x0469:
            r0 = 13
            goto L_0x0483
        L_0x046c:
            java.lang.String r0 = "H150"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0476
            goto L_0x03c1
        L_0x0476:
            r0 = 12
            goto L_0x0483
        L_0x0479:
            java.lang.String r4 = "H123"
            boolean r4 = r10.equals(r4)
            if (r4 != 0) goto L_0x0483
            goto L_0x03c1
        L_0x0483:
            r18 = r0
            goto L_0x0518
        L_0x0487:
            java.lang.String r0 = "H120"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0491
            goto L_0x03c1
        L_0x0491:
            r18 = 10
            goto L_0x0518
        L_0x0495:
            java.lang.String r0 = "L93"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x049f
            goto L_0x03c1
        L_0x049f:
            r18 = 9
            goto L_0x0518
        L_0x04a3:
            java.lang.String r0 = "L90"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04ad
            goto L_0x03c1
        L_0x04ad:
            r18 = r14
            goto L_0x0518
        L_0x04b1:
            java.lang.String r0 = "L63"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04bb
            goto L_0x03c1
        L_0x04bb:
            r18 = 7
            goto L_0x0518
        L_0x04be:
            java.lang.String r0 = "L60"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04c8
            goto L_0x03c1
        L_0x04c8:
            r18 = 6
            goto L_0x0518
        L_0x04cb:
            java.lang.String r0 = "L30"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04d5
            goto L_0x03c1
        L_0x04d5:
            r18 = r16
            goto L_0x0518
        L_0x04d8:
            java.lang.String r0 = "H93"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04e2
            goto L_0x03c1
        L_0x04e2:
            r18 = r8
            goto L_0x0518
        L_0x04e5:
            java.lang.String r0 = "H90"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04ef
            goto L_0x03c1
        L_0x04ef:
            r18 = 3
            goto L_0x0518
        L_0x04f2:
            java.lang.String r0 = "H63"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x04fc
            goto L_0x03c1
        L_0x04fc:
            r18 = r9
            goto L_0x0518
        L_0x04ff:
            java.lang.String r0 = "H60"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0509
            goto L_0x03c1
        L_0x0509:
            r18 = r7
            goto L_0x0518
        L_0x050c:
            java.lang.String r0 = "H30"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0516
            goto L_0x03c1
        L_0x0516:
            r18 = 0
        L_0x0518:
            switch(r18) {
                case 0: goto L_0x05bc;
                case 1: goto L_0x05b7;
                case 2: goto L_0x05b2;
                case 3: goto L_0x05ad;
                case 4: goto L_0x05a8;
                case 5: goto L_0x05a3;
                case 6: goto L_0x059e;
                case 7: goto L_0x0599;
                case 8: goto L_0x0594;
                case 9: goto L_0x058f;
                case 10: goto L_0x058a;
                case 11: goto L_0x0585;
                case 12: goto L_0x057d;
                case 13: goto L_0x0576;
                case 14: goto L_0x056f;
                case 15: goto L_0x0568;
                case 16: goto L_0x0561;
                case 17: goto L_0x0559;
                case 18: goto L_0x0551;
                case 19: goto L_0x054b;
                case 20: goto L_0x0543;
                case 21: goto L_0x053d;
                case 22: goto L_0x0535;
                case 23: goto L_0x052d;
                case 24: goto L_0x0525;
                case 25: goto L_0x051d;
                default: goto L_0x051b;
            }
        L_0x051b:
            goto L_0x03b6
        L_0x051d:
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x0525:
            r0 = 4194304(0x400000, float:5.877472E-39)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x052d:
            r0 = 1048576(0x100000, float:1.469368E-39)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x0535:
            r0 = 262144(0x40000, float:3.67342E-40)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x053d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            goto L_0x05c0
        L_0x0543:
            r4 = 16384(0x4000, float:2.2959E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            goto L_0x05c0
        L_0x054b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r20)
            goto L_0x05c0
        L_0x0551:
            r5 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            goto L_0x05c0
        L_0x0559:
            r0 = 33554432(0x2000000, float:9.403955E-38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x0561:
            r0 = 8388608(0x800000, float:1.17549435E-38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x0568:
            r0 = 2097152(0x200000, float:2.938736E-39)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x056f:
            r0 = 524288(0x80000, float:7.34684E-40)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x0576:
            r0 = 131072(0x20000, float:1.83671E-40)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x05c0
        L_0x057d:
            r12 = 32768(0x8000, float:4.5918E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            goto L_0x05c0
        L_0x0585:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            goto L_0x05c0
        L_0x058a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r19)
            goto L_0x05c0
        L_0x058f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r22)
            goto L_0x05c0
        L_0x0594:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r24)
            goto L_0x05c0
        L_0x0599:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            goto L_0x05c0
        L_0x059e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            goto L_0x05c0
        L_0x05a3:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            goto L_0x05c0
        L_0x05a8:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r21)
            goto L_0x05c0
        L_0x05ad:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r23)
            goto L_0x05c0
        L_0x05b2:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r25)
            goto L_0x05c0
        L_0x05b7:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            goto L_0x05c0
        L_0x05bc:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
        L_0x05c0:
            if (r0 != 0) goto L_0x05c8
            java.lang.String r0 = "Unknown HEVC level string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r0, r10, r11)
            goto L_0x05d9
        L_0x05c8:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2, r0)
            r17 = r1
            goto L_0x05d9
        L_0x05d4:
            java.lang.String r0 = "Unknown HEVC profile string: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r0, r2, r11)
        L_0x05d9:
            return r17
        L_0x05da:
            r4 = 16384(0x4000, float:2.2959E-41)
            r5 = 1024(0x400, float:1.435E-42)
            r12 = 32768(0x8000, float:4.5918E-41)
            int r0 = r10.length
            java.lang.String r2 = "Ignoring malformed AVC codec string: "
            if (r0 >= r9) goto L_0x05eb
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r2, r13, r11)
            goto L_0x06b3
        L_0x05eb:
            r0 = r10[r7]     // Catch:{ NumberFormatException -> 0x06b0 }
            int r0 = r0.length()     // Catch:{ NumberFormatException -> 0x06b0 }
            r15 = 6
            if (r0 != r15) goto L_0x060a
            r0 = r10[r7]     // Catch:{ NumberFormatException -> 0x06b0 }
            r15 = 0
            java.lang.String r0 = r0.substring(r15, r9)     // Catch:{ NumberFormatException -> 0x06b0 }
            int r0 = java.lang.Integer.parseInt(r0, r6)     // Catch:{ NumberFormatException -> 0x06b0 }
            r10 = r10[r7]     // Catch:{ NumberFormatException -> 0x06b0 }
            java.lang.String r10 = r10.substring(r8)     // Catch:{ NumberFormatException -> 0x06b0 }
            int r2 = java.lang.Integer.parseInt(r10, r6)     // Catch:{ NumberFormatException -> 0x06b0 }
            goto L_0x061a
        L_0x060a:
            int r0 = r10.length     // Catch:{ NumberFormatException -> 0x06b0 }
            r15 = 3
            if (r0 < r15) goto L_0x06a0
            r0 = r10[r7]     // Catch:{ NumberFormatException -> 0x06b0 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x06b0 }
            r10 = r10[r9]     // Catch:{ NumberFormatException -> 0x06b0 }
            int r2 = java.lang.Integer.parseInt(r10)     // Catch:{ NumberFormatException -> 0x06b0 }
        L_0x061a:
            r10 = 66
            if (r0 == r10) goto L_0x0645
            r10 = 77
            if (r0 == r10) goto L_0x0637
            r9 = 88
            if (r0 == r9) goto L_0x0643
            r9 = 100
            if (r0 == r9) goto L_0x0641
            r9 = 110(0x6e, float:1.54E-43)
            if (r0 == r9) goto L_0x063f
            r9 = 122(0x7a, float:1.71E-43)
            if (r0 == r9) goto L_0x063c
            r9 = 244(0xf4, float:3.42E-43)
            if (r0 == r9) goto L_0x0639
            r9 = -1
        L_0x0637:
            r10 = -1
            goto L_0x0647
        L_0x0639:
            r9 = r24
            goto L_0x0637
        L_0x063c:
            r9 = r25
            goto L_0x0637
        L_0x063f:
            r9 = r6
            goto L_0x0637
        L_0x0641:
            r9 = r14
            goto L_0x0637
        L_0x0643:
            r9 = r8
            goto L_0x0637
        L_0x0645:
            r9 = r7
            goto L_0x0637
        L_0x0647:
            if (r9 != r10) goto L_0x0650
            java.lang.String r1 = "Unknown AVC profile: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r0, r1, r11)
            goto L_0x06b3
        L_0x0650:
            switch(r2) {
                case 10: goto L_0x0686;
                case 11: goto L_0x0684;
                case 12: goto L_0x0682;
                case 13: goto L_0x0663;
                default: goto L_0x0653;
            }
        L_0x0653:
            switch(r2) {
                case 20: goto L_0x067f;
                case 21: goto L_0x067c;
                case 22: goto L_0x0679;
                default: goto L_0x0656;
            }
        L_0x0656:
            switch(r2) {
                case 30: goto L_0x0676;
                case 31: goto L_0x0673;
                case 32: goto L_0x0671;
                default: goto L_0x0659;
            }
        L_0x0659:
            switch(r2) {
                case 40: goto L_0x066e;
                case 41: goto L_0x066b;
                case 42: goto L_0x0669;
                default: goto L_0x065c;
            }
        L_0x065c:
            switch(r2) {
                case 50: goto L_0x0667;
                case 51: goto L_0x0665;
                case 52: goto L_0x0662;
                default: goto L_0x065f;
            }
        L_0x065f:
            r0 = -1
            r6 = -1
            goto L_0x0688
        L_0x0662:
            r6 = r1
        L_0x0663:
            r0 = -1
            goto L_0x0688
        L_0x0665:
            r6 = r12
            goto L_0x0663
        L_0x0667:
            r6 = r4
            goto L_0x0663
        L_0x0669:
            r6 = r3
            goto L_0x0663
        L_0x066b:
            r6 = r20
            goto L_0x0663
        L_0x066e:
            r6 = r19
            goto L_0x0663
        L_0x0671:
            r6 = r5
            goto L_0x0663
        L_0x0673:
            r6 = r21
            goto L_0x0663
        L_0x0676:
            r6 = r22
            goto L_0x0663
        L_0x0679:
            r6 = r23
            goto L_0x0663
        L_0x067c:
            r6 = r24
            goto L_0x0663
        L_0x067f:
            r6 = r25
            goto L_0x0663
        L_0x0682:
            r6 = r14
            goto L_0x0663
        L_0x0684:
            r6 = r8
            goto L_0x0663
        L_0x0686:
            r6 = r7
            goto L_0x0663
        L_0x0688:
            if (r6 != r0) goto L_0x0690
            java.lang.String r0 = "Unknown AVC level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r2, r0, r11)
            goto L_0x06b3
        L_0x0690:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.<init>(r1, r2)
            r17 = r0
            goto L_0x06b3
        L_0x06a0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x06b0 }
            r0.<init>(r2)     // Catch:{ NumberFormatException -> 0x06b0 }
            r0.append(r13)     // Catch:{ NumberFormatException -> 0x06b0 }
            java.lang.String r0 = r0.toString()     // Catch:{ NumberFormatException -> 0x06b0 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r11, r0)     // Catch:{ NumberFormatException -> 0x06b0 }
            goto L_0x06b3
        L_0x06b0:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r2, r13, r11)
        L_0x06b3:
            return r17
        L_0x06b4:
            r4 = 16384(0x4000, float:2.2959E-41)
            r5 = 1024(0x400, float:1.435E-42)
            r12 = 32768(0x8000, float:4.5918E-41)
            int r2 = r10.length
            java.lang.String r15 = "Ignoring malformed AV1 codec string: "
            if (r2 >= r8) goto L_0x06c5
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r15, r13, r11)
            goto L_0x076f
        L_0x06c5:
            r2 = r10[r7]     // Catch:{ NumberFormatException -> 0x076c }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x076c }
            r1 = r10[r9]     // Catch:{ NumberFormatException -> 0x076c }
            r3 = 0
            java.lang.String r1 = r1.substring(r3, r9)     // Catch:{ NumberFormatException -> 0x076c }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x076c }
            r3 = 3
            r3 = r10[r3]     // Catch:{ NumberFormatException -> 0x076c }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x076c }
            if (r2 == 0) goto L_0x06e6
            java.lang.String r0 = "Unknown AV1 profile: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r2, r0, r11)
            goto L_0x076f
        L_0x06e6:
            if (r3 == r14) goto L_0x06f3
            r2 = 10
            if (r3 == r2) goto L_0x06f3
            java.lang.String r0 = "Unknown AV1 bit depth: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r3, r0, r11)
            goto L_0x076f
        L_0x06f3:
            if (r3 != r14) goto L_0x06f7
            r0 = r7
            goto L_0x070b
        L_0x06f7:
            oOOO0O0O.o0Oo0OoO.Wja3o2vx62 r0 = r0.o000O00
            if (r0 == 0) goto L_0x070a
            byte[] r2 = r0.o0000OOo
            if (r2 != 0) goto L_0x0707
            int r0 = r0.o0000OOO
            r2 = 7
            if (r0 == r2) goto L_0x0707
            r2 = 6
            if (r0 != r2) goto L_0x070a
        L_0x0707:
            r0 = r20
            goto L_0x070b
        L_0x070a:
            r0 = r9
        L_0x070b:
            switch(r1) {
                case 0: goto L_0x0752;
                case 1: goto L_0x0750;
                case 2: goto L_0x074e;
                case 3: goto L_0x074c;
                case 4: goto L_0x0714;
                case 5: goto L_0x0749;
                case 6: goto L_0x0746;
                case 7: goto L_0x0743;
                case 8: goto L_0x0740;
                case 9: goto L_0x073d;
                case 10: goto L_0x073b;
                case 11: goto L_0x0738;
                case 12: goto L_0x0735;
                case 13: goto L_0x0731;
                case 14: goto L_0x072f;
                case 15: goto L_0x072d;
                case 16: goto L_0x0729;
                case 17: goto L_0x0726;
                case 18: goto L_0x0723;
                case 19: goto L_0x0720;
                case 20: goto L_0x071d;
                case 21: goto L_0x071a;
                case 22: goto L_0x0717;
                case 23: goto L_0x0712;
                default: goto L_0x070e;
            }
        L_0x070e:
            r2 = -1
            r6 = -1
            goto L_0x0754
        L_0x0712:
            r6 = 8388608(0x800000, float:1.17549435E-38)
        L_0x0714:
            r2 = -1
            goto L_0x0754
        L_0x0717:
            r6 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x0714
        L_0x071a:
            r6 = 2097152(0x200000, float:2.938736E-39)
            goto L_0x0714
        L_0x071d:
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x0714
        L_0x0720:
            r6 = 524288(0x80000, float:7.34684E-40)
            goto L_0x0714
        L_0x0723:
            r6 = 262144(0x40000, float:3.67342E-40)
            goto L_0x0714
        L_0x0726:
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L_0x0714
        L_0x0729:
            r2 = -1
            r6 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0754
        L_0x072d:
            r6 = r12
            goto L_0x0714
        L_0x072f:
            r6 = r4
            goto L_0x0714
        L_0x0731:
            r2 = -1
            r6 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0754
        L_0x0735:
            r6 = r20
            goto L_0x0714
        L_0x0738:
            r6 = r19
            goto L_0x0714
        L_0x073b:
            r6 = r5
            goto L_0x0714
        L_0x073d:
            r6 = r21
            goto L_0x0714
        L_0x0740:
            r6 = r22
            goto L_0x0714
        L_0x0743:
            r6 = r23
            goto L_0x0714
        L_0x0746:
            r6 = r24
            goto L_0x0714
        L_0x0749:
            r6 = r25
            goto L_0x0714
        L_0x074c:
            r6 = r14
            goto L_0x0714
        L_0x074e:
            r6 = r8
            goto L_0x0714
        L_0x0750:
            r6 = r9
            goto L_0x0714
        L_0x0752:
            r6 = r7
            goto L_0x0714
        L_0x0754:
            if (r6 != r2) goto L_0x075c
            java.lang.String r0 = "Unknown AV1 level: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r1, r0, r11)
            goto L_0x076f
        L_0x075c:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r1.<init>(r0, r2)
            r17 = r1
            goto L_0x076f
        L_0x076c:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r15, r13, r11)
        L_0x076f:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.OooOOOO.DxDJysLV5r(oOOO0O0O.o0OOo0O.Oooo000):android.util.Pair");
    }

    public static void HISPj7KHQ7(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (C4650Oooo0o0.HISPj7KHQ7 < 26 && C4650Oooo0o0.Wja3o2vx62.equals("R9") && arrayList.size() == 1 && ((C4477OooO0o0) arrayList.get(0)).HISPj7KHQ7.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(C4477OooO0o0.cWbN6pumKk("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, (MediaCodecInfo.CodecCapabilities) null, false, true, false, false));
            }
            Collections.sort(arrayList, new C2071OooOOOo(new C4430OooOo0(5), 2));
        }
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (i < 21 && arrayList.size() > 1) {
            String str2 = ((C4477OooO0o0) arrayList.get(0)).HISPj7KHQ7;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new C2071OooOOOo(new C4430OooOo0(6), 2));
            }
        }
        if (i < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((C4477OooO0o0) arrayList.get(0)).HISPj7KHQ7)) {
            arrayList.add((C4477OooO0o0) arrayList.remove(0));
        }
    }

    public static int OyIbF7L6XB() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i;
        if (maxH264DecodableFrameSize == -1) {
            int i2 = 0;
            List BsUTWEAMAI = BsUTWEAMAI(MimeTypes.VIDEO_H264, false, false);
            C4477OooO0o0 oooO0o0 = BsUTWEAMAI.isEmpty() ? null : (C4477OooO0o0) BsUTWEAMAI.get(0);
            if (oooO0o0 != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = oooO0o0.DxDJysLV5r;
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
                i2 = Math.max(i3, C4650Oooo0o0.HISPj7KHQ7 >= 21 ? 345600 : 172800);
            }
            maxH264DecodableFrameSize = i2;
        }
        return maxH264DecodableFrameSize;
    }

    /* JADX WARNING: Removed duplicated region for block: B:73:0x0127 A[SYNTHETIC, Splitter:B:73:0x0127] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0152 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList R7N8DF4OVS(oOOO0O0O.o0OOoo0O.OooOO0O r23, oOOO0O0O.o0OOoo0O.C4480OooOO0o r24) {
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
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ Exception -> 0x0150 }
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
            boolean r8 = cWbN6pumKk(r0, r11, r13, r14)     // Catch:{ Exception -> 0x0150 }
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
            boolean r8 = SJowARcXwM(r0, r14)     // Catch:{ Exception -> 0x0117 }
            r17 = 1
            r8 = r8 ^ 1
            r19 = r8
        L_0x0086:
            boolean r20 = SJowARcXwM(r0, r14)     // Catch:{ Exception -> 0x0117 }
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
            oOOO0O0O.o0OOoo0O.OooO0o0 r0 = oOOO0O0O.o0OOoo0O.C4477OooO0o0.cWbN6pumKk(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x00dc }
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
            oOOO0O0O.o0OOoo0O.OooO0o0 r0 = oOOO0O0O.o0OOoo0O.C4477OooO0o0.cWbN6pumKk(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x0112 }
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
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ Exception -> 0x0150 }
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r7, r0)     // Catch:{ Exception -> 0x0150 }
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r7, r1)     // Catch:{ Exception -> 0x0150 }
            throw r0     // Catch:{ Exception -> 0x0150 }
        L_0x0176:
            return r5
        L_0x0177:
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException r1 = new com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException
            r2 = 0
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.OooOOOO.R7N8DF4OVS(oOOO0O0O.o0OOoo0O.OooOO0O, oOOO0O0O.o0OOoo0O.OooOO0o):java.util.ArrayList");
    }

    public static boolean SJowARcXwM(MediaCodecInfo mediaCodecInfo, String str) {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (OooOo00.cWbN6pumKk(str)) {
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

    public static String Wja3o2vx62(Oooo000 oooo000) {
        Pair DxDJysLV5r;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(oooo000.o0000oO0)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!"video/dolby-vision".equals(oooo000.o0000oO0) || (DxDJysLV5r = DxDJysLV5r(oooo000)) == null) {
            return null;
        }
        int intValue = ((Integer) DxDJysLV5r.first).intValue();
        if (intValue == 16 || intValue == 256) {
            return MimeTypes.VIDEO_H265;
        }
        if (intValue == 512) {
            return MimeTypes.VIDEO_H264;
        }
        return null;
    }

    public static boolean cWbN6pumKk(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = C4650Oooo0o0.Wja3o2vx62;
            if ("a70".equals(str3) || ("Xiaomi".equals(C4650Oooo0o0.eyd3OXAZgV) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = C4650Oooo0o0.Wja3o2vx62;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = C4650Oooo0o0.Wja3o2vx62;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C4650Oooo0o0.eyd3OXAZgV))) {
            String str6 = C4650Oooo0o0.Wja3o2vx62;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C4650Oooo0o0.eyd3OXAZgV)) {
            String str7 = C4650Oooo0o0.Wja3o2vx62;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i > 19 || !C4650Oooo0o0.Wja3o2vx62.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return i > 23 || !MimeTypes.AUDIO_E_AC3_JOC.equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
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
