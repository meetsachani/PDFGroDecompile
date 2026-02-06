package oOOO0O0O.o00oOoo0;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o00oOoo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3200R7N8DF4OVS implements C3188OooOOO {
    private final WeakReference<LottieAnimationView> targetReference;

    public C3200R7N8DF4OVS(LottieAnimationView lottieAnimationView) {
        this.targetReference = new WeakReference<>(lottieAnimationView);
    }

    public final void onResult(Object obj) {
        C3203cWbN6pumKk cwbn6pumkk = (C3203cWbN6pumKk) obj;
        LottieAnimationView lottieAnimationView = this.targetReference.get();
        if (lottieAnimationView != null) {
            lottieAnimationView.setComposition(cwbn6pumkk);
        }
    }
}
