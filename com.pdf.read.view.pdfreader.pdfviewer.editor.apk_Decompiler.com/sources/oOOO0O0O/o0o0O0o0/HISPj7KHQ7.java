package oOOO0O0O.o0O0O0o0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class HISPj7KHQ7 {
    private static final String GLIDE_MODULE_VALUE = "GlideModule";
    private static final String TAG = "ManifestParser";
    private final Context context;

    public HISPj7KHQ7(Context context2) {
        this.context = context2;
    }

    public static void Wja3o2vx62(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException(C0810OooO0o.OooO0O0(cls.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null), "Expected instanceof GlideModule, but found: "));
            } catch (InstantiationException e) {
                eyd3OXAZgV(cls, e);
                throw null;
            } catch (IllegalAccessException e2) {
                eyd3OXAZgV(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                eyd3OXAZgV(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                eyd3OXAZgV(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    public static void eyd3OXAZgV(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    public final ArrayList HISPj7KHQ7() {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
            if (applicationInfo != null) {
                if (applicationInfo.metaData != null) {
                    if (Log.isLoggable(TAG, 2)) {
                        Log.v(TAG, "Got app info metadata: " + applicationInfo.metaData);
                    }
                    for (String next : applicationInfo.metaData.keySet()) {
                        if (GLIDE_MODULE_VALUE.equals(applicationInfo.metaData.get(next))) {
                            Wja3o2vx62(next);
                            throw null;
                        }
                    }
                    if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "Finished loading Glide modules");
                    }
                    return arrayList;
                }
            }
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Got null app info metadata");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            if (Log.isLoggable(TAG, 6)) {
                Log.e(TAG, "Failed to parse glide modules", e);
            }
        }
    }
}
