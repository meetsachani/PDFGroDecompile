package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.hz;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;

public final class hw {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2328 = 0;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f2329 = 1;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static char[] f2330 = {' ', 't', 'y', 'p', 'e', 'f', 'r', 'o', 'm', 'c', 'l', 'a', 's', ':', 'h', 'i', ',', 'n', 'u', 'd', 'E', 'g', 'O', 'b', 'j', 'F', '!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*'};

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char f2331 = 6;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f2332 = {248, 267, 275, 270, 268, 285, 239, 274, 279, 269, 283, 238, 280, 201, 272, 271, 286, 278, 281, 266, 273, 284, 277, 289, 236, 246, 213, 287, 227};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2333 = 169;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean f2334 = true;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean f2335 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Map<hz.a, hu> f2336 = new HashMap();

    public hw() {
        m3310((String) null, (int[]) null, 126 - TextUtils.indexOf("", '0', 0), "").intern();
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private <T> ht<T> m3301(Object obj, hu huVar) {
        f2328 = (f2329 + 47) % 128;
        try {
            ht<T> r4 = m3307(m3314(obj, huVar.m3270().get(0), (ht) null), huVar, 1);
            int i = f2329 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2328 = i % 128;
            if (i % 2 == 0) {
                return r4;
            }
            throw null;
        } catch (Exception e) {
            n.m3958(m3310((String) null, (int[]) null, TextUtils.lastIndexOf("", '0', 0) + 128, "").intern(), m3310((String) null, (int[]) null, Color.blue(0) + 127, "").intern(), e);
            return null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static List<Object> m3311(Class cls, Object obj, hp hpVar) {
        ArrayList arrayList = new ArrayList();
        try {
            f2328 = (f2329 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            for (Field field : hr.m3249().m3251().m3222(cls, hpVar)) {
                arrayList.add(field.get(obj));
            }
        } catch (Throwable unused) {
            String intern = m3310((String) null, (int[]) null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), "").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3310((String) null, (int[]) null, 126 - MotionEvent.axisFromString(""), "").intern());
            sb.append(hpVar.m3231());
            sb.append(m3319((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 44), "\u0001\u0002\u0003\u0004\u0005\u0001\u0000\u000b\b\tL", KeyEvent.normalizeMetaState(0) + 11).intern());
            sb.append(cls);
            sb.append(m3319((byte) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 72), "\u0003\u0006\u000b\u0006¼¼", Drawable.resolveOpacity(0, 0) + 6).intern());
            n.m3961(intern, sb.toString());
        }
        int i = f2328 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f2329 = i % 128;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
        return arrayList;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static <T> T m3318(Class cls, Object obj, hp hpVar, T t) {
        int i = f2328 + 67;
        f2329 = i % 128;
        if (i % 2 != 0) {
            try {
                Field r0 = hr.m3249().m3251().m3220(cls, hpVar);
                if (r0 == null) {
                    return t;
                }
                T t2 = r0.get(obj);
                int i2 = f2329 + 117;
                f2328 = i2 % 128;
                if (i2 % 2 == 0) {
                    return t2;
                }
                throw null;
            } catch (Throwable unused) {
                String intern = m3310((String) null, (int[]) null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m3310((String) null, (int[]) null, 127 - View.MeasureSpec.getSize(0), "").intern());
                sb.append(hpVar.m3231());
                sb.append(m3319((byte) (MotionEvent.axisFromString("") + 45), "\u0001\u0002\u0003\u0004\u0005\u0001\u0000\u000b\b\tL", TextUtils.indexOf("", '0', 0) + 12).intern());
                sb.append(cls);
                sb.append(m3319((byte) (((byte) KeyEvent.getModifierMetaStateMask()) + 74), "\u0003\u0006\u000b\u0006¼¼", TextUtils.indexOf("", '0') + 7).intern());
                n.m3961(intern, sb.toString());
                return null;
            }
        } else {
            hr.m3249().m3251().m3220(cls, hpVar);
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final <T> ht<T> m3322(Object obj, hy hyVar, hq hqVar, List<String> list, int i) {
        ht<T> r3 = m3324(obj, new hz.d().m3392(true).m3388(hyVar, hqVar, list, i));
        f2328 = (f2329 + 91) % 128;
        return r3;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final <T> ht<T> m3324(Object obj, hz hzVar) {
        long currentTimeMillis = System.currentTimeMillis();
        hz.a r2 = hzVar.m3351((Class) obj.getClass());
        hu huVar = this.f2336.get(r2);
        if (huVar != null) {
            f2329 = (f2328 + 17) % 128;
            ht<T> r3 = m3301(obj, huVar);
            if (r3 == null || !m3305(hzVar.m3348(), (ht) r3)) {
                String intern = m3310((String) null, (int[]) null, 127 - TextUtils.getTrimmedLength(""), "").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(obj);
                sb.append(m3319((byte) (TextUtils.getCapsMode("", 0, 0) + 4), "\f\u0001\u0005\t\u0002\r\u0002\u0006\u0010\rw", 11 - View.MeasureSpec.getSize(0)).intern());
                n.m3961(intern, sb.toString());
                this.f2336.remove(r2);
                f2328 = (f2329 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m3310((String) null, (int[]) null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, "").intern());
                sb2.append(System.currentTimeMillis() - currentTimeMillis);
                m3316((ht) r3, obj, C5436HISPj7KHQ7.OooOOOo(sb2, m3319((byte) (80 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))), "\u0006\u000e", Color.argb(0, 0, 0, 0) + 2)));
                return r3;
            }
        }
        ia iaVar = new ia(hzVar);
        ht<T> r15 = m3302(obj, iaVar, 0, (ht) null);
        if (r15 != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m3310((String) null, (int[]) null, MotionEvent.axisFromString("") + 128, "").intern());
            sb3.append(System.currentTimeMillis() - currentTimeMillis);
            sb3.append(m3319((byte) (9 - TextUtils.getOffsetBefore("", 0)), "\u0006\u000e\f\u0004", TextUtils.lastIndexOf("", '0', 0) + 5).intern());
            sb3.append(iaVar.m3399().size());
            m3316((ht) r15, obj, C5436HISPj7KHQ7.OooOOOo(sb3, m3310((String) null, (int[]) null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, "")));
            this.f2336.put(r2, iaVar.m3401());
            return r15;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(m3319((byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 15), "\r\u000b\u0002\u0001\u0001\u000b\u0017\f\u0012\u0001\u0010\f/", 12 - Process.getGidForName("")).intern());
        sb4.append(System.currentTimeMillis() - currentTimeMillis);
        sb4.append(m3319((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 9), "\u0006\u000e\f\u0004", 4 - View.MeasureSpec.getSize(0)).intern());
        sb4.append(iaVar.m3399().size());
        m3316((ht) null, obj, C5436HISPj7KHQ7.OooOOOo(sb4, m3310((String) null, (int[]) null, 127 - View.MeasureSpec.makeMeasureSpec(0, 0), "")));
        return null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static <T> ht<T> m3314(Object obj, List<Field> list, ht<T> htVar) throws IllegalAccessException {
        Object obj2;
        Iterator<Field> it2 = list.iterator();
        while (!(!it2.hasNext())) {
            f2329 = (f2328 + 17) % 128;
            Field next = it2.next();
            if (WeakReference.class.isAssignableFrom(next.getType())) {
                f2328 = (f2329 + 71) % 128;
                obj2 = ((WeakReference) next.get(obj)).get();
            } else {
                obj2 = next.get(obj);
            }
            htVar = m3303(next, obj, (ht) htVar);
            obj = obj2;
        }
        return htVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private <T> ht<T> m3302(Object obj, ia<T> iaVar, int i, ht htVar) {
        Field[] fieldArr;
        if (i != iaVar.m3396().m3349()) {
            int i2 = f2329 + 77;
            f2328 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            } else if (obj != null && !iaVar.m3399().contains(obj) && (i <= 0 || !(obj instanceof Activity))) {
                iaVar.m3399().add(obj);
                try {
                    if (iaVar.m3396().m3354() != null) {
                        fieldArr = iaVar.m3396().m3354().m3248(obj);
                        f2329 = (f2328 + 13) % 128;
                    } else {
                        fieldArr = m3320((Class) obj.getClass(), iaVar.m3396().m3347(i));
                    }
                    hu r3 = iaVar.m3401();
                    f2328 = (f2329 + 119) % 128;
                    for (Field field : fieldArr) {
                        field.setAccessible(true);
                        r3.m3272(field);
                        ht<T> r7 = m3308(m3303(field, obj, htVar), (ia) iaVar, i);
                        if (r7 != null) {
                            f2329 = (f2328 + 21) % 128;
                            if (!iaVar.m3402()) {
                                return r7;
                            }
                        }
                        r3.m3273(field);
                    }
                } catch (Throwable th) {
                    n.m3958(m3310((String) null, (int[]) null, 127 - View.MeasureSpec.makeMeasureSpec(0, 0), "").intern(), m3319((byte) (23 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), "\u0012\b\u0007\b\f\u0006\u0016\u0003\u0010\f\u0012\u0003\u0017\u0012\u001c\u0000\u0007\u0003\u001b\r\n\u0010z", Gravity.getAbsoluteGravity(0, 0) + 25).intern(), th);
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final List<ht> m3327(Object obj, hz hzVar) {
        ia iaVar = new ia(hzVar);
        iaVar.m3398();
        m3302(obj, iaVar, 0, (ht) null);
        ArrayList arrayList = new ArrayList(iaVar.m3395());
        int i = f2328 + 17;
        f2329 = i % 128;
        if (i % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private <T> ht<T> m3307(ht htVar, hu huVar, int i) {
        if (i >= huVar.m3270().size()) {
            return htVar;
        }
        List list = huVar.m3270().get(i);
        Object r1 = htVar.m3267();
        List r2 = m3315(r1);
        if (r2 == null) {
            String intern = m3310((String) null, (int[]) null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 127, "").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3310((String) null, (int[]) null, (KeyEvent.getMaxKeyCode() >> 16) + 127, "").intern());
            sb.append(r1.getClass());
            n.m3961(intern, sb.toString());
            return null;
        }
        f2329 = (f2328 + 37) % 128;
        for (Object next : r2) {
            f2328 = (f2329 + 55) % 128;
            try {
                ht r5 = m3314(next, (List<Field>) list, m3313(r1, next, htVar));
                if (r5 != null) {
                    return m3307(r5, huVar, i + 1);
                }
            } catch (Exception unused) {
            }
        }
        int i2 = f2329 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2328 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static <T> ht<T> m3313(Object obj, Object obj2, ht htVar) {
        f2328 = (f2329 + 53) % 128;
        if (obj instanceof Collection) {
            hx hxVar = new hx((Collection) obj, obj2, htVar);
            f2329 = (f2328 + 105) % 128;
            return hxVar;
        } else if (!(obj instanceof Map)) {
            return null;
        } else {
            hx hxVar2 = new hx((Map) obj, obj2, htVar);
            f2329 = (f2328 + 23) % 128;
            return hxVar2;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Field[] m3320(Class cls, int i) {
        Field[] declaredFields = cls.getDeclaredFields();
        f2328 = (f2329 + 77) % 128;
        int i2 = 0;
        while (cls != null) {
            int i3 = (f2328 + 55) % 128;
            f2329 = i3;
            if (i2 == i) {
                break;
            }
            int i4 = i3 + 27;
            f2328 = i4 % 128;
            if (i4 % 2 != 0) {
                cls = cls.getSuperclass();
                int i5 = 61 / 0;
                if (cls == null) {
                    i2++;
                }
            } else {
                cls = cls.getSuperclass();
                if (cls == null) {
                    i2++;
                }
            }
            declaredFields = jz.m3837(declaredFields, cls.getDeclaredFields());
            i2++;
        }
        return declaredFields;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m3323(Class cls, String str) {
        int i = f2329 + 5;
        f2328 = i % 128;
        if (i % 2 == 0) {
            String r3 = m3309((Object) null, cls, str);
            int i2 = f2328 + 107;
            f2329 = i2 % 128;
            if (i2 % 2 != 0) {
                return r3;
            }
            throw null;
        }
        m3309((Object) null, cls, str);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m3326(Object obj, String str) {
        int i = f2328 + 33;
        f2329 = i % 128;
        if (i % 2 != 0) {
            return m3309(obj, (Class) obj.getClass(), str);
        }
        String r3 = m3309(obj, (Class) obj.getClass(), str);
        int i2 = 40 / 0;
        return r3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3319(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f2330     // Catch:{ all -> 0x001e }
            char r2 = f2331     // Catch:{ all -> 0x001e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hw.m3319(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ht m3308(ht htVar, ia iaVar, int i) {
        Object r0 = htVar.m3267();
        ht htVar2 = null;
        if (!iaVar.m3399().contains(r0)) {
            int i2 = f2329 + 71;
            f2328 = i2 % 128;
            if (i2 % 2 != 0) {
                iaVar.m3394().contains(r0);
                throw null;
            } else if (!iaVar.m3394().contains(r0)) {
                if (!iaVar.m3396().m3355(i) || !m3305(iaVar.m3396().m3348(), htVar)) {
                    if (r0 instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) r0;
                        if (weakReference.get() != null) {
                            f2328 = (f2329 + 71) % 128;
                            if (iaVar.m3396().m3357(i) && m3306(weakReference.get(), iaVar.m3396().m3356())) {
                                return m3302(weakReference.get(), iaVar, i + 1, htVar);
                            }
                        }
                    }
                    if (m3306(r0, iaVar.m3396().m3356())) {
                        return m3302(r0, iaVar, i + 1, htVar);
                    }
                    if (iaVar.m3396().m3352()) {
                        f2329 = (f2328 + 59) % 128;
                        if (r0 != null) {
                            iaVar.m3399().add(r0);
                        }
                    }
                    List<Object> r1 = m3312(r0, iaVar.m3396(), i);
                    hu r3 = iaVar.m3401();
                    if (r1 == null) {
                        return null;
                    }
                    for (Object r2 : r1) {
                        ht r22 = m3313(r0, r2, htVar);
                        r3.m3271();
                        htVar2 = m3308(r22, iaVar, i);
                        if (htVar2 != null) {
                            int i3 = f2328 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                            f2329 = i3 % 128;
                            if (i3 % 2 == 0) {
                                int i4 = 81 / 0;
                                if (!iaVar.m3402()) {
                                }
                            } else if (!iaVar.m3402()) {
                            }
                            return htVar2;
                        }
                        r3.m3269();
                    }
                    return htVar2;
                }
                int i5 = f2329 + 15;
                f2328 = i5 % 128;
                if (i5 % 2 == 0) {
                    if (iaVar.m3402()) {
                        int i6 = f2329 + 33;
                        f2328 = i6 % 128;
                        if (i6 % 2 == 0) {
                            iaVar.m3397(htVar);
                            iaVar.m3400(r0);
                        } else {
                            iaVar.m3397(htVar);
                            iaVar.m3400(r0);
                            throw null;
                        }
                    }
                    return htVar;
                }
                iaVar.m3402();
                throw null;
            }
        }
        return null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean m3305(hy hyVar, ht htVar) {
        boolean z;
        int i = f2329 + 9;
        f2328 = i % 128;
        if (i % 2 != 0) {
            try {
                z = hyVar.m3342(htVar);
                int i2 = 4 / 0;
            } catch (Exception unused) {
                return false;
            }
        } else {
            z = hyVar.m3342(htVar);
        }
        f2329 = (f2328 + 59) % 128;
        return z;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean m3306(Object obj, List<String> list) {
        int i = (f2329 + 3) % 128;
        f2328 = i;
        if (obj == null) {
            return false;
        }
        int i2 = i + 59;
        f2329 = i2 % 128;
        if (i2 % 2 != 0) {
            return jz.m3820((Class) obj.getClass(), list);
        }
        jz.m3820((Class) obj.getClass(), list);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final List<String> m3325(Object obj, List<String> list, int i) {
        ia iaVar = new ia(new hz.d().m3385(true).m3387(true).m3381(-1).m3393(new hy() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final boolean m3328(ht htVar) {
                return htVar.m3267() instanceof String;
            }
        }, list, i));
        iaVar.m3398();
        m3302(obj, iaVar, 0, (ht) null);
        ArrayList arrayList = new ArrayList(iaVar.m3394());
        int i2 = f2329 + 93;
        f2328 = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static List m3304(Object obj, boolean z, boolean z2) {
        int i = f2329;
        f2328 = (i + 107) % 128;
        if (obj instanceof Collection) {
            f2328 = (i + 17) % 128;
            if (z) {
                ArrayList arrayList = new ArrayList((Collection) obj);
                f2328 = (f2329 + 111) % 128;
                return arrayList;
            }
        }
        if (!(obj instanceof Map) || !z2) {
            return null;
        }
        Map map = (Map) obj;
        ArrayList arrayList2 = new ArrayList(map.values());
        arrayList2.addAll(map.keySet());
        return arrayList2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static List m3315(Object obj) {
        f2328 = (f2329 + 33) % 128;
        List r1 = m3304(obj, true, true);
        f2328 = (f2329 + 73) % 128;
        return r1;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static <T> ht<T> m3303(Field field, Object obj, ht htVar) {
        hx hxVar = new hx(field, obj, htVar);
        int i = f2329 + 1;
        f2328 = i % 128;
        if (i % 2 == 0) {
            return hxVar;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static Field[] m3317(Class cls) {
        ArrayList arrayList = new ArrayList();
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (i < length) {
            f2329 = (f2328 + 93) % 128;
            Field field = declaredFields[i];
            if (field.getType().equals(String.class)) {
                int i2 = f2329 + 91;
                f2328 = i2 % 128;
                if (i2 % 2 == 0) {
                    arrayList.add(field);
                    f2329 = (f2328 + 1) % 128;
                } else {
                    arrayList.add(field);
                    throw null;
                }
            }
            i++;
            f2328 = (f2329 + 23) % 128;
        }
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3321(Object obj, JSONArray jSONArray) {
        if (jSONArray != null) {
            f2328 = (f2329 + 23) % 128;
            int i = 0;
            while (i < jSONArray.length()) {
                int i2 = f2329 + 119;
                f2328 = i2 % 128;
                if (i2 % 2 == 0) {
                    String r2 = m3326(obj, jSONArray.optString(i));
                    if (r2 != null) {
                        int i3 = f2328 + 47;
                        f2329 = i3 % 128;
                        if (i3 % 2 != 0) {
                            return r2;
                        }
                        throw null;
                    }
                    i++;
                } else {
                    m3326(obj, jSONArray.optString(i));
                    throw null;
                }
            }
        }
        return null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3316(ht htVar, Object obj, String str) {
        int i = f2329 + 53;
        f2328 = i % 128;
        if (i % 2 != 0) {
            throw null;
        } else if (htVar != null) {
            String intern = m3310((String) null, (int[]) null, (Process.myPid() >> 22) + 127, "").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            sb.append(m3310((String) null, (int[]) null, (Process.myTid() >> 22) + 127, "").intern());
            sb.append(str);
            sb.append(m3310((String) null, (int[]) null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "").intern());
            sb.append(htVar.m3267());
            n.m3952(intern, sb.toString());
            int i2 = f2328 + 13;
            f2329 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 13 / 0;
            }
        } else {
            String intern2 = m3310((String) null, (int[]) null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(obj);
            sb2.append(m3310((String) null, (int[]) null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "").intern());
            sb2.append(str);
            n.m3952(intern2, sb2.toString());
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static List m3312(Object obj, hz hzVar, int i) {
        int i2 = f2328 + 9;
        f2329 = i2 % 128;
        if (i2 % 2 != 0) {
            return m3304(obj, hzVar.m3350(i), hzVar.m3353(i));
        }
        m3304(obj, hzVar.m3350(i), hzVar.m3353(i));
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String m3309(Object obj, Class cls, String str) {
        while (cls != null) {
            f2329 = (f2328 + 99) % 128;
            if (cls.equals(Object.class)) {
                return null;
            }
            for (Field field : m3317(cls)) {
                field.setAccessible(true);
                try {
                    String str2 = (String) field.get(obj);
                    if (str2 != null) {
                        f2328 = (f2329 + 21) % 128;
                        if (Pattern.compile(str).matcher(str2).matches()) {
                            int i = f2329 + 85;
                            f2328 = i % 128;
                            if (i % 2 != 0) {
                                int i2 = 53 / 0;
                            }
                            return str2;
                        }
                    }
                    f2329 = (f2328 + 97) % 128;
                } catch (Exception unused) {
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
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
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3310(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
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
            char[] r1 = f2332     // Catch:{ all -> 0x0042 }
            int r2 = f2333     // Catch:{ all -> 0x0042 }
            boolean r3 = f2335     // Catch:{ all -> 0x0042 }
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
            boolean r8 = f2334     // Catch:{ all -> 0x0042 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hw.m3310(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }
}
