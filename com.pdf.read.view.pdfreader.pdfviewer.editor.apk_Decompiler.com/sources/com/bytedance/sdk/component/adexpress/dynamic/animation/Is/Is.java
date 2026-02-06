package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class Is extends EM {
    public Is(View view, com.bytedance.sdk.component.adexpress.dynamic.EM.Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        float ID = ((float) this.vDE.ID()) / 100.0f;
        float Dv = ((float) this.vDE.Dv()) / 100.0f;
        if ("reverse".equals(this.vDE.YWK()) && this.vDE.Bm() <= 0.0d) {
            float f = Dv;
            Dv = ID;
            ID = f;
        }
        this.Eq.setAlpha(ID);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "alpha", new float[]{ID, Dv}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
