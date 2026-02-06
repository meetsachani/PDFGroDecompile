package oOOO0O0O.o0oooOoO;

import android.os.Bundle;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOOo0  reason: case insensitive filesystem */
public final /* synthetic */ class C7056OooOOo0 implements Function1 {
    public final /* synthetic */ OnBoardingAllSetActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7056OooOOo0(OnBoardingAllSetActivity onBoardingAllSetActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = onBoardingAllSetActivity;
    }

    public final Object invoke(Object obj) {
        OnBoardingAllSetActivity onBoardingAllSetActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return OnBoardingAllSetActivity.OooO0o0(onBoardingAllSetActivity, (OooOo00) obj);
            case 1:
                int i = OnBoardingAllSetActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingAllSetActivity.OooOO0O(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ob_paywall_c_, onBoardingAllSetActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_continues, onBoardingAllSetActivity)));
                return Unit.INSTANCE;
            case 2:
                int i2 = OnBoardingAllSetActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingAllSetActivity.OooOO0O(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ob_paywall_c_, onBoardingAllSetActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_container, onBoardingAllSetActivity)));
                return Unit.INSTANCE;
            default:
                int i3 = OnBoardingAllSetActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ob_paywall_c_, onBoardingAllSetActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_later, onBoardingAllSetActivity)));
                onBoardingAllSetActivity.OooO();
                return Unit.INSTANCE;
        }
    }
}
