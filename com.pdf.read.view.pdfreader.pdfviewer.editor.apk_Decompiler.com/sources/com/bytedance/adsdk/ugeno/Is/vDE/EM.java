package com.bytedance.adsdk.ugeno.Is.vDE;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Is.eV;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

public class EM extends Is {
    private List<Keyframe> Da = new ArrayList();

    /* renamed from: com.bytedance.adsdk.ugeno.Is.vDE.EM$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.bytedance.adsdk.ugeno.Is.eV[] r0 = com.bytedance.adsdk.ugeno.Is.eV.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.TRANSLATE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.SCALE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Is.vDE.EM.AnonymousClass1.<clinit>():void");
        }
    }

    public EM(Context context, Eq eq, String str, Map<Float, String> map) {
        super(context, eq, str, map);
    }

    public void Is(float f, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() == 2) {
                    float optDouble = (float) jSONArray.optDouble(0);
                    float optDouble2 = (float) jSONArray.optDouble(1);
                    if (this.EM == eV.TRANSLATE) {
                        optDouble = Da.Is(this.Is, optDouble);
                        optDouble2 = Da.Is(this.Is, optDouble2);
                    }
                    this.eV.add(Keyframe.ofFloat(f, optDouble));
                    this.Da.add(Keyframe.ofFloat(f, optDouble2));
                }
            } catch (JSONException unused) {
            }
        }
    }

    public List<PropertyValuesHolder> eV() {
        String vDE = this.EM.vDE();
        EM();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(vDE + "X", (Keyframe[]) this.eV.toArray(new Keyframe[0]));
        this.rJU.add(ofKeyframe);
        PropertyValuesHolder ofKeyframe2 = PropertyValuesHolder.ofKeyframe(vDE + "Y", (Keyframe[]) this.Da.toArray(new Keyframe[0]));
        this.rJU.add(ofKeyframe2);
        TypeEvaluator rJU = rJU();
        if (rJU != null) {
            ofKeyframe.setEvaluator(rJU);
            ofKeyframe2.setEvaluator(rJU);
        }
        return this.rJU;
    }

    public TypeEvaluator rJU() {
        return new FloatEvaluator();
    }

    public void vDE() {
        Keyframe keyframe;
        Keyframe keyframe2;
        int i = AnonymousClass1.Is[this.EM.ordinal()];
        if (i == 1) {
            keyframe2 = Keyframe.ofFloat(0.0f, this.bTR.sWS());
            keyframe = Keyframe.ofFloat(0.0f, this.bTR.YWK());
        } else if (i != 2) {
            keyframe2 = null;
            keyframe = null;
        } else {
            keyframe2 = Keyframe.ofFloat(0.0f, this.bTR.uQ());
            keyframe = Keyframe.ofFloat(0.0f, this.bTR.ID());
        }
        if (keyframe2 != null) {
            this.eV.add(keyframe2);
        }
        if (keyframe != null) {
            this.Da.add(keyframe);
        }
    }
}
