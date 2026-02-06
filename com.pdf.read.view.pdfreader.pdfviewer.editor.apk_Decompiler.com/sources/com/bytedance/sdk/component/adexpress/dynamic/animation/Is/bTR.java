package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class bTR extends EM {
    public bTR(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        this.Eq.setTag(2097610709, Integer.valueOf(this.vDE.Eq()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "marqueeValue", new float[]{0.0f, 1.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
