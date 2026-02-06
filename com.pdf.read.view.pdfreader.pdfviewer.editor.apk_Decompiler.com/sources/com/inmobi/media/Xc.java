package com.inmobi.media;

import android.util.Log;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class Xc {
    public static final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor();

    public static final String a(Thread thread, Throwable th) {
        C8255OooO0o0.OooOOO0(th, "error");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", th.getClass().getSimpleName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("stack", Log.getStackTraceString(th));
            if (thread != null) {
                jSONObject.put("thread", thread.getName());
            }
            long currentTimeMillis = System.currentTimeMillis();
            StackTraceElement[] stackTrace = th.getStackTrace();
            C8255OooO0o0.OooOO0o(stackTrace, "getStackTrace(...)");
            boolean b2 = b(stackTrace);
            C6058w5.a(jSONObject, b2, currentTimeMillis);
            CrashConfig crashConfig = C6090y9.a;
            C6090y9.a(jSONObject, th instanceof OutOfMemoryError, b2, currentTimeMillis);
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e) {
            e.toString();
            return "";
        }
    }

    public static final boolean b(StackTraceElement[] stackTraceElementArr) {
        C8255OooO0o0.OooOOO0(stackTraceElementArr, "<this>");
        Regex regex = new Regex("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)");
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            Class<InMobiInterstitial.a> cls = InMobiInterstitial.a.class;
            if (a(stackTraceElementArr[i], (Class) cls.getSuperclass()) || a(stackTraceElementArr[i], (Class) cls) || a(stackTraceElementArr[i], InMobiNative.NativeCallbacks.class)) {
                break;
            }
            Class<InMobiBanner.a> cls2 = InMobiBanner.a.class;
            if (a(stackTraceElementArr[i], (Class) cls2) || a(stackTraceElementArr[i], (Class) cls2.getSuperclass())) {
                break;
            }
            Class<InMobiSdk> cls3 = InMobiSdk.class;
            if (C8255OooO0o0.OooO0o(stackTraceElementArr[i].getClassName(), cls3.getName()) && C8255OooO0o0.OooO0o(stackTraceElementArr[i].getMethodName(), cls3.getDeclaredMethod("a", new Class[]{SdkInitializationListener.class, String.class}).getName())) {
                break;
            }
            String className = stackTraceElementArr[i].getClassName();
            C8255OooO0o0.OooOO0o(className, "getClassName(...)");
            if (OooOO0.o0Oo0oo(className, C5823g3.class.getName(), false)) {
                break;
            }
            String className2 = stackTraceElementArr[i].getClassName();
            C8255OooO0o0.OooOO0o(className2, "getClassName(...)");
            if (regex.containsMatchIn(className2)) {
                return true;
            }
        }
        return false;
    }

    public static final String a(StackTraceElement[] stackTraceElementArr) {
        C8255OooO0o0.OooOOO0(stackTraceElementArr, "<this>");
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append(stackTraceElement.toString());
            sb.append(10);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    public static final boolean a(C6072x5 x5Var) {
        C8255OooO0o0.OooOOO0(x5Var, "<this>");
        if (x5Var instanceof C5838h3) {
            StackTraceElement[] stackTraceElementArr = ((C5838h3) x5Var).g;
            if (stackTraceElementArr != null) {
                return b(stackTraceElementArr);
            }
            C8255OooO0o0.Ooooo00("stackTrace");
            throw null;
        }
        if (x5Var instanceof C5746b1) {
            C5746b1 b1Var = (C5746b1) x5Var;
            if (b1Var.g == 6) {
                return new Regex("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)").containsMatchIn(b1Var.h);
            }
        } else if (x5Var instanceof zd) {
            return b(((zd) x5Var).g);
        }
        return false;
    }

    public static final boolean a(StackTraceElement stackTraceElement, Class cls) {
        C8255OooO0o0.OooOOO0(stackTraceElement, "<this>");
        if (cls != null && C8255OooO0o0.OooO0o(stackTraceElement.getClassName(), cls.getName())) {
            Method[] declaredMethods = PublisherCallbacks.class.getDeclaredMethods();
            C8255OooO0o0.OooOO0o(declaredMethods, "getDeclaredMethods(...)");
            for (Method name : declaredMethods) {
                if (C8255OooO0o0.OooO0o(stackTraceElement.getMethodName(), name.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
