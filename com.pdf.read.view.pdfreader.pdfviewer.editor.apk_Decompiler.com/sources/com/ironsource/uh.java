package com.ironsource;

import android.content.Context;
import android.util.Pair;
import com.ironsource.fc;
import com.ironsource.mh;
import com.ironsource.rh;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class uh {
    public static fc a(JSONObject jSONObject) {
        return new fc.a(jSONObject.optString(dc.r)).b().b(jSONObject.optBoolean("enabled")).a((dg) new sh()).a((List<Pair<String, String>>) a()).a(false).a();
    }

    public static mh.e a(va vaVar, mh.e eVar) {
        if (vaVar == null || vaVar.g() == null || vaVar.g().get("rewarded") == null) {
            return eVar;
        }
        return Boolean.parseBoolean(vaVar.g().get("rewarded")) ? mh.e.RewardedVideo : mh.e.Interstitial;
    }

    public static rh a(Context context, String str, String str2, Map<String, String> map) throws Exception {
        rh.b bVar = new rh.b();
        if (map != null && map.containsKey("sessionid")) {
            bVar.c(map.get("sessionid"));
        }
        bVar.a(context);
        return bVar.d(str).a(str2).a();
    }

    private static ArrayList<Pair<String, String>> a() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair(dc.K, dc.L));
        arrayList.add(new Pair(dc.M, dc.N));
        return arrayList;
    }

    public static boolean a(va vaVar) {
        if (vaVar == null || vaVar.g().get("inAppBidding") == null) {
            return false;
        }
        return Boolean.parseBoolean(vaVar.g().get("inAppBidding"));
    }
}
