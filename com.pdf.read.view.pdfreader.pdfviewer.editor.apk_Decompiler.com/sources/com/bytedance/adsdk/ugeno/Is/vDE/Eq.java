package com.bytedance.adsdk.ugeno.Is.vDE;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.Is.eV;
import com.bytedance.adsdk.ugeno.bTR.Is;
import java.util.TreeMap;

public class Eq extends Is {
    public Eq(Context context, com.bytedance.adsdk.ugeno.vDE.Eq eq, String str, TreeMap<Float, String> treeMap) {
        super(context, eq, str, treeMap);
    }

    public void Is(float f, String str) {
        this.eV.add(this.EM == eV.BACKGROUND_COLOR ? Keyframe.ofInt(f, Is.Is(str)) : Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str, 0)));
    }

    public TypeEvaluator rJU() {
        return this.EM == eV.BACKGROUND_COLOR ? new ArgbEvaluator() : new IntEvaluator();
    }

    public void vDE() {
        if (this.EM == eV.BACKGROUND_COLOR) {
            this.eV.add(Keyframe.ofInt(0.0f, this.bTR.Ayh()));
        }
    }
}
