package oOOO0O0O.o0O0OO0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

public abstract class Wja3o2vx62 {
    private static final ConcurrentMap<String, C4724BsUTWEAMAI> PACKAGE_NAME_TO_KEY = new ConcurrentHashMap();
    private static final String TAG = "AppVersionSignature";

    public static C4724BsUTWEAMAI HISPj7KHQ7(Context context) {
        PackageInfo packageInfo;
        String packageName = context.getPackageName();
        C4724BsUTWEAMAI bsUTWEAMAI = PACKAGE_NAME_TO_KEY.get(packageName);
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Cannot resolve info for" + context.getPackageName(), e);
            packageInfo = null;
        }
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
        C4724BsUTWEAMAI putIfAbsent = PACKAGE_NAME_TO_KEY.putIfAbsent(packageName, dxDJysLV5r);
        return putIfAbsent == null ? dxDJysLV5r : putIfAbsent;
    }
}
