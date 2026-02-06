package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONException;
import org.json.JSONObject;

public final class jw {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f2816 = {'p', 'n', 'v', 'c', 'C', 'o', 'u', 'l', 'd', '\'', 't', ' ', 'a', 'e', 'r', 's', 'i', 'f', 'j', '.', ':', 'm', 'q', 'y', 'k', 'S', 'T', 'b', 'E', 'x', 'w', 'z', '{', '|', '}', '~'};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2817 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f2818 = null;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f2819 = '\u0006';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2820 = 1;

    static {
        char[] cArr = new char[Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE];
        // fill-array-data instruction
        cArr[0] = 81;
        cArr[1] = 185;
        cArr[2] = 209;
        cArr[3] = 195;
        cArr[4] = 197;
        cArr[5] = 207;
        cArr[6] = 203;
        cArr[7] = 208;
        cArr[8] = 133;
        cArr[9] = 124;
        cArr[10] = 50;
        cArr[11] = 129;
        cArr[12] = 134;
        cArr[13] = 50;
        cArr[14] = 129;
        cArr[15] = 120;
        cArr[16] = 128;
        cArr[17] = 123;
        cArr[18] = 50;
        cArr[19] = 118;
        cArr[20] = 91;
        cArr[21] = 119;
        cArr[22] = 126;
        cArr[23] = 118;
        cArr[24] = 128;
        cArr[25] = 135;
        cArr[26] = 116;
        cArr[27] = 50;
        cArr[28] = 118;
        cArr[29] = 118;
        cArr[30] = 115;
        cArr[31] = 50;
        cArr[32] = 134;
        cArr[33] = 57;
        cArr[34] = 128;
        cArr[35] = 118;
        cArr[36] = 126;
        cArr[37] = 135;
        cArr[38] = 129;
        cArr[39] = 85;
        cArr[40] = 128;
        cArr[41] = 129;
        cArr[42] = 55;
        cArr[43] = 112;
        cArr[44] = 55;
        cArr[45] = 111;
        cArr[46] = 109;
        cArr[47] = 111;
        cArr[48] = 112;
        cArr[49] = 107;
        cArr[50] = 113;
        cArr[51] = 81;
        cArr[52] = 82;
        cArr[53] = 116;
        cArr[54] = 113;
        cArr[55] = 117;
        cArr[56] = 111;
        cArr[57] = 115;
        cArr[58] = 124;
        cArr[59] = 121;
        cArr[60] = 116;
        cArr[61] = 77;
        cArr[62] = 75;
        cArr[63] = 109;
        cArr[64] = 107;
        cArr[65] = 73;
        cArr[66] = 83;
        cArr[67] = 86;
        cArr[68] = 83;
        cArr[69] = 114;
        cArr[70] = 113;
        cArr[71] = 121;
        cArr[72] = 123;
        cArr[73] = 98;
        cArr[74] = 58;
        cArr[75] = 54;
        cArr[76] = 95;
        cArr[77] = 121;
        cArr[78] = 121;
        cArr[79] = 123;
        cArr[80] = 116;
        cArr[81] = 75;
        cArr[82] = 48;
        cArr[83] = 87;
        cArr[84] = 119;
        cArr[85] = 122;
        cArr[86] = 119;
        cArr[87] = 78;
        cArr[88] = 80;
        cArr[89] = 122;
        cArr[90] = 83;
        cArr[91] = 75;
        cArr[92] = 114;
        cArr[93] = 112;
        cArr[94] = 112;
        cArr[95] = 80;
        cArr[96] = 84;
        cArr[97] = 172;
        cArr[98] = 46;
        cArr[99] = 133;
        cArr[100] = 172;
        cArr[101] = 166;
        cArr[102] = 127;
        cArr[103] = 133;
        cArr[104] = 167;
        cArr[105] = 162;
        cArr[106] = 160;
        cArr[107] = 163;
        cArr[108] = 163;
        cArr[109] = 163;
        cArr[110] = 130;
        cArr[111] = 126;
        cArr[112] = 162;
        cArr[113] = 160;
        cArr[114] = 162;
        cArr[115] = 163;
        cArr[116] = 158;
        cArr[117] = 164;
        cArr[118] = 132;
        cArr[119] = 134;
        cArr[120] = 168;
        cArr[121] = 162;
        cArr[122] = 127;
        cArr[123] = 134;
        cArr[124] = 137;
        cArr[125] = 134;
        cArr[126] = 165;
        cArr[127] = 164;
        cArr[128] = 172;
        cArr[129] = 174;
        cArr[130] = 149;
        cArr[131] = 101;
        cArr[132] = 196;
        cArr[133] = 224;
        cArr[134] = 265;
        cArr[135] = 272;
        cArr[136] = 270;
        cArr[137] = 270;
        cArr[138] = 244;
        cArr[139] = 203;
        cArr[140] = 190;
        cArr[141] = 33;
        cArr[142] = 89;
        cArr[143] = 114;
        cArr[144] = 112;
        cArr[145] = 104;
        cArr[146] = 105;
        cArr[147] = 74;
        cArr[148] = 77;
        cArr[149] = 74;
        cArr[150] = 64;
        cArr[151] = 98;
        cArr[152] = 100;
        cArr[153] = 66;
        cArr[154] = 64;
        cArr[155] = 104;
        cArr[156] = 112;
        cArr[157] = 72;
        cArr[158] = 71;
        cArr[159] = 103;
        cArr[160] = 103;
        cArr[161] = 105;
        cArr[162] = 66;
        cArr[163] = 68;
        cArr[164] = 107;
        cArr[165] = 106;
        cArr[166] = 106;
        cArr[167] = 71;
        cArr[168] = 74;
        cArr[169] = 113;
        cArr[170] = 71;
        cArr[171] = 69;
        cArr[172] = 110;
        cArr[173] = 113;
        cArr[174] = 110;
        cArr[175] = 78;
        cArr[176] = 39;
        cArr[177] = 66;
        cArr[178] = 107;
        cArr[179] = 114;
        cArr[180] = 112;
        cArr[181] = 112;
        cArr[182] = 86;
        cArr[183] = 45;
        cArr[184] = 159;
        cArr[185] = 315;
        cArr[186] = 307;
        cArr[187] = 304;
        cArr[188] = 310;
        cArr[189] = 278;
        cArr[190] = 274;
        cArr[191] = 307;
        cArr[192] = 302;
        cArr[193] = 303;
        cArr[194] = 304;
        cArr[195] = 308;
        cArr[196] = 306;
        cArr[197] = 299;
        cArr[198] = 291;
        cArr[199] = 297;
        cArr[200] = 315;
        cArr[201] = 307;
        cArr[202] = 304;
        cArr[203] = 294;
        cArr[204] = 262;
        cArr[205] = 277;
        cArr[206] = 304;
        cArr[207] = 308;
        cArr[208] = 306;
        cArr[209] = 299;
        cArr[210] = 307;
        cArr[211] = 276;
        cArr[212] = 270;
        cArr[213] = 272;
        cArr[214] = 48;
        f2818 = cArr;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static boolean m3776(Context context, String str) {
        f2817 = (f2820 + 101) % 128;
        if (context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        f2820 = (f2817 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3777(boolean r12, int[] r13, java.lang.String r14) {
        /*
            if (r14 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r14 = r14.getBytes(r0)
        L_0x0008:
            byte[] r14 = (byte[]) r14
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x0038 }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x0038 }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x0038 }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x0038 }
            char[] r8 = f2818     // Catch:{ all -> 0x0038 }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
            if (r14 == 0) goto L_0x0049
            char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            r8 = r1
        L_0x0027:
            int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r10 >= r4) goto L_0x0048
            byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
            if (r11 != r3) goto L_0x003a
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
            goto L_0x0041
        L_0x0038:
            r12 = move-exception
            goto L_0x008b
        L_0x003a:
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
        L_0x0041:
            char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
            int r10 = r10 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
            goto L_0x0027
        L_0x0048:
            r9 = r2
        L_0x0049:
            if (r7 <= 0) goto L_0x0058
            char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
        L_0x0058:
            if (r12 == 0) goto L_0x006f
            char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x005e:
            int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r14 >= r4) goto L_0x006e
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
            r12[r14] = r2     // Catch:{ all -> 0x0038 }
            int r14 = r14 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
            goto L_0x005e
        L_0x006e:
            r9 = r12
        L_0x006f:
            if (r6 <= 0) goto L_0x0084
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x0073:
            int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r12 >= r4) goto L_0x0084
            char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
            r1 = r13[r5]     // Catch:{ all -> 0x0038 }
            int r14 = r14 - r1
            char r14 = (char) r14     // Catch:{ all -> 0x0038 }
            r9[r12] = r14     // Catch:{ all -> 0x0038 }
            int r12 = r12 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
            goto L_0x0073
        L_0x0084:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
            r12.<init>(r9)     // Catch:{ all -> 0x0038 }
            monitor-exit(r0)     // Catch:{ all -> 0x0038 }
            return r12
        L_0x008b:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jw.m3777(boolean, int[], java.lang.String):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static String m3779(Context context) {
        String packageName;
        PackageInfo packageInfo;
        int i = f2817 + 117;
        f2820 = i % 128;
        if (i % 2 == 0) {
            PackageManager packageManager = context.getPackageManager();
            packageName = context.getPackageName();
            try {
                packageInfo = packageManager.getPackageInfo(packageName, 1);
            } catch (PackageManager.NameNotFoundException e) {
                String intern = m3777(false, new int[]{0, 8, 97, 0}, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m3777(true, new int[]{98, 33, 60, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern());
                sb.append(packageName);
                sb.append(m3777(false, new int[]{Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10, 158, 9}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000").intern());
                sb.append(e.getLocalizedMessage());
                n.m3952(intern, sb.toString());
                return null;
            }
        } else {
            PackageManager packageManager2 = context.getPackageManager();
            packageName = context.getPackageName();
            packageInfo = packageManager2.getPackageInfo(packageName, 0);
        }
        String str = packageInfo.versionName;
        f2820 = (f2817 + 27) % 128;
        return str;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3775(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        f2820 = (f2817 + 97) % 128;
        String intern = m3777(false, new int[]{0, 8, 97, 0}, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001").intern();
        String packageName = context.getPackageName();
        try {
            jSONObject2.put(m3778((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 90), "\u0001\u0002", 2 - View.resolveSizeAndState(0, 0, 0)).intern(), packageName);
        } catch (JSONException e) {
            n.m3958(intern, m3777(true, new int[]{8, 34, 18, 32}, (String) null).intern(), e);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject2.put(m3777(false, new int[]{42, 2, 12, 0}, "\u0001\u0001").intern(), packageManager.getInstallerPackageName(packageName));
        } catch (JSONException e2) {
            StringBuilder sb = new StringBuilder();
            sb.append(m3777(true, new int[]{44, 52, 9, 30}, "\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000").intern());
            sb.append(e2.getLocalizedMessage());
            n.m3952(intern, sb.toString());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject2.put(m3778((byte) (Drawable.resolveOpacity(0, 0) + 8), "\u0003\u0004", 1 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), Integer.toString(packageInfo.versionCode));
            jSONObject2.put(m3777(true, new int[]{96, 2, 58, 0}, "\u0000\u0000").intern(), packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e3) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m3777(true, new int[]{98, 33, 60, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern());
            sb2.append(packageName);
            sb2.append(m3777(false, new int[]{Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10, 158, 9}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000").intern());
            sb2.append(e3.getLocalizedMessage());
            n.m3952(intern, sb2.toString());
        } catch (JSONException e4) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m3778((byte) (51 - TextUtils.lastIndexOf("", '0', 0)), "\u0005\u0000\u0007\b\u0007\u0002\n\u000b\u0006\u0011\u0006\u0011¤¤\b\u0005\u000e\u000f\u0010\u0011\u0000\u0002\n\u0011\u0005\r\u000b\u0011\u000b\u0004\u0006\u0017\u0011\u0003\u0007\u0019\u0007\u0011¦¦\u0002\u0011\u0017\b", TextUtils.getTrimmedLength("") + 46).intern());
            sb3.append(e4.getLocalizedMessage());
            n.m3952(intern, sb3.toString());
        }
        try {
            jSONObject2.put(m3778((byte) (74 - (Process.myTid() >> 22)), "\u0007\u0002", (ViewConfiguration.getFadingEdgeLength() >> 16) + 2).intern(), packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
            int i = f2817 + 57;
            f2820 = i % 128;
            if (i % 2 == 0) {
                int i2 = 68 / 0;
            }
        } catch (PackageManager.NameNotFoundException e5) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m3777(true, new int[]{98, 33, 60, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern());
            sb4.append(packageName);
            sb4.append(m3777(false, new int[]{Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10, 158, 9}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000").intern());
            sb4.append(e5.getLocalizedMessage());
            n.m3952(intern, sb4.toString());
        } catch (JSONException e6) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(m3777(false, new int[]{ModuleDescriptor.MODULE_VERSION, 43, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000").intern());
            sb5.append(e6.getLocalizedMessage());
            n.m3952(intern, sb5.toString());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3778(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f2816     // Catch:{ all -> 0x001e }
            char r2 = f2819     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jw.m3778(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static String m3774() {
        f2820 = (f2817 + 65) % 128;
        try {
            Class.forName(m3777(true, new int[]{184, 30, 197, 9}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001").intern());
            String intern = m3778((byte) (37 - Color.red(0)), "", Color.rgb(0, 0, 0) + 16777217).intern();
            int i = f2820 + 77;
            f2817 = i % 128;
            if (i % 2 != 0) {
                int i2 = 6 / 0;
            }
            return intern;
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName(m3778((byte) (94 - ImageFormat.getBitsPerPixel(0)), "\u0004\u0000\u0016\u0014\u0011\u000f\u0000\u0002\u0011\u0003\b\f\u0001\u000f\u0012\r\n\u0014\f\u0012\n\r\u000b\u0016\u000e\t\u0019\u0012\u000e\t\u0019\u0012\r\u0011\r\u0014\u001d\u0001\u0003\u0017\u0006\r \u0014\u000f\u0000\u000f\u0019\u000f\u0000\u0019\u001d\u001c\u000b\u0013\u0007\u0010\u0011\u0000\u0002", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 59).intern());
                return m3777(true, new int[]{Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 1, 0, 1}, "\u0001").intern();
            } catch (ClassNotFoundException unused2) {
                return m3778((byte) (TextUtils.indexOf("", "", 0) + 38), "", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1).intern();
            }
        }
    }
}
