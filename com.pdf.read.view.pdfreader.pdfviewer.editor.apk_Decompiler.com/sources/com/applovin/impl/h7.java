package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class h7 implements d4 {
    public final Set a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public final Set f3319b = new HashSet();
    private Uri c;
    private Uri d;
    private int e;
    private int f;

    public static h7 a(c8 c8Var, k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            c8 c2 = c8Var.c("StaticResource");
            if (c2 == null || !URLUtil.isValidUrl(c2.d())) {
                kVar.O();
                if (!o.a()) {
                    return null;
                }
                kVar.O().b("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
                return null;
            }
            h7 h7Var = new h7();
            h7Var.c = Uri.parse(c2.d());
            c8 b2 = c8Var.b("IconClickThrough");
            if (b2 != null && URLUtil.isValidUrl(b2.d())) {
                h7Var.d = Uri.parse(b2.d());
            }
            String str = (String) c8Var.a().get("width");
            int i = 0;
            int parseInt = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
            String str2 = (String) c8Var.a().get("height");
            if (str2 != null && Integer.parseInt(str2) > 0) {
                i = Integer.parseInt(str2);
            }
            int intValue = ((Integer) kVar.a(l4.x4)).intValue();
            if (parseInt <= 0 || i <= 0) {
                h7Var.f = intValue;
                h7Var.e = intValue;
            } else {
                double d2 = (double) (((float) parseInt) / ((float) i));
                int min = Math.min(Math.max(parseInt, i), intValue);
                if (parseInt >= i) {
                    h7Var.e = min;
                    h7Var.f = (int) (((double) min) / d2);
                } else {
                    h7Var.f = min;
                    h7Var.e = (int) (((double) min) * d2);
                }
            }
            return h7Var;
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public Set b() {
        return this.a;
    }

    public Uri c() {
        return this.d;
    }

    public int d() {
        return this.f;
    }

    public Uri e() {
        return this.c;
    }

    public Set f() {
        return this.f3319b;
    }

    public int g() {
        return this.e;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + e() + "', clickUri='" + c() + "', width=" + g() + ", height=" + d() + "}";
    }

    public static ImageView a(Uri uri, Context context, k kVar) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        ImageViewUtils.setImageUri(imageView, uri, kVar);
        return imageView;
    }

    public static h7 a(JSONObject jSONObject, k kVar) {
        l7 a2;
        l7 a3;
        Uri uri = null;
        if (jSONObject == null) {
            return null;
        }
        h7 h7Var = new h7();
        String string = JsonUtils.getString(jSONObject, "image_uri", (String) null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        h7Var.c = Uri.parse(string);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "click_trackers");
        for (int i = 0; i < OooO.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(OooO, i, (JSONObject) null);
            if (!(jSONObject2 == null || (a3 = l7.a(jSONObject2, kVar)) == null)) {
                h7Var.a.add(a3);
            }
        }
        JSONArray OooO2 = C3038OoooO.OooO(jSONObject, "view_trackers");
        for (int i2 = 0; i2 < OooO2.length(); i2++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(OooO2, i2, (JSONObject) null);
            if (!(jSONObject3 == null || (a2 = l7.a(jSONObject3, kVar)) == null)) {
                h7Var.f3319b.add(a2);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "click_uri", (String) null);
        if (StringUtils.isValidString(string2)) {
            uri = Uri.parse(string2);
        }
        h7Var.d = uri;
        h7Var.e = JsonUtils.getInt(jSONObject, "width", 0);
        h7Var.f = JsonUtils.getInt(jSONObject, "height", 0);
        return h7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (l7 a2 : this.a) {
            jSONArray.put(a2.a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (l7 a3 : this.f3319b) {
            jSONArray.put(a3.a());
        }
        JsonUtils.putJsonArray(jSONObject, "view_trackers", jSONArray2);
        Uri uri = this.c;
        String str = null;
        JsonUtils.putString(jSONObject, "image_uri", uri == null ? null : uri.toString());
        Uri uri2 = this.d;
        if (uri2 != null) {
            str = uri2.toString();
        }
        JsonUtils.putString(jSONObject, "click_uri", str);
        JsonUtils.putInt(jSONObject, "width", this.e);
        JsonUtils.putInt(jSONObject, "height", this.f);
        return jSONObject;
    }
}
