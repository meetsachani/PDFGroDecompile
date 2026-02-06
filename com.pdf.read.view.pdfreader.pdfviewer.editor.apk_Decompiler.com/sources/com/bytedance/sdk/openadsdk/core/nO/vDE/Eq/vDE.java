package com.bytedance.sdk.openadsdk.core.nO.vDE.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.core.eAq;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.adsdk.ugeno.vDE.Is;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class vDE extends Is<Is> {
    private int YOp = 0;
    private JSONArray qd;
    private int rQ = 0;

    public vDE(Context context) {
        super(context);
    }

    private void EM() {
        for (int i = 0; i < this.Is.size(); i++) {
            Eq eq = this.Is.get(i);
            if (eq != null) {
                eAq eaq = new eAq(this.vDE);
                eaq.Is(this.Zz);
                ((Is) this.eV).Is(eaq.Is(eq.aW(), this.EM, (JSONObject) null));
            }
        }
    }

    private void Eq() {
        List<Eq<View>> list = this.Is;
        if (list != null && !list.isEmpty()) {
            Eq eq = this.Is.get(0);
            if (this.qd != null) {
                for (int i = 0; i < this.qd.length(); i++) {
                    eAq eaq = new eAq(this.vDE);
                    eaq.Is(this.Zz);
                    try {
                        JSONObject optJSONObject = this.qd.optJSONObject(i);
                        if (optJSONObject != null) {
                            if (optJSONObject.has("$chunk")) {
                                this.EM.put("$item", optJSONObject.optJSONArray("$chunk"));
                            } else {
                                this.EM.put("$item", optJSONObject);
                            }
                            ((Is) this.eV).Is(eaq.Is(eq.aW(), this.EM, (JSONObject) null));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public View Is() {
        try {
            T is = new Is(this.vDE);
            this.eV = is;
            is.Is((EM) this);
        } catch (Throwable unused) {
            this.eV = new View(this.vDE);
        }
        return this.eV;
    }

    public void vDE() {
        super.vDE();
        T t = this.eV;
        if (t instanceof Is) {
            ((Is) t).setOrientation(this.YOp);
            ((Is) this.eV).Is(this);
            if (this.rQ == 1) {
                EM();
            } else {
                Eq();
            }
        }
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1367379379:
                    if (str.equals("driveMode")) {
                        c = 0;
                        break;
                    }
                    break;
                case -962590849:
                    if (str.equals("direction")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1788817256:
                    if (str.equals("dataList")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.rQ = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0);
                    return;
                case 1:
                    if (TextUtils.equals(str2, "vertical")) {
                        this.YOp = 1;
                        return;
                    } else {
                        this.YOp = 0;
                        return;
                    }
                case 2:
                    this.qd = com.bytedance.adsdk.ugeno.bTR.vDE.Is(str2, (JSONArray) null);
                    return;
                default:
                    return;
            }
        }
    }

    public void Is(Eq eq) {
        if (eq != null) {
            this.Is.add(eq);
        }
    }

    public void Is(Eq eq, ViewGroup.LayoutParams layoutParams) {
        if (eq != null) {
            this.Is.add(eq);
        }
    }
}
