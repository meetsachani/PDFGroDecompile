package com.facebook.internal;

import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.adview.b;
import com.applovin.impl.v1;
import com.facebook.internal.WebDialog;
import com.inmobi.media.C5812f7;
import com.inmobi.media.Ua;

/* renamed from: com.facebook.internal.OooOOo0  reason: case insensitive filesystem */
public final /* synthetic */ class C3570OooOOo0 implements View.OnTouchListener {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3570OooOOo0(int i) {
        this.o0000OO0 = i;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 0:
                WebDialog.Companion companion = WebDialog.Companion;
                if (view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            case 1:
                return v1.a(view, motionEvent);
            case 2:
                return b.a(view, motionEvent);
            case 3:
                return Ua.a(view, motionEvent);
            default:
                return C5812f7.a(view, motionEvent);
        }
    }
}
