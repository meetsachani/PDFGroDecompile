package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import java.util.ArrayList;
import java.util.List;

public class PLq extends EM {
    public PLq(View view, Is is) {
        super(view, is);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null && (viewGroup2 instanceof eV)) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
                if (viewGroup3 != null && (viewGroup3 instanceof eV)) {
                    viewGroup3.setClipChildren(false);
                    viewGroup3.setClipToPadding(false);
                }
            }
        }
    }

    public List<ObjectAnimator> Is() {
        float f;
        float PLq = (float) this.vDE.PLq();
        float eAq = (float) this.vDE.eAq();
        String YWK = this.vDE.YWK();
        float f2 = 1.0f;
        if ("reverse".equals(YWK) || "alternate-reverse".equals(YWK)) {
            f = 1.0f;
        } else {
            f = eAq;
            eAq = 1.0f;
            f2 = PLq;
            PLq = 1.0f;
        }
        this.Eq.setTag(2097610710, this.vDE.vDE());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "scaleX", new float[]{PLq, f2}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.Eq, "scaleY", new float[]{eAq, f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        arrayList.add(Is(duration2));
        return arrayList;
    }
}
