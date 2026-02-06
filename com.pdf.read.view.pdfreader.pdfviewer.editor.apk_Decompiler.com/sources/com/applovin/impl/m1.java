package com.applovin.impl;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONObject;

public class m1 extends z1 {
    private JSONObject i;

    public m1(k kVar) {
        super(kVar, y1.b.ERROR);
    }

    public void a(String str, Throwable th) {
        a(str, th, (Map) new HashMap());
    }

    public void b() {
        this.i = JsonUtils.deserialize((String) this.a.a(l4.I));
    }

    public void a(String str, String str2, Throwable th) {
        a(str, str2, th, (Map) new HashMap());
    }

    public void a(String str, String str2, Throwable th, Map map) {
        a(C0810OooO0o.OooO0oo(str, ":", str2), th, map);
    }

    public void a(String str, Throwable th, Map map) {
        map.put("source", str);
        map.put("top_main_method", th.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        for (Throwable th2 : th.getSuppressed()) {
            HashMap hashMap = new HashMap();
            CollectionUtils.putStringIfValid("source", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            CollectionUtils.putStringIfValid("suppressed_throwable", th2.toString(), hashMap);
            arrayList.add(hashMap);
        }
        a(y1.s0, (List) arrayList, 0);
    }

    public void a(String str, String str2, b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("source", str);
        hashMap.put("error_message", str2);
        if (bVar != null) {
            hashMap.putAll(a2.a((AppLovinAdImpl) bVar));
            hashMap.putAll(a2.a(bVar));
            boolean Q0 = bVar.Q0();
            hashMap.put("is_video_stream", String.valueOf(Q0));
            if (!Q0 || !(bVar instanceof a)) {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, bVar.S(), hashMap);
            } else {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, ((a) bVar).q1(), hashMap);
            }
        }
        d(y1.x0, (Map) hashMap);
    }

    public void a(String str, String str2, int i2, String str3) {
        List a = a(str2);
        boolean z = a != null;
        if (z && a.contains(Integer.valueOf(i2))) {
            return;
        }
        if (z || i2 >= 400) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("source", str);
            hashMap.put("url", StringUtils.emptyIfNull(str2));
            hashMap.put("code", String.valueOf(i2));
            hashMap.put("error_message", a2.a(str3));
            d(y1.A0, (Map) hashMap);
        }
    }

    private List a(String str) {
        List<Integer> integerList = JsonUtils.getIntegerList(this.i, StringUtils.getHost(str), (List<Integer>) null);
        return integerList == null ? JsonUtils.getIntegerList(this.i, "default", (List<Integer>) null) : integerList;
    }
}
