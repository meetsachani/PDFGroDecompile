package com.dropbox.core.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB;
import oOOO0O0O.o0O0o0Oo.C3845Wja3o2vx62;

public class AuthActivity extends Activity {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final String f4058b = "com.dropbox.core.android.AuthActivity";
    private static C3845Wja3o2vx62 c = new C3711cWbN6pumKk(23);
    private static final Object d = new Object();
    private static String e = null;
    private static String f = "www.dropbox.com";
    private static String g;
    private static String h;
    private static String[] i;
    private static String j;
    public static Intent o0000OO0;
    private String k;
    private String l;
    private String m;
    private String n;
    private String[] o;
    private String p;
    /* access modifiers changed from: private */
    public String q = null;
    private boolean r = false;

    public static void HISPj7KHQ7(AuthActivity authActivity, String str) {
        String str2;
        authActivity.getClass();
        Locale locale = Locale.getDefault();
        Locale locale2 = new Locale(locale.getLanguage(), locale.getCountry());
        String[] strArr = authActivity.o;
        int i2 = 0;
        String str3 = strArr.length > 0 ? strArr[0] : "0";
        String str4 = authActivity.k;
        String str5 = authActivity.m;
        String locale3 = locale2.toString();
        String str6 = authActivity.l;
        String[] strArr2 = {CampaignEx.JSON_KEY_AD_K, str4, dc.q, str3, "api", str5, "state", str};
        int i3 = C3827OyIbF7L6XB.HISPj7KHQ7;
        StringBuilder sb = new StringBuilder();
        sb.append(C3827OyIbF7L6XB.Wja3o2vx62(str6, "1/connect"));
        sb.append("?");
        StringBuilder sb2 = new StringBuilder();
        if (locale3 != null) {
            sb2.append("locale=");
            try {
                sb2.append(URLEncoder.encode(locale3, C.UTF8_NAME));
                str2 = d9.i.c;
            } catch (UnsupportedEncodingException e2) {
                throw SJowARcXwM.R7N8DF4OVS(e2, "UTF-8 should always be supported");
            }
        } else {
            str2 = "";
        }
        while (i2 < 8) {
            String str7 = strArr2[i2];
            String str8 = strArr2[i2 + 1];
            if (str7 != null) {
                if (str8 != null) {
                    sb2.append(str2);
                    try {
                        sb2.append(URLEncoder.encode(str7, C.UTF8_NAME));
                        sb2.append(d9.i.f4696b);
                        try {
                            sb2.append(URLEncoder.encode(str8, C.UTF8_NAME));
                            str2 = d9.i.c;
                        } catch (UnsupportedEncodingException e3) {
                            throw SJowARcXwM.R7N8DF4OVS(e3, "UTF-8 should always be supported");
                        }
                    } catch (UnsupportedEncodingException e4) {
                        throw SJowARcXwM.R7N8DF4OVS(e4, "UTF-8 should always be supported");
                    }
                }
                i2 += 2;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OooOO0(i2, "params[", "] is null").toString());
            }
        }
        sb.append(sb2.toString());
        authActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(sb.toString())));
    }

    public static void Wja3o2vx62(String str, String str2, String str3) {
        e = str;
        h = null;
        i = new String[0];
        j = null;
        if (str2 == null) {
            str2 = "www.dropbox.com";
        }
        f = str2;
        g = str3;
    }

    /* JADX WARNING: type inference failed for: r5v9, types: [android.content.DialogInterface$OnClickListener, java.lang.Object] */
    public static boolean eyd3OXAZgV(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("db-snfmf1s4hxosn5w://1/connect"));
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Class<AuthActivity> cls = AuthActivity.class;
        if (queryIntentActivities == null || queryIntentActivities.size() == 0) {
            throw new IllegalStateException("URI scheme in your app's manifest is not set up correctly. You should have a " + cls.getName() + " with the scheme: db-snfmf1s4hxosn5w");
        } else if (queryIntentActivities.size() > 1) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Security alert");
            builder.setMessage("Another app on your phone may be trying to pose as the app you are currently using. The malicious app can't access your account, but linking to Dropbox has been disabled as a precaution. Please contact support@dropbox.com.");
            builder.setPositiveButton("OK", new Object());
            builder.show();
            return false;
        } else {
            ResolveInfo resolveInfo = queryIntentActivities.get(0);
            if (resolveInfo != null && resolveInfo.activityInfo != null && context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            throw new IllegalStateException("There must be a " + cls.getName() + " within your app's package registered for your URI scheme (db-snfmf1s4hxosn5w). However, it appears that an activity in a different package is registered for that scheme instead. If you have multiple apps that all want to use the same accesstoken pair, designate one of them to do authentication and have the other apps launch it and then retrieve the token pair from it.");
        }
    }

    public final void onCreate(Bundle bundle) {
        String str;
        this.k = e;
        this.l = f;
        this.m = g;
        this.n = h;
        this.o = i;
        this.p = j;
        if (bundle == null) {
            str = null;
            o0000OO0 = null;
        } else {
            str = bundle.getString("SIS_KEY_AUTH_STATE_NONCE");
        }
        this.q = str;
        setTheme(16973840);
        super.onCreate(bundle);
    }

    public final void onNewIntent(Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        Intent intent2;
        if (this.q == null) {
            o0000OO0 = null;
            this.q = null;
            Wja3o2vx62((String) null, (String) null, (String) null);
            finish();
            return;
        }
        if (intent.hasExtra("ACCESS_TOKEN")) {
            str4 = intent.getStringExtra("ACCESS_TOKEN");
            str3 = intent.getStringExtra("ACCESS_SECRET");
            str2 = intent.getStringExtra("UID");
            str = intent.getStringExtra("AUTH_STATE");
        } else {
            Uri data = intent.getData();
            if (data == null || !"/connect".equals(data.getPath())) {
                str = null;
                str4 = null;
                str3 = null;
                str2 = null;
            } else {
                try {
                    str4 = data.getQueryParameter("oauth_token");
                    try {
                        str3 = data.getQueryParameter("oauth_token_secret");
                        try {
                            str2 = data.getQueryParameter("uid");
                        } catch (UnsupportedOperationException unused) {
                            str2 = null;
                            str = null;
                            intent2 = null;
                            o0000OO0 = intent2;
                            this.q = null;
                            Wja3o2vx62((String) null, (String) null, (String) null);
                            finish();
                        }
                        try {
                            str = data.getQueryParameter("state");
                        } catch (UnsupportedOperationException unused2) {
                            str = null;
                            intent2 = null;
                            o0000OO0 = intent2;
                            this.q = null;
                            Wja3o2vx62((String) null, (String) null, (String) null);
                            finish();
                        }
                    } catch (UnsupportedOperationException unused3) {
                        str3 = null;
                        str2 = null;
                        str = null;
                        if (str4 != null && !str4.equals("")) {
                        }
                        intent2 = null;
                        o0000OO0 = intent2;
                        this.q = null;
                        Wja3o2vx62((String) null, (String) null, (String) null);
                        finish();
                    }
                } catch (UnsupportedOperationException unused4) {
                    str4 = null;
                    str3 = null;
                    str2 = null;
                    str = null;
                    intent2 = null;
                    o0000OO0 = intent2;
                    this.q = null;
                    Wja3o2vx62((String) null, (String) null, (String) null);
                    finish();
                }
            }
        }
        if (str4 != null || !str4.equals("") || str3 == null || str3.equals("") || str2 == null || str2.equals("") || str == null || str.equals("")) {
            intent2 = null;
        } else if (!this.q.equals(str)) {
            o0000OO0 = null;
            this.q = null;
            Wja3o2vx62((String) null, (String) null, (String) null);
            finish();
            return;
        } else {
            intent2 = new Intent();
            intent2.putExtra("ACCESS_TOKEN", str4);
            intent2.putExtra("ACCESS_SECRET", str3);
            intent2.putExtra("UID", str2);
        }
        o0000OO0 = intent2;
        this.q = null;
        Wja3o2vx62((String) null, (String) null, (String) null);
        finish();
    }

    public final void onResume() {
        C3845Wja3o2vx62 wja3o2vx62;
        super.onResume();
        if (!isFinishing()) {
            if (this.q != null || this.k == null) {
                o0000OO0 = null;
                this.q = null;
                Wja3o2vx62((String) null, (String) null, (String) null);
                finish();
                return;
            }
            o0000OO0 = null;
            if (this.r) {
                Log.w(f4058b, "onResume called again before Handler run");
                return;
            }
            byte[] bArr = new byte[16];
            synchronized (d) {
                wja3o2vx62 = c;
            }
            (wja3o2vx62 != null ? c.a() : new SecureRandom()).nextBytes(bArr);
            StringBuilder sb = new StringBuilder("oauth2:");
            for (int i2 = 0; i2 < 16; i2++) {
                sb.append(String.format("%02x", new Object[]{Integer.valueOf(bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)}));
            }
            String sb2 = sb.toString();
            Intent intent = new Intent("com.dropbox.android.AUTHENTICATE_V2");
            intent.setPackage("com.dropbox.android");
            intent.putExtra("CONSUMER_KEY", this.k);
            intent.putExtra("CONSUMER_SIG", "");
            intent.putExtra("DESIRED_UID", this.n);
            intent.putExtra("ALREADY_AUTHED_UIDS", this.o);
            intent.putExtra("SESSION_ID", this.p);
            intent.putExtra("CALLING_PACKAGE", getPackageName());
            intent.putExtra("CALLING_CLASS", getClass().getName());
            intent.putExtra("AUTH_STATE", sb2);
            new Handler(Looper.getMainLooper()).post(new OooO00o(this, intent, sb2, false, 2));
            this.r = true;
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("SIS_KEY_AUTH_STATE_NONCE", this.q);
    }
}
