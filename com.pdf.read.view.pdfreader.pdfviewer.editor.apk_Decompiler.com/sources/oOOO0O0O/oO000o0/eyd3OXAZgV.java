package oOOO0O0O.oO000o0;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.Window;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7132HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7177OooOoOO;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV extends C7132HISPj7KHQ7 {
    @NotNull
    private final Activity activity;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(Activity activity2) {
        super(activity2, R.style.interstitialAdDialog);
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
    }

    public final C2695HISPj7KHQ7 HISPj7KHQ7() {
        return C7177OooOoOO.HISPj7KHQ7(LayoutInflater.from(this.activity));
    }

    public final void Wja3o2vx62() {
        LottieAnimationView lottieAnimationView;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(32);
        }
        C7177OooOoOO oooOoOO = (C7177OooOoOO) eyd3OXAZgV();
        if (oooOoOO != null && (lottieAnimationView = oooOoOO.HISPj7KHQ7) != null) {
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this.activity, "dialog_loading", 0, true);
        }
    }
}
