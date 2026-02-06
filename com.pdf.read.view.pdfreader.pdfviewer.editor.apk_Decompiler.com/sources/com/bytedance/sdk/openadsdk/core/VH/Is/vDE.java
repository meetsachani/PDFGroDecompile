package com.bytedance.sdk.openadsdk.core.VH.Is;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private static volatile vDE Is;
    private String Da = "";
    private long EM = System.currentTimeMillis();
    private final AtomicBoolean Eq = new AtomicBoolean(false);
    private boolean PLq = false;
    private String VH = "";
    private String bTR = "";
    private long eV = 0;
    private boolean nO = false;
    private long rJU = 0;
    private final ArrayList<String> vDE = new ArrayList<>();

    public static vDE Is(Application application) {
        if (Is == null) {
            synchronized (vDE.class) {
                try {
                    if (Is == null) {
                        vDE vde = new vDE();
                        Is = vde;
                        vde.nO = Is((Context) application);
                        Is.PLq = Is(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        Is.Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void vDE(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.vDE.contains(localClassName)) {
            this.vDE.remove(localClassName);
        }
        if (this.vDE.size() == 0) {
            this.EM = System.currentTimeMillis();
            this.Eq.set(true);
            this.Da = localClassName;
        }
    }

    private static int Is(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static boolean Is(Context context) {
        ApplicationInfo applicationInfo;
        if (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) {
            return false;
        }
        return true;
    }

    public void Is(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.vDE.size() == 0) {
            this.bTR = localClassName;
            this.eV = System.currentTimeMillis();
            this.rJU = System.currentTimeMillis() - this.EM;
            this.Eq.set(false);
        }
        if (!this.vDE.contains(localClassName)) {
            this.vDE.add(localClassName);
        }
        if (!localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") && !localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            this.VH = localClassName;
        }
    }

    private void Is() {
        int size;
        boolean z = true;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", (Class[]) null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke((Object) null, (Object[]) null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(invoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField(d9.h.h0);
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i = 0; i < size; i++) {
                    Object valueAt = arrayMap.valueAt(i);
                    if (!((Boolean) declaredField2.get(valueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(valueAt)).getLocalClassName();
                        if (!this.vDE.contains(localClassName)) {
                            this.vDE.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.Eq;
                if (this.vDE.size() > 0) {
                    z = false;
                }
                atomicBoolean.set(z);
            }
        } catch (Throwable unused) {
        }
    }

    public String Is(String str, long j, int i) {
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.eV;
        long j3 = currentTimeMillis - j;
        int i2 = j3 < 500 ? 1 : 0;
        if (this.Eq.get() && this.PLq) {
            i2 |= 2;
        }
        if (!this.Eq.get() && this.rJU >= 5000 && j2 < 1000) {
            i2 = this.Da.equals(this.VH) ? i2 | 4 : i2 | 8;
        }
        try {
            str2 = new JSONObject().put("rst", i2).put("adtag", str).put("bakdur", this.rJU).put("rit", i).put("poptime", j2).put("unlocktime", j3).put("bakground", this.Eq).put("alert", this.PLq).put(NotificationCompat.CATEGORY_SYSTEM, this.nO).put("actsize", this.vDE.size()).put("mutiproc", com.bytedance.sdk.openadsdk.multipro.vDE.Eq()).toString();
        } catch (JSONException unused) {
            str2 = "";
        }
        this.bTR = "";
        this.rJU = 0;
        this.eV = 0;
        this.EM = System.currentTimeMillis();
        return str2;
    }
}
