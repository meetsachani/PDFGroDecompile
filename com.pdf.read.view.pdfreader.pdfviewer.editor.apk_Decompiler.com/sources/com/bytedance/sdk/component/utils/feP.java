package com.bytedance.sdk.component.utils;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.Method;

public class feP {
    private static String Is;

    public static boolean Is(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return TextUtils.equals(context.getApplicationContext().getPackageName(), vDE(context));
    }

    public static String vDE(Context context) {
        if (!TextUtils.isEmpty(Is)) {
            return Is;
        }
        String Is2 = Is();
        Is = Is2;
        if (!TextUtils.isEmpty(Is2)) {
            return Is;
        }
        String vDE = vDE();
        Is = vDE;
        if (!TextUtils.isEmpty(vDE)) {
            return Is;
        }
        return Is;
    }

    private static String Is() {
        try {
            return Application.getProcessName();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String vDE() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke((Object) null, (Object[]) null);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
