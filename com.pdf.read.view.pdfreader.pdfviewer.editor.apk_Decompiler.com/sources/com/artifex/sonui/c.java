package com.artifex.sonui;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class c {
    public static AppFile a() {
        return a("AppFileGoogleDrive");
    }

    public static AppFile b() {
        return a("AppFileBox");
    }

    public static AppFile c() {
        return a("AppFileDropbox");
    }

    private static AppFile a(String str) {
        StringBuilder sb;
        String str2;
        try {
            return (AppFile) Class.forName("com.artifex.sonui." + str).getConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (LinkageError unused) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str2 = " LinkageError";
            sb.append(str2);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (InstantiationException unused2) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str2 = " InstantiationException";
            sb.append(str2);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (NoSuchMethodException unused3) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str2 = " NoSuchMethodException";
            sb.append(str2);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (SecurityException unused4) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str2 = " SecurityException";
            sb.append(str2);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (IllegalAccessException unused5) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str2 = " IllegalAccessException";
            sb.append(str2);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (InvocationTargetException unused6) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str2 = " InvocationTargetException";
            sb.append(str2);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (ClassNotFoundException unused7) {
            Log.i("AppFileUtilites", "getAppFile: " + str + " ClassNotFoundException");
            return null;
        }
    }

    public static AppFile b(String str, String str2, boolean z, boolean z2) {
        return a("AppFileBox", str, str2, z, z2);
    }

    public static AppFile c(String str, String str2, boolean z, boolean z2) {
        return a("AppFileDropbox", str, str2, z, z2);
    }

    private static AppFile a(String str, String str2, String str3, boolean z, boolean z2) {
        String str4;
        StringBuilder sb;
        Class<String> cls = String.class;
        try {
            Class<?> cls2 = Class.forName("com.artifex.sonui." + str);
            Class cls3 = Boolean.TYPE;
            return (AppFile) cls2.getConstructor(new Class[]{cls, cls, cls3, cls3}).newInstance(new Object[]{str2, str3, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } catch (LinkageError unused) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str4 = " LinkageError";
            sb.append(str4);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (InstantiationException unused2) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str4 = " InstantiationException";
            sb.append(str4);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (NoSuchMethodException unused3) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str4 = " NoSuchMethodException";
            sb.append(str4);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (SecurityException unused4) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str4 = " SecurityException";
            sb.append(str4);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (IllegalAccessException unused5) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str4 = " IllegalAccessException";
            sb.append(str4);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (InvocationTargetException unused6) {
            sb = C2371HISPj7KHQ7.OooOO0o("getAppFile: ", str);
            str4 = " InvocationTargetException";
            sb.append(str4);
            Log.e("AppFileUtilites", sb.toString());
            return null;
        } catch (ClassNotFoundException unused7) {
            Log.i("AppFileUtilites", "getAppFile: " + str + " ClassNotFoundException");
            return null;
        }
    }

    public static AppFile a(String str, String str2, boolean z, boolean z2) {
        return a("AppFileGoogleDrive", str, str2, z, z2);
    }

    public static boolean a(String str, Object obj) {
        try {
            if (!Class.forName("com.artifex.sonui." + str).isInstance(obj)) {
                return false;
            }
            Log.d("isInstance", "Object is iostance of " + str);
            return true;
        } catch (LinkageError unused) {
            Log.e("AppFileUtilites", "isInstance: LinkageError");
            return false;
        } catch (ClassNotFoundException unused2) {
            Log.i("AppFileUtilites", "isInstance: ClassNotFoundException");
            return false;
        }
    }
}
