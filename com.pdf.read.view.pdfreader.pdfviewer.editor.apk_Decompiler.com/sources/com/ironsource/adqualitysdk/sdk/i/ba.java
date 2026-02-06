package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class ba {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f697 = 0;

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static long f698 = 8876893355069163954L;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static char[] f699 = {20922, 6249, 49873, 59199, 44735, 29806, 14888, 49609, 38775, 23859, 'A', 18902, 37685, 56675, 9897, 28694, 47685, 938, 19945, 38673, 57520, 10989, 'M', 18903, 37655, 56677, 9897, 28701, 47689, 996, 19888, ' ', '-', 18847, 37705, 56635, 9957, 28759, 47617, 1011, 19901, 38767, 57561, 10891, 29813, 48679, 59573, 41254, 31723, 13773, 52821, 39140, 21155, 60230, 42243, 32732, 2155, 34961, 49488, 7057, 21996, 44633, 63677, 13048, 35613, 50514, 8090, 26666, 41593, 64723, 13979, 40939, 54868, 3215, 'F', 18899, 37645, 56698, 9901, 28702, 47628, 938, 19967, 38754, 57501, 10952, 29745, 48766, 2005, 20751, 39756, 58555, 12030, 30803, 49608, 3065, 21795, 40592, 59614, 12807, 31863, 50610, 3863, 22872};

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static char f700 = '㓗';

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static int f701 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f702;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static long f703;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private b f704 = b.f721;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private String f705;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private c f706 = c.f733;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f707;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f708;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f709;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f710;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f711;

    /* renamed from: com.ironsource.adqualitysdk.sdk.i.ba$2  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: ﾇ  reason: contains not printable characters */
        static final /* synthetic */ int[] f712;

        /* renamed from: ﾒ  reason: contains not printable characters */
        static final /* synthetic */ int[] f713;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|25|26|27|28|(3:29|30|32)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|(2:17|18)|19|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0063 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006d */
        static {
            /*
                com.ironsource.adqualitysdk.sdk.i.ba$b[] r0 = com.ironsource.adqualitysdk.sdk.i.ba.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f713 = r0
                r1 = 1
                com.ironsource.adqualitysdk.sdk.i.ba$b r2 = com.ironsource.adqualitysdk.sdk.i.ba.b.f718     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f713     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.adqualitysdk.sdk.i.ba$b r3 = com.ironsource.adqualitysdk.sdk.i.ba.b.f724     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f713     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.ironsource.adqualitysdk.sdk.i.ba$b r4 = com.ironsource.adqualitysdk.sdk.i.ba.b.f723     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f713     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.ironsource.adqualitysdk.sdk.i.ba$b r5 = com.ironsource.adqualitysdk.sdk.i.ba.b.f722     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f713     // Catch:{ NoSuchFieldError -> 0x003e }
                com.ironsource.adqualitysdk.sdk.i.ba$b r6 = com.ironsource.adqualitysdk.sdk.i.ba.b.f720     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                com.ironsource.adqualitysdk.sdk.i.ba$c[] r5 = com.ironsource.adqualitysdk.sdk.i.ba.c.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f712 = r5
                com.ironsource.adqualitysdk.sdk.i.ba$c r6 = com.ironsource.adqualitysdk.sdk.i.ba.c.f735     // Catch:{ NoSuchFieldError -> 0x004f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004f }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004f }
            L_0x004f:
                int[] r1 = f712     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.ironsource.adqualitysdk.sdk.i.ba$c r5 = com.ironsource.adqualitysdk.sdk.i.ba.c.f736     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f712     // Catch:{ NoSuchFieldError -> 0x0063 }
                com.ironsource.adqualitysdk.sdk.i.ba$c r1 = com.ironsource.adqualitysdk.sdk.i.ba.c.f737     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                int[] r0 = f712     // Catch:{ NoSuchFieldError -> 0x006d }
                com.ironsource.adqualitysdk.sdk.i.ba$c r1 = com.ironsource.adqualitysdk.sdk.i.ba.c.f731     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f712     // Catch:{ NoSuchFieldError -> 0x0077 }
                com.ironsource.adqualitysdk.sdk.i.ba$c r1 = com.ironsource.adqualitysdk.sdk.i.ba.c.f734     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ba.AnonymousClass2.<clinit>():void");
        }
    }

    public enum b {
        f721,
        f724,
        f723,
        f722,
        f720,
        f718;
        

        /* renamed from: ﮉ  reason: contains not printable characters */
        private static int f714 = 1;

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static char f715;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static char[] f716;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static int f719;

        static {
            f719 = (f714 + 105) % 128;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public static void m963() {
            f715 = 5;
            f716 = new char[]{'N', 'O', 'E', 'W', 'R', '_', 'A', 'G', 'T', 'Q', 'U', 'I', 'D', 'S', 'P', 'K', 'V', 'L', 'Z', 'F', 'C', 'X', 'Y', '[', '\\'};
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾇ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m964(byte r8, java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                monitor-enter(r0)
                char[] r1 = f716     // Catch:{ all -> 0x001e }
                char r2 = f715     // Catch:{ all -> 0x001e }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ba.b.m964(byte, java.lang.String, int):java.lang.String");
        }
    }

    public enum c {
        f733,
        f735,
        f736,
        f737,
        f734,
        f731;
        

        /* renamed from: ﭸ  reason: contains not printable characters */
        private static int f725 = 1;

        /* renamed from: ﮉ  reason: contains not printable characters */
        private static int f726;

        /* renamed from: ﮌ  reason: contains not printable characters */
        private static char f727;

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static char f728;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static char f729;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static char f732;

        static {
            f726 = (f725 + 9) % 128;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public static void m965() {
            f729 = 3580;
            f728 = 18894;
            f727 = 40909;
            f732 = 9148;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ｋ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m966(java.lang.String r12, int r13) {
            /*
                if (r12 == 0) goto L_0x0006
                char[] r12 = r12.toCharArray()
            L_0x0006:
                char[] r12 = (char[]) r12
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
                monitor-enter(r0)
                int r1 = r12.length     // Catch:{ all -> 0x005b }
                char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
                r2 = 0
                com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
                r3 = 2
                char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
            L_0x0014:
                int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
                int r5 = r12.length     // Catch:{ all -> 0x005b }
                if (r4 >= r5) goto L_0x006e
                char r5 = r12[r4]     // Catch:{ all -> 0x005b }
                r3[r2] = r5     // Catch:{ all -> 0x005b }
                int r4 = r4 + 1
                char r4 = r12[r4]     // Catch:{ all -> 0x005b }
                r5 = 1
                r3[r5] = r4     // Catch:{ all -> 0x005b }
                r4 = 58224(0xe370, float:8.1589E-41)
                r6 = r2
            L_0x0028:
                r7 = 16
                if (r6 >= r7) goto L_0x005d
                char r7 = r3[r5]     // Catch:{ all -> 0x005b }
                char r8 = r3[r2]     // Catch:{ all -> 0x005b }
                int r9 = r8 + r4
                int r10 = r8 << 4
                char r11 = f729     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r10 = r8 >>> 5
                char r11 = f727     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r7 = r7 - r9
                char r7 = (char) r7     // Catch:{ all -> 0x005b }
                r3[r5] = r7     // Catch:{ all -> 0x005b }
                int r9 = r7 + r4
                int r10 = r7 << 4
                char r11 = f732     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r7 = r7 >>> 5
                char r10 = f728     // Catch:{ all -> 0x005b }
                int r7 = r7 + r10
                r7 = r7 ^ r9
                int r8 = r8 - r7
                char r7 = (char) r8     // Catch:{ all -> 0x005b }
                r3[r2] = r7     // Catch:{ all -> 0x005b }
                r7 = 40503(0x9e37, float:5.6757E-41)
                int r4 = r4 - r7
                int r6 = r6 + 1
                goto L_0x0028
            L_0x005b:
                r12 = move-exception
                goto L_0x0075
            L_0x005d:
                int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
                char r6 = r3[r2]     // Catch:{ all -> 0x005b }
                r1[r4] = r6     // Catch:{ all -> 0x005b }
                int r6 = r4 + 1
                char r5 = r3[r5]     // Catch:{ all -> 0x005b }
                r1[r6] = r5     // Catch:{ all -> 0x005b }
                int r4 = r4 + 2
                com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
                goto L_0x0014
            L_0x006e:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
                r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
                monitor-exit(r0)     // Catch:{ all -> 0x005b }
                return r12
            L_0x0075:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ba.c.m966(java.lang.String, int):java.lang.String");
        }
    }

    public ba(String str) {
        this.f711 = str;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private String m950() {
        f697 = (f701 + 33) % 128;
        String name = this.f706.name();
        f697 = (f701 + 115) % 128;
        return name;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private String m951() {
        int i = f701;
        f697 = (i + 77) % 128;
        if (this.f708 == null) {
            return null;
        }
        f697 = (i + 15) % 128;
        if (this.f710 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m952((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), "ᥪ矇૜㒑", "ⅸ䖿잿콺៕댷 逹ﷺⰵ?⯑☑ᇯ䎾כֿ洋㗖퀀ᖺ⣚翨㣪", "\u0000\u0000\u0000\u0000").intern());
        sb.append(this.f708);
        sb.append(m955((ViewConfiguration.getJumpTapTimeout() >> 16) + 3, View.resolveSize(0, 0) + 71, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 40908)).intern());
        sb.append(this.f710);
        return sb.toString();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private String m954() {
        String str;
        if (this.f711 == null || (str = this.f709) == null) {
            return null;
        }
        if (str.equals(m955(3 - (Process.myPid() >> 22), TextUtils.lastIndexOf("", '0', 0) + 1, (char) (20980 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).intern()) && this.f706 != c.f734) {
            f701 = (f697 + 105) % 128;
            str = m955((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 11, (ViewConfiguration.getJumpTapTimeout() >> 16) + 46, (char) (59643 - (ViewConfiguration.getKeyRepeatDelay() >> 16))).intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f711);
        String cWbN6pumKk = C5436HISPj7KHQ7.cWbN6pumKk(sb, m955(14 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 58 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (34993 - Color.red(0))), str);
        f701 = (f697 + 13) % 128;
        return cWbN6pumKk;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String m956() {
        StringBuilder sb = new StringBuilder();
        sb.append(m952((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 537516034, (char) (38749 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), "˭৘尠窗", "勖愔亃瞮꒒みዡ搖崢桵ꆰ藷쿩戜", "\u0000\u0000\u0000\u0000").intern());
        sb.append(this.f711);
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m952(Color.green(0) + 1011439912, (char) View.MeasureSpec.makeMeasureSpec(0, 0), "⡏䥙娼ˌ", "㤭昕闋䉍虣箼ᱏ迳욦??", "\u0000\u0000\u0000\u0000"));
        if (this.f707 != null) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(OooOOOo);
            OooOO0O.append(this.f707);
            OooOOOo = C5436HISPj7KHQ7.OooOOOo(OooOO0O, m955((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 30, (char) View.MeasureSpec.getMode(0)));
            f701 = (f697 + 13) % 128;
        }
        String OooOOOo2 = C5436HISPj7KHQ7.OooOOOo(C2371HISPj7KHQ7.OooOO0O(OooOOOo), m955((ViewConfiguration.getEdgeSlop() >> 16) + 14, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 32, (char) TextUtils.getOffsetBefore("", 0)));
        int i = f701 + 35;
        f697 = i % 128;
        if (i % 2 == 0) {
            return OooOOOo2;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m958(c cVar) {
        f697 = (f701 + 17) % 128;
        this.f706 = cVar;
        if (cVar != c.f731) {
            int i = f701 + 93;
            f697 = i % 128;
            if (i % 2 != 0) {
                this.f704 = b.f721;
                int i2 = 2 / 0;
            } else {
                this.f704 = b.f721;
            }
        }
        int i3 = AnonymousClass2.f712[cVar.ordinal()];
        if (i3 == 3 || i3 == 4 || i3 == 5) {
            m953();
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m960(cn cnVar) {
        f701 = (f697 + 19) % 128;
        cnVar.m2228();
        this.f711 = cnVar.m2224();
        this.f707 = cnVar.m2223();
        this.f709 = cnVar.m2218();
        if (m952(((Process.getThreadPriority(0) + 20) >> 6) + 1592379763, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "現橞㈆", "潒僶鰰莐紋ꔆ稚", "\u0000\u0000\u0000\u0000").intern().equals(this.f709) || m952(ViewConfiguration.getPressedStateDuration() >> 16, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "鉢륋쩓羺", "蕣?鵤샠愃䭿аﲮ", "\u0000\u0000\u0000\u0000").intern().equals(this.f709)) {
            this.f709 = m955(Color.rgb(0, 0, 0) + 16777219, 1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) (20980 - TextUtils.indexOf("", "", 0, 0))).intern();
            f697 = (f701 + 95) % 128;
        }
        this.f708 = cnVar.m2220();
        this.f710 = cnVar.m2219();
        this.f705 = cnVar.m2222();
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m962() {
        int i = f701 + 97;
        f697 = i % 128;
        if (i % 2 == 0) {
            return m957(this.f704);
        }
        m957(this.f704);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m955(int i, int i2, char c2) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f699[i2 + i3]) ^ (((long) i3) * f698)) ^ ((long) c2)));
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

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0122, code lost:
        if (r1 == com.ironsource.adqualitysdk.sdk.i.ba.c.f734) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0127, code lost:
        if (r1 == com.ironsource.adqualitysdk.sdk.i.ba.c.f734) goto L_0x0185;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m953() {
        /*
            r13 = this;
            int r0 = f701
            int r0 = r0 + 55
            int r0 = r0 % 128
            f697 = r0
            java.lang.String r0 = r13.f711
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 7 - r1
            java.lang.String r2 = ""
            r3 = 0
            int r4 = android.text.TextUtils.indexOf(r2, r2, r3, r3)
            int r4 = r4 + 3
            r5 = -16717976(0xffffffffff00e768, float:-1.7134271E38)
            int r6 = android.graphics.Color.rgb(r3, r3, r3)
            int r5 = r5 - r6
            char r5 = (char) r5
            java.lang.String r1 = m955(r1, r4, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01a9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r13.m956()
            r1.append(r4)
            r4 = 0
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r4)
            r5 = 2061245925(0x7adc1de5, float:5.7145582E35)
            int r4 = r5 - r4
            int r6 = android.view.View.combineMeasuredStates(r3, r3)
            r7 = 51078(0xc786, float:7.1576E-41)
            int r6 = r7 - r6
            char r6 = (char) r6
            java.lang.String r8 = "?虺柇"
            java.lang.String r9 = "찿"
            java.lang.String r10 = "\u0000\u0000\u0000\u0000"
            java.lang.String r4 = m952(r4, r6, r8, r9, r10)
            java.lang.String r4 = r4.intern()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = r13.m954()
            if (r1 == 0) goto L_0x0098
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r1)
            int r4 = android.graphics.Color.green(r3)
            int r4 = r4 + r5
            int r6 = android.graphics.Color.red(r3)
            int r6 = r7 - r6
            char r6 = (char) r6
            java.lang.String r4 = m952(r4, r6, r8, r9, r10)
            java.lang.String r4 = r4.intern()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
        L_0x0098:
            java.lang.String r1 = r13.m951()
            if (r1 == 0) goto L_0x00c4
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r1)
            r4 = 2061245924(0x7adc1de4, float:5.714558E35)
            int r6 = android.os.Process.getGidForName(r2)
            int r4 = r4 - r6
            int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r6 = r6 >> 16
            int r6 = r6 + r7
            char r6 = (char) r6
            java.lang.String r4 = m952(r4, r6, r8, r9, r10)
            java.lang.String r4 = r4.intern()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
        L_0x00c4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r4 = android.os.Process.getGidForName(r2)
            int r4 = -1 - r4
            int r6 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            int r6 = -1 - r6
            char r6 = (char) r6
            java.lang.String r11 = "檓美⼺석"
            java.lang.String r12 = "탺苸⟃▆恺ᩋ뺲锕"
            java.lang.String r4 = m952(r4, r6, r11, r12, r10)
            java.lang.String r4 = r4.intern()
            r1.append(r4)
            java.lang.String r4 = r13.m950()
            r1.append(r4)
            int r4 = android.graphics.Color.argb(r3, r3, r3, r3)
            int r5 = r5 - r4
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r4 = r4 >> 16
            int r7 = r7 - r4
            char r4 = (char) r7
            java.lang.String r4 = m952(r5, r4, r8, r9, r10)
            java.lang.String r4 = r4.intern()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            com.ironsource.adqualitysdk.sdk.i.ba$c r1 = r13.f706
            com.ironsource.adqualitysdk.sdk.i.ba$c r4 = com.ironsource.adqualitysdk.sdk.i.ba.c.f737
            if (r1 == r4) goto L_0x0185
            int r4 = f701
            int r4 = r4 + 103
            int r5 = r4 % 128
            f697 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L_0x0125
            com.ironsource.adqualitysdk.sdk.i.ba$c r4 = com.ironsource.adqualitysdk.sdk.i.ba.c.f734
            r5 = 46
            int r5 = r5 / r3
            if (r1 != r4) goto L_0x012a
            goto L_0x0185
        L_0x0125:
            com.ironsource.adqualitysdk.sdk.i.ba$c r4 = com.ironsource.adqualitysdk.sdk.i.ba.c.f734
            if (r1 != r4) goto L_0x012a
            goto L_0x0185
        L_0x012a:
            com.ironsource.adqualitysdk.sdk.i.ba$b r1 = r13.f704
            java.lang.String r1 = r13.m957(r1)
            if (r1 == 0) goto L_0x015d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = android.view.View.MeasureSpec.getMode(r3)
            int r5 = r5 + 9
            int r6 = android.graphics.Color.alpha(r3)
            int r6 = 22 - r6
            int r3 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            char r3 = (char) r3
            java.lang.String r3 = m955(r5, r6, r3)
            java.lang.String r3 = r3.intern()
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r0.append(r1)
        L_0x015d:
            java.lang.String r0 = r0.toString()
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = 13 - r1
            r4 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r4)
            int r2 = 9 - r2
            float r4 = android.media.AudioTrack.getMinVolume()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m955(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3954(r1, r0)
            goto L_0x01a9
        L_0x0185:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + 12
            int r2 = android.view.KeyEvent.getMaxKeyCode()
            int r2 = r2 >> 16
            int r2 = r2 + 10
            int r3 = android.view.View.combineMeasuredStates(r3, r3)
            char r3 = (char) r3
            java.lang.String r1 = m955(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.toString()
            com.ironsource.adqualitysdk.sdk.i.n.m3956(r1, r0)
        L_0x01a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ba.m953():void");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m959(b bVar) {
        int i = f701 + 109;
        f697 = i % 128;
        if (i % 2 == 0) {
            this.f704 = bVar;
            m958(c.f731);
            return;
        }
        this.f704 = bVar;
        m958(c.f731);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final boolean m961() {
        c cVar = this.f706;
        if (cVar == c.f735 || cVar == c.f736) {
            return true;
        }
        int i = f697 + 47;
        f701 = i % 128;
        if (i % 2 == 0) {
            c cVar2 = c.f733;
            throw null;
        } else if (cVar == c.f733) {
            return true;
        } else {
            int i2 = f701 + 27;
            f697 = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String m957(b bVar) {
        if (bVar != null) {
            int i = AnonymousClass2.f713[bVar.ordinal()];
            if (i == 1) {
                return m952(Process.getGidForName("") + 1, (char) View.combineMeasuredStates(0, 0), "嚪", "篑蓚䜪怑甆촻㍎怊Ἤ尷⹕Ɒ씌呛퉋競쐖銥裨", "\u0000\u0000\u0000\u0000").intern();
            }
            if (i == 2) {
                return String.format(m952(ViewConfiguration.getWindowTouchSlop() >> 8, (char) (ViewConfiguration.getLongPressTimeout() >> 16), "ꀆ廼ⶰᝆ", "㩊饵交扰칰품례璌뎋戧㙿ᇺ໰ᕁ掯ṣ〃ෆＸ즛靚懊夀蒐촜뫪⭼읗﹭隲氍ꄊ꓍퐞濕멓緀؄봈ෳ즉녷뀠ﭢঈ穌ᓵ嫡骟欙扂贻ᝋ", "\u0000\u0000\u0000\u0000").intern(), new Object[]{this.f711, this.f709, this.f705});
            }
            if (i == 3) {
                return String.format(m952(811298963 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 53744), "鍽孰泑", "⚱벽鬵ᄪ鉪㡥츲뫘␚抱최瀍隊蘕嚸ᓳꅃ難鱅聨꣤⪔䔪鈱ぽ沴沠绦?鏷껿䎥絒꠳搳㛳샹ꐉ樯?쌑ᮿݏ璣测䑥﯅ꄙ⍾쿉?盛", "\u0000\u0000\u0000\u0000").intern(), new Object[]{this.f711, this.f709});
            }
            if (i == 4) {
                return m955((ViewConfiguration.getEdgeSlop() >> 16) + 30, View.resolveSizeAndState(0, 0, 0) + 74, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern();
            }
            if (i == 5) {
                String intern = m952((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 1, (char) (38969 - View.MeasureSpec.getSize(0)), "ꟃ羗㧘쾘", "閍཮쐟Ⱂ븣維ᡝ?䗯喴ᇻ㶩⫆뙀?蚻蘐३柯?冕ࢣઃ⼃", "\u0000\u0000\u0000\u0000").intern();
                int i2 = f697 + 21;
                f701 = i2 % 128;
                if (i2 % 2 != 0) {
                    return intern;
                }
                throw null;
            }
        }
        int i3 = f701 + 65;
        f697 = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m952(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
            java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
            char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x007c }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x007c }
            r9[r1] = r8     // Catch:{ all -> 0x007c }
            r8 = 2
            char r2 = r11[r8]     // Catch:{ all -> 0x007c }
            char r7 = (char) r7     // Catch:{ all -> 0x007c }
            int r2 = r2 + r7
            char r7 = (char) r2     // Catch:{ all -> 0x007c }
            r11[r8] = r7     // Catch:{ all -> 0x007c }
            int r7 = r10.length     // Catch:{ all -> 0x007c }
            char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
        L_0x003b:
            int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            if (r1 >= r7) goto L_0x007e
            int r2 = r1 + 2
            int r2 = r2 % 4
            int r3 = r1 + 3
            int r3 = r3 % 4
            int r1 = r1 % 4
            char r1 = r9[r1]     // Catch:{ all -> 0x007c }
            int r1 = r1 * 32718
            char r2 = r11[r2]     // Catch:{ all -> 0x007c }
            int r1 = r1 + r2
            r4 = 65535(0xffff, float:9.1834E-41)
            int r1 = r1 % r4
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
            char r5 = r9[r3]     // Catch:{ all -> 0x007c }
            int r5 = r5 * 32718
            int r5 = r5 + r2
            int r5 = r5 / r4
            char r2 = (char) r5     // Catch:{ all -> 0x007c }
            r11[r3] = r2     // Catch:{ all -> 0x007c }
            r9[r3] = r1     // Catch:{ all -> 0x007c }
            int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            char r3 = r10[r2]     // Catch:{ all -> 0x007c }
            r1 = r1 ^ r3
            long r3 = (long) r1     // Catch:{ all -> 0x007c }
            long r5 = f703     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f702     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f700     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = (int) r3     // Catch:{ all -> 0x007c }
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            r8[r2] = r1     // Catch:{ all -> 0x007c }
            int r2 = r2 + 1
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
            goto L_0x003b
        L_0x007c:
            r7 = move-exception
            goto L_0x0085
        L_0x007e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
            r7.<init>(r8)     // Catch:{ all -> 0x007c }
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            return r7
        L_0x0085:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ba.m952(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
