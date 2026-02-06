package com.bytedance.adsdk.ugeno.Is.Is;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.List;
import org.json.JSONObject;

public abstract class Is {
    private String Eq;
    protected JSONObject Is;
    protected Eq vDE;

    /* renamed from: com.bytedance.adsdk.ugeno.Is.Is.Is$Is  reason: collision with other inner class name */
    public static class C0036Is {
        public static Is Is(Eq eq, JSONObject jSONObject) {
            if (eq == null || jSONObject == null) {
                return null;
            }
            String optString = jSONObject.optString("type");
            optString.getClass();
            char c = 65535;
            switch (optString.hashCode()) {
                case -1881872635:
                    if (optString.equals("stretch")) {
                        c = 0;
                        break;
                    }
                    break;
                case -930826704:
                    if (optString.equals("ripple")) {
                        c = 1;
                        break;
                    }
                    break;
                case -920177947:
                    if (optString.equals("rub_in")) {
                        c = 2;
                        break;
                    }
                    break;
                case 109407595:
                    if (optString.equals("shine")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return new eV(eq, jSONObject);
                case 1:
                    return new vDE(eq, jSONObject);
                case 2:
                    return new Eq(eq, jSONObject);
                case 3:
                    return new EM(eq, jSONObject);
                default:
                    return null;
            }
        }
    }

    public Is(Eq eq, JSONObject jSONObject) {
        this.Is = jSONObject;
        this.vDE = eq;
        Is();
    }

    public String EM() {
        return this.Eq;
    }

    public abstract List<PropertyValuesHolder> Eq();

    public void Is() {
        this.Eq = this.Is.optString("type");
        vDE();
    }

    public abstract void Is(int i, int i2);

    public abstract void Is(Canvas canvas);

    public abstract void vDE();

    public abstract void vDE(Canvas canvas);
}
