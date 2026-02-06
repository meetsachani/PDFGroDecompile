package com.apm.insight.entity;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.apm.insight.a;
import com.apm.insight.e;
import com.apm.insight.l.k;
import com.apm.insight.runtime.o;
import com.ironsource.fl;
import com.ironsource.ne;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public final class Header {
    private static final String[] a = {"version_code", "manifest_version_code", fl.f4760b, "update_version_code"};
    private static String d = null;
    private static int e = -1;
    private static int f = -1;

    /* renamed from: b  reason: collision with root package name */
    private Context f3178b;
    private JSONObject c = new JSONObject();

    public Header(Context context) {
        this.f3178b = context;
    }

    public static Header a(Context context) {
        Header header = new Header(context);
        JSONObject jSONObject = header.c;
        try {
            jSONObject.put("sdk_version", 20089);
            jSONObject.put("sdk_version_name", "2008-20250701130429");
        } catch (Exception unused) {
        }
        return header;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(23:3|4|5|(1:7)(2:8|(1:10)(4:11|(1:13)|14|(1:16)))|17|(1:19)|20|21|22|(2:24|(2:26|(1:28)(1:29))(1:30))(1:31)|32|33|34|(1:36)|37|(1:39)|40|(1:42)|43|44|(7:46|47|(1:49)(1:50)|51|(1:53)(1:(1:57))|60|(3:62|63|(2:65|66)(1:67)))|69|70) */
    /* JADX WARNING: Can't wrap try/catch for region: R(29:3|4|5|(1:7)(2:8|(1:10)(4:11|(1:13)|14|(1:16)))|17|(1:19)|20|21|22|(2:24|(2:26|(1:28)(1:29))(1:30))(1:31)|32|33|34|(1:36)|37|(1:39)|40|(1:42)|43|44|46|47|(1:49)(1:50)|51|(1:53)(1:(1:57))|60|(3:62|63|(2:65|66)(1:67))|69|70) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x005c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00a8 */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006e A[Catch:{ Exception -> 0x00a8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007f A[Catch:{ Exception -> 0x00a8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c0 A[Catch:{ Exception -> 0x00e0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d5 A[Catch:{ Exception -> 0x00e0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00da A[Catch:{ Exception -> 0x00e0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0100 A[Catch:{ all -> 0x0134 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0101 A[Catch:{ all -> 0x0134 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0115 A[Catch:{ all -> 0x0134 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0117 A[ADDED_TO_REGION, Catch:{ all -> 0x0134 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x016a A[Catch:{ all -> 0x0134 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void addOtherHeader(org.json.JSONObject r5) {
        /*
            java.lang.String r0 = ".0"
            if (r5 != 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            boolean r2 = com.apm.insight.l.d.b()     // Catch:{ all -> 0x005c }
            if (r2 == 0) goto L_0x0016
            java.lang.String r2 = "MIUI-"
            r1.append(r2)     // Catch:{ all -> 0x005c }
            goto L_0x003f
        L_0x0016:
            boolean r2 = com.apm.insight.l.d.c()     // Catch:{ all -> 0x005c }
            if (r2 == 0) goto L_0x0022
            java.lang.String r2 = "FLYME-"
            r1.append(r2)     // Catch:{ all -> 0x005c }
            goto L_0x003f
        L_0x0022:
            java.lang.String r2 = com.apm.insight.l.d.a()     // Catch:{ all -> 0x005c }
            boolean r3 = com.apm.insight.l.d.a(r2)     // Catch:{ all -> 0x005c }
            if (r3 == 0) goto L_0x0031
            java.lang.String r3 = "EMUI-"
            r1.append(r3)     // Catch:{ all -> 0x005c }
        L_0x0031:
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x005c }
            if (r3 != 0) goto L_0x003f
            r1.append(r2)     // Catch:{ all -> 0x005c }
            java.lang.String r2 = "-"
            r1.append(r2)     // Catch:{ all -> 0x005c }
        L_0x003f:
            java.lang.String r2 = android.os.Build.VERSION.INCREMENTAL     // Catch:{ all -> 0x005c }
            r1.append(r2)     // Catch:{ all -> 0x005c }
            int r2 = r1.length()     // Catch:{ all -> 0x005c }
            if (r2 <= 0) goto L_0x0053
            java.lang.String r2 = "rom"
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x005c }
            r5.put(r2, r1)     // Catch:{ all -> 0x005c }
        L_0x0053:
            java.lang.String r1 = "rom_version"
            java.lang.String r2 = com.apm.insight.l.l.a()     // Catch:{ all -> 0x005c }
            r5.put(r1, r2)     // Catch:{ all -> 0x005c }
        L_0x005c:
            android.content.Context r1 = com.apm.insight.e.g()     // Catch:{ Exception -> 0x00a8 }
            android.content.res.Resources r1 = r1.getResources()     // Catch:{ Exception -> 0x00a8 }
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()     // Catch:{ Exception -> 0x00a8 }
            int r2 = r1.densityDpi     // Catch:{ Exception -> 0x00a8 }
            r3 = 120(0x78, float:1.68E-43)
            if (r2 == r3) goto L_0x007f
            r3 = 240(0xf0, float:3.36E-43)
            if (r2 == r3) goto L_0x007c
            r3 = 320(0x140, float:4.48E-43)
            if (r2 == r3) goto L_0x0079
            java.lang.String r3 = "mdpi"
            goto L_0x0081
        L_0x0079:
            java.lang.String r3 = "xhdpi"
            goto L_0x0081
        L_0x007c:
            java.lang.String r3 = "hdpi"
            goto L_0x0081
        L_0x007f:
            java.lang.String r3 = "ldpi"
        L_0x0081:
            java.lang.String r4 = "density_dpi"
            r5.put(r4, r2)     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r2 = "display_density"
            r5.put(r2, r3)     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r2 = "resolution"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a8 }
            r3.<init>()     // Catch:{ Exception -> 0x00a8 }
            int r4 = r1.heightPixels     // Catch:{ Exception -> 0x00a8 }
            r3.append(r4)     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r4 = "x"
            r3.append(r4)     // Catch:{ Exception -> 0x00a8 }
            int r1 = r1.widthPixels     // Catch:{ Exception -> 0x00a8 }
            r3.append(r1)     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x00a8 }
            r5.put(r2, r1)     // Catch:{ Exception -> 0x00a8 }
        L_0x00a8:
            android.content.Context r1 = com.apm.insight.e.g()     // Catch:{ Exception -> 0x00e0 }
            android.content.res.Resources r1 = r1.getResources()     // Catch:{ Exception -> 0x00e0 }
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch:{ Exception -> 0x00e0 }
            java.util.Locale r1 = r1.locale     // Catch:{ Exception -> 0x00e0 }
            java.lang.String r1 = r1.getLanguage()     // Catch:{ Exception -> 0x00e0 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x00e0 }
            if (r2 != 0) goto L_0x00c5
            java.lang.String r2 = "language"
            r5.put(r2, r1)     // Catch:{ Exception -> 0x00e0 }
        L_0x00c5:
            java.util.TimeZone r1 = java.util.TimeZone.getDefault()     // Catch:{ Exception -> 0x00e0 }
            int r1 = r1.getRawOffset()     // Catch:{ Exception -> 0x00e0 }
            r2 = 3600000(0x36ee80, float:5.044674E-39)
            int r1 = r1 / r2
            r2 = -12
            if (r1 >= r2) goto L_0x00d6
            r1 = r2
        L_0x00d6:
            r2 = 12
            if (r1 <= r2) goto L_0x00db
            r1 = r2
        L_0x00db:
            java.lang.String r2 = "timezone"
            r5.put(r2, r1)     // Catch:{ Exception -> 0x00e0 }
        L_0x00e0:
            java.lang.String r1 = "os"
            java.lang.String r2 = "Android"
            r5.put(r1, r2)     // Catch:{ all -> 0x0134 }
            java.lang.String r1 = "device_id"
            com.apm.insight.runtime.g r2 = com.apm.insight.e.c()     // Catch:{ all -> 0x0134 }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x0134 }
            r5.put(r1, r2)     // Catch:{ all -> 0x0134 }
            java.lang.String r1 = "os_version"
            java.lang.String r2 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x0134 }
            java.lang.String r3 = "."
            boolean r3 = r2.contains(r3)     // Catch:{ all -> 0x0134 }
            if (r3 == 0) goto L_0x0101
            goto L_0x0105
        L_0x0101:
            java.lang.String r2 = r2.concat(r0)     // Catch:{ all -> 0x0134 }
        L_0x0105:
            r5.put(r1, r2)     // Catch:{ all -> 0x0134 }
            java.lang.String r0 = "os_api"
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0134 }
            r5.put(r0, r1)     // Catch:{ all -> 0x0134 }
            java.lang.String r0 = android.os.Build.MODEL     // Catch:{ all -> 0x0134 }
            java.lang.String r1 = android.os.Build.BRAND     // Catch:{ all -> 0x0134 }
            if (r0 != 0) goto L_0x0117
            r0 = r1
            goto L_0x0136
        L_0x0117:
            if (r1 == 0) goto L_0x0136
            boolean r2 = r0.contains(r1)     // Catch:{ all -> 0x0134 }
            if (r2 != 0) goto L_0x0136
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0134 }
            r2.<init>()     // Catch:{ all -> 0x0134 }
            r2.append(r1)     // Catch:{ all -> 0x0134 }
            r3 = 32
            r2.append(r3)     // Catch:{ all -> 0x0134 }
            r2.append(r0)     // Catch:{ all -> 0x0134 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0134 }
            goto L_0x0136
        L_0x0134:
            r0 = move-exception
            goto L_0x0186
        L_0x0136:
            java.lang.String r2 = "device_model"
            r5.put(r2, r0)     // Catch:{ all -> 0x0134 }
            java.lang.String r0 = "device_brand"
            r5.put(r0, r1)     // Catch:{ all -> 0x0134 }
            java.lang.String r0 = "device_manufacturer"
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0134 }
            r5.put(r0, r1)     // Catch:{ all -> 0x0134 }
            java.lang.String r0 = "cpu_abi"
            java.lang.String r1 = g()     // Catch:{ all -> 0x0134 }
            r5.put(r0, r1)     // Catch:{ all -> 0x0134 }
            android.content.Context r0 = com.apm.insight.e.g()     // Catch:{ all -> 0x0134 }
            java.lang.String r1 = r0.getPackageName()     // Catch:{ all -> 0x0134 }
            java.lang.String r2 = "package"
            r5.put(r2, r1)     // Catch:{ all -> 0x0134 }
            android.content.pm.PackageManager r2 = r0.getPackageManager()     // Catch:{ all -> 0x0134 }
            r3 = 0
            android.content.pm.PackageInfo r1 = r2.getPackageInfo(r1, r3)     // Catch:{ all -> 0x0134 }
            android.content.pm.ApplicationInfo r2 = r1.applicationInfo     // Catch:{ all -> 0x0134 }
            if (r2 == 0) goto L_0x0189
            int r2 = r2.labelRes     // Catch:{ all -> 0x0134 }
            java.lang.String r3 = "display_name"
            if (r2 <= 0) goto L_0x0178
            java.lang.String r0 = r0.getString(r2)     // Catch:{ all -> 0x0134 }
            r5.put(r3, r0)     // Catch:{ all -> 0x0134 }
            goto L_0x0189
        L_0x0178:
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch:{ all -> 0x0134 }
            android.content.pm.ApplicationInfo r1 = r1.applicationInfo     // Catch:{ all -> 0x0134 }
            java.lang.CharSequence r0 = r0.getApplicationLabel(r1)     // Catch:{ all -> 0x0134 }
            r5.put(r3, r0)     // Catch:{ all -> 0x0134 }
            goto L_0x0189
        L_0x0186:
            r0.printStackTrace()
        L_0x0189:
            com.apm.insight.entity.d.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.entity.Header.addOtherHeader(org.json.JSONObject):void");
    }

    public static void addRuntimeHeader(JSONObject jSONObject) {
        try {
            jSONObject.put("access", k.a(e.g()));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) e.g().getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put(ne.O0, networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (!TextUtils.isEmpty(networkOperator)) {
                    jSONObject.put("mcc_mnc", networkOperator);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public static Header b(Context context) {
        Header a2 = a(context);
        a(a2);
        b(a2);
        a2.c();
        a2.d();
        a2.e();
        return a2;
    }

    private static String g() {
        if (d == null) {
            try {
                StringBuilder sb = new StringBuilder();
                if (Build.SUPPORTED_ABIS.length > 0) {
                    int i = 0;
                    while (true) {
                        String[] strArr = Build.SUPPORTED_ABIS;
                        if (i >= strArr.length) {
                            break;
                        }
                        sb.append(strArr[i]);
                        if (i != strArr.length - 1) {
                            sb.append(", ");
                        }
                        i++;
                    }
                } else {
                    sb = new StringBuilder(Build.CPU_ABI);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    d = "unknown";
                }
                d = sb.toString();
            } catch (Exception e2) {
                a.b((Throwable) e2);
                d = "unknown";
            }
        }
        return d;
    }

    public final JSONObject c() {
        return a(e.a().a());
    }

    public final JSONObject d() {
        try {
            this.c.put("device_id", e.c().a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.c;
    }

    public final JSONObject e() {
        try {
            long f2 = e.a().f();
            if (f2 > 0) {
                this.c.put("user_id", f2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.c;
    }

    public final JSONObject f() {
        return this.c;
    }

    public static boolean c(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return true;
        }
        return (jSONObject.opt("app_version") == null && jSONObject.opt("version_name") == null) || jSONObject.opt("version_code") == null || jSONObject.opt("update_version_code") == null;
    }

    public static boolean d(JSONObject jSONObject) {
        if (!(jSONObject == null || jSONObject.length() == 0)) {
            String optString = jSONObject.optString(fl.f4760b);
            if (TextUtils.isEmpty(optString)) {
                return true;
            }
            try {
                if (Integer.parseInt(optString) <= 0) {
                    return true;
                }
                return false;
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static Header a(long j) {
        Header header;
        o a2 = o.a();
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        JSONObject a3 = a2.a(j);
        if (a3 == null || a3.length() == 0) {
            header = a(e.g());
            header.c();
            try {
                header.c.put("errHeader", 1);
            } catch (Throwable unused) {
            }
        } else {
            try {
                if (!a3.has(fl.f4760b)) {
                    a3.put(fl.f4760b, 4444);
                }
            } catch (Exception unused2) {
            }
            header = new Header(e.g());
        }
        b(header);
        header.a(a3);
        return header;
    }

    public static boolean b() {
        if (f == -1) {
            f = g().contains("86") ? 1 : 0;
        }
        return f == 1;
    }

    public static boolean b(JSONObject jSONObject) {
        return jSONObject.optInt("unauthentic_version", 0) == 1;
    }

    public static void b(Header header) {
        if (header != null) {
            addOtherHeader(header.c);
        }
    }

    public static boolean a() {
        if (e == -1) {
            e = g().contains("64") ? 1 : 0;
        }
        return e == 1;
    }

    public final JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this.c;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                this.c.put(next, jSONObject.opt(next));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return this.c;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:16|17|18|19|42) */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x005f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0088 */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008e A[Catch:{ all -> 0x00b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a4 A[Catch:{ all -> 0x00b4 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject a(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            r9 = this;
            java.lang.String r0 = "manifest_version_code"
            java.lang.String r1 = "version_code"
            java.lang.String r2 = "version_name"
            java.lang.String r3 = "iid"
            if (r10 != 0) goto L_0x000d
            org.json.JSONObject r10 = r9.c     // Catch:{ all -> 0x00b4 }
            return r10
        L_0x000d:
            java.util.Set r4 = r10.entrySet()     // Catch:{ all -> 0x00b4 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x00b4 }
        L_0x0015:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x00b4 }
            if (r5 == 0) goto L_0x003f
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x00b4 }
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ all -> 0x00b4 }
            org.json.JSONObject r6 = r9.c     // Catch:{ all -> 0x00b4 }
            java.lang.Object r7 = r5.getKey()     // Catch:{ all -> 0x00b4 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x00b4 }
            boolean r6 = r6.has(r7)     // Catch:{ all -> 0x00b4 }
            if (r6 != 0) goto L_0x0015
            org.json.JSONObject r6 = r9.c     // Catch:{ all -> 0x00b4 }
            java.lang.Object r7 = r5.getKey()     // Catch:{ all -> 0x00b4 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x00b4 }
            java.lang.Object r5 = r5.getValue()     // Catch:{ all -> 0x00b4 }
            r6.put(r7, r5)     // Catch:{ all -> 0x00b4 }
            goto L_0x0015
        L_0x003f:
            java.lang.String[] r4 = a     // Catch:{ all -> 0x00b4 }
            r5 = 0
        L_0x0042:
            r6 = 4
            if (r5 >= r6) goto L_0x006b
            r6 = r4[r5]     // Catch:{ all -> 0x00b4 }
            boolean r7 = r10.containsKey(r6)     // Catch:{ all -> 0x00b4 }
            if (r7 == 0) goto L_0x0068
            java.lang.Object r7 = r10.get(r6)     // Catch:{ all -> 0x005f }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x005f }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ all -> 0x005f }
            org.json.JSONObject r8 = r9.c     // Catch:{ all -> 0x005f }
            r8.put(r6, r7)     // Catch:{ all -> 0x005f }
            goto L_0x0068
        L_0x005f:
            org.json.JSONObject r7 = r9.c     // Catch:{ all -> 0x00b4 }
            java.lang.Object r8 = r10.get(r6)     // Catch:{ all -> 0x00b4 }
            r7.put(r6, r8)     // Catch:{ all -> 0x00b4 }
        L_0x0068:
            int r5 = r5 + 1
            goto L_0x0042
        L_0x006b:
            boolean r4 = r10.containsKey(r1)     // Catch:{ all -> 0x00b4 }
            if (r4 == 0) goto L_0x0088
            boolean r4 = r10.containsKey(r0)     // Catch:{ all -> 0x00b4 }
            if (r4 != 0) goto L_0x0088
            java.lang.Object r1 = r10.get(r1)     // Catch:{ all -> 0x0088 }
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ all -> 0x0088 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ all -> 0x0088 }
            org.json.JSONObject r4 = r9.c     // Catch:{ all -> 0x0088 }
            r4.put(r0, r1)     // Catch:{ all -> 0x0088 }
        L_0x0088:
            boolean r0 = r10.containsKey(r3)     // Catch:{ all -> 0x00b4 }
            if (r0 == 0) goto L_0x009e
            org.json.JSONObject r0 = r9.c     // Catch:{ all -> 0x00b4 }
            java.lang.String r1 = "udid"
            java.lang.Object r4 = r10.get(r3)     // Catch:{ all -> 0x00b4 }
            r0.put(r1, r4)     // Catch:{ all -> 0x00b4 }
            org.json.JSONObject r0 = r9.c     // Catch:{ all -> 0x00b4 }
            r0.remove(r3)     // Catch:{ all -> 0x00b4 }
        L_0x009e:
            boolean r0 = r10.containsKey(r2)     // Catch:{ all -> 0x00b4 }
            if (r0 == 0) goto L_0x00b4
            org.json.JSONObject r0 = r9.c     // Catch:{ all -> 0x00b4 }
            java.lang.String r1 = "app_version"
            java.lang.Object r10 = r10.get(r2)     // Catch:{ all -> 0x00b4 }
            r0.put(r1, r10)     // Catch:{ all -> 0x00b4 }
            org.json.JSONObject r10 = r9.c     // Catch:{ all -> 0x00b4 }
            r10.remove(r2)     // Catch:{ all -> 0x00b4 }
        L_0x00b4:
            org.json.JSONObject r10 = r9.c
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.entity.Header.a(java.util.Map):org.json.JSONObject");
    }

    public static Header a(Header header) {
        addRuntimeHeader(header.c);
        return header;
    }
}
