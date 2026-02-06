package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class jz {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2844 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f2845;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2846;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static Map<e, Method> f2847 = new ConcurrentHashMap();

    public static class e {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f2848 = 0;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static int f2849 = 1;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static char[] f2850 = {25073, 41935, 58852, 10134, 27019, 43958, 60796, 12099, 29034, 45843, 62734, 14119, 30912, 47819, 64743, 16024, 16551, 'm', 49753, 33870, 17960, 2109, 51725, 36080, 20185, 4316, 53927, 38063, 22145, 6453, ',', 49718, 33857, 17935, 2109, 51738, 36076, 20213, 4308, 53896, 38077, 22175, 6509, 56099, 40211, 19361, 35259, 53196, 3470, 17319, 33156, 51018, 1403, 23388, 39224, 57122, 7450, 21238, 37038};

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static long f2851 = -233828083858685418L;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private Class f2852;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private List<Class> f2853;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private String f2854;

        public e(Object obj, String str, List<Class> list) {
            if (obj instanceof Class) {
                this.f2852 = (Class) obj;
            } else {
                this.f2852 = obj.getClass();
            }
            this.f2854 = str;
            this.f2853 = list;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static String m3838(int i, int i2, char c) {
            String str;
            synchronized (a.f90) {
                try {
                    char[] cArr = new char[i];
                    a.f91 = 0;
                    while (true) {
                        int i3 = a.f91;
                        if (i3 < i) {
                            cArr[i3] = (char) ((int) ((((long) f2850[i2 + i3]) ^ (((long) i3) * f2851)) ^ ((long) c)));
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

        public final boolean equals(Object obj) {
            if (this == obj) {
                int i = f2849 + 61;
                f2848 = i % 128;
                return i % 2 == 0;
            }
            if (obj != null) {
                int i2 = f2848 + 103;
                f2849 = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                } else if (e.class == obj.getClass()) {
                    e eVar = (e) obj;
                    if (!this.f2852.equals(eVar.f2852)) {
                        return false;
                    }
                    if (!this.f2854.equals(eVar.f2854)) {
                        f2849 = (f2848 + 113) % 128;
                        return false;
                    }
                    boolean equals = this.f2853.equals(eVar.f2853);
                    int i3 = f2849 + 71;
                    f2848 = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 53 / 0;
                    }
                    return equals;
                }
            }
            return false;
        }

        public final int hashCode() {
            f2848 = (f2849 + 115) % 128;
            int hashCode = this.f2854.hashCode();
            int hashCode2 = this.f2853.hashCode() + ((hashCode + (this.f2852.hashCode() * 31)) * 31);
            f2848 = (f2849 + 41) % 128;
            return hashCode2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(m3838('A' - AndroidCharacter.getMirror('0'), TextUtils.indexOf("", "", 0, 0), (char) (25020 - KeyEvent.keyCodeFromString(""))).intern());
            sb.append(m3838((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 12, 17 - Color.blue(0), (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern());
            sb.append(this.f2852);
            sb.append(m3838(15 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 30 - KeyEvent.getDeadChar(0, 0), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern());
            sb.append(this.f2854);
            sb.append('\'');
            sb.append(m3838(14 - View.combineMeasuredStates(0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 46, (char) (Color.argb(0, 0, 0, 0) + 19341)).intern());
            sb.append(this.f2853);
            sb.append('}');
            String obj = sb.toString();
            int i = f2849 + 19;
            f2848 = i % 128;
            if (i % 2 == 0) {
                return obj;
            }
            throw null;
        }
    }

    static {
        m3832();
        int i = f2844 + 41;
        f2846 = i % 128;
        if (i % 2 != 0) {
            int i2 = 83 / 0;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean m3821(Constructor constructor, List<Object> list) {
        int i = f2846 + 41;
        f2844 = i % 128;
        int i2 = i % 2;
        Class[] parameterTypes = constructor.getParameterTypes();
        if (i2 != 0) {
            return m3830(parameterTypes, list);
        }
        m3830(parameterTypes, list);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static Object m3823(Class cls, List<Object> list) throws Exception {
        f2846 = (f2844 + 11) % 128;
        Object newInstance = m3827(cls, list).newInstance(list.toArray());
        int i = f2846 + 37;
        f2844 = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
        return newInstance;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static Class m3826(String str, boolean z) {
        f2844 = (f2846 + 33) % 128;
        try {
            return Class.forName(str);
        } catch (Throwable th) {
            if (z) {
                String intern = m3819("꓂⸘璙넩ﾠЮ䊸轇헑ባ壹⏷桡", 17782 - ExpandableListView.getPackedPositionChild(0)).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m3819("ꓓ硹᷻ㅬ훷", Color.red(0) + 56453).intern());
                sb.append(str);
                sb.append(m3819("꒰夛張嵋匤冏垡喦䯖䧹", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 64997).intern());
                cq.m2437(intern, sb.toString(), th);
            }
            f2844 = (f2846 + 93) % 128;
            return null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3832() {
        f2845 = 3592604619336492176L;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static List<Class> m3836(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            f2844 = (f2846 + 5) % 128;
            if (next != null) {
                int i = f2846 + 27;
                f2844 = i % 128;
                if (i % 2 != 0) {
                    arrayList.add(next.getClass());
                } else {
                    arrayList.add(next.getClass());
                    throw null;
                }
            } else {
                arrayList.add(Object.class);
                f2846 = (f2844 + 65) % 128;
            }
        }
        return arrayList;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Method[] m3822(Method[] methodArr, Method[] methodArr2) {
        int i = f2846 + 35;
        f2844 = i % 128;
        if (i % 2 == 0) {
            int length = methodArr.length;
            int length2 = methodArr2.length;
            Method[] methodArr3 = new Method[(length - length2)];
            System.arraycopy(methodArr, 1, methodArr3, 0, length);
            System.arraycopy(methodArr2, 0, methodArr3, length, length2);
            return methodArr3;
        }
        int length3 = methodArr.length;
        int length4 = methodArr2.length;
        Method[] methodArr4 = new Method[(length3 + length4)];
        System.arraycopy(methodArr, 0, methodArr4, 0, length3);
        System.arraycopy(methodArr2, 0, methodArr4, length3, length4);
        return methodArr4;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static Method m3824(Object obj, String str, List<Class> list) {
        try {
            Class[] r8 = m3825(list);
            if (!(obj instanceof Class)) {
                return obj.getClass().getMethod(str, r8);
            }
            f2846 = (f2844 + 23) % 128;
            try {
                Method method = ((Class) obj).getMethod(str, r8);
                int i = f2844 + 29;
                f2846 = i % 128;
                if (i % 2 == 0) {
                    return method;
                }
                throw null;
            } catch (NoSuchMethodException unused) {
                return Class.class.getMethod(str, r8);
            }
        } catch (NoSuchMethodException e2) {
            String intern = m3819("꓂⸘璙넩ﾠЮ䊸轇헑ባ壹⏷桡", Color.argb(0, 0, 0, 0) + 17783).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3819("ꓞ㞞硲", TextUtils.lastIndexOf("", '0', 0, 0) + 18840).intern());
            sb.append(str);
            sb.append(m3819("꒷欹㯯쩮髀꥕秉ࡋ?뾥丆Ẓⴁ﷎跱屯泻㌒", 53130 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
            sb.append(obj);
            cq.m2437(intern, sb.toString(), e2);
            return null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static Object m3831(Class cls, List<Object> list, Class... clsArr) throws Exception {
        int i = f2846 + 85;
        f2844 = i % 128;
        int i2 = i % 2;
        Constructor constructor = cls.getConstructor(clsArr);
        Object[] array = list.toArray();
        if (i2 != 0) {
            return constructor.newInstance(array);
        }
        Object newInstance = constructor.newInstance(array);
        int i3 = 53 / 0;
        return newInstance;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean m3833(Method method, List<Object> list) {
        int i = f2846 + 11;
        f2844 = i % 128;
        int i2 = i % 2;
        Class[] parameterTypes = method.getParameterTypes();
        if (i2 != 0) {
            return m3830(parameterTypes, list);
        }
        m3830(parameterTypes, list);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static Constructor m3827(Class cls, List<Object> list) {
        Constructor[] constructors;
        int length;
        int i = f2846 + 89;
        f2844 = i % 128;
        if (i % 2 == 0) {
            constructors = cls.getConstructors();
            length = constructors.length;
        } else {
            constructors = cls.getConstructors();
            length = constructors.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            Constructor constructor = constructors[i2];
            if (constructor.getParameterTypes().length == list.size()) {
                int i3 = f2846 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                f2844 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 39 / 0;
                    if (m3821(constructor, list)) {
                    }
                } else if (m3821(constructor, list)) {
                }
                return constructor;
            }
        }
        f2846 = (f2844 + 3) % 128;
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Method m3835(Object obj, String str, List<Object> list) {
        f2844 = (f2846 + 79) % 128;
        Method r1 = m3834(obj.getClass(), str, list, false);
        int i = f2844 + 95;
        f2846 = i % 128;
        if (i % 2 == 0) {
            return r1;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Class[] m3825(List<Class> list) {
        f2846 = (f2844 + 63) % 128;
        Class[] clsArr = new Class[list.size()];
        f2846 = (f2844 + 17) % 128;
        int i = 0;
        while (i < list.size()) {
            int i2 = f2846 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2844 = i2 % 128;
            if (i2 % 2 == 0) {
                clsArr[i] = list.get(i);
                i += 61;
            } else {
                clsArr[i] = list.get(i);
                i++;
            }
        }
        return clsArr;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Method m3834(Class cls, String str, List<Object> list, boolean z) {
        f2846 = (f2844 + 87) % 128;
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str) && method.getParameterTypes().length == list.size()) {
                f2846 = (f2844 + 69) % 128;
                if (Modifier.isStatic(method.getModifiers()) == z && m3833(method, list)) {
                    return method;
                }
            }
        }
        int i = f2844 + 105;
        f2846 = i % 128;
        if (i % 2 != 0) {
            int i2 = 22 / 0;
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0080, code lost:
        if (r5.getPackage() != null) goto L_0x0082;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean m3820(java.lang.Class r5, java.util.List<java.lang.String> r6) {
        /*
            r0 = 0
            if (r5 == 0) goto L_0x0099
            r1 = 1
            if (r6 == 0) goto L_0x0098
            boolean r2 = r6.isEmpty()
            if (r2 == r1) goto L_0x0098
            java.util.Iterator r6 = r6.iterator()
        L_0x0010:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L_0x0051
            int r2 = f2844
            int r2 = r2 + 83
            int r2 = r2 % 128
            f2846 = r2
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = ""
            boolean r4 = r2.equals(r3)
            if (r4 == 0) goto L_0x0040
            java.lang.Package r4 = r5.getPackage()
            if (r4 == 0) goto L_0x0050
            java.lang.Package r4 = r5.getPackage()
            java.lang.String r4 = r4.getName()
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L_0x0050
        L_0x0040:
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0010
            java.lang.String r3 = r5.getName()
            boolean r2 = r3.startsWith(r2)
            if (r2 == 0) goto L_0x0010
        L_0x0050:
            return r1
        L_0x0051:
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.jz> r6 = com.ironsource.adqualitysdk.sdk.i.jz.class
            java.lang.String r2 = r6.getName()
            int r3 = android.graphics.Color.green(r0)
            int r3 = r3 + 5591
            java.lang.String r4 = "ꓳ넨轓집⟵㰟ਜ਼恰纃哟ꋧ뼞镼濾힦ⷻ㨄ူ湚䒞劸"
            java.lang.String r3 = m3819((java.lang.String) r4, (int) r3)
            java.lang.String r3 = r3.intern()
            boolean r2 = r2.startsWith(r3)
            r2 = r2 ^ r1
            if (r2 == 0) goto L_0x0099
            java.lang.Package r2 = r6.getPackage()
            if (r2 != 0) goto L_0x0082
            int r2 = f2846
            int r2 = r2 + 67
            int r2 = r2 % 128
            f2844 = r2
            java.lang.Package r2 = r5.getPackage()
            if (r2 == 0) goto L_0x0096
        L_0x0082:
            java.lang.Package r2 = r6.getPackage()
            if (r2 == 0) goto L_0x0097
            java.lang.Package r6 = r6.getPackage()
            java.lang.Package r5 = r5.getPackage()
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x0097
        L_0x0096:
            return r1
        L_0x0097:
            return r0
        L_0x0098:
            return r1
        L_0x0099:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jz.m3820(java.lang.Class, java.util.List):boolean");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static Method m3828(Object obj, String str, List<Object> list) {
        Method method;
        e eVar = new e(obj, str, m3836(list));
        Method method2 = f2847.get(eVar);
        if (method2 != null) {
            if (m3830(method2.getParameterTypes(), list)) {
                int i = f2844 + 17;
                f2846 = i % 128;
                if (i % 2 == 0) {
                    return method2;
                }
                throw null;
            }
            String intern = m3819("꓂⸘璙넩ﾠЮ䊸轇헑ባ壹⏷桡", 17783 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3819("ꓕ錑쬄̦笮댏⍐᭼卯讇쎏㮓珧ꮹ?Ꮫ䯣菽社㈒樗ꈱ騰퉄ਗ਼䈑", AndroidCharacter.getMirror('0') + 14275).intern());
            sb.append(eVar);
            cq.m2437(intern, sb.toString(), (Throwable) null);
        }
        if (obj instanceof Class) {
            method = m3834((Class) obj, str, list, true);
            if (method == null) {
                method = m3835(Class.class, str, list);
                f2844 = (f2846 + 5) % 128;
            }
        } else {
            method = m3835(obj, str, list);
        }
        if (method != null) {
            f2847.put(eVar, method);
        }
        return method;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Field[] m3837(Field[] fieldArr, Field[] fieldArr2) {
        int i = f2844 + 61;
        f2846 = i % 128;
        if (i % 2 != 0) {
            int length = fieldArr.length;
            int length2 = fieldArr2.length;
            Field[] fieldArr3 = new Field[(length * length2)];
            System.arraycopy(fieldArr, 1, fieldArr3, 0, length);
            System.arraycopy(fieldArr2, 1, fieldArr3, length, length2);
            return fieldArr3;
        }
        int length3 = fieldArr.length;
        int length4 = fieldArr2.length;
        Field[] fieldArr4 = new Field[(length3 + length4)];
        System.arraycopy(fieldArr, 0, fieldArr4, 0, length3);
        System.arraycopy(fieldArr2, 0, fieldArr4, length3, length4);
        return fieldArr4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3819(java.lang.String r6, int r7) {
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
            long r4 = f2845     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jz.m3819(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean m3830(Class[] clsArr, List<Object> list) {
        f2844 = (f2846 + 87) % 128;
        for (int i = 0; i < clsArr.length; i++) {
            f2844 = (f2846 + 55) % 128;
            Object obj = list.get(i);
            if ((obj == null && !Object.class.isAssignableFrom(clsArr[i])) || (obj != null && (!m3829(clsArr[i], obj)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003a, code lost:
        if (r10.isAssignableFrom(r5) == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ac, code lost:
        if (r10.isAssignableFrom(r1) == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c4, code lost:
        if (r10.isAssignableFrom(r8) == false) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00d8, code lost:
        if (r10.isAssignableFrom(r7) == false) goto L_0x00da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ec, code lost:
        if (r10.isAssignableFrom(r6) == false) goto L_0x00ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if (r10.isAssignableFrom(r5) == false) goto L_0x003c;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean m3829(java.lang.Class r9, java.lang.Object r10) {
        /*
            java.lang.Class r10 = r10.getClass()
            java.lang.Class r0 = java.lang.Byte.TYPE
            boolean r0 = r9.isAssignableFrom(r0)
            java.lang.Class<java.lang.Byte> r1 = java.lang.Byte.class
            r2 = 1
            if (r0 == 0) goto L_0x0015
            boolean r0 = r10.isAssignableFrom(r1)
            if (r0 != 0) goto L_0x0176
        L_0x0015:
            java.lang.Class r0 = java.lang.Short.TYPE
            boolean r3 = r9.isAssignableFrom(r0)
            r4 = 0
            java.lang.Class<java.lang.Short> r5 = java.lang.Short.class
            if (r3 == 0) goto L_0x003c
            int r3 = f2846
            int r3 = r3 + 97
            int r6 = r3 % 128
            f2844 = r6
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x0036
            boolean r3 = r10.isAssignableFrom(r5)
            r6 = 57
            int r6 = r6 / r4
            if (r3 != 0) goto L_0x0176
            goto L_0x003c
        L_0x0036:
            boolean r3 = r10.isAssignableFrom(r5)
            if (r3 != 0) goto L_0x0176
        L_0x003c:
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0048
            boolean r0 = r10.isAssignableFrom(r1)
            if (r0 != 0) goto L_0x0176
        L_0x0048:
            java.lang.Class r0 = java.lang.Integer.TYPE
            boolean r3 = r9.isAssignableFrom(r0)
            r3 = r3 ^ r2
            java.lang.Class<java.lang.Integer> r6 = java.lang.Integer.class
            if (r3 == 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            boolean r3 = r10.isAssignableFrom(r6)
            if (r3 != 0) goto L_0x0176
        L_0x005a:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x0066
            boolean r3 = r10.isAssignableFrom(r5)
            if (r3 != 0) goto L_0x0176
        L_0x0066:
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0072
            boolean r0 = r10.isAssignableFrom(r1)
            if (r0 != 0) goto L_0x0176
        L_0x0072:
            java.lang.Class r0 = java.lang.Long.TYPE
            boolean r3 = r9.isAssignableFrom(r0)
            java.lang.Class<java.lang.Long> r7 = java.lang.Long.class
            if (r3 == 0) goto L_0x0082
            boolean r3 = r10.isAssignableFrom(r7)
            if (r3 != 0) goto L_0x0176
        L_0x0082:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x008e
            boolean r3 = r10.isAssignableFrom(r6)
            if (r3 != 0) goto L_0x0176
        L_0x008e:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x009a
            boolean r3 = r10.isAssignableFrom(r5)
            if (r3 != 0) goto L_0x0176
        L_0x009a:
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x00ae
            int r0 = f2846
            int r0 = r0 + 93
            int r0 = r0 % 128
            f2844 = r0
            boolean r0 = r10.isAssignableFrom(r1)
            if (r0 != 0) goto L_0x0176
        L_0x00ae:
            java.lang.Class r0 = java.lang.Float.TYPE
            boolean r3 = r9.isAssignableFrom(r0)
            java.lang.Class<java.lang.Float> r8 = java.lang.Float.class
            if (r3 == 0) goto L_0x00c6
            int r3 = f2846
            int r3 = r3 + 45
            int r3 = r3 % 128
            f2844 = r3
            boolean r3 = r10.isAssignableFrom(r8)
            if (r3 != 0) goto L_0x0176
        L_0x00c6:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x00da
            int r3 = f2844
            int r3 = r3 + 57
            int r3 = r3 % 128
            f2846 = r3
            boolean r3 = r10.isAssignableFrom(r7)
            if (r3 != 0) goto L_0x0176
        L_0x00da:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x00ee
            int r3 = f2844
            int r3 = r3 + 117
            int r3 = r3 % 128
            f2846 = r3
            boolean r3 = r10.isAssignableFrom(r6)
            if (r3 != 0) goto L_0x0176
        L_0x00ee:
            boolean r3 = r9.isAssignableFrom(r0)
            r3 = r3 ^ r2
            if (r3 == r2) goto L_0x00fc
            boolean r3 = r10.isAssignableFrom(r5)
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x0176
        L_0x00fc:
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0108
            boolean r0 = r10.isAssignableFrom(r1)
            if (r0 != 0) goto L_0x0176
        L_0x0108:
            java.lang.Class r0 = java.lang.Double.TYPE
            boolean r3 = r9.isAssignableFrom(r0)
            r3 = r3 ^ r2
            if (r3 == r2) goto L_0x0119
            java.lang.Class<java.lang.Double> r3 = java.lang.Double.class
            boolean r3 = r10.isAssignableFrom(r3)
            if (r3 != 0) goto L_0x0176
        L_0x0119:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x0125
            boolean r3 = r10.isAssignableFrom(r8)
            if (r3 != 0) goto L_0x0176
        L_0x0125:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x0131
            boolean r3 = r10.isAssignableFrom(r7)
            if (r3 != 0) goto L_0x0176
        L_0x0131:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x013d
            boolean r3 = r10.isAssignableFrom(r6)
            if (r3 != 0) goto L_0x0176
        L_0x013d:
            boolean r3 = r9.isAssignableFrom(r0)
            if (r3 == 0) goto L_0x0149
            boolean r3 = r10.isAssignableFrom(r5)
            if (r3 != 0) goto L_0x0176
        L_0x0149:
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0155
            boolean r0 = r10.isAssignableFrom(r1)
            if (r0 != 0) goto L_0x0176
        L_0x0155:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0166
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            boolean r0 = r10.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x0166
            goto L_0x0176
        L_0x0166:
            boolean r9 = r9.isAssignableFrom(r10)
            if (r9 == 0) goto L_0x0175
            int r9 = f2844
            int r9 = r9 + 107
            int r9 = r9 % 128
            f2846 = r9
            return r2
        L_0x0175:
            return r4
        L_0x0176:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jz.m3829(java.lang.Class, java.lang.Object):boolean");
    }
}
