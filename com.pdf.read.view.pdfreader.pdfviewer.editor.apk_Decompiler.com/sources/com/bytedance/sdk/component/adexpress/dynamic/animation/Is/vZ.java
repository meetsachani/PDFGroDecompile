package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.PLq;
import java.util.ArrayList;
import java.util.List;

public class vZ extends EM {
    public vZ(View view, Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        View view = this.Eq;
        if ((view instanceof ImageView) && (view.getParent() instanceof PLq)) {
            View view2 = (View) this.Eq.getParent();
            this.Eq = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.Eq.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "stretchValue", new float[]{0.0f, 1.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        return arrayList;
    }
}
