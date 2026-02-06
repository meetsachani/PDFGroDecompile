package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class wa {
    private final Map<String, va> a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, va> f5309b = new LinkedHashMap();
    private final Map<String, va> c = new LinkedHashMap();

    private Map<String, va> b(mh.e eVar) {
        if (eVar.name().equalsIgnoreCase(mh.e.RewardedVideo.name())) {
            return this.a;
        }
        if (eVar.name().equalsIgnoreCase(mh.e.Interstitial.name())) {
            return this.f5309b;
        }
        if (eVar.name().equalsIgnoreCase(mh.e.Banner.name())) {
            return this.c;
        }
        return null;
    }

    public va a(mh.e eVar, zj zjVar) {
        va vaVar = new va(zjVar);
        a(eVar, zjVar.e(), vaVar);
        return vaVar;
    }

    public va a(mh.e eVar, String str) {
        Map<String, va> b2;
        if (TextUtils.isEmpty(str) || (b2 = b(eVar)) == null) {
            return null;
        }
        return b2.get(str);
    }

    public void b(mh.e eVar, String str) {
        Map<String, va> b2;
        va remove;
        if (!TextUtils.isEmpty(str) && (b2 = b(eVar)) != null && (remove = b2.remove(str)) != null) {
            remove.a();
        }
    }

    public va a(mh.e eVar, String str, Map<String, String> map, kp kpVar) {
        va vaVar = new va(str, str, map, kpVar);
        a(eVar, str, vaVar);
        return vaVar;
    }

    public Collection<va> a(mh.e eVar) {
        Map<String, va> b2 = b(eVar);
        return b2 != null ? b2.values() : new ArrayList();
    }

    private void a(mh.e eVar, String str, va vaVar) {
        Map<String, va> b2;
        if (!TextUtils.isEmpty(str) && vaVar != null && (b2 = b(eVar)) != null) {
            b2.put(str, vaVar);
        }
    }
}
