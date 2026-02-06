package com.applovin.impl.sdk.ad;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.adview.e;
import com.applovin.impl.d4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t3;
import com.applovin.impl.v4;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.b;
import java.util.ArrayList;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooo0O.C3436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public final class a extends b implements d4 {
    private final String m = o1();
    private final String n = s1();
    private final String o = r1();
    private final t3 p = new t3(this);

    public a(JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        super(jSONObject, jSONObject2, kVar);
    }

    public static a a(JSONObject jSONObject, k kVar) {
        JSONObject jSONObject2;
        if (jSONObject == null || (jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null)) == null) {
            return null;
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, b.JSON_KEY_ADS, new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject3, "html", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String string2 = JsonUtils.getString(jSONObject3, "video", "");
        JsonUtils.putString(jSONObject3, "html", JsonUtils.getString(jSONObject, "original_html_source", ""));
        JsonUtils.putString(jSONObject3, "video", JsonUtils.getString(jSONObject, "original_video_uri_string", ""));
        a aVar = new a(jSONObject3, jSONObject2, kVar);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "cached_ad_html_resources_urls");
        for (int i = 0; i < OooO.length(); i++) {
            Object objectAtIndex = JsonUtils.getObjectAtIndex(OooO, i, (Object) null);
            if (objectAtIndex instanceof String) {
                String str = (String) objectAtIndex;
                if (!TextUtils.isEmpty(str)) {
                    aVar.a(Uri.parse(str));
                }
            }
        }
        aVar.d(string);
        if (StringUtils.isValidString(string2)) {
            aVar.d(Uri.parse(string2));
        }
        return aVar;
    }

    private String r1() {
        return getStringFromAdObject("stream_url", "");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(v4 v4Var) {
        v4Var.b("html", this.m);
        v4Var.b("stream_url", this.o);
    }

    public boolean M0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    public boolean Q0() {
        return containsKeyForAdObject("stream_url");
    }

    public String S() {
        return this.n;
    }

    public void S0() {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.a((C1505Wja3o2vx62) new C3436HISPj7KHQ7(this, 0));
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html", this.m);
            JsonUtils.putString(this.adObject, "stream_url", this.o);
        }
    }

    public void d(String str) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("html", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html", str);
        }
    }

    public JSONObject getOriginalFullResponse() {
        JSONObject jSONObject;
        JSONObject deepCopy;
        v4 v4Var = this.synchronizedFullResponse;
        if (v4Var != null) {
            jSONObject = v4Var.a();
        } else {
            synchronized (this.fullResponseLock) {
                deepCopy = JsonUtils.deepCopy(this.fullResponse);
            }
            jSONObject = deepCopy;
        }
        JSONArray OooO = C3038OoooO.OooO(jSONObject, b.JSON_KEY_ADS);
        if (OooO.length() > 0) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(OooO, 0, new JSONObject());
            JsonUtils.putString(jSONObject2, "html", this.m);
            JsonUtils.putString(jSONObject2, "video", this.n);
            JsonUtils.putString(jSONObject2, "stream_url", this.o);
        }
        return jSONObject;
    }

    public boolean hasVideoUrl() {
        return w0() != null;
    }

    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.d0().e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    public Uri m() {
        String stringFromAdObject = getStringFromAdObject(CampaignEx.JSON_KEY_CLICK_URL, "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public Uri n0() {
        String stringFromAdObject = getStringFromAdObject("video_click_url", "");
        return StringUtils.isValidString(stringFromAdObject) ? Uri.parse(stringFromAdObject) : m();
    }

    public e.a n1() {
        return a(getIntFromAdObject("expandable_style", e.a.INVISIBLE.b()));
    }

    public String o1() {
        return getStringFromAdObject("html", "");
    }

    public float p1() {
        return getFloatFromAdObject("mraid_close_delay_graphic", 0.0f);
    }

    public String q1() {
        return this.o;
    }

    public String s1() {
        return getStringFromAdObject("video", "");
    }

    public boolean t1() {
        if (this.adObject.has("close_button_expandable_hidden")) {
            return getBooleanFromAdObject("close_button_expandable_hidden", Boolean.FALSE);
        }
        return true;
    }

    public void u1() {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.c("stream_url");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("stream_url");
        }
    }

    public Uri w0() {
        String r1 = r1();
        if (StringUtils.isValidString(r1)) {
            return Uri.parse(r1);
        }
        String s1 = s1();
        if (StringUtils.isValidString(s1)) {
            return Uri.parse(s1);
        }
        return null;
    }

    public t3 getAdEventTracker() {
        return this.p;
    }

    public void d(Uri uri) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("video", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "video", uri.toString());
        }
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "original_html_source", this.m);
        JsonUtils.putString(jSONObject, "original_video_uri_string", this.n);
        JsonUtils.putString(jSONObject, "original_video_stream_uri_string", this.o);
        ArrayList arrayList = new ArrayList();
        for (Uri uri : l()) {
            arrayList.add(uri.toString());
        }
        JsonUtils.putJsonArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray(arrayList));
        v4 v4Var = this.synchronizedFullResponse;
        if (v4Var != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", v4Var.a());
        } else {
            synchronized (this.fullResponseLock) {
                JsonUtils.putJSONObject(jSONObject, "full_response", this.fullResponse);
            }
        }
        return jSONObject;
    }
}
