package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class je {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2667 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2668 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f2669 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Handler f2670 = null;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f2671 = '瑃';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2672;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private id f2673;

    public interface c {
        /* renamed from: ﻐ  reason: contains not printable characters */
        void m3634(String str);
    }

    public interface e {
        /* renamed from: ﾒ  reason: contains not printable characters */
        void m3635();
    }

    public je(Context context, String str, String str2) {
        this.f2673 = new id(context, str, str2);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Handler m3614() {
        Handler handler;
        synchronized (je.class) {
            try {
                if (f2670 == null) {
                    HandlerThread handlerThread = new HandlerThread(m3616((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 1071110201, (char) (21829 - (ViewConfiguration.getLongPressTimeout() >> 16)), "㫣ퟘ䔿払", "㖄※쬶ᙘ냢ꅆ人麷嗋अ兩ｻ", "\u0000\u0000\u0000\u0000").intern());
                    handlerThread.start();
                    f2670 = new Handler(handlerThread.getLooper());
                }
                handler = f2670;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3617(String str) {
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(C2371HISPj7KHQ7.OooOO0O(str), m3616(1271534036 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) View.MeasureSpec.makeMeasureSpec(0, 0), "풒쨑퉋榤", "茂홣㑕碋猛⻯줌鳹׏娋", "\u0000\u0000\u0000\u0000"));
        int i = f2668 + 53;
        f2667 = i % 128;
        if (i % 2 != 0) {
            return OooOOOo;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m3618(je jeVar, e eVar) {
        int i = f2668 + 115;
        f2667 = i % 128;
        int i2 = i % 2;
        jeVar.m3615(eVar);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m3620(final String str, final String str2, final e eVar) {
        m3614().post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3633() {
                je.this.m3621(str, str2);
                je.m3618(je.this, eVar);
            }
        });
        int i = f2667 + 119;
        f2668 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final HashMap<String, String> m3626(String str, int i) {
        int i2 = f2668 + 55;
        f2667 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.f2673.m3415(str, i);
        }
        this.f2673.m3415(str, i);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m3615(e eVar) {
        int i = f2668 + 63;
        f2667 = i % 128;
        if (i % 2 != 0) {
            if (eVar != null) {
                s.m4070(new it(eVar) {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3632() {
                    }
                });
            }
            int i2 = f2668 + 65;
            f2667 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 95 / 0;
                return;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m3622(String str) {
        f2668 = (f2667 + 37) % 128;
        String r2 = this.f2673.m3416(str);
        f2668 = (f2667 + 57) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3627(String str) {
        int i = f2667 + 5;
        f2668 = i % 128;
        if (i % 2 == 0) {
            this.f2673.m3414(str);
            f2667 = (f2668 + 119) % 128;
            return;
        }
        this.f2673.m3414(str);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3623(final String str, final c cVar) {
        m3614().post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3629() {
                final String r0 = je.this.m3622(str);
                s.m4070(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3630() {
                        cVar.m3634(r0);
                    }
                });
            }
        });
        int i = f2668 + 95;
        f2667 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3628(String str, String str2) {
        int i = f2667 + 23;
        f2668 = i % 128;
        if (i % 2 != 0) {
            this.f2673.m3417(str, str2);
            int i2 = 89 / 0;
            return;
        }
        this.f2673.m3417(str, str2);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3624(String str, String str2) {
        f2668 = (f2667 + 73) % 128;
        m3625(str, str2, (e) null);
        f2667 = (f2668 + 47) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3625(final String str, final String str2, final e eVar) {
        m3614().post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3631() {
                je.this.m3628(str, str2);
                je.m3618(je.this, eVar);
            }
        });
        int i = f2667 + 23;
        f2668 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final int m3619(String str) {
        f2668 = (f2667 + 7) % 128;
        int r2 = this.f2673.m3413(str);
        f2667 = (f2668 + 87) % 128;
        return r2;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m3621(String str, String str2) {
        f2667 = (f2668 + 119) % 128;
        m3628(str, str2);
        m3628(m3617(str), Long.toString(ju.m3768()));
        int i = f2668 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2667 = i % 128;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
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
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3616(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f2669     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f2672     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f2671     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.je.m3616(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
