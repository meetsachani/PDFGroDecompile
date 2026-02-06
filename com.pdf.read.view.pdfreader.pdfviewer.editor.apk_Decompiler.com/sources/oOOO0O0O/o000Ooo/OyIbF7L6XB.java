package oOOO0O0O.o000OOO;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

public abstract class OyIbF7L6XB {
    private static final String TAG = "NavUtils";

    public static Intent HISPj7KHQ7(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String eyd3OXAZgV = eyd3OXAZgV(activity, activity.getComponentName());
            if (eyd3OXAZgV == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, eyd3OXAZgV);
            try {
                return eyd3OXAZgV(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e(TAG, "getParentActivityIntent: bad parentActivityName '" + eyd3OXAZgV + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Intent Wja3o2vx62(Context context, ComponentName componentName) {
        String eyd3OXAZgV = eyd3OXAZgV(context, componentName);
        if (eyd3OXAZgV == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), eyd3OXAZgV);
        return eyd3OXAZgV(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String eyd3OXAZgV(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }
}
