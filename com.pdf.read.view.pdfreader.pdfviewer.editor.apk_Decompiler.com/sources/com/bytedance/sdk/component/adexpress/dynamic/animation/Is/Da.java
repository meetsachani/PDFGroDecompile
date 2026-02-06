package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.ArrayList;
import java.util.List;

public class Da extends EM {
    public Da(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "rippleValue", new float[]{0.0f, 1.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ((ViewGroup) this.Eq.getParent()).setClipChildren(false);
        ((ViewGroup) this.Eq.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.Eq.getParent().getParent().getParent()).setClipChildren(false);
        this.Eq.setTag(2097610712, this.vDE.Da());
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
