package oOOO0O0O.oO0OoOO0;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import oOOO0O0O.o0oooooo.C7182Oooo000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoOO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7962Wja3o2vx62 {
    private boolean _isLoading;
    @Nullable
    private C7182Oooo000 binding;
    @NotNull
    private final Context context;
    private boolean isLottieAnimationCapable = true;
    @NotNull
    private final ViewGroup rootView;

    public C7962Wja3o2vx62(Context context2, ViewGroup viewGroup) {
        this.context = context2;
        this.rootView = viewGroup;
        int i = DeviceExtKt.HISPj7KHQ7;
        this.isLottieAnimationCapable = true;
    }

    public final void HISPj7KHQ7() {
        if (this._isLoading) {
            C7182Oooo000 oooo000 = this.binding;
            if (!(oooo000 == null || oooo000.HISPj7KHQ7().getParent() == null)) {
                oooo000.HISPj7KHQ7.OyIbF7L6XB();
                ConstraintLayout HISPj7KHQ7 = oooo000.HISPj7KHQ7();
                C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                HISPj7KHQ7.HISPj7KHQ7(HISPj7KHQ7);
                this.rootView.removeView(oooo000.HISPj7KHQ7());
            }
            this._isLoading = false;
        }
    }

    public final void Wja3o2vx62(boolean z) {
        LottieAnimationView lottieAnimationView;
        ProgressBar progressBar;
        ProgressBar progressBar2;
        LottieAnimationView lottieAnimationView2;
        this.isLottieAnimationCapable = z;
        if (!this._isLoading) {
            return;
        }
        if (z) {
            C7182Oooo000 oooo000 = this.binding;
            if (!(oooo000 == null || (lottieAnimationView2 = oooo000.HISPj7KHQ7) == null)) {
                HISPj7KHQ7.DxDJysLV5r(lottieAnimationView2);
            }
            C7182Oooo000 oooo0002 = this.binding;
            if (oooo0002 != null && (progressBar2 = oooo0002.Wja3o2vx62) != null) {
                HISPj7KHQ7.HISPj7KHQ7(progressBar2);
                return;
            }
            return;
        }
        C7182Oooo000 oooo0003 = this.binding;
        if (!(oooo0003 == null || (progressBar = oooo0003.Wja3o2vx62) == null)) {
            HISPj7KHQ7.DxDJysLV5r(progressBar);
        }
        C7182Oooo000 oooo0004 = this.binding;
        if (oooo0004 != null && (lottieAnimationView = oooo0004.HISPj7KHQ7) != null) {
            HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0097, code lost:
        r6 = r6.HISPj7KHQ7();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "animResId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            boolean r0 = r5._isLoading
            if (r0 == 0) goto L_0x000c
            r5.HISPj7KHQ7()
        L_0x000c:
            oOOO0O0O.o0oooooo.Oooo000 r0 = r5.binding
            r1 = 0
            if (r0 != 0) goto L_0x0054
            android.content.Context r0 = r5.context
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.ViewGroup r2 = r5.rootView
            r3 = 2131558894(0x7f0d01ee, float:1.8743117E38)
            android.view.View r0 = r0.inflate(r3, r2, r1)
            r2 = 2131362845(0x7f0a041d, float:1.8345482E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            com.airbnb.lottie.LottieAnimationView r3 = (com.airbnb.lottie.LottieAnimationView) r3
            if (r3 == 0) goto L_0x0040
            r2 = 2131363272(0x7f0a05c8, float:1.8346348E38)
            android.view.View r4 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            android.widget.ProgressBar r4 = (android.widget.ProgressBar) r4
            if (r4 == 0) goto L_0x0040
            oOOO0O0O.o0oooooo.Oooo000 r2 = new oOOO0O0O.o0oooooo.Oooo000
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r2.<init>(r0, r3, r4)
            r5.binding = r2
            goto L_0x0054
        L_0x0040:
            android.content.res.Resources r6 = r0.getResources()
            java.lang.String r6 = r6.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        L_0x0054:
            boolean r0 = r5.isLottieAnimationCapable
            r2 = 1
            if (r0 == 0) goto L_0x007c
            oOOO0O0O.o0oooooo.Oooo000 r0 = r5.binding
            if (r0 == 0) goto L_0x0070
            com.airbnb.lottie.LottieAnimationView r0 = r0.HISPj7KHQ7
            if (r0 == 0) goto L_0x0070
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r0)
            android.content.Context r3 = r0.getContext()
            java.lang.String r4 = "getContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.Wja3o2vx62(r0, r3, r6, r1, r2)
        L_0x0070:
            oOOO0O0O.o0oooooo.Oooo000 r6 = r5.binding
            if (r6 == 0) goto L_0x0092
            android.widget.ProgressBar r6 = r6.Wja3o2vx62
            if (r6 == 0) goto L_0x0092
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r6)
            goto L_0x0092
        L_0x007c:
            oOOO0O0O.o0oooooo.Oooo000 r6 = r5.binding
            if (r6 == 0) goto L_0x0087
            android.widget.ProgressBar r6 = r6.Wja3o2vx62
            if (r6 == 0) goto L_0x0087
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r6)
        L_0x0087:
            oOOO0O0O.o0oooooo.Oooo000 r6 = r5.binding
            if (r6 == 0) goto L_0x0092
            com.airbnb.lottie.LottieAnimationView r6 = r6.HISPj7KHQ7
            if (r6 == 0) goto L_0x0092
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r6)
        L_0x0092:
            oOOO0O0O.o0oooooo.Oooo000 r6 = r5.binding
            r0 = 0
            if (r6 == 0) goto L_0x00a2
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.HISPj7KHQ7()
            if (r6 == 0) goto L_0x00a2
            android.view.ViewParent r6 = r6.getParent()
            goto L_0x00a3
        L_0x00a2:
            r6 = r0
        L_0x00a3:
            if (r6 != 0) goto L_0x00b2
            android.view.ViewGroup r6 = r5.rootView
            oOOO0O0O.o0oooooo.Oooo000 r1 = r5.binding
            if (r1 == 0) goto L_0x00af
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.HISPj7KHQ7()
        L_0x00af:
            r6.addView(r0)
        L_0x00b2:
            oOOO0O0O.o0oooooo.Oooo000 r6 = r5.binding
            if (r6 == 0) goto L_0x00bf
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.HISPj7KHQ7()
            if (r6 == 0) goto L_0x00bf
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r6)
        L_0x00bf:
            r5._isLoading = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoOO0.C7962Wja3o2vx62.eyd3OXAZgV(java.lang.String):void");
    }
}
