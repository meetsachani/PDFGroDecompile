package oOOO0O0O.o0oooo00;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO000Ooo.C7224OooOo0;
import oOOO0O0O.oO000oO0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo00.OooO0oO  reason: case insensitive filesystem */
public final class C7116OooO0oO extends OooO0OO {
    /* access modifiers changed from: private */
    @NotNull
    public final Activity activity;
    /* access modifiers changed from: private */
    @Nullable
    public final C7115OooO0o0 callback;

    public C7116OooO0oO(FragmentActivity fragmentActivity, eyd3OXAZgV eyd3oxazgv) {
        this.activity = fragmentActivity;
        this.callback = eyd3oxazgv;
    }

    public final int getItemCount() {
        return 1;
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C8255OooO0o0.OooOOO0(oooOO0o, "holder");
        C7114OooO0o oooO0o = oooOO0o instanceof C7114OooO0o ? (C7114OooO0o) oooOO0o : null;
        if (oooO0o != null) {
            oooO0o.HISPj7KHQ7();
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_home_permission, viewGroup, false);
        int i2 = R.id.constGo;
        if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.constGo, inflate)) != null) {
            i2 = R.id.iconImage;
            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.iconImage, inflate)) != null) {
                i2 = R.id.imgGo;
                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgGo, inflate)) != null) {
                    i2 = R.id.lottieHandView;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.lottieHandView, inflate);
                    if (lottieAnimationView != null) {
                        i2 = R.id.mainContainer;
                        if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.mainContainer, inflate)) != null) {
                            i2 = R.id.rightImage;
                            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.rightImage, inflate)) != null) {
                                i2 = R.id.tvDescription;
                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate)) != null) {
                                    i2 = R.id.tvGo;
                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvGo, inflate)) != null) {
                                        i2 = R.id.tvTitle;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                            return new C7114OooO0o(this, new C7224OooOo0((FrameLayout) inflate, lottieAnimationView));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
