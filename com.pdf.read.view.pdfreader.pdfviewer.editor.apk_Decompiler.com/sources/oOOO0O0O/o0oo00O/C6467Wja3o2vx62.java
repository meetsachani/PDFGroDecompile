package oOOO0O0O.o0oo00o;

import android.view.View;
import com.grow.pdfpro.ui.activities.ExecutingSuccessActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.oO000O0O.C7210OooOo0o;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oo00o.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6467Wja3o2vx62 implements Function1 {
    public final /* synthetic */ ExecutingSuccessActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6467Wja3o2vx62(ExecutingSuccessActivity executingSuccessActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = executingSuccessActivity;
    }

    public final Object invoke(Object obj) {
        ExecutingSuccessActivity executingSuccessActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ExecutingSuccessActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                C6462HISPj7KHQ7 hISPj7KHQ7 = new C6462HISPj7KHQ7(executingSuccessActivity, 2);
                executingSuccessActivity.getClass();
                HISPj7KHQ7.OooO0oO(executingSuccessActivity, R.string.screen_cong, true, hISPj7KHQ7);
                return Unit.INSTANCE;
            case 1:
                return ExecutingSuccessActivity.OooOO0(executingSuccessActivity, (View) obj);
            case 2:
                return ExecutingSuccessActivity.OooO0o(executingSuccessActivity, (View) obj);
            case 3:
                int i2 = ExecutingSuccessActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                executingSuccessActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 4:
                View view = (View) obj;
                int i3 = ExecutingSuccessActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                int i4 = C8065Wja3o2vx62.HISPj7KHQ7;
                C8065Wja3o2vx62.DxDJysLV5r(view);
                C6462HISPj7KHQ7 hISPj7KHQ72 = new C6462HISPj7KHQ7(executingSuccessActivity, 1);
                executingSuccessActivity.getClass();
                HISPj7KHQ7.OooO0oO(executingSuccessActivity, R.string.screen_cong, true, hISPj7KHQ72);
                return Unit.INSTANCE;
            case 5:
                return ExecutingSuccessActivity.OooO0oo(executingSuccessActivity, (View) obj);
            case 6:
                return ExecutingSuccessActivity.OooO0o0(executingSuccessActivity, (View) obj);
            default:
                int i5 = ExecutingSuccessActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                new C7210OooOo0o(executingSuccessActivity).show();
                return Unit.INSTANCE;
        }
    }
}
