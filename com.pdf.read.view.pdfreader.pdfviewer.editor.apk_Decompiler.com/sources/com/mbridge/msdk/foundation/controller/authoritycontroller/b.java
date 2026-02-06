package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class b {
    private static boolean h = true;
    private static boolean i = true;
    public ArrayList<String> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    protected AuthorityInfoBean f5527b;
    private int c = 3;
    private int d = 0;
    private int e = 0;
    private String f = "";
    private e g;

    public class a implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OnCompletionListener f5528b;

        public a(Context context, OnCompletionListener onCompletionListener) {
            this.a = context;
            this.f5528b = onCompletionListener;
        }

        public void run() {
            b.this.a(this.a);
            this.f5528b.onCompletion();
        }
    }

    /* renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.b$b  reason: collision with other inner class name */
    public class C0168b implements e.a {
        public C0168b() {
        }

        public void a() {
            b.this.k();
        }
    }

    public b() {
        h();
    }

    public static void b(boolean z) {
        i = z;
    }

    public static boolean i() {
        return h;
    }

    public static boolean j() {
        return i;
    }

    /* access modifiers changed from: private */
    public void k() {
        boolean c2 = this.g.c();
        b(this.g.b());
        d(c2 ? 1 : 2);
        this.f5527b.authDeviceIdStatus(c2 ? 1 : 0);
    }

    public abstract int a(g gVar, String str);

    public int c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.c;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        JSONArray jSONArray = new JSONArray();
        g c2 = h.b().c();
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("keyname", String.valueOf(this.a.get(i2)));
                jSONObject.put("client_status", a(this.a.get(i2)));
                jSONObject.put("server_status", a(c2, this.a.get(i2)));
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public void h() {
        AuthorityInfoBean authorityInfoBean = new AuthorityInfoBean();
        this.f5527b = authorityInfoBean;
        try {
            authorityInfoBean.authGenDataStatus(1);
            this.f5527b.authDeviceIdStatus(1);
            this.f5527b.authSerialIdStatus(1);
            this.f5527b.authOtherDataStatus(1);
            this.a.add(MBridgeConstans.AUTHORITY_GENERAL_DATA);
            this.a.add(MBridgeConstans.AUTHORITY_DEVICE_ID);
            this.a.add(MBridgeConstans.AUTHORITY_SERIAL_ID);
            this.a.add(MBridgeConstans.AUTHORITY_OTHER);
        } catch (Exception e2) {
            o0.b("SDKAuthorityController", e2.getMessage());
        }
    }

    private void d(int i2) {
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
        }
        this.c = i3;
    }

    public boolean b() {
        int i2 = this.c;
        return i2 == 1 || i2 == 3;
    }

    public void c(int i2) {
        this.e = i2;
    }

    public static void a(boolean z) {
        h = z;
    }

    public void b(int i2) {
        this.d = i2;
    }

    private void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f = str;
        }
    }

    public AuthorityInfoBean a() {
        AuthorityInfoBean authorityInfoBean = this.f5527b;
        if (authorityInfoBean != null) {
            return authorityInfoBean;
        }
        AuthorityInfoBean authorityInfoBean2 = new AuthorityInfoBean();
        authorityInfoBean2.a(1);
        return authorityInfoBean2;
    }

    public void a(int i2) {
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
        }
        this.c = i3;
        if (this.f5527b != null) {
            d(i2);
        }
    }

    public void a(Context context, OnCompletionListener onCompletionListener) {
        if (onCompletionListener != null) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(context, onCompletionListener));
        } else {
            a(context);
        }
    }

    public int a(String str) {
        AuthorityInfoBean authorityInfoBean;
        try {
            if (TextUtils.isEmpty(str) || (authorityInfoBean = this.f5527b) == null) {
                return 0;
            }
            return authorityInfoBean.getStatusByKey(str);
        } catch (Exception e2) {
            o0.b("SDKAuthorityController", e2.getMessage());
            return 0;
        }
    }

    public void a(String str, int i2) {
        if (!TextUtils.isEmpty(str) && this.f5527b != null) {
            str.getClass();
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1262204598:
                    if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1133763064:
                    if (str.equals(MBridgeConstans.AUTHORITY_ALL_INFO)) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -663505496:
                    if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1026848797:
                    if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1564683028:
                    if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    this.f5527b.authSerialIdStatus(i2);
                    return;
                case 1:
                    this.f5527b.a(i2);
                    return;
                case 2:
                    this.f5527b.authDeviceIdStatus(i2);
                    return;
                case 3:
                    this.f5527b.authGenDataStatus(i2);
                    return;
                case 4:
                    this.f5527b.authOtherDataStatus(i2);
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(Context context) {
        try {
            if (this.g == null) {
                e eVar = new e(context);
                this.g = eVar;
                eVar.a((e.a) new C0168b());
            }
            k();
        } catch (Throwable th) {
            o0.b("SDKAuthorityController", th.getMessage());
        }
    }
}
