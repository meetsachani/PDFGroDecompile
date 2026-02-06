package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.j1  reason: case insensitive filesystem */
public abstract class C5866j1 {
    public static boolean a(Context context, String str, Aa aa, String str2, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(aa, "redirectionValidator");
        C8255OooO0o0.OooOOO0(str2, "api");
        if (f5Var != null) {
            ((C5825g5) f5Var).c("AppstoreLinkHandler", "In appStoreLinkHandled");
        }
        if (str.length() != 0) {
            Uri parse = Uri.parse(str);
            if ("market".equals(parse.getScheme()) || "play.google.com".equals(parse.getHost()) || "market.android.com".equals(parse.getHost())) {
                Uri parse2 = Uri.parse(str);
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    if (!aa.d()) {
                        aa.a("EX_".concat(str2));
                        return false;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", parse2);
                        intent.setPackage("com.android.vending");
                        intent.addFlags(268435456);
                        context.startActivity(intent);
                        if (f5Var != null) {
                            ((C5825g5) f5Var).c("AppstoreLinkHandler", "Playstore link handled successfully");
                        }
                        return true;
                    } catch (Exception e) {
                        if (f5Var == null) {
                            return false;
                        }
                        ((C5825g5) f5Var).c("AppstoreLinkHandler", Ed.a(e, new StringBuilder("Error message in processing appStoreLinkHandling: ")));
                        return false;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.printStackTrace();
                    int a = C6070x3.a(context, str, aa, str2, f5Var);
                    if (a != 0 && a != 1) {
                        return false;
                    }
                    if (f5Var != null) {
                        ((C5825g5) f5Var).c("AppstoreLinkHandler", "Playstore link handled successfully");
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
