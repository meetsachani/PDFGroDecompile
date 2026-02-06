package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.uQ.vDE;
import com.bytedance.sdk.openadsdk.uQ.vDE.Is;
import java.lang.reflect.Method;
import java.util.List;

public class BusMonitorDependWrapper implements vDE {
    private vDE Is;
    private Handler vDE;

    public BusMonitorDependWrapper(vDE vde) {
        this.Is = vde;
    }

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", (Class[]) null);
            method.setAccessible(true);
            Object invoke = method.invoke((Object) null, (Object[]) null);
            return (Application) invoke.getClass().getMethod("getApplication", (Class[]) null).invoke(invoke, (Object[]) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Context getContext() {
        vDE vde = this.Is;
        return (vde == null || vde.getContext() == null) ? getReflectContext() : this.Is.getContext();
    }

    public Handler getHandler() {
        vDE vde = this.Is;
        if (vde != null && vde.getHandler() != null) {
            return this.Is.getHandler();
        }
        if (this.vDE == null) {
            this.vDE = new Handler(getSafeHandlerThread("pag_monitor", 0).getLooper());
        }
        return this.vDE;
    }

    public int getOnceLogCount() {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.getOnceLogCount();
        }
        return 20;
    }

    public int getOnceLogInterval() {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.getOnceLogInterval();
        }
        return 1000;
    }

    public HandlerThread getSafeHandlerThread(String str, int i) {
        HandlerThread safeHandlerThread;
        vDE vde = this.Is;
        if (vde != null && (safeHandlerThread = vde.getSafeHandlerThread(str, i)) != null) {
            return safeHandlerThread;
        }
        HandlerThread handlerThread = new HandlerThread("pag_monitor");
        handlerThread.start();
        return handlerThread;
    }

    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        vDE vde = this.Is;
        if (vde == null || (uploadIntervalTime = vde.getUploadIntervalTime()) < 1800000) {
            return 1800000;
        }
        return uploadIntervalTime;
    }

    public boolean isMonitorOpen() {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.isMonitorOpen();
        }
        return false;
    }

    public void onMonitorUpload(List<Is> list) {
        vDE vde = this.Is;
        if (vde != null) {
            vde.onMonitorUpload(list);
        }
    }
}
