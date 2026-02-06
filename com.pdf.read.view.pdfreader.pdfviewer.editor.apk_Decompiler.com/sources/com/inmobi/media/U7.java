package com.inmobi.media;

import com.facebook.share.internal.ShareConstants;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class U7 extends D7 {
    public /* synthetic */ U7(String str, String str2, E7 e7, String str3, String str4, JSONObject jSONObject) {
        this(str, str2, e7, str3, new ArrayList(), str4, jSONObject);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public U7(String str, String str2, E7 e7, String str3, List list, String str4, JSONObject jSONObject) {
        super(str, str2, ShareConstants.IMAGE_URL, e7, list);
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(e7, "assetStyle");
        C8255OooO0o0.OooOOO0(str3, "url");
        C8255OooO0o0.OooOOO0(list, "trackers");
        C8255OooO0o0.OooOOO0(str4, "interactionMode");
        this.e = str3;
        if (jSONObject != null) {
            this.g = str4;
        }
    }
}
