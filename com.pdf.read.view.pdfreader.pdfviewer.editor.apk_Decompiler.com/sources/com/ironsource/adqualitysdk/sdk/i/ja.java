package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public final class ja {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f2592 = 1;
    /* access modifiers changed from: private */

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static int f2593 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2594 = 113;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final String f2595;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final String f2596;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final int f2597;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final je f2598;

    public interface d {
        /* renamed from: ﻐ  reason: contains not printable characters */
        void m3572(List<jd> list);
    }

    public interface e {
        /* renamed from: ﾇ  reason: contains not printable characters */
        void m3573(int i);
    }

    public ja(String str, String str2, je jeVar) {
        this(str, str2, jeVar, (byte) 0);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m3547(ja jaVar) {
        f2593 = (f2592 + 3) % 128;
        String r1 = jaVar.m3555();
        f2593 = (f2592 + 69) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ je m3549(ja jaVar) {
        int i = f2593;
        f2592 = (i + 117) % 128;
        je jeVar = jaVar.f2598;
        f2592 = (i + 73) % 128;
        return jeVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static jd m3554(JSONObject jSONObject) {
        jd jdVar = new jd(jSONObject);
        f2593 = (f2592 + 55) % 128;
        return jdVar;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m3559(final jd jdVar, final it itVar) {
        je.m3614().post(new it() {

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f2612 = 1;

            /* renamed from: ﺙ  reason: contains not printable characters */
            private static int f2613;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static char[] f2614 = {'*', 63028, 33228, 6560, 37265, 10618, 41318, 14623, 45294, 18645, 49340, 22676, 53324, 'T', 30642, 61405, 26621, 57160, 22315, 53103, 18134, 48818, 14027, 44768, 9855, 40472, 5713, 36237, 1448, 32135, 62734, 28020, 58697, 23917, 54422, 19612, 50405, 15364, 46117, 11350, 41887, 7103, 37847, 2988, 33549, 64293, 29539, 60116, 25256, 56007, 21232, 51836, 16985, 47730, 12672, 43425, 8701, 39180, 1516, 29204, 60024, 25161, 55982, 21123, 51924, 17273, 47888, 13159, 43841, 9108, 39924, 5065, 34937};

            /* renamed from: ｋ  reason: contains not printable characters */
            private static long f2615 = 6598787220456372186L;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static String m3565(int i, int i2, char c) {
                String str;
                synchronized (a.f90) {
                    try {
                        char[] cArr = new char[i];
                        a.f91 = 0;
                        while (true) {
                            int i3 = a.f91;
                            if (i3 < i) {
                                cArr[i3] = (char) ((int) ((((long) f2614[i2 + i3]) ^ (((long) i3) * f2615)) ^ ((long) c)));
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

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3566() {
                if (ja.m3549(ja.this).m3619(ja.m3552(ja.this, m3565(-TextUtils.indexOf("", '0'), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1)).intern())) <= ja.f2593 = (ja.f2592 + 105) % 128) {
                    int i = f2613 + 115;
                    f2612 = i % 128;
                    if (i % 2 != 0) {
                        String r0 = ja.m3548(ja.this, jdVar);
                        if (TextUtils.isEmpty(r0)) {
                            f2612 = (f2613 + 77) % 128;
                            n.m3964(ja.m3547(ja.this), m3565(11 - Process.getGidForName(""), 1 - View.combineMeasuredStates(0, 0), (char) (63095 - Gravity.getAbsoluteGravity(0, 0))).intern(), m3565(45 - (ViewConfiguration.getKeyRepeatDelay() >> 16), KeyEvent.normalizeMetaState(0) + 13, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), true);
                            int i2 = f2612 + 31;
                            f2613 = i2 % 128;
                            if (i2 % 2 != 0) {
                                int i3 = 83 / 0;
                                return;
                            }
                            return;
                        }
                        try {
                            String jSONObject = jdVar.m3611().toString();
                            f2613 = (f2612 + 13) % 128;
                            n.m3957(ja.m3547(ja.this), m3565(12 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), KeyEvent.keyCodeFromString("") + 1, (char) (ExpandableListView.getPackedPositionGroup(0) + 63095)).intern(), m3565((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 58, (char) (1455 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))).intern(), jSONObject, true);
                            ja.m3549(ja.this).m3628(r0, jSONObject);
                        } catch (JSONException unused) {
                            return;
                        }
                    } else {
                        TextUtils.isEmpty(ja.m3548(ja.this, jdVar));
                        throw null;
                    }
                }
                it itVar = itVar;
                if (itVar != null) {
                    f2612 = (f2613 + 67) % 128;
                    s.m4070(itVar);
                }
            }
        });
        int i = f2592 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2593 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private ja(String str, String str2, je jeVar, byte b2) {
        this.f2596 = str2;
        this.f2597 = 10000;
        this.f2595 = str;
        this.f2598 = jeVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m3548(ja jaVar, jd jdVar) {
        f2592 = (f2593 + 27) % 128;
        String r1 = jaVar.m3553(jdVar);
        f2593 = (f2592 + 59) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m3552(ja jaVar, String str) {
        f2593 = (f2592 + 89) % 128;
        String r1 = jaVar.m3556(str);
        int i = f2593 + 67;
        f2592 = i % 128;
        if (i % 2 == 0) {
            int i2 = 84 / 0;
        }
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String m3556(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2596);
        sb.append(str);
        String obj = sb.toString();
        f2593 = (f2592 + 51) % 128;
        return obj;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m3560(final jd jdVar) {
        je.m3614().post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3564() {
                ja.m3549(ja.this).m3627(ja.m3548(ja.this, jdVar));
            }
        });
        int i = f2592 + 23;
        f2593 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String m3553(jd jdVar) {
        int i = f2592 + 17;
        f2593 = i % 128;
        int i2 = i % 2;
        String r3 = jdVar.m3612();
        if (i2 == 0) {
            String r32 = m3556(r3);
            f2592 = (f2593 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return r32;
        }
        m3556(r3);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String m3555() {
        StringBuilder sb = new StringBuilder();
        sb.append(m3551(5 - TextUtils.getTrimmedLength(""), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 13, 203 - TextUtils.indexOf("", ""), "\u0007\r\u000bￆￎ￩\u0007\t\u000e\u000b￹\u001a\u0015\u0018", false).intern());
        sb.append(this.f2595);
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m3551((ViewConfiguration.getFadingEdgeLength() >> 16) + 1, 1 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 153, "\u0000", true));
        int i = f2592 + 109;
        f2593 = i % 128;
        if (i % 2 == 0) {
            return OooOOOo;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3557(final int i, final d dVar) {
        je.m3614().post(new it() {

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f2619 = 1;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int[] f2620 = {2114469033, -701801935, 1139412422, 1117300153, -1083517301, 546845775, 2121995300, -1722557606, -1026288556, 655273921, -1152333528, -249166585, 1027513480, 118010114, -185438119, 955159485, -892202635, 4139106};

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f2621;

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m3568(Throwable th) {
                super.m3466(th);
                s.m4070(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3571() {
                        dVar.m3572(new ArrayList());
                    }
                });
                int i = f2621 + 41;
                f2619 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3569() {
                final ArrayList arrayList = new ArrayList();
                for (String next : ja.m3549(ja.this).m3626(ja.m3552(ja.this, m3567(new int[]{1151739420, 1201243436}, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern()), i).values()) {
                    try {
                        JSONObject jSONObject = new JSONObject(next);
                        arrayList.add(new jd(jSONObject.getJSONObject(m3567(new int[]{-2039094168, 713968856, -293446750, 243139766}, TextUtils.indexOf("", '0') + 9).intern()), jSONObject.optString(m3567(new int[]{942557588, -911721130}, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 3).intern())));
                    } catch (Exception unused) {
                        n.m3964(ja.m3547(ja.this), m3567(new int[]{321531419, -953259377, -28936939, 768449305, 824790181, -530358991}, 12 - TextUtils.indexOf("", "", 0)).intern(), C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m3567(new int[]{-177340433, 1389150828, 1787241840, -1690170208, 436999526, -261860651, -997025699, -1343535973, -845402261, 951623830, -1697902839, 555541639, -1444894826, -1528441724, 1440912641, 672812732, -1039438322, 2136976290, -815342212, 847001957, -1228559492, 1227931435}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 44), next), true);
                    }
                }
                s.m4070(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3570() {
                        dVar.m3572(arrayList);
                    }
                });
                int i = f2619 + 77;
                f2621 = i % 128;
                if (i % 2 != 0) {
                    int i2 = 94 / 0;
                }
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static String m3567(int[] iArr, int i) {
                String str;
                synchronized (d.f1608) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[(iArr.length << 1)];
                        int[] iArr2 = (int[]) f2620.clone();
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
        });
        f2592 = (f2593 + 93) % 128;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3551(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2594     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ja.m3551(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3558(final e eVar) {
        je.m3614().post(new it() {

            /* renamed from: ﮐ  reason: contains not printable characters */
            private static short[] f2599 = null;

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static byte[] f2600 = {0};

            /* renamed from: ﺙ  reason: contains not printable characters */
            private static int f2601 = 0;

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f2602 = 1;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static int f2603 = 38;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int f2604 = -1441564111;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f2605 = -2012364511;

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3562() {
                final int r0 = ja.m3549(ja.this).m3619(ja.m3552(ja.this, m3561((byte) (-65 - TextUtils.indexOf("", '0', 0, 0)), (short) KeyEvent.normalizeMetaState(0), (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 38, 2012364511 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1441564153 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()));
                s.m4070(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3563() {
                        eVar.m3573(r0);
                    }
                });
                f2602 = (f2601 + 119) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static String m3561(byte b2, short s, int i, int i2, int i3) {
                String obj;
                synchronized (k.f2855) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i4 = f2603;
                        int i5 = i + i4;
                        int i6 = 0;
                        if (i5 == -1) {
                            i6 = 1;
                        }
                        if (i6 != 0) {
                            byte[] bArr = f2600;
                            if (bArr != null) {
                                i5 = (byte) (bArr[f2605 + i2] + i4);
                            } else {
                                i5 = (short) (f2599[f2605 + i2] + i4);
                            }
                        }
                        if (i5 > 0) {
                            k.f2858 = ((i2 + i5) - 2) + f2605 + i6;
                            k.f2856 = b2;
                            char c = (char) (i3 + f2604);
                            k.f2859 = c;
                            sb.append(c);
                            k.f2857 = k.f2859;
                            k.f2860 = 1;
                            while (k.f2860 < i5) {
                                byte[] bArr2 = f2600;
                                if (bArr2 != null) {
                                    int i7 = k.f2858;
                                    k.f2858 = i7 - 1;
                                    k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                                } else {
                                    short[] sArr = f2599;
                                    int i8 = k.f2858;
                                    k.f2858 = i8 - 1;
                                    k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                                }
                                sb.append(k.f2859);
                                k.f2857 = k.f2859;
                                k.f2860++;
                            }
                        }
                        obj = sb.toString();
                    } finally {
                    }
                }
                return obj;
            }
        });
        f2593 = (f2592 + 19) % 128;
    }
}
