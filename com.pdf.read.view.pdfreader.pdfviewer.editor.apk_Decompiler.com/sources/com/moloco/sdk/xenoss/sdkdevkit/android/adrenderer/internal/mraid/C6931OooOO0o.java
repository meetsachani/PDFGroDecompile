package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0Oo0OOo.C4603OooOOOo;
import oOOO0O0O.o0Oo0OOo.C4607OooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C6931OooOO0o implements View.OnLayoutChangeListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6931OooOO0o(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.o0000OO0) {
            case 0:
                int i9 = i;
                int i10 = i2;
                int i11 = i3;
                int i12 = i4;
                OooOOO oooOOO = (OooOOO) this.o0000OO;
                C8255OooO0o0.OooOOO0(oooOOO, "this$0");
                o0ooOOo o0ooooo = oooOOO.o0000OOO;
                if (o0ooooo != null) {
                    o0ooooo.Wja3o2vx62((CancellationException) null);
                }
                oooOOO.o0000OOO = HISPj7KHQ7.SJowARcXwM(oooOOO.o0000OO, (C9869SJowARcXwM) null, (CoroutineStart) null, new u$b(oooOOO, i, i2, i3, i4, (C9872eyd3OXAZgV<? super u$b>) null), 3);
                return;
            case 1:
                View view2 = view;
                C4603OooOOOo.Wja3o2vx62((C4603OooOOOo) this.o0000OO, view, i, i2, i3, i4, i5, i6, i7, i8);
                return;
            case 2:
                View view3 = view;
                int i13 = i3;
                int i14 = i5;
                int i15 = i7;
                C4607OooOo0.cWbN6pumKk((C4607OooOo0) this.o0000OO, view, i, i3, i5, i7);
                return;
            default:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.o0000OO;
                carouselLayoutManager.getClass();
                if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                    C4299cWbN6pumKk cwbn6pumkk = new C4299cWbN6pumKk(carouselLayoutManager, 6);
                    View view4 = view;
                    view.post(cwbn6pumkk);
                    return;
                }
                return;
        }
    }
}
