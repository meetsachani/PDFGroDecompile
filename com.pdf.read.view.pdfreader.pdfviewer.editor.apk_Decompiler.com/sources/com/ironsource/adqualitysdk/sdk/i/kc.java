package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class kc {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f2870 = 6625329886171302076L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2871 = {49311, 51258, 53730, 55983, 57968, 60173, 62676, 64925, 34118, 33948, 35863, 38355, 40578, 42587, 44885, 45255, 47516, 49493, 51756, 54245, 58540, 60541, 62780, 65279, 1978, 3897, 4303, 6546, 8514, 10759, 34682, 36806, 38402, 40264, 42448, 44170, 45897, 47646, 49879, 51625, 53368, 59173, 61408, 63217, 'x', 'y', 32518, 40222, 42795, 44960, 46692, 48437, 34284, 36066, 37733, 39480, 58091, 59795, 61506, 50963, 53200, 54917, 56582, 9222, 11471, 13153, 14882, 718, 2481, 4215, 26405, 28642, 30446, 32088, 17413, 19669, 21392};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2872 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2873 = 1;

    public interface b<T> {
        /* renamed from: ｋ  reason: contains not printable characters */
        T m3879(JSONArray jSONArray, int i);
    }

    public interface c<T> {
        /* renamed from: ﻛ  reason: contains not printable characters */
        T m3880(JSONObject jSONObject, String str);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static JSONObject m3859(JSONObject jSONObject, boolean z) {
        int i = f2872 + 61;
        f2873 = i % 128;
        if (i % 2 != 0) {
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                    if (!(!z)) {
                        f2873 = (f2872 + 9) % 128;
                        jSONObject2.remove(ik.f2487);
                    }
                    f2872 = (f2873 + 99) % 128;
                    return jSONObject2;
                } catch (JSONException unused) {
                }
            }
            return new JSONObject();
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static List<String> m3864(JSONArray jSONArray) {
        if (jSONArray == null) {
            f2872 = (f2873 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            return null;
        }
        List<String> r1 = m3872(jSONArray);
        f2872 = (f2873 + 83) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static JSONObject m3870(JSONObject jSONObject) {
        f2872 = (f2873 + 57) % 128;
        JSONObject r2 = m3859(jSONObject, false);
        int i = f2873 + 27;
        f2872 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3874(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (!(jSONObject == null || jSONObject2 == null)) {
            f2873 = (f2872 + 39) % 128;
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    jSONObject.put(next, jSONObject2.opt(next));
                } catch (JSONException unused) {
                }
            }
            if (z) {
                int i = f2873 + 109;
                f2872 = i % 128;
                if (i % 2 == 0) {
                    jSONObject.remove(ik.f2487);
                } else {
                    jSONObject.remove(ik.f2487);
                    throw null;
                }
            }
        }
        f2872 = (f2873 + 75) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3876(JSONObject jSONObject, int i, List<String> list) {
        int i2 = f2872 + 69;
        f2873 = i2 % 128;
        if (i2 % 2 != 0) {
            try {
                JSONArray names = jSONObject.names();
                if (names != null) {
                    int i3 = 0;
                    while (i3 < names.length()) {
                        int i4 = f2873 + 17;
                        f2872 = i4 % 128;
                        if (i4 % 2 == 0) {
                            String optString = names.optString(i3);
                            if (list != null) {
                                f2872 = (f2873 + 25) % 128;
                                if (!(!list.contains(optString))) {
                                    i3++;
                                }
                            }
                            m3866(jSONObject, optString, i);
                            i3++;
                        } else {
                            names.optString(i3);
                            throw null;
                        }
                    }
                }
            } catch (JSONException e) {
                n.m3958(m3863(TextUtils.indexOf("", '0', 0, 0) + 10, ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) (ExpandableListView.getPackedPositionChild(0) + 49366)).intern(), m3863((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 20, 9 - View.resolveSize(0, 0), (char) (TextUtils.getCapsMode("", 0, 0) + 34009)).intern(), e);
            }
        } else {
            jSONObject.names();
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static List<String> m3865(JSONObject jSONObject, String str, List<String> list) {
        f2873 = (f2872 + 105) % 128;
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            return m3864(optJSONArray);
        }
        int i = f2873 + 61;
        f2872 = i % 128;
        if (i % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static <T> List<T> m3867(JSONArray jSONArray, b<T> bVar) {
        T t;
        int i = f2872 + 69;
        f2873 = i % 128;
        if (i % 2 == 0) {
            throw null;
        } else if (jSONArray == null) {
            return null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                int i3 = f2872 + 1;
                f2873 = i3 % 128;
                if (i3 % 2 == 0) {
                    t = bVar.m3879(jSONArray, i2);
                    int i4 = 77 / 0;
                    if (t == null) {
                    }
                } else {
                    t = bVar.m3879(jSONArray, i2);
                    if (t == null) {
                    }
                }
                arrayList.add(t);
            }
            return arrayList;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m3866(JSONObject jSONObject, String str, int i) throws JSONException {
        f2873 = (f2872 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        String r3 = m3871(jSONObject.opt(str), i);
        if (r3 != null) {
            if (r3.equals("")) {
                f2872 = (f2873 + 39) % 128;
                r3 = null;
            }
            jSONObject.put(str, r3);
        }
        int i2 = f2872 + 41;
        f2873 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static <T> List<T> m3872(JSONArray jSONArray) {
        List<T> r2 = m3867(jSONArray, new b<T>() {
            /* renamed from: ｋ  reason: contains not printable characters */
            public final T m3878(JSONArray jSONArray, int i) {
                return jSONArray.opt(i);
            }
        });
        int i = f2872 + 39;
        f2873 = i % 128;
        if (i % 2 == 0) {
            int i2 = 35 / 0;
        }
        return r2;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3862(JSONObject jSONObject, JSONObject jSONObject2) {
        f2872 = (f2873 + 33) % 128;
        m3874(jSONObject, jSONObject2, false);
        int i = f2873 + 41;
        f2872 = i % 128;
        if (i % 2 != 0) {
            int i2 = 63 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3873(JSONObject jSONObject, int i) {
        int i2 = f2873 + 111;
        f2872 = i2 % 128;
        int i3 = i2 % 2;
        m3876(jSONObject, i, (List<String>) null);
        if (i3 == 0) {
            int i4 = f2872 + 15;
            f2873 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m3860(JSONArray jSONArray, int i) throws JSONException {
        f2872 = (f2873 + 31) % 128;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            f2873 = (f2872 + 47) % 128;
            m3861(jSONArray, i2, i);
        }
        int i3 = f2872 + 19;
        f2873 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002b, code lost:
        if ((r5 instanceof java.lang.String) == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        r1 = r1 + 17;
        f2873 = r1 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if ((r1 % 2) != 0) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0037, code lost:
        r5 = (java.lang.String) r5;
        r1 = 36 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (r5.length() <= r6) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0043, code lost:
        r5 = (java.lang.String) r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        if (r5.length() <= r6) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004b, code lost:
        r0 = new java.lang.StringBuilder();
        r0.append(r5.substring(0, r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOOo(r0, m3863(((byte) android.view.KeyEvent.getModifierMetaStateMask()) + 15, android.text.TextUtils.getOffsetAfter("", 0) + 30, (char) (34645 - (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1)))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if ((r5 instanceof org.json.JSONObject) != false) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if ((r5 instanceof org.json.JSONObject) != false) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0021, code lost:
        if ((r5 instanceof org.json.JSONArray) == false) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
        m3860((org.json.JSONArray) r5, r6);
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3871(java.lang.Object r5, int r6) throws org.json.JSONException {
        /*
            int r0 = f2873
            int r0 = r0 + 45
            int r1 = r0 % 128
            f2872 = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L_0x0015
            boolean r0 = r5 instanceof org.json.JSONObject
            r3 = 33
            int r3 = r3 / r2
            if (r0 == 0) goto L_0x001f
            goto L_0x0019
        L_0x0015:
            boolean r0 = r5 instanceof org.json.JSONObject
            if (r0 == 0) goto L_0x001f
        L_0x0019:
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            m3873((org.json.JSONObject) r5, (int) r6)
            goto L_0x007c
        L_0x001f:
            boolean r0 = r5 instanceof org.json.JSONArray
            if (r0 == 0) goto L_0x0029
            org.json.JSONArray r5 = (org.json.JSONArray) r5
            m3860((org.json.JSONArray) r5, (int) r6)
            goto L_0x007c
        L_0x0029:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L_0x007c
            int r1 = r1 + 17
            int r0 = r1 % 128
            f2873 = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0043
            java.lang.String r5 = (java.lang.String) r5
            int r0 = r5.length()
            r1 = 36
            int r1 = r1 / r2
            if (r0 <= r6) goto L_0x007b
            goto L_0x004b
        L_0x0043:
            java.lang.String r5 = (java.lang.String) r5
            int r0 = r5.length()
            if (r0 <= r6) goto L_0x007b
        L_0x004b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = r5.substring(r2, r6)
            r0.append(r5)
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r5 = (byte) r5
            int r5 = r5 + 15
            java.lang.String r6 = ""
            int r6 = android.text.TextUtils.getOffsetAfter(r6, r2)
            int r6 = r6 + 30
            long r1 = android.os.Process.getElapsedCpuTime()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 34645(0x8755, float:4.8548E-41)
            int r2 = r2 - r1
            char r1 = (char) r2
            java.lang.String r5 = m3863((int) r5, (int) r6, (char) r1)
            java.lang.String r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOOo(r0, r5)
        L_0x007b:
            return r5
        L_0x007c:
            int r5 = f2872
            int r5 = r5 + 91
            int r5 = r5 % 128
            f2873 = r5
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kc.m3871(java.lang.Object, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static <T> Map<String, T> m3868(JSONObject jSONObject, c<T> cVar) {
        f2872 = (f2873 + 91) % 128;
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        f2873 = (f2872 + 39) % 128;
        while (!(!keys.hasNext())) {
            f2872 = (f2873 + 49) % 128;
            String next = keys.next();
            hashMap.put(next, cVar.m3880(jSONObject, next));
        }
        return hashMap;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m3861(JSONArray jSONArray, int i, int i2) throws JSONException {
        String r4 = m3871(jSONArray.opt(i), i2);
        if (r4 != null) {
            int i3 = f2872 + 93;
            f2873 = i3 % 128;
            int i4 = i3 % 2;
            jSONArray.put(i, r4);
            if (i4 != 0) {
                f2872 = (f2873 + 23) % 128;
                return;
            }
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m3863(int i, int i2, char c2) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2871[i2 + i3]) ^ (((long) i3) * f2870)) ^ ((long) c2)));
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
    public static Map<String, String> m3875(JSONObject jSONObject) {
        Map<String, String> r2 = m3868(jSONObject, new c<String>() {
            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* synthetic */ Object m3877(JSONObject jSONObject, String str) {
                return jSONObject.optString(str, (String) null);
            }
        });
        int i = f2873 + 19;
        f2872 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static JSONObject m3869(int i, int i2, long j, long j2) {
        long j3 = j;
        JSONObject jSONObject = new JSONObject();
        if (j3 > -1) {
            f2873 = (f2872 + 63) % 128;
            try {
                int i3 = i;
                jSONObject.put(m3863((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), 44 - TextUtils.getCapsMode("", 0, 0), (char) (-1 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), i);
                int i4 = i2;
                jSONObject.put(m3863(1 - TextUtils.indexOf("", ""), TextUtils.indexOf("", '0') + 46, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern(), i2);
                jSONObject.put(m3863(Color.green(0) + 1, 46 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.indexOf("", '0', 0) + 32627)).intern(), j3);
                jSONObject.put(m3863(1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 47, (char) (40298 - MotionEvent.axisFromString(""))).intern(), j2);
            } catch (JSONException e) {
                n.m3958(m3863(ImageFormat.getBitsPerPixel(0) + 10, TextUtils.getTrimmedLength(""), (char) (TextUtils.indexOf("", '0', 0, 0) + 49366)).intern(), m3863(29 - TextUtils.getOffsetAfter("", 0), 48 - View.MeasureSpec.getSize(0), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 42862)).intern(), e);
            }
        } else {
            jSONObject.put(m3863((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1, 44 - ExpandableListView.getPackedPositionType(0), (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)))).intern(), -1);
            jSONObject.put(m3863(1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), KeyEvent.normalizeMetaState(0) + 45, (char) Color.red(0)).intern(), -1);
            jSONObject.put(m3863(1 - (ViewConfiguration.getFadingEdgeLength() >> 16), 46 - (ViewConfiguration.getTouchSlop() >> 8), (char) (View.resolveSizeAndState(0, 0, 0) + 32626)).intern(), -1);
            jSONObject.put(m3863(1 - Color.red(0), 48 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) (40299 - ExpandableListView.getPackedPositionType(0))).intern(), -1);
            f2872 = (f2873 + 19) % 128;
        }
        return jSONObject;
    }
}
