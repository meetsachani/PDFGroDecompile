package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class YWK extends EM {
    public YWK(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationX", new float[]{0.0f, bTR.Is(EM.Is(), 20.0f), 0.0f, -bTR.Is(EM.Is(), 20.0f), 0.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
