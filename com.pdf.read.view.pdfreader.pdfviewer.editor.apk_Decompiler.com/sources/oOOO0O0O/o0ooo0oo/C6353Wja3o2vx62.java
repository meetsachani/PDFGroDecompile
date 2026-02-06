package oOOO0O0O.o0oOo0OO;

import android.view.View;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6353Wja3o2vx62 implements Function1 {
    public final /* synthetic */ FeedBackActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6353Wja3o2vx62(FeedBackActivity feedBackActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = feedBackActivity;
    }

    public final Object invoke(Object obj) {
        FeedBackActivity feedBackActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = FeedBackActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                feedBackActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 1:
                int i2 = FeedBackActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
                feedBackActivity.OooOoo();
                return Unit.INSTANCE;
            case 2:
                return FeedBackActivity.OooO0o(feedBackActivity, (View) obj);
            case 3:
                return FeedBackActivity.OooO(feedBackActivity, ((Boolean) obj).booleanValue());
            case 4:
                return FeedBackActivity.OooOO0O(feedBackActivity, ((Integer) obj).intValue());
            case 5:
                return FeedBackActivity.OooO0oO(feedBackActivity, (FeedbackCategoryResponse) obj);
            case 6:
                String str = (String) obj;
                int i3 = FeedBackActivity.o0000OOO;
                feedBackActivity.OooOoO0();
                return Unit.INSTANCE;
            case 7:
                return FeedBackActivity.OooOOO0(feedBackActivity, (Throwable) obj);
            case 8:
                return FeedBackActivity.OooO0oo(feedBackActivity, (View) obj);
            default:
                return FeedBackActivity.OooOOO(feedBackActivity, (OooOo00) obj);
        }
    }
}
