package com.ironsource;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class fq {
    public static final String a = "com.google.market";

    /* renamed from: b  reason: collision with root package name */
    public static final String f4762b = "com.android.vending";
    public static final String c = "isInstalled";
    private static final String d = "fq";
    private static final ArrayList<String> e = new a();

    public class a extends ArrayList<String> {
        public a() {
            add(fq.a);
            add("com.android.vending");
        }
    }

    public class b extends JSONObject {
        final /* synthetic */ boolean a;

        public b(boolean z) throws JSONException {
            this.a = z;
            put("isInstalled", z);
        }
    }

    public enum c {
        GOOGLE_PLAY(2, new String[]{"com.android.vending"}),
        GOOGLE_MARKET(4, new String[]{fq.a}),
        SAMSUNG(5, new String[]{"com.sec.android.app.samsungapps"}),
        AMAZON(6, new String[]{"com.amazon.venezia"}),
        HUAWEI(7, new String[]{"com.huawei.appmarket"});
        
        private static final Map<String, c> h = null;
        private final int a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f4763b;

        static {
            h = new HashMap();
            for (c cVar : values()) {
                for (String put : cVar.d()) {
                    h.put(put, cVar);
                }
            }
        }

        private c(int i2, String[] strArr) {
            this.a = i2;
            this.f4763b = strArr;
        }

        /* access modifiers changed from: private */
        public int c() {
            return this.a;
        }

        /* access modifiers changed from: private */
        public String[] d() {
            return this.f4763b;
        }

        /* access modifiers changed from: private */
        public static ArrayList<String> b() {
            return new ArrayList<>(h.keySet());
        }
    }

    private static JSONObject a(Context context) {
        return a(context, e);
    }

    private static ArrayList<String> b(Context context) {
        List<ApplicationInfo> o = on.U().f().o(context);
        ArrayList<String> arrayList = new ArrayList<>();
        for (ApplicationInfo next : o) {
            if (next != null) {
                arrayList.add(next.packageName.toLowerCase(Locale.getDefault()));
            }
        }
        return arrayList;
    }

    public static Integer c(Context context) {
        JSONObject a2 = a(context, c.b());
        int i = 0;
        for (c cVar : c.values()) {
            String[] a3 = cVar.d();
            int length = a3.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    JSONObject optJSONObject = a2.optJSONObject(a3[i2]);
                    if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                        i = (int) (Math.pow(2.0d, (double) (cVar.c() - 1)) + ((double) i));
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        return Integer.valueOf(i);
    }

    public static boolean d(Context context) {
        JSONObject a2 = a(context);
        Iterator<String> keys = a2.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject = a2.optJSONObject(keys.next());
            if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                return true;
            }
        }
        return false;
    }

    private static JSONObject a(Context context, ArrayList<String> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList<String> b2 = b(context);
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                jSONObject.put(next, a(b2.contains(next.trim().toLowerCase(Locale.getDefault()))));
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            Log.d(d, "Error while extracting packages installation data");
        }
        return jSONObject;
    }

    private static JSONObject a(boolean z) throws JSONException {
        return new b(z);
    }
}
