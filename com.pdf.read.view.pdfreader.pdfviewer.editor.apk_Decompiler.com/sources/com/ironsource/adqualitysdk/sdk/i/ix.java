package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.jb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public final class ix {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2547 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2548 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2549 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String f2550 = m3506(69 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), Process.getGidForName("") + 71, (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 128, "ￗ￶\u0014\u0013ￛￎ\u001a\u0013￶\u0015￠￲￝ ￛ￩\f￞￞\f\u0019ￚ\u0015\n\u0019 \u0017\u001b￘ￗ\u0015ￔ￷\u0019ￗ\u001d￘\u000b\fￜ%\u001b\u000f\f\t\f\u001a\u001b%ￜ\f\n\u001c\u0019\u0010￻ \u0010￵\u001b￯\f￾\u0016\u0019\u0013\u000bￒￔￋ", false).intern();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f2551;

    /* renamed from: ｋ  reason: contains not printable characters */
    private je f2552;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private iw f2553;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private List<Runnable> f2554 = new ArrayList();

    static {
        m3507();
        int i = f2548 + 67;
        f2549 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ix(Context context, iw iwVar, String str) {
        this.f2552 = new je(context, m3506(10 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, Color.rgb(0, 0, 0) + 16777353, "ￍ\n\u0002\u0000\u0001\u0004\u0002\u0000\u0011\u0013\u0001\u0003\u0004\u0013\u000e\f\u0004\u0011ￍ\u0001\u0003ￍ\u0015\n", true).intern(), m3506(9 - (ViewConfiguration.getWindowTouchSlop() >> 8), 17 - ExpandableListView.getPackedPositionGroup(0), 136 - (KeyEvent.getMaxKeyCode() >> 16), "\u0005\u0003\u0012\u0005\u0014ￍￔ\u0004\u0002\u0013\u000f\u000f\r\f\u0001ￍ\u0013", false).intern());
        this.f2553 = iwVar;
        this.f2551 = str;
        as.m541().m569((at) new at() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3516() {
                ArrayList arrayList;
                synchronized (this) {
                    arrayList = new ArrayList(ix.m3511(ix.this));
                    ix.m3511(ix.this).clear();
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
            }
        });
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ iw m3505(ix ixVar) {
        int i = f2549 + 41;
        f2548 = i % 128;
        int i2 = i % 2;
        iw iwVar = ixVar.f2553;
        if (i2 == 0) {
            return iwVar;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3507() {
        f2547 = 40;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ je m3508(ix ixVar) {
        int i = (f2549 + 5) % 128;
        f2548 = i;
        je jeVar = ixVar.f2552;
        int i2 = i + 65;
        f2549 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return jeVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ List m3511(ix ixVar) {
        int i = f2548;
        int i2 = i + 23;
        f2549 = i2 % 128;
        int i3 = i2 % 2;
        List<Runnable> list = ixVar.f2554;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        int i5 = i + 95;
        f2549 = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m3512(ix ixVar, jb jbVar, ip ipVar) {
        int i = f2549 + 113;
        f2548 = i % 128;
        int i2 = i % 2;
        ixVar.m3513(jbVar, ipVar);
        if (i2 != 0) {
            int i3 = 98 / 0;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3506(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2547     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ix.m3506(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m3509() {
        int i = (f2549 + 13) % 128;
        f2548 = i;
        String str = f2550;
        f2549 = (i + 81) % 128;
        return str;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private synchronized String m3510() {
        String str;
        int i = f2549 + 3;
        int i2 = i % 128;
        f2548 = i2;
        if (i % 2 == 0) {
            str = this.f2551;
            f2549 = (i2 + 71) % 128;
        } else {
            throw null;
        }
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m3513(jb jbVar, ip ipVar) {
        String r0 = jbVar.m3580();
        StringBuilder sb = new StringBuilder();
        sb.append(m3510());
        final String cWbN6pumKk = C5436HISPj7KHQ7.cWbN6pumKk(sb, m3506(1 - (ViewConfiguration.getPressedStateDuration() >> 16), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), 87 - TextUtils.indexOf("", "", 0), "\u0000", true), r0);
        final String r8 = jbVar.m3576();
        if (as.m541().m566()) {
            if (!as.m541().m573()) {
                int i = f2548 + 81;
                f2549 = i % 128;
                if (i % 2 == 0) {
                    this.f2552.m3622(r8);
                    throw null;
                } else if (this.f2552.m3622(r8) != null) {
                    return;
                }
            }
            final jb jbVar2 = jbVar;
            final ip ipVar2 = ipVar;
            ju.m3765((it) new it() {

                /* renamed from: ﮐ  reason: contains not printable characters */
                private static int f2556 = 0;

                /* renamed from: ﱟ  reason: contains not printable characters */
                private static int f2557 = 1;

                /* renamed from: ﱡ  reason: contains not printable characters */
                private static char f2558 = '\u0006';

                /* renamed from: ﺙ  reason: contains not printable characters */
                private static char[] f2559 = {'U', 'S', '-', 'A', 'C', 'I', 'R', 'e', 'm', 'o', 't', 'D', 'B', 'c', 'r', 'y', 'p', 'd', ' ', 's', 'i', 'n', 'g', 'f', 'a', 'v', 'l', 'h', '/', 'E', 'V', 'W', 'X', 'Y', 'Z', '['};

                /* renamed from: ﻐ  reason: contains not printable characters */
                private static String m3518(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString(m3517((byte) (TextUtils.getTrimmedLength("") + 107), "\t\u0013Î", KeyEvent.keyCodeFromString("") + 3).intern());
                    if (TextUtils.isEmpty(optString)) {
                        int i = f2556 + 29;
                        f2557 = i % 128;
                        if (i % 2 != 0) {
                            return str;
                        }
                        throw null;
                    }
                    return ju.m3770(optString, ix.m3509(), jSONObject.optString(m3517((byte) (79 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), "\u0013\u001a", 2 - View.getDefaultSize(0, 0)).intern()), jSONObject.optString(m3517((byte) (30 - View.MeasureSpec.getSize(0)), "\u0012\u0019\u001c\b", Color.green(0) + 4).intern()));
                }

                /* renamed from: ﻛ  reason: contains not printable characters */
                private void m3519(final jb jbVar, final ip ipVar) {
                    ix.m3505(ix.this).m3493().m3537(new ir() {
                        /* renamed from: ｋ  reason: contains not printable characters */
                        public final void m3522() {
                            ix.m3505(ix.this).m3493().m3540((ir) this);
                            ix.m3512(ix.this, jbVar, ipVar);
                        }
                    });
                    int i = f2556 + 63;
                    f2557 = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }

                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m3521() {
                    f2557 = (f2556 + 109) % 128;
                    m3520(cWbN6pumKk, jbVar2, r8, ipVar2);
                    f2556 = (f2557 + 15) % 128;
                }

                /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
                    if (r2.m3471().m3472() == 200) goto L_0x0045;
                 */
                /* renamed from: ﾒ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private void m3520(java.lang.String r7, com.ironsource.adqualitysdk.sdk.i.jb r8, java.lang.String r9, com.ironsource.adqualitysdk.sdk.i.ip r10) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "\u0007\b\t\n\u000b\b\u0006\u0011"
                        com.ironsource.adqualitysdk.sdk.i.ix r1 = com.ironsource.adqualitysdk.sdk.i.ix.this
                        com.ironsource.adqualitysdk.sdk.i.iw r1 = com.ironsource.adqualitysdk.sdk.i.ix.m3505(r1)
                        com.ironsource.adqualitysdk.sdk.i.iz r1 = r1.m3493()
                        boolean r1 = r1.m3541()
                        if (r1 != 0) goto L_0x0016
                        r6.m3519(r8, r10)
                        return
                    L_0x0016:
                        r1 = 0
                        com.ironsource.adqualitysdk.sdk.i.iu r2 = com.ironsource.adqualitysdk.sdk.i.iv.m3474(r7)     // Catch:{ Exception -> 0x0036 }
                        if (r2 == 0) goto L_0x00fc
                        int r3 = f2556
                        int r3 = r3 + 43
                        int r4 = r3 % 128
                        f2557 = r4
                        int r3 = r3 % 2
                        if (r3 != 0) goto L_0x0039
                        com.ironsource.adqualitysdk.sdk.i.iu$b r3 = r2.m3471()     // Catch:{ Exception -> 0x0036 }
                        int r3 = r3.m3472()     // Catch:{ Exception -> 0x0036 }
                        r4 = 15386(0x3c1a, float:2.156E-41)
                        if (r3 != r4) goto L_0x00fc
                        goto L_0x0045
                    L_0x0036:
                        r9 = move-exception
                        goto L_0x0160
                    L_0x0039:
                        com.ironsource.adqualitysdk.sdk.i.iu$b r3 = r2.m3471()     // Catch:{ Exception -> 0x0036 }
                        int r3 = r3.m3472()     // Catch:{ Exception -> 0x0036 }
                        r4 = 200(0xc8, float:2.8E-43)
                        if (r3 != r4) goto L_0x00fc
                    L_0x0045:
                        java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.iv.m3487(r2)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r2 = m3518(r2)     // Catch:{ Exception -> 0x0036 }
                        int r3 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x0036 }
                        int r3 = r3 >> 8
                        int r3 = 82 - r3
                        byte r3 = (byte) r3     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r4 = "\u0001\u0002\u0003\u0004\u0002\u0005"
                        int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x0036 }
                        int r5 = r5 >> 16
                        int r5 = 8 - r5
                        java.lang.String r3 = m3517(r3, r4, r5)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x0036 }
                        java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)     // Catch:{ Exception -> 0x0036 }
                        java.nio.charset.CharsetEncoder r3 = r3.newEncoder()     // Catch:{ Exception -> 0x0036 }
                        boolean r3 = r3.canEncode(r2)     // Catch:{ Exception -> 0x0036 }
                        if (r3 != 0) goto L_0x00dc
                        int r9 = android.os.Process.getThreadPriority(r1)     // Catch:{ Exception -> 0x0036 }
                        int r9 = r9 + 20
                        int r9 = r9 >> 6
                        int r9 = r9 + 31
                        byte r9 = (byte) r9     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r2 = ""
                        int r2 = android.text.TextUtils.getOffsetBefore(r2, r1)     // Catch:{ Exception -> 0x0036 }
                        int r2 = r2 + 8
                        java.lang.String r9 = m3517(r9, r0, r2)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r9 = r9.intern()     // Catch:{ Exception -> 0x0036 }
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0036 }
                        r2.<init>()     // Catch:{ Exception -> 0x0036 }
                        int r3 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ Exception -> 0x0036 }
                        int r3 = r3 >> 8
                        int r3 = 94 - r3
                        byte r3 = (byte) r3     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r4 = "\u0006\b\u000e\u000f\u0010\u0011\u000b\b\f\u0017\u0016\u0007\u0014\u001a\u0016\u0017\u0013\u0012\u000f\b\u0006\u0014"
                        int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x0036 }
                        int r5 = r5 >> 16
                        int r5 = r5 + 22
                        java.lang.String r3 = m3517(r3, r4, r5)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x0036 }
                        r2.append(r3)     // Catch:{ Exception -> 0x0036 }
                        r2.append(r7)     // Catch:{ Exception -> 0x0036 }
                        int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x0036 }
                        int r3 = r3 >> 16
                        int r3 = r3 + 90
                        byte r3 = (byte) r3     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r4 = "\u0013\f\u000f\u001b\u0006\u001c\u0015\u0016\u0014\u0013\u0015\u0016\u001a\u0019 \u001a\f\u0017\u000f\u0019\u001a\fÍ"
                        int r5 = android.view.KeyEvent.getDeadChar(r1, r1)     // Catch:{ Exception -> 0x0036 }
                        int r5 = r5 + 23
                        java.lang.String r3 = m3517(r3, r4, r5)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x0036 }
                        r2.append(r3)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0036 }
                        r3 = 0
                        com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r9, (java.lang.String) r2, (java.lang.Throwable) r3, (boolean) r1)     // Catch:{ Exception -> 0x0036 }
                        return
                    L_0x00dc:
                        boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0036 }
                        if (r3 != 0) goto L_0x00f3
                        com.ironsource.adqualitysdk.sdk.i.ix r3 = com.ironsource.adqualitysdk.sdk.i.ix.this     // Catch:{ Exception -> 0x0036 }
                        com.ironsource.adqualitysdk.sdk.i.je r3 = com.ironsource.adqualitysdk.sdk.i.ix.m3508(r3)     // Catch:{ Exception -> 0x0036 }
                        r3.m3621(r9, r2)     // Catch:{ Exception -> 0x0036 }
                        com.ironsource.adqualitysdk.sdk.i.ix$4$4 r3 = new com.ironsource.adqualitysdk.sdk.i.ix$4$4     // Catch:{ Exception -> 0x0036 }
                        r3.<init>(r9, r2)     // Catch:{ Exception -> 0x0036 }
                        com.ironsource.adqualitysdk.sdk.i.s.m4072(r3)     // Catch:{ Exception -> 0x0036 }
                    L_0x00f3:
                        int r7 = f2556
                        int r7 = r7 + 33
                        int r7 = r7 % 128
                        f2557 = r7
                        return
                    L_0x00fc:
                        com.ironsource.adqualitysdk.sdk.i.ix r9 = com.ironsource.adqualitysdk.sdk.i.ix.this     // Catch:{ Exception -> 0x0036 }
                        com.ironsource.adqualitysdk.sdk.i.iw r9 = com.ironsource.adqualitysdk.sdk.i.ix.m3505(r9)     // Catch:{ Exception -> 0x0036 }
                        com.ironsource.adqualitysdk.sdk.i.iz r9 = r9.m3493()     // Catch:{ Exception -> 0x0036 }
                        boolean r9 = r9.m3541()     // Catch:{ Exception -> 0x0036 }
                        if (r9 != 0) goto L_0x0110
                        r6.m3519(r8, r10)     // Catch:{ Exception -> 0x0036 }
                        return
                    L_0x0110:
                        com.ironsource.adqualitysdk.sdk.i.iu$b r9 = r2.m3471()     // Catch:{ Exception -> 0x0036 }
                        int r9 = r9.m3472()     // Catch:{ Exception -> 0x0036 }
                        r3 = 403(0x193, float:5.65E-43)
                        if (r9 == r3) goto L_0x0130
                        int r9 = f2556
                        int r9 = r9 + 93
                        int r9 = r9 % 128
                        f2557 = r9
                        com.ironsource.adqualitysdk.sdk.i.iu$b r9 = r2.m3471()     // Catch:{ Exception -> 0x0036 }
                        int r9 = r9.m3472()     // Catch:{ Exception -> 0x0036 }
                        r2 = 404(0x194, float:5.66E-43)
                        if (r9 != r2) goto L_0x015f
                    L_0x0130:
                        int r9 = android.graphics.Color.rgb(r1, r1, r1)     // Catch:{ Exception -> 0x0036 }
                        r2 = 16777266(0x1000032, float:2.3510027E-38)
                        int r9 = r9 + r2
                        byte r9 = (byte) r9     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r2 = "\t\u0013\u001a\u001d"
                        int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ Exception -> 0x0036 }
                        int r3 = 4 - r3
                        java.lang.String r9 = m3517(r9, r2, r3)     // Catch:{ Exception -> 0x0036 }
                        java.lang.String r9 = r9.intern()     // Catch:{ Exception -> 0x0036 }
                        boolean r9 = r7.contains(r9)     // Catch:{ Exception -> 0x0036 }
                        if (r9 == 0) goto L_0x015f
                        int r9 = f2557
                        int r9 = r9 + 59
                        int r9 = r9 % 128
                        f2556 = r9
                        r8.m3578()     // Catch:{ Exception -> 0x0036 }
                        com.ironsource.adqualitysdk.sdk.i.ix r9 = com.ironsource.adqualitysdk.sdk.i.ix.this     // Catch:{ Exception -> 0x0036 }
                        r9.m3514(r8, r10)     // Catch:{ Exception -> 0x0036 }
                    L_0x015f:
                        return
                    L_0x0160:
                        com.ironsource.adqualitysdk.sdk.i.ix r2 = com.ironsource.adqualitysdk.sdk.i.ix.this
                        com.ironsource.adqualitysdk.sdk.i.iw r2 = com.ironsource.adqualitysdk.sdk.i.ix.m3505(r2)
                        com.ironsource.adqualitysdk.sdk.i.iz r2 = r2.m3493()
                        boolean r2 = r2.m3541()
                        if (r2 != 0) goto L_0x0174
                        r6.m3519(r8, r10)
                        return
                    L_0x0174:
                        long r2 = android.os.SystemClock.currentThreadTimeMillis()
                        r4 = -1
                        int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                        int r8 = r8 + 30
                        byte r8 = (byte) r8
                        int r10 = android.view.View.getDefaultSize(r1, r1)
                        int r10 = r10 + 8
                        java.lang.String r8 = m3517(r8, r0, r10)
                        java.lang.String r8 = r8.intern()
                        java.lang.StringBuilder r10 = new java.lang.StringBuilder
                        r10.<init>()
                        int r0 = android.graphics.ImageFormat.getBitsPerPixel(r1)
                        int r0 = 80 - r0
                        byte r0 = (byte) r0
                        int r2 = android.graphics.Color.alpha(r1)
                        int r2 = r2 + 33
                        java.lang.String r3 = "\u001a\u0011\u000f\b\f\u0014\u0013\nÅÅ\u0015\u0016\u0017\u0013\r\b\t\n\u000b\b\u0013\u0000\b\u0010\u0015\u0016\u0017\u0013\u0014\u0011\n\tq"
                        java.lang.String r0 = m3517(r0, r3, r2)
                        java.lang.String r7 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.cWbN6pumKk(r10, r0, r7)
                        com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r8, (java.lang.String) r7, (java.lang.Throwable) r9, (boolean) r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ix.AnonymousClass4.m3520(java.lang.String, com.ironsource.adqualitysdk.sdk.i.jb, java.lang.String, com.ironsource.adqualitysdk.sdk.i.ip):void");
                }

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﻐ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m3517(byte r8, java.lang.String r9, int r10) {
                    /*
                        if (r9 == 0) goto L_0x0006
                        char[] r9 = r9.toCharArray()
                    L_0x0006:
                        char[] r9 = (char[]) r9
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                        monitor-enter(r0)
                        char[] r1 = f2559     // Catch:{ all -> 0x001e }
                        char r2 = f2558     // Catch:{ all -> 0x001e }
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
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ix.AnonymousClass4.m3517(byte, java.lang.String, int):java.lang.String");
                }
            });
            f2548 = (f2549 + 33) % 128;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3515(String str, String str2, ip ipVar) {
        String r2 = m3514(new jb.b(str, str2), ipVar);
        int i = f2548 + 101;
        f2549 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3514(final jb jbVar, final ip ipVar) {
        boolean z;
        if (TextUtils.isEmpty(jbVar.m3577()) || TextUtils.isEmpty(jbVar.m3579())) {
            return null;
        }
        String r0 = jbVar.m3576();
        synchronized (this) {
            try {
                if (!as.m541().m561()) {
                    this.f2554.add(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3524() {
                            ix.m3512(ix.this, jbVar, ipVar);
                        }
                    });
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m3513(jbVar, ipVar);
        }
        return this.f2552.m3622(r0);
    }
}
