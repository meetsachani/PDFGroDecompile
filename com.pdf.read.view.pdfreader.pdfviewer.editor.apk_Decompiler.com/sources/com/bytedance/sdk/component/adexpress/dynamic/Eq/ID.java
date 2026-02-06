package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.artifex.sonui.editor.R;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.PLq;

public class ID implements bTR<PLq> {
    private final PLq Is;

    public ID(Context context, eV eVVar, bTR btr) {
        PLq pLq = new PLq(context);
        this.Is = pLq;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, (float) (btr.sO() > 0 ? btr.sO() : EM.vDE() ? 0 : R.styleable.AppCompatTheme_windowNoTitle));
        pLq.setLayoutParams(layoutParams);
        pLq.setClipChildren(false);
        pLq.setText(btr.SFV());
    }

    /* renamed from: EM */
    public PLq Eq() {
        return this.Is;
    }

    public void Is() {
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.Is();
        }
    }

    public void vDE() {
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.vDE();
        }
    }
}
