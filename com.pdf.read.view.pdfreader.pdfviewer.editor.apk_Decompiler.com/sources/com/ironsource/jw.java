package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public class jw {
    private ArrayList<String> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private NetworkSettings f4868b;
    private JSONObject c = null;
    private boolean d = true;

    public static jw a() {
        return new jw();
    }

    public JSONObject b() {
        return this.c;
    }

    @Nullable
    public NetworkSettings c() {
        return this.f4868b;
    }

    public ArrayList<String> d() {
        return this.a;
    }

    public boolean e() {
        return this.d;
    }

    public void a(NetworkSettings networkSettings) {
        this.f4868b = networkSettings;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.add(str);
        }
    }

    public void a(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public void a(boolean z) {
        this.d = z;
    }
}
