package oOOO0O0O.o00ooOO;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.applovin.impl.z0;
import com.inmobi.ads.WatermarkData;
import com.inmobi.media.Ya;

/* renamed from: oOOO0O0O.o00ooOO.Oooo0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C3403Oooo0O0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C3403Oooo0O0(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }

    public final void onGlobalLayout() {
        switch (this.o0000OO0) {
            case 0:
                ((z0) this.o0000OO).a((View) this.o0000OOO, (FrameLayout) this.o0000OOo);
                return;
            default:
                Ya.a((Ya) this.o0000OO, (byte[]) this.o0000OOO, (WatermarkData) this.o0000OOo);
                return;
        }
    }
}
