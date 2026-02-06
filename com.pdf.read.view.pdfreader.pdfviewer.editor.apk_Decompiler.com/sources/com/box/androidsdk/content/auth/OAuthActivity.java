package com.box.androidsdk.content.auth;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.Toast;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.facebook.R7N8DF4OVS;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o0O000Oo.OooO00o;
import oOOO0O0O.o0O000Oo.OooO0OO;
import oOOO0O0O.o0O000Oo.OyIbF7L6XB;
import oOOO0O0O.o0O000Oo.SJowARcXwM;

public class OAuthActivity extends Activity implements OooO0OO {
    private static Dialog i;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private boolean h;
    /* access modifiers changed from: private */
    public boolean j = false;
    private int k = 0;
    /* access modifiers changed from: private */
    public BoxSession l;
    private AtomicBoolean m = new AtomicBoolean(false);
    private BroadcastReceiver n = new R7N8DF4OVS(this, 8);

    public static Intent HISPj7KHQ7(Context context, BoxSession boxSession, boolean z) {
        String t = boxSession.t();
        String u = boxSession.u();
        String v = boxSession.v();
        Intent intent = new Intent(context, OAuthActivity.class);
        intent.putExtra("client_id", t);
        intent.putExtra("client_secret", u);
        if (!HISPj7KHQ7.BsUTWEAMAI(v)) {
            intent.putExtra(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, v);
        }
        intent.putExtra("loginviaboxapp", z);
        intent.putExtra("session", boxSession);
        if (!HISPj7KHQ7.BsUTWEAMAI(boxSession.e())) {
            intent.putExtra("restrictToUserId", boxSession.e());
        }
        return intent;
    }

    public final void BsUTWEAMAI(String str, String str2) {
        if (!this.m.getAndSet(true)) {
            SJowARcXwM();
            this.l.f().d(str2);
            new OooO00o(this, str).start();
        }
    }

    public final boolean DxDJysLV5r(C2446o00000Oo o00000oo) {
        Toast toast;
        if (o00000oo.o0000OO0 != 2) {
            if (!HISPj7KHQ7.BsUTWEAMAI((String) o00000oo.o0000OO)) {
                int i2 = o00000oo.o0000OO0;
                if (i2 == 1) {
                    Resources resources = getResources();
                    String string = resources.getString(2131624003);
                    String string2 = resources.getString(2131624025);
                    String string3 = resources.getString(2131624005);
                    toast = Toast.makeText(this, string + "\n" + string2 + ": " + string3, 1);
                    toast.show();
                    finish();
                    return true;
                } else if (i2 == 3) {
                    new AlertDialog.Builder(this).setTitle(2131624003).setMessage(2131624004).setPositiveButton(2131624022, new OyIbF7L6XB(this)).create().show();
                    return true;
                }
            }
            toast = Toast.makeText(this, 2131624003, 1);
            toast.show();
            finish();
            return true;
        }
        o00000oo.getClass();
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
        if (i != null) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB() {
        /*
            r1 = this;
            monitor-enter(r1)
            android.app.Dialog r0 = i     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0013
            boolean r0 = r0.isShowing()     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0013
            android.app.Dialog r0 = i     // Catch:{ IllegalArgumentException -> 0x0017 }
            r0.dismiss()     // Catch:{ IllegalArgumentException -> 0x0017 }
            goto L_0x0017
        L_0x0011:
            r0 = move-exception
            goto L_0x001c
        L_0x0013:
            android.app.Dialog r0 = i     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x001a
        L_0x0017:
            r0 = 0
            i = r0     // Catch:{ all -> 0x0011 }
        L_0x001a:
            monitor-exit(r1)
            return
        L_0x001c:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.auth.OAuthActivity.OyIbF7L6XB():void");
    }

    public final boolean R7N8DF4OVS() {
        return !this.h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.app.Dialog r0 = i     // Catch:{ Exception -> 0x0025 }
            if (r0 == 0) goto L_0x000f
            boolean r0 = r0.isShowing()     // Catch:{ Exception -> 0x0025 }
            if (r0 == 0) goto L_0x0023
            monitor-exit(r2)
            return
        L_0x000d:
            r0 = move-exception
            goto L_0x002a
        L_0x000f:
            r0 = 2131624001(0x7f0e0041, float:1.887517E38)
            java.lang.CharSequence r0 = r2.getText(r0)     // Catch:{ Exception -> 0x0025 }
            r1 = 2131624010(0x7f0e004a, float:1.8875188E38)
            java.lang.CharSequence r1 = r2.getText(r1)     // Catch:{ Exception -> 0x0025 }
            android.app.ProgressDialog r0 = android.app.ProgressDialog.show(r2, r0, r1)     // Catch:{ Exception -> 0x0025 }
            i = r0     // Catch:{ Exception -> 0x0025 }
        L_0x0023:
            monitor-exit(r2)
            return
        L_0x0025:
            r0 = 0
            i = r0     // Catch:{ all -> 0x000d }
            monitor-exit(r2)
            return
        L_0x002a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.auth.OAuthActivity.SJowARcXwM():void");
    }

    public final void cWbN6pumKk() {
        if (this.k != 1 && !getIntent().getBooleanExtra("disableAccountChoosing", false) && getFragmentManager().findFragmentByTag("choose_auth") == null) {
            ConcurrentHashMap OooO0o0 = SJowARcXwM.DxDJysLV5r().OooO0o0(this);
            if (HISPj7KHQ7.BsUTWEAMAI(getIntent().getStringExtra("restrictToUserId")) && OooO0o0 != null && OooO0o0.size() > 0) {
                FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
                beginTransaction.replace(2131296652, new Fragment(), "choose_auth");
                beginTransaction.addToBackStack("choose_auth");
                beginTransaction.commit();
            }
        }
        int i2 = this.k;
        if (i2 != 0) {
            if (i2 == 1) {
                Intent intent = new Intent("com.box.android.action.AUTHENTICATE_VIA_BOX_APP");
                List<ResolveInfo> queryIntentActivities = getPackageManager().queryIntentActivities(intent, 65600);
                if (queryIntentActivities != null && queryIntentActivities.size() >= 1) {
                    String string = getResources().getString(2131624021);
                    Iterator<ResolveInfo> it2 = queryIntentActivities.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ResolveInfo next = it2.next();
                        try {
                            if (string.equals(getPackageManager().getPackageInfo(next.activityInfo.packageName, 64).signatures[0].toCharsString())) {
                                intent.setPackage(next.activityInfo.packageName);
                                ConcurrentHashMap OooO0o02 = SJowARcXwM.DxDJysLV5r().OooO0o0(this);
                                if (OooO0o02 != null && OooO0o02.size() > 0) {
                                    ArrayList arrayList = new ArrayList(OooO0o02.size());
                                    for (Map.Entry entry : OooO0o02.entrySet()) {
                                        if (((BoxAuthentication$BoxAuthenticationInfo) entry.getValue()).g() != null) {
                                            arrayList.add(((BoxAuthentication$BoxAuthenticationInfo) entry.getValue()).g().j());
                                        }
                                    }
                                    if (arrayList.size() > 0) {
                                        intent.putStringArrayListExtra("boxusers", arrayList);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                intent = null;
                if (intent != null) {
                    intent.putExtra("client_id", this.c);
                    intent.putExtra(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, this.g);
                    if (!HISPj7KHQ7.BsUTWEAMAI(getIntent().getStringExtra("restrictToUserId"))) {
                        intent.putExtra("restrictToUserId", getIntent().getStringExtra("restrictToUserId"));
                    }
                    this.h = true;
                    startActivityForResult(intent, 1);
                    return;
                }
            } else {
                return;
            }
        }
        SJowARcXwM();
        C2371HISPj7KHQ7.OooOOo(findViewById(2131296653));
        throw null;
    }

    public final void finish() {
        CookieSyncManager.createInstance(this);
        CookieManager.getInstance().removeAllCookie();
        deleteDatabase("webview.db");
        deleteDatabase("webviewCache.db");
        File cacheDir = getCacheDir();
        HISPj7KHQ7.Wja3o2vx62(cacheDir);
        cacheDir.mkdir();
        if (!this.j) {
            SJowARcXwM.DxDJysLV5r().R7N8DF4OVS((BoxAuthentication$BoxAuthenticationInfo) null, (Exception) null);
        }
        super.finish();
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (-1 == i3 && 1 == i2) {
            String stringExtra = intent.getStringExtra("userId");
            String stringExtra2 = intent.getStringExtra("authcode");
            if (HISPj7KHQ7.cWbN6pumKk(stringExtra2) && !HISPj7KHQ7.cWbN6pumKk(stringExtra)) {
                BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = (BoxAuthentication$BoxAuthenticationInfo) SJowARcXwM.DxDJysLV5r().OooO0o0(this).get(stringExtra);
                if (boxAuthentication$BoxAuthenticationInfo != null) {
                    SJowARcXwM.DxDJysLV5r().BsUTWEAMAI(boxAuthentication$BoxAuthenticationInfo, this);
                    runOnUiThread(new oOOO0O0O.OooOO0o.R7N8DF4OVS(this, 18, boxAuthentication$BoxAuthenticationInfo, false));
                    return;
                }
                DxDJysLV5r(new C2446o00000Oo(0, ""));
            } else if (!HISPj7KHQ7.cWbN6pumKk(stringExtra2)) {
                BsUTWEAMAI(stringExtra2, (String) null);
            }
        } else if (i3 == 0) {
            finish();
        }
    }

    public final void onBackPressed() {
        if (getFragmentManager().findFragmentByTag("choose_auth") != null) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        setContentView(2131492901);
        registerReceiver(this.n, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.c = intent.getStringExtra("client_id");
        this.d = intent.getStringExtra("client_secret");
        this.e = intent.getStringExtra("device_id");
        this.f = intent.getStringExtra("device_name");
        this.g = intent.getStringExtra(ServerProtocol.DIALOG_PARAM_REDIRECT_URI);
        this.k = intent.getBooleanExtra("loginviaboxapp", false) ? 1 : 0;
        this.m.getAndSet(false);
        this.l = (BoxSession) intent.getSerializableExtra("session");
        if (bundle != null) {
            this.h = bundle.getBoolean("loggingInViaBoxApp");
        }
        BoxSession boxSession = this.l;
        if (boxSession != null) {
            boxSession.a(getApplicationContext());
            return;
        }
        BoxSession boxSession2 = new BoxSession(this, (String) null, this.c, this.d, this.g);
        this.l = boxSession2;
        boxSession2.b(this.e);
        this.l.c(this.f);
    }

    public final void onDestroy() {
        unregisterReceiver(this.n);
        this.m.set(false);
        OyIbF7L6XB();
        super.onDestroy();
    }

    public final void onResume() {
        super.onResume();
        if (R7N8DF4OVS()) {
            cWbN6pumKk();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("loggingInViaBoxApp", this.h);
        super.onSaveInstanceState(bundle);
    }
}
