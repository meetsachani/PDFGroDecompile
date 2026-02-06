package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class Bm extends EM {
    public Bm(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "rotation", new float[]{0.0f, (float) this.vDE.eV(), 0.0f, (float) this.vDE.eV(), 0.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
