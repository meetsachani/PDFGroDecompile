package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO {
    public final Context HISPj7KHQ7;
    public C6900OooO0oO Wja3o2vx62;

    public OooO(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final C6900OooO0oO HISPj7KHQ7() {
        Object obj;
        PackageInfo packageInfo;
        Context context = this.HISPj7KHQ7;
        C6900OooO0oO oooO0oO = this.Wja3o2vx62;
        if (oooO0oO != null) {
            return oooO0oO;
        }
        try {
            String obj2 = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
            if (Build.VERSION.SDK_INT >= 33) {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0));
                C8255OooO0o0.OooOO0o(packageInfo, "{\n        packageManager…ageInfoFlags.of(0))\n    }");
            } else {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                C8255OooO0o0.OooOO0o(packageInfo, "{\n        packageManager…nfo(packageName, 0)\n    }");
            }
            String str = packageInfo.packageName;
            C8255OooO0o0.OooOO0o(str, "it.packageName");
            String str2 = packageInfo.versionName;
            C8255OooO0o0.OooOO0o(str2, "it.versionName");
            C6900OooO0oO oooO0oO2 = new C6900OooO0oO(obj2, str, str2);
            this.Wja3o2vx62 = oooO0oO2;
            obj = Result.m4391constructorimpl(oooO0oO2);
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        C6900OooO0oO oooO0oO3 = (C6900OooO0oO) obj;
        return oooO0oO3 == null ? new C6900OooO0oO("", "", "") : oooO0oO3;
    }
}
