package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.component.utils.SSI;
import com.ironsource.z8;

public class iEF {
    public static String Is(Context context) {
        int Is = SSI.Is(context, 0);
        return Is != 2 ? Is != 3 ? Is != 4 ? Is != 5 ? Is != 6 ? "mobile" : "5g" : "4g" : z8.f5374b : z8.a : "2g";
    }
}
