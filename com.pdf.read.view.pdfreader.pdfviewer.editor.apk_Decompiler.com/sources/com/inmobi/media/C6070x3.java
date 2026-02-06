package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.ResolveInfo;
import java.net.URISyntaxException;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.x3  reason: case insensitive filesystem */
public abstract class C6070x3 {
    public static int a(Context context, String str, Aa aa, String str2, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(aa, "redirectionValidator");
        C8255OooO0o0.OooOOO0(str2, "api");
        if (f5Var != null) {
            ((C5825g5) f5Var).c("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
        }
        if (str.length() != 0) {
            try {
                ArrayList b2 = C6055w2.b(context, str);
                if (!b2.isEmpty()) {
                    if (f5Var != null) {
                        ((C5825g5) f5Var).c("DeeplinkHandler", "Resolve Info " + ((ResolveInfo) b2.get(0)).activityInfo.name);
                    }
                    return a(context, str, (ResolveInfo) b2.get(0), aa, str2, f5Var);
                }
                if (f5Var != null) {
                    ((C5825g5) f5Var).c("DeeplinkHandler", " Resolve Info Empty");
                }
                try {
                    return C6055w2.a(context, str, aa, str2);
                } catch (ActivityNotFoundException unused) {
                    return a(context, str, (ResolveInfo) null, aa, str2, f5Var);
                } catch (NullPointerException unused2) {
                    return a(context, str, (ResolveInfo) null, aa, str2, f5Var);
                } catch (URISyntaxException unused3) {
                    if (f5Var == null) {
                        return 5;
                    }
                    ((C5825g5) f5Var).b("DeeplinkHandler", "uriSyntaxException");
                    return 5;
                } catch (SecurityException unused4) {
                    if (f5Var != null) {
                        ((C5825g5) f5Var).b("DeeplinkHandler", "SecurityException");
                    }
                    return 12;
                } catch (Exception e) {
                    if (f5Var != null) {
                        ((C5825g5) f5Var).b("DeeplinkHandler", "Exception: " + e);
                    }
                    return 9;
                }
            } catch (URISyntaxException unused5) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("DeeplinkHandler", "URISyntaxException for url: ".concat(str));
                }
                return 5;
            }
        } else if (f5Var == null) {
            return 2;
        } else {
            ((C5825g5) f5Var).c("DeeplinkHandler", "AppLink url is Empty or null");
            return 2;
        }
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, Aa aa, String str2, C5810f5 f5Var) {
        try {
            return C6055w2.a(context, str, resolveInfo, aa, str2);
        } catch (SecurityException unused) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("DeeplinkHandler", C5820g0.a("SecurityException for url: ", str));
            }
            return 12;
        } catch (ActivityNotFoundException unused2) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("DeeplinkHandler", C5820g0.a("ActivityNotFoundException for url: ", str));
            }
            return 6;
        } catch (NullPointerException unused3) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("DeeplinkHandler", C5820g0.a("NullPointerException for url: ", str));
            }
            return 13;
        } catch (URISyntaxException unused4) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("DeeplinkHandler", C5820g0.a("URISyntaxException for url: ", str));
            }
            return 5;
        } catch (Exception e) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("DeeplinkHandler", "Exception: " + e);
            }
            return 9;
        }
    }
}
