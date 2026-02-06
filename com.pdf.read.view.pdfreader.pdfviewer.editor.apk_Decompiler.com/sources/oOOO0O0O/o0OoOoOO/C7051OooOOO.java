package oOOO0O0O.o0oooOoO;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOOO  reason: case insensitive filesystem */
public final /* synthetic */ class C7051OooOOO implements Function0 {
    public final /* synthetic */ MergeReorderActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7051OooOOO(MergeReorderActivity mergeReorderActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mergeReorderActivity;
    }

    public final Object invoke() {
        MergeReorderActivity mergeReorderActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = MergeReorderActivity.o0000OOO;
                mergeReorderActivity.finish();
                return Unit.INSTANCE;
            default:
                int i2 = MergeReorderActivity.o0000OOO;
                C7051OooOOO oooOOO = new C7051OooOOO(mergeReorderActivity, 0);
                mergeReorderActivity.getClass();
                int i3 = HISPj7KHQ7.HISPj7KHQ7;
                HISPj7KHQ7.OooO0oO(mergeReorderActivity, R.string.screen_reorder_merge_pdf, true, oooOOO);
                return Unit.INSTANCE;
        }
    }
}
