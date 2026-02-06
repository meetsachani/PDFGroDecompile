package com.mbridge.msdk.video.module.request;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.setting.h;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class b extends a {
    public b(Context context) {
        super(context);
    }

    public void addExtraParams(String str, e eVar) {
        super.addExtraParams(str, eVar);
        if (C5436HISPj7KHQ7.DxDJysLV5r(h.b()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String b2 = i0.b(jSONObject.toString());
                    if (!TextUtils.isEmpty(b2)) {
                        eVar.a("dvi", b2);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
