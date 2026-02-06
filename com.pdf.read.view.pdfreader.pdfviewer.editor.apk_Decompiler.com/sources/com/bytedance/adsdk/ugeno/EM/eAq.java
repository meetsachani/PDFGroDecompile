package com.bytedance.adsdk.ugeno.EM;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.Eq.vDE;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class eAq {
    public static rJU.Is Is(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        rJU.Is is = new rJU.Is();
        String Is = vDE.Is(str, jSONObject);
        Uri parse = Uri.parse(Is);
        if (parse == null) {
            return null;
        }
        is.Eq(Is);
        if (!TextUtils.isEmpty(parse.getScheme())) {
            is.Is(parse.getScheme());
        }
        String authority = parse.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = parse.getPath();
        }
        is.vDE(authority);
        is.EM(is.Is() + "://" + is.vDE());
        HashMap hashMap = new HashMap();
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String next : queryParameterNames) {
                hashMap.put(next, vDE.Is(parse.getQueryParameter(next), jSONObject));
            }
        }
        is.Is((Map<String, String>) hashMap);
        return is;
    }
}
