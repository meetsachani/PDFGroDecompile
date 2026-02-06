package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class eAq extends EM {
    public eAq(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        int i;
        int i2;
        this.Eq.setTag(2097610711, Integer.valueOf(this.vDE.EM()));
        View view = this.Eq;
        if (view == null || !vDE.Is(view.getContext())) {
            i2 = 0;
            i = 1;
        } else {
            i = 0;
            i2 = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "shineValue", new float[]{(float) i2, (float) i}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
