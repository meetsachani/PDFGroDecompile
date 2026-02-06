package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import com.google.android.gms.common.GoogleApiAvailability;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0o0.C0621OooO0oO;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1658OooO0oO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7065OooOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import retrofit2.HttpException;

public abstract class HISPj7KHQ7 {
    public static final String BsUTWEAMAI(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        return string;
    }

    public static final String DxDJysLV5r(Context context, String str, int i, Object... objArr) {
        Locale locale;
        C8255OooO0o0.OooOOO0(context, "<this>");
        boolean z = false;
        if (str == null || !OooOO0.o0Oo0oo(str, "-", false)) {
            if (str == null) {
                str = "en";
            }
            locale = new Locale(str);
        } else {
            List o0000OO = OooOO0.o0000OO(str, new String[]{"-"}, 0, 6);
            locale = new Locale((String) o0000OO.get(0), (String) o0000OO.get(1));
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        Resources resources = context.createConfigurationContext(configuration).getResources();
        C8255OooO0o0.OooOO0o(resources, "getResources(...)");
        if (objArr.length == 0) {
            z = true;
        }
        if (!z) {
            String string = resources.getString(i, Arrays.copyOf(objArr, objArr.length));
            C8255OooO0o0.OooOO0(string);
            return string;
        }
        String string2 = resources.getString(i);
        C8255OooO0o0.OooOO0(string2);
        return string2;
    }

    public static final void HISPj7KHQ7(int i) {
        if (i != -1) {
            if (i == 1) {
                C0621OooO0oO.OooOOOo(1);
            } else if (i == 2) {
                C0621OooO0oO.OooOOOo(2);
            } else if (Build.VERSION.SDK_INT >= 29) {
                C0621OooO0oO.OooOOOo(-1);
            } else {
                C0621OooO0oO.OooOOOo(3);
            }
        } else if (Build.VERSION.SDK_INT >= 29) {
            C0621OooO0oO.OooOOOo(-1);
        } else {
            C0621OooO0oO.OooOOOo(3);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o000oOoO.HISPj7KHQ7, java.lang.Object] */
    public static final void OooO00o(Activity activity, Uri uri) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        C1656OooO0o oooO0o = new C1656OooO0o();
        ? obj = new Object();
        obj.Wja3o2vx62(Wja3o2vx62.getColor(activity, R.color.app_color));
        oooO0o.cWbN6pumKk(obj.HISPj7KHQ7());
        oooO0o.OooO0oO(true);
        oooO0o.OooO0Oo(true);
        C1658OooO0oO HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
        if (uri != null) {
            try {
                HISPj7KHQ7.HISPj7KHQ7(activity, uri);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                String string = activity.getResources().getString(R.string.browser_not_available);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                C8255OooO0o0.OooooOO(activity, 0, string);
            }
        }
    }

    public static final void OooO0O0(Context context, int i, long j, Throwable th) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        try {
            TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - j);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(Wja3o2vx62(context, th), context.getResources().getString(R.string.api_fail_) + context.getResources().getString(i));
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [com.pdf.read.view.pdfreader.pdfviewer.editor.base.manager.HISPj7KHQ7, java.lang.Object] */
    public static final void OooO0OO(int i, Context context) {
        if (context != null) {
            boolean z = true;
            if (context.getResources().getConfiguration().orientation != 1) {
                z = false;
            }
            if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.manager.HISPj7KHQ7.instance == null) {
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.manager.HISPj7KHQ7.instance = new Object();
            }
            C8255OooO0o0.OooOO0(com.pdf.read.view.pdfreader.pdfviewer.editor.base.manager.HISPj7KHQ7.instance);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.manager.HISPj7KHQ7.eyd3OXAZgV(context, i, z);
        }
    }

    public static final void OooO0Oo(int i, Context context) {
        if (context != null) {
            try {
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 DxDJysLV5r = com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r();
                DxDJysLV5r.BsUTWEAMAI(new Bundle(), context.getResources().getString(R.string.screen_visit_prefix) + context.getResources().getString(i));
            } catch (Exception unused) {
            }
        }
    }

    public static final void OooO0o(Bundle bundle, String str) {
        if (C3595DxDJysLV5r.OooOOO0(str)) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(bundle, String.valueOf(str));
        }
    }

    public static final void OooO0o0(Context context, int i, Bundle bundle) {
        if (context != null) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 DxDJysLV5r = com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r();
            String string = context.getResources().getString(i);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            DxDJysLV5r.BsUTWEAMAI(bundle, string);
        }
    }

    public static final void OooO0oO(Context context, int i, PermissionEventType permissionEventType, boolean z) {
        C8255OooO0o0.OooOOO0(permissionEventType, "permission");
        if (context != null) {
            String perm = permissionEventType.getPerm();
            if (perm.length() != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(perm);
                sb.append('_');
                sb.append(z ? C3607eyd3OXAZgV.OooOo0o(R.string.event_key_allow, context) : C3607eyd3OXAZgV.OooOo0o(R.string.event_key_denied, context));
                OooO0o(C8258OooOO0.OooO00o(new Pair(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_action, context), sb.toString())), C3607eyd3OXAZgV.OooOo0o(i, context).concat("_permission"));
            }
        }
    }

    public static final void OooO0oo(Context context, Function3 function3) {
        if (context != null) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new EventExtKt$sessionEvent$1(context, function3, (C9872eyd3OXAZgV<? super EventExtKt$sessionEvent$1>) null), 3);
        }
    }

    public static final boolean OyIbF7L6XB(Context context) {
        NetworkCapabilities networkCapabilities;
        C8255OooO0o0.OooOOO0(context, "<this>");
        Object systemService = context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
    }

    public static final String R7N8DF4OVS(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        try {
            String language = context.getResources().getConfiguration().getLocales().get(0).getLanguage();
            C8255OooO0o0.OooOO0(language);
            return language;
        } catch (Exception unused) {
            return C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_code, context);
        }
    }

    public static final void SJowARcXwM(Activity activity, C7065OooOoo oooOoo) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        GoogleApiAvailability instance = GoogleApiAvailability.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance(...)");
        int isGooglePlayServicesAvailable = instance.isGooglePlayServicesAvailable(activity);
        if (isGooglePlayServicesAvailable == 0) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AppExtKt$isPlayStoreEnable$1(activity, oooOoo, (C9872eyd3OXAZgV<? super AppExtKt$isPlayStoreEnable$1>) null), 3);
        } else if (instance.isUserResolvableError(isGooglePlayServicesAvailable)) {
            oooOoo.invoke(Boolean.FALSE);
        } else {
            oooOoo.invoke(Boolean.FALSE);
        }
    }

    public static final Bundle Wja3o2vx62(Context context, Throwable th) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        Bundle bundle = new Bundle();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.event_key_failed_code, context);
        Integer valueOf = th instanceof HttpException ? Integer.valueOf(((HttpException) th).code()) : null;
        bundle.putString(OooOo0o, String.valueOf(valueOf != null ? valueOf.intValue() : 0));
        bundle.putString(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_failed_reason, context), th.getMessage());
        return bundle;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r2 = (r2 = r2.getResources()).getConfiguration();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean cWbN6pumKk(android.content.Context r2) {
        /*
            r0 = 0
            if (r2 == 0) goto L_0x0015
            android.content.res.Resources r2 = r2.getResources()
            if (r2 == 0) goto L_0x0015
            android.content.res.Configuration r2 = r2.getConfiguration()
            if (r2 == 0) goto L_0x0015
            int r2 = r2.orientation
            r1 = 2
            if (r2 != r1) goto L_0x0015
            r0 = 1
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.cWbN6pumKk(android.content.Context):boolean");
    }

    public static String eyd3OXAZgV(long j) {
        Locale locale = Locale.getDefault();
        C8255OooO0o0.OooOOO0(locale, "locale");
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        String format = new SimpleDateFormat("dd-MM-yyyy", locale).format(instance.getTime());
        C8255OooO0o0.OooOO0o(format, "format(...)");
        return format;
    }
}
