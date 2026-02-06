package oOOO0O0O.o0oooOoO;

import android.view.View;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingTwoActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7165OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOo0O  reason: case insensitive filesystem */
public final /* synthetic */ class C7060OooOo0O implements Function1 {
    public final /* synthetic */ OnBoardingTwoActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7060OooOo0O(OnBoardingTwoActivity onBoardingTwoActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = onBoardingTwoActivity;
    }

    public final Object invoke(Object obj) {
        OnBoardingTwoActivity onBoardingTwoActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                C2695HISPj7KHQ7 hISPj7KHQ7 = (C2695HISPj7KHQ7) obj;
                int i = OnBoardingTwoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "vb");
                if (hISPj7KHQ7 instanceof C7165OooOOOO) {
                    TextView textView = ((C7165OooOOOO) hISPj7KHQ7).Wja3o2vx62;
                    textView.getBackground().setTint(C3607eyd3OXAZgV.OooOo0(R.color.color_big_native_btn2, onBoardingTwoActivity));
                    textView.setTextColor(C3607eyd3OXAZgV.OooOo0(R.color.color_app_black, onBoardingTwoActivity));
                }
                return Unit.INSTANCE;
            case 1:
                int i2 = OnBoardingTwoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                onBoardingTwoActivity.OooO0o0(R.string.event_key_ob_2_back);
                return Unit.INSTANCE;
            case 2:
                int i3 = OnBoardingTwoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingTwoActivity.OooO0o0(R.string.event_key_ob_2_container);
                return Unit.INSTANCE;
            case 3:
                int i4 = OnBoardingTwoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingTwoActivity.OooO0o0(R.string.event_key_ob_2_skip);
                return Unit.INSTANCE;
            default:
                int i5 = OnBoardingTwoActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                onBoardingTwoActivity.OooO0o0(R.string.event_key_ob_2_next);
                return Unit.INSTANCE;
        }
    }
}
