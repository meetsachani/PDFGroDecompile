package com.bytedance.adsdk.ugeno.Is.vDE;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.Is.eV;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class Is {
    protected eV EM = eV.Is(this.vDE);
    protected Map<Float, String> Eq;
    protected Context Is;
    protected Eq bTR;
    protected List<Keyframe> eV = new ArrayList();
    protected List<PropertyValuesHolder> rJU = new ArrayList();
    protected String vDE;

    public Is(Context context, Eq eq, String str, Map<Float, String> map) {
        this.Is = context;
        this.vDE = str;
        this.Eq = map;
        this.bTR = eq;
    }

    public void EM() {
        Map<Float, String> map = this.Eq;
        if (map != null && map.size() > 0) {
            if (!Is()) {
                vDE();
            }
            for (Map.Entry next : this.Eq.entrySet()) {
                if (next != null) {
                    Is(((Float) next.getKey()).floatValue() / 100.0f, (String) next.getValue());
                }
            }
            Eq();
        }
    }

    public void Eq() {
        Map<Float, String> map = this.Eq;
        if (map != null && map.size() > 0) {
            Map<Float, String> map2 = this.Eq;
            if (map2 instanceof TreeMap) {
                Float f = (Float) ((TreeMap) map2).lastKey();
                if (f.floatValue() != 100.0f) {
                    Is(100.0f, this.Eq.get(f));
                }
            }
        }
    }

    public abstract void Is(float f, String str);

    public boolean Is() {
        Map<Float, String> map = this.Eq;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.Eq.containsKey(Float.valueOf(0.0f));
    }

    public List<PropertyValuesHolder> eV() {
        String vDE2 = this.EM.vDE();
        EM();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(vDE2, (Keyframe[]) this.eV.toArray(new Keyframe[0]));
        TypeEvaluator rJU2 = rJU();
        if (rJU2 != null) {
            ofKeyframe.setEvaluator(rJU2);
        }
        this.rJU.add(ofKeyframe);
        return this.rJU;
    }

    public abstract TypeEvaluator rJU();

    public abstract void vDE();
}
