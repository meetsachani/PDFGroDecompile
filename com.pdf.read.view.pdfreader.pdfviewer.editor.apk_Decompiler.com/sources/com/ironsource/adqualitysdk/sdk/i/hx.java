package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;

public final class hx<T> extends cz implements ck, ht<T> {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2337 = 0;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int[] f2338 = {-1756802235, -1064028084, -750845654, -88022561, -986125088, -1378334124, 2030642054, -70982709, 1155652130, -1155944456, 322288988, -1509271477, -776707607, -514941796, -609881498, -1611498786, 870276461, 2009668450};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2339 = 10;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2340 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private Collection f2341;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Object f2342;

    /* renamed from: ｋ  reason: contains not printable characters */
    private ht f2343;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Map f2344;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Field f2345;

    public hx(Field field, Object obj, ht htVar) {
        this.f2345 = field;
        this.f2342 = obj;
        this.f2343 = htVar;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private Object m3329() {
        int i = (f2340 + 41) % 128;
        f2337 = i;
        Object obj = this.f2342;
        int i2 = i + 79;
        f2340 = i2 % 128;
        if (i2 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private ht m3330() {
        int i = f2340 + 57;
        f2337 = i % 128;
        if (i % 2 == 0) {
            return this.f2343;
        }
        int i2 = 95 / 0;
        return this.f2343;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private Map m3331() {
        int i = f2337 + 109;
        f2340 = i % 128;
        if (i % 2 != 0) {
            return this.f2344;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private Collection m3332() {
        int i = f2337;
        Collection collection = this.f2341;
        f2340 = (i + 99) % 128;
        return collection;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean m3334() {
        int i = f2340;
        int i2 = i + 79;
        f2337 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        } else if (this.f2341 != null) {
            return true;
        } else {
            int i3 = i + 41;
            f2337 = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean m3335() {
        int i = f2340;
        int i2 = (i + 53) % 128;
        f2337 = i2;
        if (this.f2345 != null) {
            f2337 = (i + 59) % 128;
            return true;
        }
        f2340 = (i2 + 23) % 128;
        return false;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m3336(T t) {
        f2337 = (f2340 + 55) % 128;
        if (m3335()) {
            f2337 = (f2340 + 79) % 128;
            try {
                this.f2345.set(this.f2342, t);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean m3338() {
        if (this.f2344 != null) {
            f2337 = (f2340 + 27) % 128;
            return true;
        }
        f2337 = (f2340 + 81) % 128;
        return false;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final T m3339() {
        int i = f2337 + 105;
        f2340 = i % 128;
        if (i % 2 == 0) {
            m3335();
            throw null;
        } else if (m3335()) {
            try {
                return this.f2345.get(this.f2342);
            } catch (Exception unused) {
            }
        } else {
            if (m3334() || m3338()) {
                T t = this.f2342;
                f2340 = (f2337 + 67) % 128;
                return t;
            }
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3333(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2339     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hx.m3333(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3337(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2338.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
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

    public hx(Collection collection, Object obj, ht htVar) {
        this.f2341 = collection;
        this.f2342 = obj;
        this.f2343 = htVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Field m3341() {
        int i = f2337 + 67;
        int i2 = i % 128;
        f2340 = i2;
        if (i % 2 != 0) {
            Field field = this.f2345;
            int i3 = i2 + 119;
            f2337 = i3 % 128;
            if (i3 % 2 == 0) {
                return field;
            }
            throw null;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0153, code lost:
        if (r12.equals(m3333((android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 2, 6 - (android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 111, "\u000e\u0004\u000b￼￨", true).intern()) != false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x01b9, code lost:
        switch(r14) {
            case 0: goto L_0x01fb;
            case 1: goto L_0x01f1;
            case 2: goto L_0x01e8;
            case 3: goto L_0x01e3;
            case 4: goto L_0x01da;
            case 5: goto L_0x01d5;
            case 6: goto L_0x01cc;
            case 7: goto L_0x01c7;
            case 8: goto L_0x01c2;
            case 9: goto L_0x01bd;
            default: goto L_0x01bc;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x01bc, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0041, code lost:
        if (r12.equals(m3337(new int[]{-9129617, 487998792, -115228640, -1091819963}, 6 - android.text.TextUtils.indexOf("", '0', 0)).intern()) != false) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x01c1, code lost:
        return m3329();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x01c6, code lost:
        return m3330();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x01cb, code lost:
        return m3331();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01d4, code lost:
        return java.lang.Boolean.valueOf(m3338());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01d9, code lost:
        return m3332();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0043, code lost:
        r14 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01e2, code lost:
        return java.lang.Boolean.valueOf(m3334());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01e7, code lost:
        return m3341();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01f0, code lost:
        return java.lang.Boolean.valueOf(m3335());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01f1, code lost:
        m3336(com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, java.lang.Object.class));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01fa, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01ff, code lost:
        return m3339();
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m3340(java.lang.String r12, java.util.List<java.lang.Object> r13, com.ironsource.adqualitysdk.sdk.i.ch r14) {
        /*
            r11 = this;
            r14 = 6
            r0 = 8
            int r1 = f2337
            int r1 = r1 + 13
            int r1 = r1 % 128
            f2340 = r1
            int r1 = r12.hashCode()
            r2 = 0
            r3 = 3
            r4 = 9
            r5 = 48
            r6 = 7
            r7 = 2
            java.lang.String r8 = ""
            r9 = 1
            r10 = 0
            switch(r1) {
                case -2039060844: goto L_0x0198;
                case -1661939189: goto L_0x017b;
                case -1249356250: goto L_0x0156;
                case 100472786: goto L_0x012c;
                case 429960040: goto L_0x0108;
                case 700591008: goto L_0x00d3;
                case 1406685743: goto L_0x00a5;
                case 1953253188: goto L_0x006f;
                case 1967798203: goto L_0x0046;
                case 2058833392: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x01b7
        L_0x0020:
            r0 = -115228640(0xfffffffff921c020, float:-5.2491035E34)
            r1 = -1091819963(0xffffffffbeec2645, float:-0.46122947)
            r2 = -9129617(0xffffffffff74b16f, float:-3.2525292E38)
            r3 = 487998792(0x1d164548, float:1.9888152E-21)
            int[] r0 = new int[]{r2, r3, r0, r1}
            int r1 = android.text.TextUtils.indexOf(r8, r5, r10)
            int r14 = r14 - r1
            java.lang.String r14 = m3337(r0, r14)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x01b7
        L_0x0043:
            r14 = r7
            goto L_0x01b8
        L_0x0046:
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r14 = r14 >> r0
            int r14 = r14 + r3
            int r1 = android.text.TextUtils.indexOf(r8, r8, r10, r10)
            int r1 = r1 + r0
            int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r0 = r0 >> 16
            int r0 = r0 + 113
            java.lang.String r2 = "\r￾\u0000￾\u000e\u0005￺￯"
            java.lang.String r14 = m3333(r14, r1, r0, r2, r9)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            r12 = r12 ^ r9
            if (r12 == 0) goto L_0x006c
            goto L_0x01b7
        L_0x006c:
            r14 = r10
            goto L_0x01b8
        L_0x006f:
            int r14 = android.text.TextUtils.getOffsetBefore(r8, r10)
            int r14 = r14 + r9
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r0 = r0 + r6
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r1 = r1 >> 24
            int r1 = r1 + 110
            java.lang.String r2 = "\u0000\u0003\u0001\u0010￢\u0005\u0001\b"
            java.lang.String r14 = m3333(r14, r0, r1, r2, r10)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            r12 = r12 ^ r9
            if (r12 == 0) goto L_0x0096
            goto L_0x01b7
        L_0x0096:
            int r12 = f2337
            int r12 = r12 + 87
            int r14 = r12 % 128
            f2340 = r14
            int r12 = r12 % r7
            if (r12 != 0) goto L_0x00a2
            goto L_0x0043
        L_0x00a2:
            r14 = r3
            goto L_0x01b8
        L_0x00a5:
            r14 = -288024374(0xffffffffeed518ca, float:-3.2975138E28)
            r0 = 595061977(0x2377ecd9, float:1.3440051E-17)
            r1 = 111853097(0x6aabe29, float:6.422631E-35)
            r2 = -1302632757(0xffffffffb25b66cb, float:-1.277085E-8)
            int[] r14 = new int[]{r1, r2, r14, r0}
            int r0 = android.text.TextUtils.lastIndexOf(r8, r5, r10, r10)
            int r0 = r0 + r4
            java.lang.String r14 = m3337(r14, r0)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x01b7
            int r12 = f2337
            int r12 = r12 + 73
            int r12 = r12 % 128
            f2340 = r12
            r14 = r9
            goto L_0x01b8
        L_0x00d3:
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r14 = r14 >> r0
            int r14 = r14 + r6
            int r1 = android.view.View.resolveSize(r10, r10)
            int r1 = r1 + r4
            int r2 = android.graphics.Color.red(r10)
            int r2 = 114 - r2
            java.lang.String r3 = "\f￨￹\n�\u0006\f￿�"
            java.lang.String r14 = m3333(r14, r1, r2, r3, r10)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == r9) goto L_0x00f6
            goto L_0x01b7
        L_0x00f6:
            int r12 = f2337
            int r12 = r12 + 47
            int r14 = r12 % 128
            f2340 = r14
            int r12 = r12 % r7
            if (r12 != 0) goto L_0x0105
            r14 = 119(0x77, float:1.67E-43)
            goto L_0x01b8
        L_0x0105:
            r14 = r0
            goto L_0x01b8
        L_0x0108:
            int r14 = android.view.MotionEvent.axisFromString(r8)
            int r14 = -r14
            int r0 = android.view.Gravity.getAbsoluteGravity(r10, r10)
            int r0 = r0 + 12
            int r1 = android.text.TextUtils.getCapsMode(r8, r10, r10)
            int r1 = 114 - r1
            java.lang.String r2 = "\u0001\u0006\u0007\u0001\f￻�\u0004\u0004\u0007ￛ\u000b"
            java.lang.String r14 = m3333(r14, r0, r1, r2, r9)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x01b7
            r14 = 4
            goto L_0x01b8
        L_0x012c:
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r0 = r0 >> 16
            int r0 = r0 + r7
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r1 = 6 - r1
            float r3 = android.util.TypedValue.complexToFloat(r10)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            int r2 = r2 + 111
            java.lang.String r3 = "\u000e\u0004\u000b￼￨"
            java.lang.String r0 = m3333(r0, r1, r2, r3, r9)
            java.lang.String r0 = r0.intern()
            boolean r12 = r12.equals(r0)
            if (r12 == 0) goto L_0x01b7
            goto L_0x01b8
        L_0x0156:
            r14 = -742401634(0xffffffffd3bfd99e, float:-1.64797953E12)
            r0 = 1965219871(0x7522e01f, float:2.064692E32)
            r1 = -755406165(0xffffffffd2f96aab, float:-5.35618224E11)
            r2 = -89422357(0xfffffffffaab85eb, float:-4.4529947E35)
            int[] r14 = new int[]{r1, r2, r14, r0}
            int r0 = android.text.TextUtils.lastIndexOf(r8, r5)
            int r0 = r0 + r6
            java.lang.String r14 = m3337(r14, r0)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x01b7
            r14 = r6
            goto L_0x01b8
        L_0x017b:
            int[] r14 = new int[r14]
            r14 = {-848309434, 319469, -1229980542, -973606584, -1146867756, 1511320323} // fill-array
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 >> 16
            int r0 = r0 + 11
            java.lang.String r14 = m3337(r14, r0)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x01b7
            r14 = r4
            goto L_0x01b8
        L_0x0198:
            int[] r0 = new int[r0]
            r0 = {-1856470131, 1665334258, -1789766053, 588603745, -1518782159, -1617830766, 1100275572, 1847435675} // fill-array
            int r1 = android.os.Process.getThreadPriority(r10)
            int r1 = r1 + 20
            int r14 = r1 >> 6
            int r14 = r14 + 13
            java.lang.String r14 = m3337(r0, r14)
            java.lang.String r14 = r14.intern()
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x01b7
            r14 = 5
            goto L_0x01b8
        L_0x01b7:
            r14 = -1
        L_0x01b8:
            r12 = 0
            switch(r14) {
                case 0: goto L_0x01fb;
                case 1: goto L_0x01f1;
                case 2: goto L_0x01e8;
                case 3: goto L_0x01e3;
                case 4: goto L_0x01da;
                case 5: goto L_0x01d5;
                case 6: goto L_0x01cc;
                case 7: goto L_0x01c7;
                case 8: goto L_0x01c2;
                case 9: goto L_0x01bd;
                default: goto L_0x01bc;
            }
        L_0x01bc:
            return r12
        L_0x01bd:
            java.lang.Object r12 = r11.m3329()
            return r12
        L_0x01c2:
            com.ironsource.adqualitysdk.sdk.i.ht r12 = r11.m3330()
            return r12
        L_0x01c7:
            java.util.Map r12 = r11.m3331()
            return r12
        L_0x01cc:
            boolean r12 = r11.m3338()
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L_0x01d5:
            java.util.Collection r12 = r11.m3332()
            return r12
        L_0x01da:
            boolean r12 = r11.m3334()
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L_0x01e3:
            java.lang.reflect.Field r12 = r11.m3341()
            return r12
        L_0x01e8:
            boolean r12 = r11.m3335()
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L_0x01f1:
            java.lang.Class<java.lang.Object> r14 = java.lang.Object.class
            java.lang.Object r13 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r14)
            r11.m3336(r13)
            return r12
        L_0x01fb:
            java.lang.Object r12 = r11.m3339()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hx.m3340(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    public hx(Map map, Object obj, ht htVar) {
        this.f2344 = map;
        this.f2342 = obj;
        this.f2343 = htVar;
    }
}
