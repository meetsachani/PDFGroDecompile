package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.if  reason: invalid class name */
public final class Cif {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2389 = 0;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2390 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2391 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f2392;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static final byte[] f2393 = {16, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};

    /* renamed from: ﻐ  reason: contains not printable characters */
    private Cipher f2394;

    /* renamed from: ｋ  reason: contains not printable characters */
    private SecretKey f2395;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Cipher f2396;

    /* renamed from: com.ironsource.adqualitysdk.sdk.i.if$c */
    public class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    static {
        m3420();
        int i = f2390 + 111;
        f2391 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public Cif(byte[] bArr, String str, String str2, String str3) {
        byte[] bArr2;
        try {
            SecretKeyFactory instance = SecretKeyFactory.getInstance(m3418(new int[]{1280114910, 1420891292, -1865340549, 502981028, -1252897821, -1563289652, -1538229356, -2018333098, -6739012, 207910317, -955188114, -1785488789, 1684180172, -520588770, -792884385, 365993992}, 28 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern());
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str2);
            sb.append(str3);
            bArr2 = instance.generateSecret(new PBEKeySpec(sb.toString().toCharArray(), bArr, 1024, 256)).getEncoded();
        } catch (GeneralSecurityException unused) {
            ij.m3449(m3418(new int[]{-797859919, 29006907, -364579138, -599361732, -767105784, 962955254, 1878500287, 324931926, -1807945289, -1529637017}, Color.red(0) + 19).intern(), m3418(new int[]{-1158636369, -682445850, -1986295584, -651027725, -124578501, -1963469623, 414187190, -1644409252, 929283396, 742870093, -1709360850, 2061825394, -1482378200, -108856390, -1852403290, 2091529383, 1509637337, -1427421085, -1467314460, -65279691, 1824829871, 1079424286, -865738892, -1352773047, 432177559, -845127875, 1814619009, 702209289, 1288234021, -1424151640}, 59 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern());
            try {
                MessageDigest instance2 = MessageDigest.getInstance(m3418(new int[]{-93192216, 220965352}, (Process.myPid() >> 22) + 3).intern());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(str2);
                sb2.append(str3);
                char[] charArray = sb2.toString().toCharArray();
                for (char c2 : charArray) {
                    instance2.update((byte) c2);
                }
                bArr2 = instance2.digest();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(m3418(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, 18 - MotionEvent.axisFromString("")).intern(), e);
            }
        }
        this.f2395 = new SecretKeySpec(bArr2, m3419(View.resolveSizeAndState(0, 0, 0) + 2, 3 - TextUtils.getCapsMode("", 0, 0), 239 - TextUtils.getTrimmedLength(""), "�\u000b￹", false).intern());
        m3421();
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m3418(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2392.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c2 = (char) (i3 >> 16);
                        cArr[0] = c2;
                        char c3 = (char) i3;
                        cArr[1] = c3;
                        char c4 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c4;
                        char c5 = (char) iArr[i2 + 1];
                        cArr[3] = c5;
                        d.f1609 = (c2 << 16) + c3;
                        d.f1607 = (c4 << 16) + c5;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3419(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r7) goto L_0x0031
            char r3 = r9[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r8
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f2389     // Catch:{ all -> 0x002f }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = r3 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
            goto L_0x0010
        L_0x002f:
            r6 = move-exception
            goto L_0x0067
        L_0x0031:
            if (r6 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r10 == 0) goto L_0x0060
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r8 >= r7) goto L_0x005f
            int r9 = r7 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r8] = r9     // Catch:{ all -> 0x002f }
            int r8 = r8 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
            goto L_0x004e
        L_0x005f:
            r1 = r6
        L_0x0060:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
            r6.<init>(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return r6
        L_0x0067:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.Cif.m3419(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3420() {
        f2392 = new int[]{-1896214613, 2127242605, -1536685129, -1657588159, -976414816, 1732588032, 161688155, -1403771074, -354302858, -217287067, -1657287664, -1068741588, 2096767000, -258481901, 867071361, 2066291674, 7280096, 1165247082};
        f2389 = 167;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m3421() {
        try {
            Cipher instance = Cipher.getInstance(m3419((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 14, (KeyEvent.getMaxKeyCode() >> 16) + 20, TextUtils.indexOf("", '0') + 246, "\u0002￧\u0005￵�\u0002￡￵￴￵￡\u0005￷￳\u0019 \u001b\u0016\u0016\u0013", true).intern());
            this.f2396 = instance;
            SecretKey secretKey = this.f2395;
            byte[] bArr = f2393;
            instance.init(1, secretKey, new IvParameterSpec(bArr));
            Cipher instance2 = Cipher.getInstance(m3419(((Process.getThreadPriority(0) + 20) >> 6) + 14, 21 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 245, "\u0002￧\u0005￵�\u0002￡￵￴￵￡\u0005￷￳\u0019 \u001b\u0016\u0016\u0013", true).intern());
            this.f2394 = instance2;
            instance2.init(2, this.f2395, new IvParameterSpec(bArr));
            int i = f2391 + 15;
            f2390 = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(m3419(TextUtils.indexOf("", '0', 0) + 19, 21 - (ViewConfiguration.getScrollBarSize() >> 8), 263 - (ViewConfiguration.getEdgeSlop() >> 16), "\u0001\f\t\u0004￀\u0005\u000e\u0016\t\u0012\u000f\u000e\r\u0005\u000e\u0014￀ￒ￩\u000e\u0016", false).intern(), e);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final synchronized String m3422(String str) {
        int i = f2391 + 53;
        f2390 = i % 128;
        if (i % 2 != 0) {
            TextUtils.isEmpty(str);
            throw null;
        } else if (TextUtils.isEmpty(str)) {
            int i2 = f2390 + 15;
            f2391 = i2 % 128;
            if (i2 % 2 != 0) {
                return str;
            }
            throw null;
        } else {
            try {
                Cipher cipher = this.f2396;
                StringBuilder sb = new StringBuilder();
                sb.append(m3418(new int[]{2043117472, 641829778, 1990519235, 684905461, 1388929520, 1753104975, 490006985, 1687842971, 2063337078, -877454261, 1613003732, -293300188, -602252618, -1656518620, 1631285525, 1667316604, -1089604707, -1486799041, 1363312622, 1630588962}, Color.red(0) + 40).intern());
                sb.append(str);
                String r10 = ic.m3411(cipher.doFinal(sb.toString().getBytes(m3418(new int[]{905371306, -2106664431, 388150726, 1685793678}, Color.alpha(0) + 5).intern())));
                int i3 = f2391 + 85;
                f2390 = i3 % 128;
                if (i3 % 2 == 0) {
                    return r10;
                }
                throw null;
            } catch (UnsupportedEncodingException e) {
                m3421();
                throw new RuntimeException(m3418(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, 20 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))).intern(), e);
            } catch (GeneralSecurityException e2) {
                m3421();
                throw new RuntimeException(m3418(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), e2);
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final synchronized String m3423(String str) throws c {
        f2391 = (f2390 + 71) % 128;
        if (TextUtils.isEmpty(str)) {
            f2391 = (f2390 + 19) % 128;
            return null;
        }
        try {
            String str2 = new String(this.f2394.doFinal(ic.m3405(str)), m3418(new int[]{905371306, -2106664431, 388150726, 1685793678}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 5).intern());
            if (str2.indexOf(m3418(new int[]{2043117472, 641829778, 1990519235, 684905461, 1388929520, 1753104975, 490006985, 1687842971, 2063337078, -877454261, 1613003732, -293300188, -602252618, -1656518620, 1631285525, 1667316604, -1089604707, -1486799041, 1363312622, 1630588962}, 40 - KeyEvent.normalizeMetaState(0)).intern()) == 0) {
                String substring = str2.substring(m3418(new int[]{2043117472, 641829778, 1990519235, 684905461, 1388929520, 1753104975, 490006985, 1687842971, 2063337078, -877454261, 1613003732, -293300188, -602252618, -1656518620, 1631285525, 1667316604, -1089604707, -1486799041, 1363312622, 1630588962}, 40 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern().length(), str2.length());
                f2390 = (f2391 + 63) % 128;
                return substring;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m3418(new int[]{-842891615, 1282063807, -588598648, 61924727, -163463065, 878720347, -1129801317, 1149510841, -821243647, -1077460302, -725633011, 217000206, -1602328741, 1399756679, 81061204, 867510742, 953822853, 1329108673, 1153541259, 1732155424}, 38 - TextUtils.lastIndexOf("", '0', 0)).intern());
            sb.append(str);
            throw new c(sb.toString());
        } catch (ie e) {
            m3421();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e.getMessage());
            sb2.append(m3419(Color.argb(0, 0, 0, 0) + 1, TextUtils.indexOf("", "", 0, 0) + 1, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 225, "\u0000", false).intern());
            sb2.append(str);
            throw new c(sb2.toString());
        } catch (IllegalBlockSizeException e2) {
            m3421();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e2.getMessage());
            sb3.append(m3419(1 - View.MeasureSpec.getMode(0), -ImageFormat.getBitsPerPixel(0), 226 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), "\u0000", false).intern());
            sb3.append(str);
            throw new c(sb3.toString());
        } catch (BadPaddingException e3) {
            m3421();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(e3.getMessage());
            sb4.append(m3419((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1, TextUtils.getCapsMode("", 0, 0) + 1, 226 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), "\u0000", false).intern());
            sb4.append(str);
            throw new c(sb4.toString());
        } catch (UnsupportedEncodingException e4) {
            throw new RuntimeException(m3418(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, View.getDefaultSize(0, 0) + 19).intern(), e4);
        }
    }
}
