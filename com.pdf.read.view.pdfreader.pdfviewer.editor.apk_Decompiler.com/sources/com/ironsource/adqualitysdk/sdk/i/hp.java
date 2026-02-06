package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.hm;
import java.util.ArrayList;
import java.util.List;

public class hp extends hm {
    /* access modifiers changed from: private */

    /* renamed from: ﮐ  reason: contains not printable characters */
    public int f2299;
    /* access modifiers changed from: private */

    /* renamed from: ﱟ  reason: contains not printable characters */
    public List<Class> f2300 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: ﺙ  reason: contains not printable characters */
    public boolean f2301;
    /* access modifiers changed from: private */

    /* renamed from: ｋ  reason: contains not printable characters */
    public Class f2302;

    public hp() {
        super.m3205();
        this.f2302 = null;
        this.f2299 = 0;
        this.f2301 = true;
        this.f2300.clear();
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final Class m3231() {
        return this.f2302;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final boolean m3232() {
        return this.f2301;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final int m3233() {
        return this.f2299;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final List<Class> m3234() {
        return this.f2300;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3236(Class cls) {
        this.f2302 = cls;
    }

    public static class e extends hm.c implements ck {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static long f2303 = -4304465796164666085L;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2304 = 1;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static char[] f2305 = {'s', 15742, 31298, 46853, 62485, 12791, 28359, 44009, 59575, 9653, 25447, 41031, 56608, 's', 15728, 31327, 46881, 62506, 12782, 28359, 43985, 59580, 9600, 28274, 21375, 5206, 55586, 39438, 24558, 229, 50643, 34475, 19383, 3447, 52809, 45862, 29738, 14639, 64237, 49089, 24751, 'a', 15743, 31314, 46876, 62467, 12771, 28363, 43995, 59569, 9622, 25468, 41050, 56592, 6704, 22323, 38139, 53715, 3751, 19347, 35173, 50809, 37838, 44752, 59901, 9395, 26540, 41548, 64868, 14452, 31518, 46649, 61651, 13301, 20159, 35231, 50320, 1858, 17020, 40200, 55356, 6858, 21974, 62738, 51231, 36662, 16962, 366, 50318, 39818, 24242, 7658, 53479, 38431, 21805, 10327, 61277, 41591, 24981, 9378, 64473, 'a', 15743, 31314, 46853, 62485, 12791, 28359, 44009, 59575, 9658, 25449, 41031, 56619, 6701, 22303, 40499, 41791, 58372, 10613, 27225, 31407, 18339, 146, 52720, 36549};

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2306;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private hp f2307 = new hp();

        /* renamed from: ｋ  reason: contains not printable characters */
        private e m3238(int i) {
            f2304 = (f2306 + 61) % 128;
            int unused = this.f2307.f2299 = i;
            f2306 = (f2304 + 61) % 128;
            return this;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private e m3241() {
            int i = f2304 + 63;
            f2306 = i % 128;
            if (i % 2 != 0) {
                this.f2307.m3235();
                int i2 = 96 / 0;
            } else {
                this.f2307.m3235();
            }
            return this;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final e m3244(Class cls) {
            f2304 = (f2306 + 55) % 128;
            Class unused = this.f2307.f2302 = cls;
            f2306 = (f2304 + 99) % 128;
            return this;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final e m3247(int i) {
            hp hpVar;
            int i2;
            int i3 = f2306 + 41;
            int i4 = i3 % 128;
            f2304 = i4;
            if (i3 % 2 == 0) {
                hpVar = this.f2307;
                i2 = i ^ hpVar.f2274;
            } else {
                hpVar = this.f2307;
                i2 = i | hpVar.f2274;
            }
            hpVar.f2274 = i2;
            f2306 = (i4 + 93) % 128;
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private e m3239(boolean z) {
            f2304 = (f2306 + 17) % 128;
            boolean unused = this.f2307.f2301 = z;
            int i = f2304 + 79;
            f2306 = i % 128;
            if (i % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private e m3242(Class cls) {
            int i = f2304 + 9;
            f2306 = i % 128;
            if (i % 2 == 0) {
                this.f2307.f2300.add(cls);
                return this;
            }
            this.f2307.f2300.add(cls);
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final e m3243(int i) {
            int i2 = f2306;
            f2304 = (i2 + 17) % 128;
            hp hpVar = this.f2307;
            hpVar.f2275 = i | hpVar.f2275;
            f2304 = (i2 + 61) % 128;
            return this;
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x019a, code lost:
            r12 = java.lang.Boolean.class;
            r14 = java.lang.Class.class;
            r2 = java.lang.Integer.class;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x01a0, code lost:
            switch(r1) {
                case 0: goto L_0x021c;
                case 1: goto L_0x020d;
                case 2: goto L_0x01fe;
                case 3: goto L_0x01ef;
                case 4: goto L_0x01e0;
                case 5: goto L_0x01ba;
                case 6: goto L_0x01af;
                case 7: goto L_0x01aa;
                case 8: goto L_0x01a5;
                default: goto L_0x01a3;
            };
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x01a3, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x01a9, code lost:
            return m3245();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0044, code lost:
            if (r12.equals(m3237((android.os.Process.myPid() >> 22) + 21, 62 - ((android.os.Process.getThreadPriority(0) + 20) >> 6), (char) (37806 - android.text.TextUtils.indexOf("", '0', 0, 0))).intern()) != false) goto L_0x0046;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x01ae, code lost:
            return m3241();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x01b9, code lost:
            return m3242((java.lang.Class) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r14));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x01ba, code lost:
            r12 = ((java.lang.Boolean) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r12)).booleanValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x01c8, code lost:
            if (r13.size() <= 1) goto L_0x01db;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x01ca, code lost:
            f2306 = (f2304 + 5) % 128;
            r6 = ((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 1, r2)).intValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x01df, code lost:
            return m3240(r12, r6);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x01ee, code lost:
            return m3247(((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r2)).intValue());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0046, code lost:
            r1 = 4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x01fd, code lost:
            return m3243(((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r2)).intValue());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x020c, code lost:
            return m3239(((java.lang.Boolean) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r12)).booleanValue());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x021b, code lost:
            return m3238(((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r2)).intValue());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x0226, code lost:
            return m3244((java.lang.Class) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, 0, r14));
         */
        /* renamed from: ﾇ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object m3246(java.lang.String r12, java.util.List<java.lang.Object> r13, com.ironsource.adqualitysdk.sdk.i.ch r14) {
            /*
                r11 = this;
                int r14 = f2306
                r0 = 5
                int r14 = r14 + r0
                int r14 = r14 % 128
                f2304 = r14
                int r14 = r12.hashCode()
                r1 = 8
                r2 = 0
                r3 = 4
                r4 = 48
                r5 = 6
                r6 = -1
                r7 = 2
                r8 = 1
                java.lang.String r9 = ""
                r10 = 0
                switch(r14) {
                    case -1347544616: goto L_0x016d;
                    case -923635536: goto L_0x0144;
                    case -216533736: goto L_0x0121;
                    case 94094958: goto L_0x00ee;
                    case 108404047: goto L_0x00c8;
                    case 387034026: goto L_0x009e;
                    case 391966482: goto L_0x006e;
                    case 1067445448: goto L_0x0049;
                    case 1423210564: goto L_0x001e;
                    default: goto L_0x001c;
                }
            L_0x001c:
                goto L_0x0199
            L_0x001e:
                int r14 = android.os.Process.myPid()
                int r14 = r14 >> 22
                int r14 = r14 + 21
                int r1 = android.os.Process.getThreadPriority(r10)
                int r1 = r1 + 20
                int r1 = r1 >> r5
                int r1 = 62 - r1
                r2 = 37806(0x93ae, float:5.2977E-41)
                int r4 = android.text.TextUtils.indexOf(r9, r4, r10, r10)
                int r2 = r2 - r4
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
            L_0x0046:
                r1 = r3
                goto L_0x019a
            L_0x0049:
                int r14 = android.os.Process.getGidForName(r9)
                int r14 = 14 - r14
                int r1 = android.view.View.combineMeasuredStates(r10, r10)
                int r1 = r1 + 101
                int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
                int r2 = r2 >> 16
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                r12 = r12 ^ r8
                if (r12 == r8) goto L_0x0199
                r1 = r5
                goto L_0x019a
            L_0x006e:
                int r14 = android.text.TextUtils.indexOf(r9, r9, r10)
                int r14 = 21 - r14
                int r1 = android.graphics.Color.green(r10)
                int r1 = r1 + 41
                int r2 = android.view.ViewConfiguration.getTapTimeout()
                int r2 = r2 >> 16
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                int r12 = f2306
                int r12 = r12 + 13
                int r14 = r12 % 128
                f2304 = r14
                int r12 = r12 % r7
                if (r12 != 0) goto L_0x009b
                goto L_0x0046
            L_0x009b:
                r1 = 3
                goto L_0x019a
            L_0x009e:
                int r14 = android.view.ViewConfiguration.getJumpTapTimeout()
                int r14 = r14 >> 16
                int r14 = r14 + 18
                int r1 = android.view.ViewConfiguration.getTapTimeout()
                int r1 = r1 >> 16
                int r1 = r1 + 83
                r2 = 62817(0xf561, float:8.8025E-41)
                int r3 = android.graphics.Color.alpha(r10)
                int r3 = r3 + r2
                char r2 = (char) r3
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                r1 = r0
                goto L_0x019a
            L_0x00c8:
                int r14 = android.text.TextUtils.getOffsetBefore(r9, r10)
                int r14 = 5 - r14
                int r1 = android.text.TextUtils.lastIndexOf(r9, r4, r10)
                int r1 = r1 + 117
                r2 = 40513(0x9e41, float:5.6771E-41)
                int r3 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)
                int r2 = r2 - r3
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                r1 = 7
                goto L_0x019a
            L_0x00ee:
                float r14 = android.media.AudioTrack.getMinVolume()
                int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
                int r14 = r14 + r0
                int r2 = android.text.TextUtils.getOffsetAfter(r9, r10)
                int r2 = r2 + 121
                int r3 = android.view.KeyEvent.getMaxKeyCode()
                int r3 = r3 >> 16
                int r3 = 31437 - r3
                char r3 = (char) r3
                java.lang.String r14 = m3237(r14, r2, r3)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                int r12 = f2304
                int r12 = r12 + 53
                int r14 = r12 % 128
                f2306 = r14
                int r12 = r12 % r7
                if (r12 == 0) goto L_0x019a
                r1 = 119(0x77, float:1.67E-43)
                goto L_0x019a
            L_0x0121:
                float r14 = android.view.ViewConfiguration.getScrollFriction()
                int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
                int r14 = r14 + 9
                int r1 = android.text.TextUtils.indexOf(r9, r9)
                int r1 = 13 - r1
                int r2 = android.view.KeyEvent.keyCodeFromString(r9)
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                r1 = r8
                goto L_0x019a
            L_0x0144:
                int r14 = android.text.TextUtils.indexOf(r9, r9, r10, r10)
                int r14 = r14 + 13
                r1 = 0
                int r1 = android.widget.ExpandableListView.getPackedPositionType(r1)
                int r2 = android.os.Process.getGidForName(r9)
                int r2 = r2 + r8
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                int r12 = f2306
                int r12 = r12 + r8
                int r12 = r12 % 128
                f2304 = r12
                r1 = r10
                goto L_0x019a
            L_0x016d:
                int r14 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r14 = r14 >> r1
                int r14 = 18 - r14
                int r1 = android.view.View.resolveSize(r10, r10)
                int r1 = 23 - r1
                int r2 = android.graphics.Color.green(r10)
                int r2 = 28161 - r2
                char r2 = (char) r2
                java.lang.String r14 = m3237(r14, r1, r2)
                java.lang.String r14 = r14.intern()
                boolean r12 = r12.equals(r14)
                if (r12 == 0) goto L_0x0199
                int r12 = f2306
                int r12 = r12 + 67
                int r12 = r12 % 128
                f2304 = r12
                r1 = r7
                goto L_0x019a
            L_0x0199:
                r1 = r6
            L_0x019a:
                java.lang.Class<java.lang.Boolean> r12 = java.lang.Boolean.class
                java.lang.Class<java.lang.Class> r14 = java.lang.Class.class
                java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
                switch(r1) {
                    case 0: goto L_0x021c;
                    case 1: goto L_0x020d;
                    case 2: goto L_0x01fe;
                    case 3: goto L_0x01ef;
                    case 4: goto L_0x01e0;
                    case 5: goto L_0x01ba;
                    case 6: goto L_0x01af;
                    case 7: goto L_0x01aa;
                    case 8: goto L_0x01a5;
                    default: goto L_0x01a3;
                }
            L_0x01a3:
                r12 = 0
                return r12
            L_0x01a5:
                com.ironsource.adqualitysdk.sdk.i.hp r12 = r11.m3245()
                return r12
            L_0x01aa:
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3241()
                return r12
            L_0x01af:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r14)
                java.lang.Class r12 = (java.lang.Class) r12
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3242((java.lang.Class) r12)
                return r12
            L_0x01ba:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r12)
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                int r14 = r13.size()
                if (r14 <= r8) goto L_0x01db
                int r14 = f2304
                int r14 = r14 + r0
                int r14 = r14 % 128
                f2306 = r14
                java.lang.Object r13 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r8, r2)
                java.lang.Integer r13 = (java.lang.Integer) r13
                int r6 = r13.intValue()
            L_0x01db:
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3240(r12, r6)
                return r12
            L_0x01e0:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r2)
                java.lang.Integer r12 = (java.lang.Integer) r12
                int r12 = r12.intValue()
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3247((int) r12)
                return r12
            L_0x01ef:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r2)
                java.lang.Integer r12 = (java.lang.Integer) r12
                int r12 = r12.intValue()
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3243((int) r12)
                return r12
            L_0x01fe:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r12)
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3239((boolean) r12)
                return r12
            L_0x020d:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r2)
                java.lang.Integer r12 = (java.lang.Integer) r12
                int r12 = r12.intValue()
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3238((int) r12)
                return r12
            L_0x021c:
                java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r13, r10, r14)
                java.lang.Class r12 = (java.lang.Class) r12
                com.ironsource.adqualitysdk.sdk.i.hp$e r12 = r11.m3244((java.lang.Class) r12)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hp.e.m3246(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static String m3237(int i, int i2, char c) {
            String str;
            synchronized (a.f90) {
                try {
                    char[] cArr = new char[i];
                    a.f91 = 0;
                    while (true) {
                        int i3 = a.f91;
                        if (i3 < i) {
                            cArr[i3] = (char) ((int) ((((long) f2305[i2 + i3]) ^ (((long) i3) * f2303)) ^ ((long) c)));
                            a.f91 = i3 + 1;
                        } else {
                            str = new String(cArr);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private e m3240(boolean z, int i) {
            int i2 = f2304;
            f2306 = (i2 + 103) % 128;
            hp hpVar = this.f2307;
            hpVar.f2273 = z;
            hpVar.f2276 = i;
            f2306 = (i2 + 59) % 128;
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final hp m3245() {
            int i = (f2304 + 103) % 128;
            f2306 = i;
            hp hpVar = this.f2307;
            int i2 = i + 101;
            f2304 = i2 % 128;
            if (i2 % 2 != 0) {
                return hpVar;
            }
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3235() {
        super.m3205();
        this.f2302 = null;
        this.f2299 = 0;
        this.f2301 = true;
        this.f2300.clear();
    }
}
