package oOOO0O0O.o0oooOoO;

import android.os.CountDownTimer;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingFullScreenAdActivity;
import oOOO0O0O.oO000Ooo.OooO0O0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOOoo  reason: case insensitive filesystem */
public final class C7057OooOOoo extends CountDownTimer {
    public final /* synthetic */ OnBoardingFullScreenAdActivity HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7057OooOOoo(OnBoardingFullScreenAdActivity onBoardingFullScreenAdActivity, long j) {
        super(j, 1000);
        this.HISPj7KHQ7 = onBoardingFullScreenAdActivity;
    }

    public final void onFinish() {
        int i = OnBoardingFullScreenAdActivity.o0000OO;
        this.HISPj7KHQ7.OooO0oO();
    }

    public final void onTick(long j) {
        OooO0O0 OooO0o = this.HISPj7KHQ7.mBinding;
        if (OooO0o != null) {
            OooO0o.DxDJysLV5r.setText("Skip (" + ((int) (j / ((long) 1000))) + ")");
        }
    }
}
