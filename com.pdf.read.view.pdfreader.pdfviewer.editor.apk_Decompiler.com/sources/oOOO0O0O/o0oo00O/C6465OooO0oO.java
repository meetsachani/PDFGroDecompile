package oOOO0O0O.o0oo00o;

import android.view.View;
import com.grow.pdfpro.ui.activities.ShareImageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oo00o.OooO0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C6465OooO0oO implements Function1 {
    public final /* synthetic */ ShareImageActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6465OooO0oO(ShareImageActivity shareImageActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = shareImageActivity;
    }

    public final Object invoke(Object obj) {
        ShareImageActivity shareImageActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ShareImageActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                shareImageActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 1:
                return ShareImageActivity.OooO0o0(shareImageActivity, (View) obj);
            default:
                long longValue = ((Long) obj).longValue();
                int i2 = ShareImageActivity.o0000OOO;
                shareImageActivity.runOnUiThread(new C2013OooO(shareImageActivity, longValue, 3));
                return Unit.INSTANCE;
        }
    }
}
