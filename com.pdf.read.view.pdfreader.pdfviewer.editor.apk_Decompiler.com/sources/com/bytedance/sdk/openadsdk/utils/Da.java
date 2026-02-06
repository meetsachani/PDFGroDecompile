package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Eq;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.ironsource.mediationsdk.metadata.a;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class Da {
    private static final AtomicReference<Boolean> Is = new AtomicReference<>((Object) null);
    private static final AtomicReference<String> vDE = new AtomicReference<>((Object) null);

    private static boolean Da(Context context) {
        try {
            Class.forName("com.unity3d.player.UnityPlayerActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static int EM(Context context) {
        try {
            Class.forName("com.google.android.play.core.splitinstall.SplitInstallManager");
            return 1;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }

    public static String Eq(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void Is(Context context) {
        if (context != null) {
            try {
                if (vDE()) {
                    Eq Is2 = Eq.Is(context);
                    Is2.Is("w_ver", eV(context));
                    Is2.Is("bp", vDE(context));
                    Is2.Is("is_fold", bTR(context) ? 1 : 0);
                    Is2.Is("abi", Is());
                    Is2.Is("t_ver", Eq(context));
                    Is2.Is(CampaignEx.JSON_KEY_AAB, EM(context));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static PackageInfo PLq(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", (Class[]) null).invoke((Object) null, (Object[]) null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean VH(Context context) {
        try {
            Class.forName("io.flutter.embedding.android.FlutterActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007f, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0080, code lost:
        if (r2 == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0082, code lost:
        if (r2 == true) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0084, code lost:
        if (r2 == true) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0086, code lost:
        if (r2 == true) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0088, code lost:
        r2 = false;
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x008b, code lost:
        r2 = EM();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x008f, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0091, code lost:
        r2 = eV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0096, code lost:
        r2 = rJU();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x009b, code lost:
        r2 = VH();
     */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0104 A[LOOP:2: B:90:0x0104->B:93:0x010f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean bTR(android.content.Context r13) {
        /*
            r13 = 0
            r0 = 0
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r1 = Is     // Catch:{ all -> 0x0100 }
            java.lang.Object r2 = r1.get()     // Catch:{ all -> 0x0100 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x0011
            boolean r13 = r2.booleanValue()     // Catch:{ all -> 0x0100 }
            return r13
        L_0x0011:
            java.lang.String r2 = android.os.Build.BRAND     // Catch:{ all -> 0x0100 }
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0100 }
            if (r3 != 0) goto L_0x001d
            java.lang.String r2 = r2.toLowerCase()     // Catch:{ all -> 0x0100 }
        L_0x001d:
            java.lang.String r3 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0100 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0100 }
            if (r4 != 0) goto L_0x0029
            java.lang.String r3 = r3.toLowerCase()     // Catch:{ all -> 0x0100 }
        L_0x0029:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0100 }
            if (r4 == 0) goto L_0x0045
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0100 }
            if (r4 == 0) goto L_0x0045
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0100 }
        L_0x0037:
            boolean r3 = r1.compareAndSet(r13, r2)     // Catch:{ all -> 0x0100 }
            if (r3 == 0) goto L_0x003e
            goto L_0x0044
        L_0x003e:
            java.lang.Object r3 = r1.get()     // Catch:{ all -> 0x0100 }
            if (r3 == 0) goto L_0x0037
        L_0x0044:
            return r0
        L_0x0045:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0100 }
            java.lang.String r5 = "xiaomi"
            java.lang.String r6 = "oppo"
            java.lang.String r7 = "vivo"
            java.lang.String r8 = "samsung"
            r9 = -1
            r10 = 2
            r11 = 3
            r12 = 1
            if (r4 != 0) goto L_0x00a0
            int r4 = r2.hashCode()     // Catch:{ all -> 0x0100 }
            switch(r4) {
                case -759499589: goto L_0x0077;
                case 3418016: goto L_0x006f;
                case 3620012: goto L_0x0067;
                case 1864941562: goto L_0x005f;
                default: goto L_0x005e;
            }     // Catch:{ all -> 0x0100 }
        L_0x005e:
            goto L_0x007f
        L_0x005f:
            boolean r2 = r2.equals(r8)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x007f
            r2 = r11
            goto L_0x0080
        L_0x0067:
            boolean r2 = r2.equals(r7)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x007f
            r2 = r12
            goto L_0x0080
        L_0x006f:
            boolean r2 = r2.equals(r6)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x007f
            r2 = r0
            goto L_0x0080
        L_0x0077:
            boolean r2 = r2.equals(r5)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x007f
            r2 = r10
            goto L_0x0080
        L_0x007f:
            r2 = r9
        L_0x0080:
            if (r2 == 0) goto L_0x009b
            if (r2 == r12) goto L_0x0096
            if (r2 == r10) goto L_0x0091
            if (r2 == r11) goto L_0x008b
            r2 = r0
            r4 = r12
            goto L_0x00a2
        L_0x008b:
            boolean r2 = EM()     // Catch:{ all -> 0x0100 }
        L_0x008f:
            r4 = r0
            goto L_0x00a2
        L_0x0091:
            boolean r2 = eV()     // Catch:{ all -> 0x0100 }
            goto L_0x008f
        L_0x0096:
            boolean r2 = rJU()     // Catch:{ all -> 0x0100 }
            goto L_0x008f
        L_0x009b:
            boolean r2 = VH()     // Catch:{ all -> 0x0100 }
            goto L_0x008f
        L_0x00a0:
            r2 = r0
            r4 = r2
        L_0x00a2:
            if (r4 == 0) goto L_0x00ee
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0100 }
            if (r4 != 0) goto L_0x00ee
            int r2 = r3.hashCode()     // Catch:{ all -> 0x0100 }
            switch(r2) {
                case -759499589: goto L_0x00ca;
                case 3418016: goto L_0x00c2;
                case 3620012: goto L_0x00ba;
                case 1864941562: goto L_0x00b2;
                default: goto L_0x00b1;
            }     // Catch:{ all -> 0x0100 }
        L_0x00b1:
            goto L_0x00d1
        L_0x00b2:
            boolean r2 = r3.equals(r8)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x00d1
            r9 = r11
            goto L_0x00d1
        L_0x00ba:
            boolean r2 = r3.equals(r7)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x00d1
            r9 = r12
            goto L_0x00d1
        L_0x00c2:
            boolean r2 = r3.equals(r6)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x00d1
            r9 = r0
            goto L_0x00d1
        L_0x00ca:
            boolean r2 = r3.equals(r5)     // Catch:{ all -> 0x0100 }
            if (r2 == 0) goto L_0x00d1
            r9 = r10
        L_0x00d1:
            if (r9 == 0) goto L_0x00ea
            if (r9 == r12) goto L_0x00e5
            if (r9 == r10) goto L_0x00e0
            if (r9 == r11) goto L_0x00db
            r2 = r0
            goto L_0x00ee
        L_0x00db:
            boolean r2 = EM()     // Catch:{ all -> 0x0100 }
            goto L_0x00ee
        L_0x00e0:
            boolean r2 = eV()     // Catch:{ all -> 0x0100 }
            goto L_0x00ee
        L_0x00e5:
            boolean r2 = rJU()     // Catch:{ all -> 0x0100 }
            goto L_0x00ee
        L_0x00ea:
            boolean r2 = VH()     // Catch:{ all -> 0x0100 }
        L_0x00ee:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)     // Catch:{ all -> 0x0100 }
        L_0x00f2:
            boolean r4 = r1.compareAndSet(r13, r3)     // Catch:{ all -> 0x0100 }
            if (r4 == 0) goto L_0x00f9
            goto L_0x00ff
        L_0x00f9:
            java.lang.Object r4 = r1.get()     // Catch:{ all -> 0x0100 }
            if (r4 == 0) goto L_0x00f2
        L_0x00ff:
            return r2
        L_0x0100:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r1 = Is
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
        L_0x0104:
            boolean r3 = r1.compareAndSet(r13, r2)
            if (r3 == 0) goto L_0x010b
            goto L_0x0111
        L_0x010b:
            java.lang.Object r3 = r1.get()
            if (r3 == 0) goto L_0x0104
        L_0x0111:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.Da.bTR(android.content.Context):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028 A[LOOP:1: B:17:0x0028->B:20:0x0033, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String eV(android.content.Context r4) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r2 = vDE     // Catch:{ all -> 0x0026 }
            java.lang.Object r3 = r2.get()     // Catch:{ all -> 0x0026 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x000e
            return r3
        L_0x000e:
            android.content.pm.PackageInfo r4 = rJU(r4)     // Catch:{ all -> 0x0026 }
            if (r4 == 0) goto L_0x0017
            java.lang.String r4 = r4.versionName     // Catch:{ all -> 0x0026 }
            goto L_0x0018
        L_0x0017:
            r4 = r0
        L_0x0018:
            boolean r3 = r2.compareAndSet(r1, r4)     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x001f
            goto L_0x0025
        L_0x001f:
            java.lang.Object r3 = r2.get()     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x0018
        L_0x0025:
            return r4
        L_0x0026:
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r4 = vDE
        L_0x0028:
            boolean r2 = r4.compareAndSet(r1, r0)
            if (r2 == 0) goto L_0x002f
            goto L_0x0035
        L_0x002f:
            java.lang.Object r2 = r4.get()
            if (r2 == 0) goto L_0x0028
        L_0x0035:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.Da.eV(android.content.Context):java.lang.String");
    }

    private static boolean nO(Context context) {
        try {
            Class.forName("com.facebook.react.ReactActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static PackageInfo rJU(Context context) {
        try {
            return WebView.getCurrentWebViewPackage();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static int vDE(Context context) {
        if (Da(context)) {
            return 1;
        }
        if (VH(context)) {
            return 2;
        }
        return nO(context) ? 3 : 4;
    }

    private static boolean EM() {
        if (PLq()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 12; i++) {
                    if (lowerCase.contains(strArr2[i])) {
                        return true;
                    }
                }
            }
            String lowerCase2 = Build.MODEL.toLowerCase();
            if (TextUtils.isEmpty(lowerCase2)) {
                return false;
            }
            for (int i2 = 0; i2 < 12; i2++) {
                if (lowerCase2.contains(strArr[i2])) {
                    return true;
                }
            }
            if (vDE()) {
                String Is2 = Is.Is("fold_config", "fold_samung", "");
                if (TextUtils.isEmpty(Is2)) {
                    return false;
                }
                for (String contains : Is2.split(",")) {
                    if (lowerCase2.contains(contains)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    private static boolean rJU() {
        if (bTR()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 7; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (vDE()) {
                    String Eq = Eq();
                    if (TextUtils.isEmpty(Eq)) {
                        return false;
                    }
                    for (String lowerCase2 : Eq.split(",")) {
                        if (lowerCase.contains(lowerCase2.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean Da() {
        try {
            if (((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", new Class[]{String.class, Integer.TYPE}).invoke((Object) null, new Object[]{"persist.sys.muiltdisplay_type", 0})).intValue() == 2) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            ySz.Eq("BED", "isXiaomiFold return false " + th.getMessage());
            return false;
        }
    }

    public static String Eq() {
        return Is.Is("fold_config", "fold_default", "");
    }

    private static boolean VH() {
        if (nO()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 9; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (vDE()) {
                    String Eq = Eq();
                    if (TextUtils.isEmpty(Eq)) {
                        return false;
                    }
                    for (String lowerCase2 : Eq.split(",")) {
                        if (lowerCase.contains(lowerCase2.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean nO() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object invoke = cls.getDeclaredMethod("hasFeature", new Class[]{String.class}).invoke(cls.getMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null), new Object[]{"oplus.hardware.type.fold"});
            if (invoke instanceof Boolean) {
                return ((Boolean) invoke).booleanValue();
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            ySz.Eq("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean vDE() {
        return Is.Is("fold_config", a.j, 0) == 1;
    }

    private static boolean PLq() {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object invoke = cls.getMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null);
            Method declaredMethod = cls.getDeclaredMethod("getString", new Class[]{String.class});
            if (!"TRUE".equalsIgnoreCase((String) declaredMethod.invoke(invoke, new Object[]{"SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"})) && !"TRUE".equalsIgnoreCase((String) declaredMethod.invoke(invoke, new Object[]{"SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"}))) {
                return false;
            }
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            ySz.Eq("PAG_BANNER", "get ss fold device error: " + e.getMessage());
            return false;
        }
    }

    private static boolean eV() {
        if (Da()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 6; i++) {
                    if (lowerCase.contains(strArr[i])) {
                        return true;
                    }
                }
                if (vDE()) {
                    String Eq = Eq();
                    if (TextUtils.isEmpty(Eq)) {
                        return false;
                    }
                    for (String contains : Eq.split(",")) {
                        if (lowerCase.contains(contains)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String Is() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void Is(JSONObject jSONObject, Context context) {
        if (context != null) {
            try {
                if (vDE()) {
                    Eq Is2 = Eq.Is(context);
                    String vDE2 = Is2.vDE(ne.u, VH.vDE().bTR());
                    if (!TextUtils.isEmpty(vDE2)) {
                        jSONObject.put(ne.u, vDE2);
                    }
                    int vDE3 = Is2.vDE("bp", vDE(context));
                    if (vDE3 != 4) {
                        jSONObject.put("bp", vDE3);
                    }
                    String vDE4 = Is2.vDE("t_ver", Eq(context));
                    if (!TextUtils.isEmpty(vDE4)) {
                        jSONObject.put("t_ver", vDE4);
                    }
                    jSONObject.put("is_fold", Is2.vDE("is_fold", bTR(context) ? 1 : 0));
                    jSONObject.put(CampaignEx.JSON_KEY_AAB, Is2.vDE(CampaignEx.JSON_KEY_AAB, EM(context)));
                    String vDE5 = Is2.vDE("w_ver", eV(context));
                    if (!TextUtils.isEmpty(vDE5)) {
                        jSONObject.put("w_ver", vDE5);
                    }
                    String vDE6 = Is2.vDE("abi", Is());
                    if (!TextUtils.isEmpty(vDE6)) {
                        jSONObject.put("abi", vDE6);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static boolean bTR() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", (Class[]) null).invoke((Object) null, (Object[]) null));
        } catch (Throwable th) {
            ySz.Eq("BED", "isVIVOFoldDevice return false " + th.getMessage());
            return false;
        }
    }
}
