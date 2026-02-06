package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

public final class ka {

    public static class d implements InvocationHandler {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static int f2861 = 1;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f2862;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static char[] f2863;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private Object f2864;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private e f2865;

        static {
            char[] cArr = new char[Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE];
            // fill-array-data instruction
            cArr[0] = 281;
            cArr[1] = 278;
            cArr[2] = 289;
            cArr[3] = 258;
            cArr[4] = 294;
            cArr[5] = 293;
            cArr[6] = 284;
            cArr[7] = 287;
            cArr[8] = 253;
            cArr[9] = 288;
            cArr[10] = 61;
            cArr[11] = 157;
            cArr[12] = 196;
            cArr[13] = 198;
            cArr[14] = 201;
            cArr[15] = 199;
            cArr[16] = 196;
            cArr[17] = 161;
            cArr[18] = 167;
            cArr[19] = 209;
            cArr[20] = 201;
            cArr[21] = 197;
            cArr[22] = 193;
            cArr[23] = 198;
            cArr[24] = 190;
            cArr[25] = 181;
            cArr[26] = 189;
            cArr[27] = 155;
            cArr[28] = 157;
            cArr[29] = 195;
            cArr[30] = 200;
            cArr[31] = 205;
            cArr[32] = 205;
            cArr[33] = 198;
            cArr[34] = 159;
            cArr[35] = 164;
            cArr[36] = 203;
            cArr[37] = 203;
            cArr[38] = 205;
            cArr[39] = 182;
            cArr[40] = 128;
            cArr[41] = 279;
            cArr[42] = 302;
            cArr[43] = 300;
            cArr[44] = 300;
            cArr[45] = 261;
            cArr[46] = 256;
            cArr[47] = 295;
            cArr[48] = 302;
            cArr[49] = 302;
            cArr[50] = 297;
            cArr[51] = 292;
            cArr[52] = 254;
            cArr[53] = 258;
            cArr[54] = 294;
            cArr[55] = 298;
            cArr[56] = 303;
            cArr[57] = 296;
            cArr[58] = 293;
            cArr[59] = 293;
            cArr[60] = 295;
            cArr[61] = 274;
            cArr[62] = 233;
            cArr[63] = 135;
            cArr[64] = 271;
            cArr[65] = 275;
            cArr[66] = 274;
            cArr[67] = 29;
            cArr[68] = 79;
            cArr[69] = 105;
            cArr[70] = 107;
            cArr[71] = 110;
            cArr[72] = 108;
            cArr[73] = 105;
            cArr[74] = 70;
            cArr[75] = 119;
            cArr[76] = 260;
            cArr[77] = 283;
            cArr[78] = 281;
            cArr[79] = 281;
            cArr[80] = 242;
            cArr[81] = 236;
            cArr[82] = 271;
            cArr[83] = 277;
            cArr[84] = 285;
            cArr[85] = 279;
            cArr[86] = 276;
            cArr[87] = 275;
            cArr[88] = 236;
            cArr[89] = 237;
            cArr[90] = 276;
            cArr[91] = 283;
            cArr[92] = 283;
            cArr[93] = 274;
            cArr[94] = 267;
            cArr[95] = 275;
            cArr[96] = 279;
            cArr[97] = 277;
            cArr[98] = 279;
            cArr[99] = 240;
            cArr[100] = 233;
            cArr[101] = 274;
            cArr[102] = 277;
            cArr[103] = 278;
            cArr[104] = 53;
            cArr[105] = 103;
            cArr[106] = 98;
            cArr[107] = 97;
            cArr[108] = 103;
            cArr[109] = 108;
            cArr[110] = 102;
            cArr[111] = 82;
            cArr[112] = 83;
            cArr[113] = 100;
            cArr[114] = 108;
            cArr[115] = 106;
            cArr[116] = 105;
            cArr[117] = 112;
            cArr[118] = 105;
            cArr[119] = 100;
            cArr[120] = 84;
            cArr[121] = 92;
            cArr[122] = 108;
            cArr[123] = 102;
            f2863 = cArr;
        }

        public d(Object obj, e eVar) {
            this.f2864 = obj;
            this.f2865 = eVar;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private Object m3841(Method method) {
            int i = f2861;
            f2862 = (i + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            if (method != null) {
                int i2 = i + 73;
                f2862 = i2 % 128;
                if (i2 % 2 == 0) {
                    String name = method.getName();
                    if (name.hashCode() == 1622498214 && name.equals(m3845(true, new int[]{104, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern())) {
                        f2862 = (f2861 + 67) % 128;
                        return m3844();
                    }
                } else {
                    method.getName().hashCode();
                    throw null;
                }
            }
            return null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static Object[] m3843(Object[] objArr) {
            if (objArr != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : objArr) {
                        f2861 = (f2862 + 81) % 128;
                        if (Proxy.isProxyClass(obj.getClass())) {
                            f2862 = (f2861 + 79) % 128;
                            arrayList.add(Proxy.getInvocationHandler(obj));
                        } else {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList.toArray();
                } catch (Throwable th) {
                    kb.m3855(m3845(true, new int[]{0, 10, 173, 9}, (String) null).intern(), m3845(false, new int[]{75, 29, 169, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000").intern(), th, true);
                }
            }
            return objArr;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private Object m3844() {
            int i = f2861;
            Object obj = this.f2864;
            f2862 = (i + 91) % 128;
            return obj;
        }

        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            int i = f2861 + 97;
            f2862 = i % 128;
            if (i % 2 != 0) {
                m3842(method);
                throw null;
            } else if (m3842(method)) {
                try {
                    return m3841(method);
                } catch (Throwable th) {
                    String intern = m3845(true, new int[]{0, 10, 173, 9}, (String) null).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m3845(true, new int[]{10, 30, 91, 0}, "\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern());
                    sb.append(method.getName());
                    kb.m3855(intern, sb.toString(), th, true);
                    return null;
                }
            } else {
                try {
                    this.f2865.m3846(obj, method, objArr);
                } catch (Throwable th2) {
                    String intern2 = m3845(true, new int[]{0, 10, 173, 9}, (String) null).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m3845(false, new int[]{40, 23, 188, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000").intern());
                    Object obj2 = this.f2864;
                    sb2.append(obj2 != null ? obj2.toString() : m3845(false, new int[]{63, 4, 162, 1}, "\u0000\u0000\u0001\u0001").intern());
                    sb2.append(m3845(true, new int[]{67, 8, 0, 0}, "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001").intern());
                    sb2.append(method.getName());
                    kb.m3855(intern2, sb2.toString(), th2, true);
                }
                Object obj3 = this.f2864;
                if (obj3 != null) {
                    f2861 = (f2862 + 67) % 128;
                    return method.invoke(obj3, objArr);
                }
                if (Object.class.equals(method.getDeclaringClass())) {
                    Object invoke = method.invoke(this, m3843(objArr));
                    f2862 = (f2861 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                    return invoke;
                }
                int i2 = f2862 + 3;
                f2861 = i2 % 128;
                if (i2 % 2 != 0) {
                    return null;
                }
                throw null;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3845(boolean r12, int[] r13, java.lang.String r14) {
            /*
                if (r14 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r14 = r14.getBytes(r0)
            L_0x0008:
                byte[] r14 = (byte[]) r14
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                monitor-enter(r0)
                r1 = 0
                r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                r3 = 1
                r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                r5 = 2
                r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                r7 = 3
                r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                char[] r8 = f2863     // Catch:{ all -> 0x0038 }
                char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                if (r14 == 0) goto L_0x0049
                char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                r8 = r1
            L_0x0027:
                int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r10 >= r4) goto L_0x0048
                byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                if (r11 != r3) goto L_0x003a
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 + r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
                goto L_0x0041
            L_0x0038:
                r12 = move-exception
                goto L_0x008b
            L_0x003a:
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
            L_0x0041:
                char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                int r10 = r10 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                goto L_0x0027
            L_0x0048:
                r9 = r2
            L_0x0049:
                if (r7 <= 0) goto L_0x0058
                char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                int r2 = r4 - r7
                java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
            L_0x0058:
                if (r12 == 0) goto L_0x006f
                char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x005e:
                int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r14 >= r4) goto L_0x006e
                int r2 = r4 - r14
                int r2 = r2 - r3
                char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                r12[r14] = r2     // Catch:{ all -> 0x0038 }
                int r14 = r14 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                goto L_0x005e
            L_0x006e:
                r9 = r12
            L_0x006f:
                if (r6 <= 0) goto L_0x0084
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x0073:
                int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r12 >= r4) goto L_0x0084
                char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                int r14 = r14 - r1
                char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                r9[r12] = r14     // Catch:{ all -> 0x0038 }
                int r12 = r12 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                goto L_0x0073
            L_0x0084:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                return r12
            L_0x008b:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ka.d.m3845(boolean, int[], java.lang.String):java.lang.String");
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static boolean m3842(Method method) {
            String name = method.getName();
            if (name.hashCode() == 1622498214 && !(!name.equals(m3845(true, new int[]{104, 20, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern()))) {
                f2862 = (f2861 + 85) % 128;
                return true;
            }
            int i = f2862 + 23;
            f2861 = i % 128;
            if (i % 2 != 0) {
                return false;
            }
            throw null;
        }
    }

    public interface e {
        /* renamed from: ﻐ  reason: contains not printable characters */
        void m3846(Object obj, Method method, Object[] objArr);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static boolean m3839(Object obj) {
        return obj != null && Proxy.isProxyClass(obj.getClass()) && (obj instanceof hg);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Object m3840(Class<?> cls, Object obj, e eVar) {
        return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls, hg.class}, new d(obj, eVar));
    }
}
