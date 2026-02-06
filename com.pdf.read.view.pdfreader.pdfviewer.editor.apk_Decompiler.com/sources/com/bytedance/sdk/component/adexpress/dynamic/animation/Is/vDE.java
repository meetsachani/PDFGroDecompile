package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jT;
import java.util.ArrayList;
import java.util.List;

public class vDE implements jT {
    List<EM> Is = new ArrayList();

    public vDE(View view, List<Is> list) {
        for (Is Is2 : list) {
            EM Is3 = Eq.Is().Is(view, Is2);
            if (Is3 != null) {
                this.Is.add(Is3);
            }
        }
    }

    public void Is() {
        for (EM Eq : this.Is) {
            try {
                Eq.Eq();
            } catch (Exception unused) {
            }
        }
    }

    public void vDE() {
        for (EM vDE : this.Is) {
            try {
                vDE.vDE();
            } catch (Exception unused) {
            }
        }
    }
}
