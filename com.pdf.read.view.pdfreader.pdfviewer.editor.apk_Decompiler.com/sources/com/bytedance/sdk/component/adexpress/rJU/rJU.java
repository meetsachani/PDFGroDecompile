package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.Eq.Is;
import org.json.JSONObject;

public class rJU extends HO {
    private ySz Is;

    public rJU(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        Is(context, i, i2, i3, jSONObject);
    }

    private void Is(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        ySz ysz = new ySz(context, Is.Eq(context), i, i2, i3, jSONObject);
        this.Is = ysz;
        addView(ysz);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.Is.setLayoutParams(layoutParams);
    }

    public ySz getShakeView() {
        return this.Is;
    }

    public void setShakeText(String str) {
        if (this.Is != null) {
            if (TextUtils.isEmpty(str)) {
                this.Is.setShakeText("");
            } else {
                this.Is.setShakeText(str);
            }
        }
    }
}
