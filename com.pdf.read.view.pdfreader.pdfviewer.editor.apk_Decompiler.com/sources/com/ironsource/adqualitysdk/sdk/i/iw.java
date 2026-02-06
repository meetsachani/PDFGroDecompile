package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import org.json.JSONObject;

public final class iw {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f2520 = 1;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static boolean f2521 = true;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2522 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2523 = 44;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f2524 = {'z', 145, 160, 163, 155, 158, 151, 'y', 141, 154, 147, 129, 142, 152, 'L', 156, 159, 143, 161, 153, 157, 149, 148, '~', 'x', 't', 144, 162, 127};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean f2525 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final iz f2526;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private boolean f2527 = false;

    public interface b {
        /* renamed from: ﾇ  reason: contains not printable characters */
        iu m3504();
    }

    public iw(Context context) {
        this.f2526 = new iz(context.getApplicationContext());
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ iz m3488(iw iwVar) {
        int i = f2520;
        int i2 = i + 15;
        f2522 = i2 % 128;
        int i3 = i2 % 2;
        iz izVar = iwVar.f2526;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        int i5 = i + 115;
        f2522 = i5 % 128;
        if (i5 % 2 == 0) {
            return izVar;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3491(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f2524     // Catch:{ all -> 0x0042 }
            int r2 = f2523     // Catch:{ all -> 0x0042 }
            boolean r3 = f2521     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f2525     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iw.m3491(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3492() {
        f2522 = (f2520 + 27) % 128;
        this.f2526.m3538();
        this.f2527 = true;
        f2520 = (f2522 + 77) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final iz m3493() {
        int i = (f2520 + 91) % 128;
        f2522 = i;
        iz izVar = this.f2526;
        f2520 = (i + 95) % 128;
        return izVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m3489(iw iwVar, iy iyVar, b bVar) {
        f2520 = (f2522 + 93) % 128;
        iwVar.m3490(iyVar, bVar);
        f2522 = (f2520 + 85) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m3494(final String str, final JSONObject jSONObject, iy iyVar) {
        String intern;
        String r5;
        f2520 = (f2522 + 45) % 128;
        if (TextUtils.isEmpty(str)) {
            int i = f2522 + 41;
            f2520 = i % 128;
            if (i % 2 == 0) {
                intern = m3491((String) null, (int[]) null, 20 / (ViewConfiguration.getWindowTouchSlop() / 33), "").intern();
                r5 = m3491((String) null, (int[]) null, 65 % ExpandableListView.getPackedPositionType(1), "");
            } else {
                intern = m3491((String) null, (int[]) null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "").intern();
                r5 = m3491((String) null, (int[]) null, ExpandableListView.getPackedPositionType(0) + 127, "");
            }
            n.m3951(intern, r5.intern());
            return;
        }
        m3490(iyVar, new b() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final iu m3495() {
                return iv.m3475(jSONObject, str);
            }
        });
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m3490(final iy iyVar, final b bVar) {
        f2522 = (f2520 + 99) % 128;
        if (this.f2527) {
            n.m3961(m3491((String) null, (int[]) null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "").intern(), m3491((String) null, (int[]) null, 127 - View.resolveSizeAndState(0, 0, 0), "").intern());
            return;
        }
        ju.m3765((it) new it() {

            /* renamed from: ﮐ  reason: contains not printable characters */
            private static int f2530 = 1;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static long f2531 = 6296192607542500884L;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f2532;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private void m3496(final iy iyVar, b bVar) {
                if (!iw.m3488(iw.this).m3541()) {
                    m3497(iyVar, bVar);
                    f2532 = (f2530 + 83) % 128;
                    return;
                }
                try {
                    final iu r9 = bVar.m3504();
                    if (r9 != null) {
                        String r1 = iv.m3487(r9);
                        String intern = m3498("?焲胦펪捷눩역ᒌꑭ۫妒㠁", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 44866).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m3498("?䛊ᐧ벱╁䩁᯿聎⢛凼ỉ蟈Ⱞ啷ﶥ戉譙㎳壴섂榕軾㜲徃쒟活鉼㫘ꌍ졑炷馶㹐ꚙ쿵琺鳃טꨬ퍪篎ऩ", 39089 - View.combineMeasuredStates(0, 0)).intern());
                        sb.append(r1);
                        n.m3952(intern, sb.toString());
                        s.m4070(new it() {
                            /* renamed from: ﾒ  reason: contains not printable characters */
                            public final void m3502() throws Exception {
                                iy.this.m3525(r9);
                            }
                        });
                        f2532 = (f2530 + 27) % 128;
                        return;
                    }
                    s.m4070(new it() {

                        /* renamed from: ﱟ  reason: contains not printable characters */
                        private static int f2536 = 1;

                        /* renamed from: ﻛ  reason: contains not printable characters */
                        private static int f2537 = 0;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private static char[] f2538 = {'G', 'o', 't', ' ', 'a', 's', 'e', 'r', 'v', 'u', 'c', 'd', 'i', 'f', 'n', 'h', '2', '0', 'p', ':', 'H', 'I', 'J', 'K', 'L'};

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        private static char f2539 = '\u0005';

                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
                        /* JADX WARNING: Failed to insert additional move for type inference */
                        /* JADX WARNING: Multi-variable type inference failed */
                        /* renamed from: ﾇ  reason: contains not printable characters */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private static java.lang.String m3500(byte r8, java.lang.String r9, int r10) {
                            /*
                                if (r9 == 0) goto L_0x0006
                                char[] r9 = r9.toCharArray()
                            L_0x0006:
                                char[] r9 = (char[]) r9
                                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                                monitor-enter(r0)
                                char[] r1 = f2538     // Catch:{ all -> 0x001e }
                                char r2 = f2539     // Catch:{ all -> 0x001e }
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
                            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iw.AnonymousClass4.AnonymousClass2.m3500(byte, java.lang.String, int):java.lang.String");
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3501() throws Exception {
                            int i;
                            int i2 = f2536 + 59;
                            f2537 = i2 % 128;
                            if (i2 % 2 == 0) {
                                iu iuVar = iu.this;
                                if (iuVar != null) {
                                    i = iuVar.m3471().m3472();
                                    f2536 = (f2537 + 73) % 128;
                                } else {
                                    i = -1;
                                }
                                iy iyVar = iyVar;
                                iu iuVar2 = iu.this;
                                StringBuilder sb = new StringBuilder();
                                sb.append(m3500((byte) (70 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0001\u0002\u0003\u0004\u0000\u0004\u0006\u0007\b\t\u0007\b\u0001\b¸¸\u0002\u0006\u0004\u0002\b\u0002\u0007\u0000\u0000\u0003\u0005\u0006\u0000\r\u0006\u0010\b\u0001\f\r¬¬\u0007\b\t\u000b\u0003\u0004\u0000\u0011\t\u0013\u0001\u0012vv\u0004\u0002\b\u0002\u000b\u0004\u0002\b\u0007\u0006\u0010\u0003\n\t\t\u0010f", 69 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
                                sb.append(i);
                                iyVar.m3526(iuVar2, sb.toString());
                                return;
                            }
                            throw null;
                        }
                    });
                } catch (Exception e) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m3498("?踋纗⼥龼䱄㲒巳෍嗀ꪪᬶ쯍렚棨?触禒☘隭䝱㟐哽ըꖌሼ싹", TextUtils.lastIndexOf("", '0', 0, 0) + 20594).intern());
                    sb2.append(e.getLocalizedMessage());
                    iyVar.m3526((iu) null, sb2.toString());
                }
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            private void m3497(final iy iyVar, final b bVar) {
                iw.m3488(iw.this).m3537(new ir() {
                    /* renamed from: ｋ  reason: contains not printable characters */
                    public final void m3503() {
                        iw.m3488(iw.this).m3540((ir) this);
                        iw.m3489(iw.this, iyVar, bVar);
                    }
                });
                int i = f2530 + 27;
                f2532 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ｋ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m3498(java.lang.String r6, int r7) {
                /*
                    if (r6 == 0) goto L_0x0006
                    char[] r6 = r6.toCharArray()
                L_0x0006:
                    char[] r6 = (char[]) r6
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                    monitor-enter(r0)
                    com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                    int r7 = r6.length     // Catch:{ all -> 0x002d }
                    char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                    r1 = 0
                    com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                L_0x0013:
                    int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                    int r2 = r6.length     // Catch:{ all -> 0x002d }
                    if (r1 >= r2) goto L_0x002f
                    char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                    int r3 = r3 * r1
                    r2 = r2 ^ r3
                    long r2 = (long) r2     // Catch:{ all -> 0x002d }
                    long r4 = f2531     // Catch:{ all -> 0x002d }
                    long r2 = r2 ^ r4
                    int r2 = (int) r2     // Catch:{ all -> 0x002d }
                    char r2 = (char) r2     // Catch:{ all -> 0x002d }
                    r7[r1] = r2     // Catch:{ all -> 0x002d }
                    int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                    int r1 = r1 + 1
                    com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                    goto L_0x0013
                L_0x002d:
                    r6 = move-exception
                    goto L_0x0036
                L_0x002f:
                    java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                    r6.<init>(r7)     // Catch:{ all -> 0x002d }
                    monitor-exit(r0)     // Catch:{ all -> 0x002d }
                    return r6
                L_0x0036:
                    monitor-exit(r0)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iw.AnonymousClass4.m3498(java.lang.String, int):java.lang.String");
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3499() {
                int i = f2532 + 11;
                f2530 = i % 128;
                if (i % 2 == 0) {
                    m3496(iyVar, bVar);
                    int i2 = 4 / 0;
                    return;
                }
                m3496(iyVar, bVar);
            }
        });
        int i = f2520 + 55;
        f2522 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
