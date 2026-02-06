package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class pk {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5065b = "pk";
    private static final String c = "supersonic_shared_preferen";
    private static final String d = "version";
    private static final String e = "back_button_state";
    private static final String f = "search_keys";
    private static final String g = "^\\d+_\\d+$";
    private static pk h;
    private SharedPreferences a;

    private pk(Context context) {
        this.a = context.getSharedPreferences("supersonic_shared_preferen", 0);
    }

    public static synchronized pk a(Context context) {
        pk pkVar;
        synchronized (pk.class) {
            try {
                if (h == null) {
                    h = new pk(context);
                }
                pkVar = h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pkVar;
    }

    public static synchronized pk e() {
        pk pkVar;
        synchronized (pk.class) {
            pkVar = h;
        }
        return pkVar;
    }

    public mh.a b() {
        int parseInt = Integer.parseInt(this.a.getString(e, "2"));
        if (parseInt == 0) {
            return mh.a.None;
        }
        if (parseInt == 1) {
            return mh.a.Device;
        }
        return parseInt == 2 ? mh.a.Controller : mh.a.Controller;
    }

    public String c() {
        return this.a.getString("version", x4.f);
    }

    public List<String> d() {
        String string = this.a.getString(f, (String) null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            is isVar = new is(string);
            if (isVar.a(d9.h.R)) {
                try {
                    arrayList.addAll(isVar.a((JSONArray) isVar.b(d9.h.R)));
                } catch (JSONException e2) {
                    q9.d().a((Throwable) e2);
                    IronLog.INTERNAL.error(e2.toString());
                }
            }
        }
        return arrayList;
    }

    private boolean b(String str) {
        return str.matches(g);
    }

    public String a(String str) {
        String string = this.a.getString(str, (String) null);
        return string != null ? string : JsonUtils.EMPTY_JSON;
    }

    public void c(String str) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString(e, str);
        edit.apply();
    }

    public void d(String str) {
        if (!c().equalsIgnoreCase(str)) {
            SharedPreferences.Editor edit = this.a.edit();
            edit.putString("version", str);
            edit.apply();
        }
    }

    public void e(String str) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString(f, str);
        edit.apply();
    }

    public ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor edit = this.a.edit();
        for (String str : strArr) {
            if (b(str)) {
                arrayList.add(str);
                edit.remove(str);
            }
        }
        edit.apply();
        return arrayList;
    }

    public void a(String str, String str2) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString(str, str2);
        edit.apply();
    }

    public boolean a(String str, String str2, String str3) {
        String string = this.a.getString("ssaUserData", (String) null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.isNull(str2)) {
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
            if (jSONObject2.isNull(str3)) {
                return false;
            }
            jSONObject2.getJSONObject(str3).put("timestamp", str);
            SharedPreferences.Editor edit = this.a.edit();
            edit.putString("ssaUserData", jSONObject.toString());
            edit.apply();
            return true;
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }
}
