package oOOO0O0O.oO000O0o;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7212HISPj7KHQ7 {
    @NotNull
    private static final String BETA_PACKAGE = "com.chrome.beta";
    @NotNull
    private static final String DEV_PACKAGE = "com.chrome.dev";
    @NotNull
    private static final String LOCAL_PACKAGE = "com.google.android.apps.chrome";
    @NotNull
    private static final String STABLE_PACKAGE = "com.android.chrome";
    @Nullable
    private static String packageNameToUse;

    public static String HISPj7KHQ7(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        String str = packageNameToUse;
        if (str != null) {
            return str;
        }
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com")), 0);
        C8255OooO0o0.OooOO0o(queryIntentActivities, "queryIntentActivities(...)");
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo next : queryIntentActivities) {
            Intent intent = new Intent();
            intent.setAction("android.support.customtabs.action.CustomTabsService");
            intent.setPackage(next.activityInfo.packageName);
            if (packageManager.resolveService(intent, 0) != null) {
                arrayList.add(next.activityInfo.packageName);
            }
        }
        String str2 = STABLE_PACKAGE;
        if (!arrayList.contains(str2)) {
            str2 = BETA_PACKAGE;
            if (!arrayList.contains(str2)) {
                str2 = DEV_PACKAGE;
                if (!arrayList.contains(str2)) {
                    str2 = LOCAL_PACKAGE;
                    if (!arrayList.contains(str2)) {
                        str2 = arrayList.isEmpty() ^ true ? (String) arrayList.get(0) : null;
                    }
                }
            }
        }
        packageNameToUse = str2;
        return str2;
    }
}
