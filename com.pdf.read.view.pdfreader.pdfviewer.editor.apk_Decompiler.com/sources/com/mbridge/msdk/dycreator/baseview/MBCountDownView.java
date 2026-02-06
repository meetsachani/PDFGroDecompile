package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.util.timer.a;
import com.mbridge.msdk.util.timer.b;

public class MBCountDownView extends MBTextView {
    /* access modifiers changed from: private */
    public b f;
    /* access modifiers changed from: private */
    public MBCountDownView g = this;

    public MBCountDownView(Context context) {
        super(context);
    }

    public void initView(final String str, final String str2, int i) {
        this.f = new b().b((long) (i * 1000)).a(1000).a((a) new a() {
            public void onFinish() {
                MBCountDownView.this.f.a();
                SplashResData splashResData = new SplashResData();
                splashResData.seteAction(EAction.CLOSE);
                EventBus.getDefault().post(splashResData);
            }

            public void onTick(long j) {
                if (str2.startsWith("zh")) {
                    MBCountDownView a2 = MBCountDownView.this.g;
                    a2.setText((j / 1000) + "s" + str);
                    return;
                }
                MBCountDownView a3 = MBCountDownView.this.g;
                a3.setText(MBCountDownView.this.g + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + (j / 1000) + "s");
            }
        });
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f;
        if (bVar != null) {
            bVar.c();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f;
        if (bVar != null) {
            bVar.a();
        }
    }

    public MBCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
