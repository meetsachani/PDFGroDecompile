package com.applovin.impl;

import android.net.Uri;
import android.text.format.Formatter;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinAdSize;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public abstract class a2 {
    public static Map a(AppLovinAdImpl appLovinAdImpl) {
        HashMap hashMap = new HashMap(10);
        if (appLovinAdImpl == null) {
            return hashMap;
        }
        CollectionUtils.putStringIfValid("ad_domain", appLovinAdImpl.getAdDomain(), hashMap);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(appLovinAdImpl.getAdIdNumber()), hashMap);
        MaxAdFormat d = appLovinAdImpl.getAdZone().d();
        CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, d != null ? d.getLabel() : null, hashMap);
        CollectionUtils.putStringIfValid("ad_zone_id", appLovinAdImpl.getAdZone().e(), hashMap);
        CollectionUtils.putStringIfValid("clcode", appLovinAdImpl.getClCode(), hashMap);
        CollectionUtils.putStringIfValid("dsp_id", appLovinAdImpl.getDspId(), hashMap);
        CollectionUtils.putStringIfValid("dsp_name", appLovinAdImpl.getDspName(), hashMap);
        CollectionUtils.putStringIfValid("ad_size", appLovinAdImpl.getSize().getLabel(), hashMap);
        CollectionUtils.putStringIfValid("is_omsdk_enabled", String.valueOf(appLovinAdImpl.isOpenMeasurementEnabled()), hashMap);
        if (appLovinAdImpl instanceof b) {
            CollectionUtils.putStringIfValid("is_persisted_ad", String.valueOf(((b) appLovinAdImpl).M0()), hashMap);
        }
        return hashMap;
    }

    public static String b(b bVar) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "reshow_count", bVar.b0());
        return jSONObject.toString();
    }

    public static Map a(b bVar) {
        HashMap hashMap = new HashMap();
        if (bVar == null) {
            return hashMap;
        }
        k sdk = bVar.getSdk();
        if (((Boolean) sdk.a(l4.J)).booleanValue()) {
            HashMap hashMap2 = new HashMap();
            for (Uri path : bVar.l()) {
                String path2 = path.getPath();
                hashMap2.put(path2, Formatter.formatFileSize(k.o(), new File(path2).length()));
            }
            hashMap.put("path", hashMap2.toString());
        }
        if ((bVar instanceof a) && ((Boolean) sdk.a(l4.K)).booleanValue()) {
            hashMap.put("details", ((a) bVar).o1());
        }
        return hashMap;
    }

    public static Map a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        HashMap hashMap = new HashMap(7);
        if (appLovinNativeAdImpl == null) {
            return hashMap;
        }
        CollectionUtils.putStringIfValid("ad_domain", appLovinNativeAdImpl.getAdDomain(), hashMap);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(appLovinNativeAdImpl.getAdIdNumber()), hashMap);
        CollectionUtils.putStringIfValid("clcode", appLovinNativeAdImpl.getClCode(), hashMap);
        CollectionUtils.putStringIfValid("dsp_id", appLovinNativeAdImpl.getDspId(), hashMap);
        CollectionUtils.putStringIfValid("dsp_name", appLovinNativeAdImpl.getDspName(), hashMap);
        CollectionUtils.putStringIfValid("ad_size", AppLovinAdSize.NATIVE.toString(), hashMap);
        CollectionUtils.putStringIfValid("is_omsdk_enabled", String.valueOf(appLovinNativeAdImpl.isOpenMeasurementEnabled()), hashMap);
        return hashMap;
    }

    public static Map a(q2 q2Var) {
        Map a = a((a3) q2Var);
        CollectionUtils.putStringIfValid("bcode", q2Var.C(), a);
        CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_CREATIVE_ID, q2Var.getCreativeId(), a);
        CollectionUtils.putStringIfValid("ad_unit_id", q2Var.getAdUnitId(), a);
        CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, q2Var.getFormat().getLabel(), a);
        CollectionUtils.putStringIfValid("dsp_id", q2Var.getDspId(), a);
        CollectionUtils.putStringIfValid("dsp_name", q2Var.getDspName(), a);
        return a;
    }

    public static Map a(a3 a3Var) {
        HashMap hashMap = new HashMap(3);
        CollectionUtils.putStringIfValid("network_name", a3Var.c(), hashMap);
        String b2 = a3Var.b();
        CollectionUtils.putStringIfValid("adapter_class", b2, hashMap);
        CollectionUtils.putStringIfValid("adapter_version", l3.a(b2).getAdapterVersion(), hashMap);
        return hashMap;
    }

    public static Map a(MaxError maxError) {
        HashMap hashMap = new HashMap(4);
        CollectionUtils.putStringIfValid("error_message", maxError.getMessage(), hashMap);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(maxError.getCode()), hashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_message", maxError.getMediatedNetworkErrorMessage(), hashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(maxError.getMediatedNetworkErrorCode()), hashMap);
        return hashMap;
    }

    public static String a(String str) {
        return StringUtils.prefixToIndex(1000, str);
    }
}
