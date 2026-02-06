package com.artifex.solib;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.artifex.solib.c;
import com.itextpdf.text.xml.xmp.PdfSchema;

public abstract class k {
    protected static j a;

    /* renamed from: b  reason: collision with root package name */
    private static ClipboardManager f3679b;
    private static ClipboardManager.OnPrimaryClipChangedListener c;
    private static int d;

    public interface a {
        void a(int i, int i2, int i3, String str, String str2, float f, float f2);
    }

    public static SOBitmap a(String str, int i, int i2) {
        return a.h(str) ? new b(i, i2) : new SOBitmap(i, i2);
    }

    public static int b() {
        return d;
    }

    public static d c(Activity activity) {
        return d.a(activity);
    }

    public static /* synthetic */ int d() {
        int i = d;
        d = i + 1;
        return i;
    }

    public static boolean e(Activity activity) {
        return b(activity).isTrackChangesEnabled();
    }

    public static boolean f(Activity activity, String str) {
        return b(activity).isDocTypeDoc(str);
    }

    public abstract SOBitmap a(int i, int i2);

    public abstract SODoc a(String str, l lVar, Context context);

    public static SOSecureFS a() {
        return SOLib.f();
    }

    public static SOLib b(Activity activity) {
        return SOLib.a(activity);
    }

    public static boolean c() {
        if (!ConfigOptions.a().i()) {
            return false;
        }
        j jVar = a;
        return jVar == null ? f3679b.hasPrimaryClip() : jVar.b();
    }

    public static boolean d(Activity activity, String str) {
        return b(activity).isDocTypePowerPoint(str);
    }

    public static boolean e(Activity activity, String str) {
        return a.c(str, PdfSchema.DEFAULT_XPATH_ID);
    }

    public static k a(Activity activity, String str) {
        return a.h(str) ? c(activity) : b(activity);
    }

    public static String b(Context context) {
        if (!ConfigOptions.a().i()) {
            return "";
        }
        j jVar = a;
        if (jVar == null) {
            return f3679b.hasPrimaryClip() ? f3679b.getPrimaryClip().getItemAt(0).coerceToText(context).toString() : "";
        }
        return jVar.a();
    }

    public static boolean c(Activity activity, String str) {
        return b(activity).isDocTypeExcel(str);
    }

    public static String[] d(Activity activity) {
        return b(activity).getVersionInfo();
    }

    public static void a(Context context) {
        f3679b = (ClipboardManager) context.getSystemService("clipboard");
        AnonymousClass2 r1 = new ClipboardManager.OnPrimaryClipChangedListener() {
            public void onPrimaryClipChanged() {
                if (k.c()) {
                    k.d();
                }
            }
        };
        c = r1;
        f3679b.addPrimaryClipChangedListener(r1);
    }

    public static boolean b(Activity activity, String str) {
        if (a.h(str)) {
            return false;
        }
        return b(activity).isDocTypeOther(str);
    }

    public static void a(SODoc sODoc, final a aVar) {
        ((c) sODoc).a((c.b) new c.b() {
            public void a(int i, int i2, int i3, String str, String str2, float f, float f2) {
                aVar.a(i, i2, i3, str, str2, f, f2);
            }
        });
    }

    public static void a(String str) {
        if (ConfigOptions.a().j() && str != null) {
            j jVar = a;
            if (jVar == null) {
                f3679b.setPrimaryClip(ClipData.newPlainText("text", str));
                return;
            }
            jVar.a(str);
        }
    }
}
