package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import org.json.JSONArray;
import org.json.JSONObject;

public class v4 {
    private final JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3556b = new Object();

    public v4(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public JSONObject a() {
        JSONObject deepCopy;
        synchronized (this.f3556b) {
            deepCopy = JsonUtils.deepCopy(this.a);
        }
        return deepCopy;
    }

    public List b(String str, List list) {
        List<String> stringList;
        synchronized (this.f3556b) {
            stringList = JsonUtils.getStringList(this.a, str, list);
        }
        return stringList;
    }

    public void c(String str) {
        synchronized (this.f3556b) {
            this.a.remove(str);
        }
    }

    public String toString() {
        String jSONObject;
        synchronized (this.f3556b) {
            jSONObject = this.a.toString();
        }
        return jSONObject;
    }

    public boolean a(String str) {
        boolean has;
        synchronized (this.f3556b) {
            has = this.a.has(str);
        }
        return has;
    }

    public Object b(String str) {
        Object opt;
        synchronized (this.f3556b) {
            opt = this.a.opt(str);
        }
        return opt;
    }

    public void a(C1505Wja3o2vx62 wja3o2vx62) {
        synchronized (this.f3556b) {
            wja3o2vx62.accept(this);
        }
    }

    public void b(String str, int i) {
        synchronized (this.f3556b) {
            JsonUtils.putInt(this.a, str, i);
        }
    }

    public Object a(C0761HISPj7KHQ7 hISPj7KHQ7) {
        Object apply;
        synchronized (this.f3556b) {
            apply = hISPj7KHQ7.apply(this);
        }
        return apply;
    }

    public void b(String str, long j) {
        synchronized (this.f3556b) {
            JsonUtils.putLong(this.a, str, j);
        }
    }

    public Boolean a(String str, Boolean bool) {
        Boolean bool2;
        synchronized (this.f3556b) {
            bool2 = JsonUtils.getBoolean(this.a, str, bool);
        }
        return bool2;
    }

    public void b(String str, String str2) {
        synchronized (this.f3556b) {
            JsonUtils.putString(this.a, str, str2);
        }
    }

    public float a(String str, float f) {
        float f2;
        synchronized (this.f3556b) {
            f2 = JsonUtils.getFloat(this.a, str, f);
        }
        return f2;
    }

    public int a(String str, int i) {
        int i2;
        synchronized (this.f3556b) {
            i2 = JsonUtils.getInt(this.a, str, i);
        }
        return i2;
    }

    public JSONArray a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        synchronized (this.f3556b) {
            jSONArray2 = JsonUtils.getJSONArray(this.a, str, jSONArray);
        }
        return jSONArray2;
    }

    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (this.f3556b) {
            jSONObject2 = JsonUtils.getJSONObject(this.a, str, jSONObject);
        }
        return jSONObject2;
    }

    public long a(String str, long j) {
        long j2;
        synchronized (this.f3556b) {
            j2 = JsonUtils.getLong(this.a, str, j);
        }
        return j2;
    }

    public String a(String str, String str2) {
        String string;
        synchronized (this.f3556b) {
            string = JsonUtils.getString(this.a, str, str2);
        }
        return string;
    }

    public List a(String str, List list) {
        List<Integer> integerList;
        synchronized (this.f3556b) {
            integerList = JsonUtils.getIntegerList(this.a, str, list);
        }
        return integerList;
    }

    public void a(String str, boolean z) {
        synchronized (this.f3556b) {
            JsonUtils.putBoolean(this.a, str, z);
        }
    }

    public void a(String str, Object obj) {
        synchronized (this.f3556b) {
            JsonUtils.putObject(this.a, str, obj);
        }
    }
}
