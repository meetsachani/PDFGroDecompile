package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class rJU extends EM {
    public rJU(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        float f = (float) this.Eq.getLayoutParams().width;
        this.Eq.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationX", new float[]{f, 0.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.Eq, "alpha", new float[]{0.0f, 1.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        arrayList.add(Is(duration2));
        return arrayList;
    }
}
