package com.mbridge.msdk.setting;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

public class e {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, f> f5837b;

    public static class b {
        /* access modifiers changed from: private */
        public static final e a = new e();
    }

    public static e a() {
        return b.a;
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (this.f5837b == null) {
                    this.f5837b = new HashMap<>();
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject.getString(next);
                    f fVar = new f();
                    fVar.a(next);
                    fVar.b(string);
                    this.f5837b.put(next, fVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private e() {
        this.a = 6;
        this.f5837b = new HashMap<>();
    }

    public int a(String str) {
        HashMap<String, f> hashMap;
        f fVar;
        if (TextUtils.isEmpty(str) || (hashMap = this.f5837b) == null || !hashMap.containsKey(str) || (fVar = this.f5837b.get(str)) == null) {
            return 0;
        }
        int i = fVar.b() ? 1 : fVar.a() >= this.a ? 2 : 0;
        fVar.a(false);
        return i;
    }
}
