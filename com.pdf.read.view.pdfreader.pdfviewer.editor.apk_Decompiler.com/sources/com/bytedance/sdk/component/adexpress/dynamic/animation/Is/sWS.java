package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.EM.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class sWS extends EM {
    public sWS(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        float f;
        float Is = bTR.Is(EM.Is(), (float) this.vDE.rJU());
        float Is2 = bTR.Is(EM.Is(), (float) this.vDE.bTR());
        float f2 = 0.0f;
        if ("reverse".equals(this.vDE.YWK())) {
            f = Is2;
            Is2 = 0.0f;
            f2 = Is;
            Is = 0.0f;
        } else {
            f = 0.0f;
        }
        if (vDE.Is(this.Eq.getContext())) {
            Is = -Is;
            f2 = -f2;
        }
        this.Eq.setTranslationX(Is);
        this.Eq.setTranslationY(Is2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationX", new float[]{Is, f2}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.Eq, "translationY", new float[]{Is2, f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        arrayList.add(Is(duration2));
        return arrayList;
    }
}
