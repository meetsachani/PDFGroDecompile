package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;

public abstract class l0 {
    private static final a a = new a("Age Restricted User", n4.p);

    /* renamed from: b  reason: collision with root package name */
    private static final a f3345b = new a("Has User Consent", n4.o);
    private static final a c = new a("\"Do Not Sell\"", n4.q);

    public static class a {
        /* access modifiers changed from: private */
        public final String a;

        /* renamed from: b  reason: collision with root package name */
        private final n4 f3346b;

        public a(String str, n4 n4Var) {
            this.a = str;
            this.f3346b = n4Var;
        }

        public Boolean b(Context context) {
            if (context != null) {
                return (Boolean) o4.a(this.f3346b, (Object) null, context);
            }
            o.h("AppLovinSdk", "Failed to get value for key: " + this.f3346b);
            return null;
        }

        public String a() {
            return this.a;
        }

        public String a(Context context) {
            Boolean b2 = b(context);
            return b2 != null ? b2.toString() : "No value set";
        }
    }

    public static a a() {
        return c;
    }

    public static a b() {
        return f3345b;
    }

    public static a c() {
        return a;
    }

    public static boolean a(boolean z, Context context) {
        return a(n4.q, Boolean.valueOf(z), context);
    }

    public static boolean b(boolean z, Context context) {
        return a(n4.o, Boolean.valueOf(z), context);
    }

    public static String a(Context context) {
        return a(f3345b, context) + a(c, context);
    }

    private static boolean a(n4 n4Var, Boolean bool, Context context) {
        if (context == null) {
            o.h("AppLovinSdk", "Failed to update compliance value for key: " + n4Var);
            return false;
        }
        try {
            Boolean bool2 = (Boolean) o4.a(n4Var, (Object) null, context);
            o4.b(n4Var, (Object) bool, context);
            if (bool2 == null) {
                return true;
            }
            if (bool2 != bool) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            o.c("ComplianceManager", "Unable to update compliance", th);
            k kVar = k.C0;
            if (kVar != null) {
                kVar.E().a("ComplianceManager", "updateCompliance", th);
            }
            return false;
        }
    }

    private static String a(a aVar, Context context) {
        return "\n" + aVar.a + " - " + aVar.a(context);
    }
}
