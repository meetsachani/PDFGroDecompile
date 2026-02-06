package com.mbridge.msdk.mbsignalcommon.mraid;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class c {
    private static volatile ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static ArrayList<String> f5746b = new ArrayList<>();

    public static a a(WindVaneWebView windVaneWebView, String str) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.contains(CampaignEx.JSON_KEY_MRAID)) {
            return null;
        }
        a aVar = new a();
        aVar.d = i0.a("n+ztLkxpVTzBLkxgHN==");
        aVar.e = parse.getHost();
        if (f5746b.size() == 0) {
            a();
        }
        if (f5746b.contains(aVar.e) || windVaneWebView == null) {
            Set<String> a2 = a(parse);
            try {
                JSONObject jSONObject = new JSONObject();
                for (String next : a2) {
                    jSONObject.put(next, parse.getQueryParameter(next));
                }
                aVar.f = jSONObject.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return aVar;
        }
        a(windVaneWebView.getCampaignId(), aVar.e);
        a.a().b(windVaneWebView, aVar.e);
        a.a().a((WebView) windVaneWebView, aVar.e, "Specified command is not implemented");
        return null;
    }

    public static String b(String str) {
        if (a.containsKey(str)) {
            return a.get(str);
        }
        return null;
    }

    private static Set<String> a(Uri uri) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        do {
            int indexOf = encodedQuery.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = encodedQuery.length();
            }
            int indexOf2 = encodedQuery.indexOf(61, i);
            if (indexOf2 > indexOf || indexOf2 == -1) {
                indexOf2 = indexOf;
            }
            linkedHashSet.add(Uri.decode(encodedQuery.substring(i, indexOf2)));
            i = indexOf + 1;
        } while (i < encodedQuery.length());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    private static void a() {
        for (Method name : b.class.getDeclaredMethods()) {
            f5746b.add(name.getName());
        }
    }

    private static void a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (a.containsKey(str)) {
                String str3 = a.get(str);
                if (!TextUtils.isEmpty(str2) && !str3.contains(str2)) {
                    if (str3.length() > 0) {
                        str3 = str3.concat(",");
                    }
                    a.put(str, str3.concat(str2));
                    return;
                }
                return;
            }
            a.put(str, str2);
        }
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            a.remove(str);
        }
    }
}
