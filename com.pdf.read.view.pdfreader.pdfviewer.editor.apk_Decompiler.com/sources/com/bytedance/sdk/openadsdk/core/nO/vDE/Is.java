package com.bytedance.sdk.openadsdk.core.nO.vDE;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.VH.rJU.vDE;
import com.bytedance.sdk.component.utils.iEF;

public class Is extends vDE {
    public Is(Context context) {
        super(context);
    }

    public void PLq(String str) {
        super.PLq(str);
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("null", str)) {
            try {
                String format = String.format(iEF.Is(this.vDE, "tt_comment_num"), new Object[]{Integer.valueOf(Integer.parseInt(str))});
                ((com.bytedance.adsdk.ugeno.VH.rJU.Is) this.eV).setText("(" + format + ")");
            } catch (Exception unused) {
            }
        }
    }
}
