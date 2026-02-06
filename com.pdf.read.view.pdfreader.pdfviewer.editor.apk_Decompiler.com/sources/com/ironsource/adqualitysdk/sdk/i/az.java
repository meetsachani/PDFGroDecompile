package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public final class az {

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static int f671 = 0;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static int f672 = 1;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static short[] f673 = null;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f674 = 75;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f675 = 1499730711;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f676 = 12;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static byte[] f677 = {17, 31, -20, -1, 3, -17, -6, 5, -1, -20, 24, 31, 31, -27, -23, 20, -12, 12, -10, -27, 57, 52, 56, -46, 55, -41, 45, -41, -60, -46, -40, 45, 44, -42, 44, 57, -58, 60, 47, 85, 70, -96, 87, 84, -85, -92, -85, -81, 65, -69, -88, 0, 0, 0, 0, 0, 0};

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f678 = 1515977941;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private Set<in> f679 = new HashSet();

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Set<String> f680 = new HashSet();

    /* renamed from: ｋ  reason: contains not printable characters */
    private ai f681;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Handler f682;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private ISAdQualityAdListener f683;

    public az(Handler handler, ai aiVar) {
        this.f681 = aiVar;
        this.f682 = handler;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m929(az azVar, String str, JSONObject jSONObject) {
        f671 = (f672 + 13) % 128;
        azVar.m931(str, jSONObject);
        f671 = (f672 + 87) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ ai m930(az azVar) {
        int i = f671 + 49;
        f672 = i % 128;
        int i2 = i % 2;
        ai aiVar = azVar.f681;
        if (i2 == 0) {
            int i3 = 62 / 0;
        }
        return aiVar;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final void m932(JSONObject jSONObject) {
        f672 = (f671 + 17) % 128;
        m942(m927((byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 86), (short) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) - 62, View.MeasureSpec.getSize(0) - 1499730672, (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 1515977844).intern(), jSONObject);
        int i = f672 + 45;
        f671 = i % 128;
        if (i % 2 != 0) {
            int i2 = 76 / 0;
        }
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final void m933(JSONObject jSONObject) {
        f671 = (f672 + 95) % 128;
        m942(m927((byte) (-58 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (short) (-1 - TextUtils.indexOf("", '0', 0, 0)), -65 - View.MeasureSpec.getSize(0), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1499730692, -1515977844 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), jSONObject);
        int i = f672 + 115;
        f671 = i % 128;
        if (i % 2 != 0) {
            int i2 = 27 / 0;
        }
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final void m934(JSONObject jSONObject) {
        f672 = (f671 + 5) % 128;
        m942(m927((byte) (45 - (Process.myPid() >> 22)), (short) (ViewConfiguration.getScrollBarSize() >> 8), (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) - 63, -1499730682 - ExpandableListView.getPackedPositionGroup(0), -1515977844 - ExpandableListView.getPackedPositionGroup(0)).intern(), jSONObject);
        int i = f671 + 11;
        f672 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final void m935(JSONObject jSONObject) {
        int i = f672 + 65;
        f671 = i % 128;
        m942((i % 2 != 0 ? m928(0 - View.MeasureSpec.makeMeasureSpec(1, 0), 80 << (ExpandableListView.getPackedPositionForGroup(1) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 0 ? 0 : -1)), 68 << (ViewConfiguration.getTouchSlop() >>> 127), "￸￼\u000b￸\u000b\n￶￻￼\r￸\n￶\u000b￺", false) : m928(View.MeasureSpec.makeMeasureSpec(0, 0) + 1, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 15, (ViewConfiguration.getTouchSlop() >> 8) + 117, "￸￼\u000b￸\u000b\n￶￻￼\r￸\n￶\u000b￺", true)).intern(), jSONObject);
        int i2 = f672 + 17;
        f671 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m936(JSONObject jSONObject) {
        f671 = (f672 + 99) % 128;
        m942(m927((byte) (-17 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), (short) (ViewConfiguration.getDoubleTapTimeout() >> 16), -64 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1499730711, Gravity.getAbsoluteGravity(0, 0) - 1515977844).intern(), jSONObject);
        f671 = (f672 + 3) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m937(JSONObject jSONObject) {
        f672 = (f671 + 73) % 128;
        int optInt = jSONObject.optInt(ik.f2492);
        ISAdQualityAdListener iSAdQualityAdListener = this.f683;
        if (iSAdQualityAdListener != null) {
            iSAdQualityAdListener.adDisplayed(jSONObject.optString(ik.f2493), ISAdQualityAdType.fromInt(optInt));
            f672 = (f671 + 63) % 128;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m939(JSONObject jSONObject) {
        f671 = (f672 + 79) % 128;
        m942(m928(2 - KeyEvent.getDeadChar(0, 0), ExpandableListView.getPackedPositionType(0) + 11, TextUtils.getCapsMode("", 0, 0) + 115, "￾�￺￼\r￸￼\u000b￾￺\r", false).intern(), jSONObject);
        int i = f672 + 23;
        f671 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m926(String str, JSONObject jSONObject) {
        Iterator it2 = new HashSet(this.f679).iterator();
        while (it2.hasNext()) {
            JSONObject r1 = ((in) it2.next()).m3460(str, jSONObject);
            if (r1 != null) {
                kc.m3862(jSONObject, r1);
            }
            f671 = (f672 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        }
        int i = f672 + 107;
        f671 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m938(in inVar) {
        int i = f672 + 41;
        f671 = i % 128;
        if (i % 2 == 0) {
            this.f679.add(inVar);
        } else {
            this.f679.add(inVar);
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m940(ISAdQualityAdListener iSAdQualityAdListener) {
        int i = f672;
        this.f683 = iSAdQualityAdListener;
        f671 = (i + 61) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m945(JSONObject jSONObject) {
        f672 = (f671 + 55) % 128;
        m942(m927((byte) (-25 - View.MeasureSpec.getMode(0)), (short) (TextUtils.indexOf("", '0') + 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 64, TextUtils.indexOf("", '0') - 1499730700, -1515977844 - View.MeasureSpec.getMode(0)).intern(), jSONObject);
        int i = f671 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f672 = i % 128;
        if (i % 2 == 0) {
            int i2 = 27 / 0;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m928(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f676     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.az.m928(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m931(final String str, JSONObject jSONObject) {
        m926(str, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        try {
            String str2 = ik.f2493;
            jSONObject2.put(str2, jSONObject.remove(str2));
            String str3 = ik.f2448;
            jSONObject2.put(str3, jSONObject.remove(str3));
            f671 = (f672 + 63) % 128;
        } catch (JSONException unused) {
        }
        this.f681.m428(str, jSONObject, jSONObject2, new it() {

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int f684 = 59;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f685 = 1;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f686;

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m947() {
                int i = f685 + 59;
                f686 = i % 128;
                if (i % 2 == 0 ? str.equals(m946(TextUtils.indexOf("", '0') + 5, (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 8, TextUtils.indexOf("", '0', 0) + 162, "\t\r￿￾￻￾￹�\u0006", false).intern()) : str.equals(m946(2 % TextUtils.indexOf("", 'A'), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) * Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 31471 >> TextUtils.indexOf("", 20, 0), "\t\r￿￾￻￾￹�\u0006", false).intern())) {
                    s.m4072(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m948() {
                            az.m930(az.this).m425();
                        }
                    });
                    f685 = (f686 + 113) % 128;
                }
                int i2 = f686 + 51;
                f685 = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾒ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m946(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
                    int r5 = f684     // Catch:{ all -> 0x002f }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.az.AnonymousClass2.m946(int, int, int, java.lang.String, boolean):java.lang.String");
            }
        });
        int i = f671 + 19;
        f672 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3.f683 != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r3.f683 != null) goto L_0x0019;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m943(org.json.JSONObject r4) {
        /*
            r3 = this;
            int r0 = f671
            int r0 = r0 + 83
            int r1 = r0 % 128
            f672 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0015
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener r0 = r3.f683
            r1 = 50
            int r1 = r1 / 0
            if (r0 == 0) goto L_0x002e
            goto L_0x0019
        L_0x0015:
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener r0 = r3.f683
            if (r0 == 0) goto L_0x002e
        L_0x0019:
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener r0 = r3.f683
            java.lang.String r1 = com.ironsource.adqualitysdk.sdk.i.ik.f2493
            java.lang.String r1 = r4.optString(r1)
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.ik.f2492
            int r4 = r4.optInt(r2)
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdType r4 = com.ironsource.adqualitysdk.sdk.ISAdQualityAdType.fromInt(r4)
            r0.adClosed(r1, r4)
        L_0x002e:
            int r4 = f672
            int r4 = r4 + 93
            int r0 = r4 % 128
            f671 = r0
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x003b
            return
        L_0x003b:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.az.m943(org.json.JSONObject):void");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static double m925() {
        f672 = (f671 + 17) % 128;
        if (as.m541().m557()) {
            return 100.0d;
        }
        int i = f671 + 41;
        f672 = i % 128;
        if (i % 2 != 0) {
            return as.m541().m559();
        }
        as.m541().m559();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m942(final String str, final JSONObject jSONObject) {
        this.f682.post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m949() {
                az.m929(az.this, str, jSONObject);
            }
        });
        f672 = (f671 + 109) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m944(String str, String str2, String str3, String str4) {
        f672 = (f671 + 21) % 128;
        m941(str, str2, str3, str4, (JSONObject) null, false);
        f672 = (f671 + 79) % 128;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007e, code lost:
        if ((java.lang.Math.random() * 100.0d) >= m925()) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0080, code lost:
        r0 = com.ironsource.adqualitysdk.sdk.i.ai.m411(r15, r16, r17, r18, r19);
        m926(m928(1 - (android.view.ViewConfiguration.getWindowTouchSlop() >> 8), 8 - (android.view.KeyEvent.getMaxKeyCode() >> 16), (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + com.artifex.sonui.editor.R.styleable.AppCompatTheme_windowNoTitle, "\u0007\u0005\u0002\u0005\u0005￸￲\u0003", true).intern(), r0);
        r1.f681.m432(m928(1 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), 9 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (android.os.Process.myTid() >> 22) + com.vungle.ads.internal.protos.Sdk$SDKError.Reason.TPAT_ERROR_VALUE, "\u0007\u0005\u0002\u0005\u0005￸￲\u0003", true).intern(), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00d1, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00d2, code lost:
        com.ironsource.adqualitysdk.sdk.i.n.m3952(m928(2 - (android.view.ViewConfiguration.getEdgeSlop() >> 16), (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16) + 11, android.text.TextUtils.getTrimmedLength("") + 114, "\u0010￟\f￿￾\b￿￭\u000e\b￿", true).intern(), m928((android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 24, (android.os.Process.myPid() >> 22) + 49, 107 - (android.view.ViewConfiguration.getScrollBarSize() >> 8), "\u0015￁ￎ￁\u0005\n\u0005\u000f￈\u0015￁\u0011\u0002\u0014\u0014￁\u0015\t\u0013\u0006\u0014\t\u0010\r\u0005￥\n\u0014\u0004\u0002\u0013\u0005\n\u000f\b￁\u0015\u0011\u0000\u0006\u0013\u0013\u0010\u0013￁\u0006\u0017\u0006\u000f", false).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0119, code lost:
        return;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m941(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, org.json.JSONObject r19, boolean r20) {
        /*
            r14 = this;
            r1 = r14
            java.util.Set<java.lang.String> r2 = r1.f680
            monitor-enter(r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0067 }
            r0.<init>()     // Catch:{ all -> 0x0067 }
            r3 = r17
            r0.append(r3)     // Catch:{ all -> 0x0067 }
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0067 }
            int r4 = r4 >> 16
            int r4 = 49 - r4
            byte r4 = (byte) r4     // Catch:{ all -> 0x0067 }
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0067 }
            int r5 = r5 >> 16
            short r5 = (short) r5     // Catch:{ all -> 0x0067 }
            java.lang.String r6 = ""
            int r6 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x0067 }
            int r6 = -74 - r6
            r7 = 0
            long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x0067 }
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r9 = -1499730661(0xffffffffa69bed1b, float:-1.0819553E-15)
            int r9 = r9 - r8
            long r12 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0067 }
            int r8 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            r12 = -1515977884(0xffffffffa5a40364, float:-2.8451763E-16)
            int r8 = r8 + r12
            java.lang.String r4 = m927((byte) r4, (short) r5, (int) r6, (int) r9, (int) r8)     // Catch:{ all -> 0x0067 }
            java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x0067 }
            r0.append(r4)     // Catch:{ all -> 0x0067 }
            r4 = r16
            r0.append(r4)     // Catch:{ all -> 0x0067 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0067 }
            java.util.Set<java.lang.String> r5 = r1.f680     // Catch:{ all -> 0x0067 }
            boolean r5 = r5.contains(r0)     // Catch:{ all -> 0x0067 }
            if (r5 == 0) goto L_0x006a
            if (r20 != 0) goto L_0x006a
            com.ironsource.adqualitysdk.sdk.i.as r5 = com.ironsource.adqualitysdk.sdk.i.as.m541()     // Catch:{ all -> 0x0067 }
            boolean r5 = r5.m564()     // Catch:{ all -> 0x0067 }
            if (r5 != 0) goto L_0x006a
            monitor-exit(r2)     // Catch:{ all -> 0x0067 }
            return
        L_0x0067:
            r0 = move-exception
            goto L_0x011a
        L_0x006a:
            java.util.Set<java.lang.String> r5 = r1.f680     // Catch:{ all -> 0x0067 }
            r5.add(r0)     // Catch:{ all -> 0x0067 }
            monitor-exit(r2)     // Catch:{ all -> 0x0067 }
            double r5 = java.lang.Math.random()
            r8 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r5 = r5 * r8
            double r8 = m925()
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            r2 = 1
            if (r0 >= 0) goto L_0x00d2
            org.json.JSONObject r0 = com.ironsource.adqualitysdk.sdk.i.ai.m411(r15, r16, r17, r18, r19)
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r3 = r3 >> 8
            int r3 = 1 - r3
            int r4 = android.view.KeyEvent.getMaxKeyCode()
            int r4 = r4 >> 16
            int r4 = 8 - r4
            float r5 = android.view.ViewConfiguration.getScrollFriction()
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = r5 + 120
            java.lang.String r7 = "\u0007\u0005\u0002\u0005\u0005￸￲\u0003"
            java.lang.String r3 = m928((int) r3, (int) r4, (int) r5, (java.lang.String) r7, (boolean) r2)
            java.lang.String r3 = r3.intern()
            r14.m926(r3, r0)
            com.ironsource.adqualitysdk.sdk.i.ai r3 = r1.f681
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r4 = r4 >> 16
            int r4 = 1 - r4
            float r5 = android.view.ViewConfiguration.getScrollFriction()
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = 9 - r5
            int r6 = android.os.Process.myTid()
            int r6 = r6 >> 22
            int r6 = r6 + 121
            java.lang.String r7 = "\u0007\u0005\u0002\u0005\u0005￸￲\u0003"
            java.lang.String r2 = m928((int) r4, (int) r5, (int) r6, (java.lang.String) r7, (boolean) r2)
            java.lang.String r2 = r2.intern()
            r3.m432(r2, r0)
            return
        L_0x00d2:
            int r0 = android.view.ViewConfiguration.getEdgeSlop()
            int r0 = r0 >> 16
            int r0 = 2 - r0
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r3 = r3 + 11
            java.lang.String r4 = ""
            int r4 = android.text.TextUtils.getTrimmedLength(r4)
            int r4 = r4 + 114
            java.lang.String r5 = "\u0010￟\f￿￾\b￿￭\u000e\b￿"
            java.lang.String r0 = m928((int) r0, (int) r3, (int) r4, (java.lang.String) r5, (boolean) r2)
            java.lang.String r0 = r0.intern()
            long r2 = android.os.SystemClock.uptimeMillis()
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            int r2 = r2 + 24
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            int r3 = r3 + 49
            int r4 = android.view.ViewConfiguration.getScrollBarSize()
            int r4 = r4 >> 8
            int r4 = 107 - r4
            java.lang.String r5 = "\u0015￁ￎ￁\u0005\n\u0005\u000f￈\u0015￁\u0011\u0002\u0014\u0014￁\u0015\t\u0013\u0006\u0014\t\u0010\r\u0005￥\n\u0014\u0004\u0002\u0013\u0005\n\u000f\b￁\u0015\u0011\u0000\u0006\u0013\u0013\u0010\u0013￁\u0006\u0017\u0006\u000f"
            java.lang.String r2 = m928((int) r2, (int) r3, (int) r4, (java.lang.String) r5, (boolean) r7)
            java.lang.String r2 = r2.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3952(r0, r2)
            return
        L_0x011a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.az.m941(java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, boolean):void");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m927(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f674;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f677;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f675 + i2] + i4);
                    } else {
                        i5 = (short) (f673[f675 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f675 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f678);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f677;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f673;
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
}
