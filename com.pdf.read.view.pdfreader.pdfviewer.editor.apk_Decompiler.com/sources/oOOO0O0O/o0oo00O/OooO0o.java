package oOOO0O0O.o0oo00o;

import android.view.View;
import com.grow.pdfpro.ui.activities.ReorderPhotoActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o0O00000.HISPj7KHQ7;
import oOOO0O0O.oO000O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class OooO0o implements Function1 {
    public final /* synthetic */ ReorderPhotoActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO0o(ReorderPhotoActivity reorderPhotoActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = reorderPhotoActivity;
    }

    public final Object invoke(Object obj) {
        ReorderPhotoActivity reorderPhotoActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ReorderPhotoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                reorderPhotoActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 1:
                OooOo00 oooOo00 = (OooOo00) obj;
                int i2 = ReorderPhotoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(oooOo00, "$this$addCallback");
                new OooO(reorderPhotoActivity, new HISPj7KHQ7(2, oooOo00, reorderPhotoActivity)).show();
                return Unit.INSTANCE;
            default:
                return ReorderPhotoActivity.OooO0o0(reorderPhotoActivity, (View) obj);
        }
    }
}
