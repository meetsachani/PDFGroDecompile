package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.iEF;
import org.json.JSONObject;

public class ySz extends Dv {
    private TextView Is;

    public ySz(@NonNull Context context, View view, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, view, i, i2, i3, jSONObject);
    }

    public void Is(Context context, View view) {
        addView(view);
        this.Is = (TextView) findViewById(2097610747);
    }

    public void setShakeText(String str) {
        if (this.Is != null) {
            if (TextUtils.isEmpty(str)) {
                try {
                    this.Is.setText(iEF.vDE(this.Is.getContext(), "tt_splash_default_click_shake"));
                } catch (Exception e) {
                    e.getMessage();
                }
            } else {
                this.Is.setText(str);
            }
        }
    }
}
