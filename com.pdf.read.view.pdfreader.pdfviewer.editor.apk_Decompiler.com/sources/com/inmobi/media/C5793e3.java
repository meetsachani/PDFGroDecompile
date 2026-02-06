package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;

/* renamed from: com.inmobi.media.e3  reason: case insensitive filesystem */
public abstract class C5793e3 {
    public static JSONArray a(C5778d3 d3Var, List list) {
        C8255OooO0o0.OooOOO0(d3Var, "it");
        C8255OooO0o0.OooOOO0(list, "skipList");
        JSONArray jSONArray = new JSONArray();
        List list2 = C5778d3.j;
        if (!list.contains(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)) {
            jSONArray.put(d3Var.a);
        }
        if (!list.contains("bid")) {
            jSONArray.put(d3Var.f4478b);
        }
        if (!list.contains("its")) {
            jSONArray.put(d3Var.c);
        }
        if (!list.contains("vtm")) {
            jSONArray.put(d3Var.d);
        }
        if (!list.contains("plid")) {
            jSONArray.put(d3Var.e);
        }
        if (!list.contains("catid")) {
            jSONArray.put(d3Var.f);
        }
        if (!list.contains("hcd")) {
            jSONArray.put(d3Var.g);
        }
        if (!list.contains("hsv")) {
            jSONArray.put(d3Var.h);
        }
        if (!list.contains("hcv")) {
            jSONArray.put(d3Var.i);
        }
        return jSONArray;
    }
}
