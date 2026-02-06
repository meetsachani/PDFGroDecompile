package oOOO0O0O.o000oOoO;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.cWbN6pumKk.DxDJysLV5r;
import oOOO0O0O.cWbN6pumKk.Wja3o2vx62;

/* renamed from: oOOO0O0O.o000oOoO.OooO0O0  reason: case insensitive filesystem */
public abstract class C1653OooO0O0 {
    private static final String TAG = "CustomTabsClient";
    private final Context mApplicationContext;
    private final DxDJysLV5r mService;
    private final ComponentName mServiceComponentName;

    public C1653OooO0O0(DxDJysLV5r dxDJysLV5r, ComponentName componentName, Context context) {
        this.mService = dxDJysLV5r;
        this.mServiceComponentName = componentName;
        this.mApplicationContext = context;
    }

    public static boolean HISPj7KHQ7(Context context, String str, C1651OooO oooO) {
        oooO.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, oooO, 33);
    }

    public static String Wja3o2vx62(Context context, List list, boolean z) {
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList<>() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w(TAG, "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    public final void DxDJysLV5r() {
        try {
            ((Wja3o2vx62) this.mService).OooO0oO();
        } catch (RemoteException unused) {
        }
    }

    public final C1662OooOO0o eyd3OXAZgV(C1669eyd3OXAZgV eyd3oxazgv) {
        C1652OooO00o oooO00o = new C1652OooO00o(eyd3oxazgv);
        try {
            if (!((Wja3o2vx62) this.mService).OooO00o(oooO00o)) {
                return null;
            }
            return new C1662OooOO0o(this.mService, oooO00o, this.mServiceComponentName);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
