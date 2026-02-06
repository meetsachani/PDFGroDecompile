package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.Window;
import com.airbnb.lottie.LottieAnimationView;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7132HISPj7KHQ7;
import oOOO0O0O.o0ooooO0.C7140HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7177OooOoOO;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends C7132HISPj7KHQ7 {
    /* access modifiers changed from: private */
    @NotNull
    public final Activity activity;
    /* access modifiers changed from: private */
    @NotNull
    public final Function0<Unit> callback;
    @Nullable
    private C8395OoooOoO thresholdJob;
    /* access modifiers changed from: private */
    public final long timerThreshold;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Activity activity2, long j, C7140HISPj7KHQ7 hISPj7KHQ7) {
        super(activity2, R.style.interstitialAdDialog);
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.timerThreshold = j;
        this.callback = hISPj7KHQ7;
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
        if (!(oooOoOO == null || (lottieAnimationView = oooOoOO.HISPj7KHQ7) == null)) {
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this.activity, "loading", 0, true);
        }
        this.thresholdJob = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new CustomInterAdLoadingDialog$executeOnCreate$1(this, (C9872eyd3OXAZgV<? super CustomInterAdLoadingDialog$executeOnCreate$1>) null), 3);
    }

    public final void cWbN6pumKk() {
        C8395OoooOoO ooooOoO = this.thresholdJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        this.thresholdJob = null;
    }
}
