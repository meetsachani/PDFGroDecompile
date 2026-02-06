package oOOO0O0O.o00oOoo0;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o00oOoo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3173BsUTWEAMAI implements C3188OooOOO {
    private final WeakReference<LottieAnimationView> targetReference;

    public C3173BsUTWEAMAI(LottieAnimationView lottieAnimationView) {
        this.targetReference = new WeakReference<>(lottieAnimationView);
    }

    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        LottieAnimationView lottieAnimationView = this.targetReference.get();
        if (lottieAnimationView != null) {
            if (lottieAnimationView.fallbackResource != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.fallbackResource);
            }
            (lottieAnimationView.failureListener == null ? LottieAnimationView.DEFAULT_FAILURE_LISTENER : lottieAnimationView.failureListener).onResult(th);
        }
    }
}
