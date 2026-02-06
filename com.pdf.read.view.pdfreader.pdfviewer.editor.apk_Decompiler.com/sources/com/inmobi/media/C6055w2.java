package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.w2  reason: case insensitive filesystem */
public abstract class C6055w2 {
    public static final /* synthetic */ int a = 0;

    public static boolean a(Context context, String str) {
        if (str != null) {
            if (context != null) {
                try {
                    if (new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(context.getPackageManager()) != null) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            } else {
                Uri parse = Uri.parse(str);
                C8255OooO0o0.OooOO0o(parse, "parse(...)");
                return a(parse);
            }
        }
        return false;
    }

    public static final String b(Context context, C5990r7 r7Var, String str, String str2) {
        String str3;
        if (C6083y2.a(str)) {
            C8255OooO0o0.OooOO0(str);
            return a(context, r7Var, str, (String) null);
        }
        try {
            Uri parse = Uri.parse(str2);
            try {
                str3 = Intent.parseUri(str2, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused) {
                str3 = null;
            }
            if (SDKConstants.PARAM_INTENT.equals(parse.getScheme()) && C6083y2.a(str3)) {
                String decode = URLDecoder.decode(str3, C.UTF8_NAME);
                C8255OooO0o0.OooOO0o(decode, "decode(...)");
                return a(context, r7Var, decode, (String) null);
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, Aa aa, String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(aa, "redirectionValidator");
        C8255OooO0o0.OooOOO0(str2, "api");
        if (context == null) {
            return 7;
        }
        if (!aa.d()) {
            aa.a("EX_".concat(str2));
            return 8;
        }
        Intent parseUri = Intent.parseUri(str, 3);
        C8255OooO0o0.OooOO0o(parseUri, "parseUri(...)");
        String str3 = null;
        if ((resolveInfo != null ? resolveInfo.activityInfo : null) != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if ((activityInfo != null ? activityInfo.packageName : null) != null) {
                if (activityInfo != null) {
                    str3 = activityInfo.name;
                }
                if (str3 != null) {
                    parseUri.setClassName(activityInfo.packageName, activityInfo.name);
                }
            }
        }
        parseUri.setFlags(268435456);
        context.startActivity(parseUri);
        return 0;
    }

    public static ArrayList b(Context context, String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        ArrayList arrayList = new ArrayList();
        if (str.length() == 0 || context == null) {
            return arrayList;
        }
        Intent parseUri = Intent.parseUri(str, 3);
        C8255OooO0o0.OooOO0o(parseUri, "parseUri(...)");
        List<ResolveInfo> queryIntentActivityOptions = context.getPackageManager().queryIntentActivityOptions((ComponentName) null, (Intent[]) null, parseUri, 0);
        C8255OooO0o0.OooOO0o(queryIntentActivityOptions, "queryIntentActivityOptions(...)");
        for (ResolveInfo next : queryIntentActivityOptions) {
            if (next.activityInfo.exported) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static int a(Context context, String str, Aa aa, String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(aa, "redirectionValidator");
        C8255OooO0o0.OooOOO0(str2, "api");
        if (context == null) {
            return 7;
        }
        if (!aa.d()) {
            aa.a("EX_".concat(str2));
            return 8;
        }
        String str3 = null;
        try {
            Intent parseUri = Intent.parseUri(str, 0);
            parseUri.setFlags(268435456);
            context.startActivity(parseUri);
            return 0;
        } catch (ActivityNotFoundException e) {
            Uri parse = Uri.parse(str);
            try {
                str3 = Intent.parseUri(str, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused) {
            }
            if (SDKConstants.PARAM_INTENT.equals(parse.getScheme()) && str3 != null && str3.length() != 0) {
                return a(context, str3, aa, str2);
            }
            throw e;
        } catch (NullPointerException e2) {
            Uri parse2 = Uri.parse(str);
            try {
                str3 = Intent.parseUri(str, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused2) {
            }
            if (SDKConstants.PARAM_INTENT.equals(parse2.getScheme()) && str3 != null && str3.length() != 0) {
                return a(context, str3, aa, str2);
            }
            throw e2;
        }
    }

    public static String a(Context context, C5990r7 r7Var, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(r7Var, "redirectionValidator");
        if (context == null) {
            return null;
        }
        try {
            Intent parseUri = Intent.parseUri(str, 0);
            if (parseUri.resolveActivity(context.getPackageManager()) == null) {
                return b(context, r7Var, str2, str);
            }
            parseUri.setFlags(268435456);
            context.startActivity(parseUri);
            return str;
        } catch (Exception unused) {
            return b(context, r7Var, str2, str);
        }
    }

    public static boolean a(Uri uri) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return "http".equals(uri.getScheme()) || TournamentShareDialogURIBuilder.scheme.equals(uri.getScheme());
    }

    public static boolean a(String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        Uri parse = Uri.parse(str);
        C8255OooO0o0.OooOO0(parse);
        return a(parse) && !"play.google.com".equals(parse.getHost()) && !"market.android.com".equals(parse.getHost()) && !"market".equals(parse.getScheme());
    }
}
