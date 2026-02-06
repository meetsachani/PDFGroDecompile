package oOOO0O0O.o0oOo0Oo;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.bumptech.glide.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3599OooO0OO;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0oOo0O.C6343BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6359R7N8DF4OVS extends C0372OooOO0o {
    public final /* synthetic */ C6361cWbN6pumKk Wja3o2vx62;
    @NotNull
    private final C6343BsUTWEAMAI binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6359R7N8DF4OVS(C6361cWbN6pumKk cwbn6pumkk, C6343BsUTWEAMAI bsUTWEAMAI) {
        super(bsUTWEAMAI.HISPj7KHQ7());
        this.Wja3o2vx62 = cwbn6pumkk;
        this.binding = bsUTWEAMAI;
    }

    public final void HISPj7KHQ7(int i, String str) {
        AppCompatImageView appCompatImageView = this.binding.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(appCompatImageView, "feedbackPreview");
        ((C3599OooO0OO) ((C3599OooO0OO) ((C3599OooO0OO) HISPj7KHQ7.OooO0OO(appCompatImageView.getContext()).Wja3o2vx62(Drawable.class).OooooO0(str).OooOooO(0)).BsUTWEAMAI(OooO.Wja3o2vx62)).Oooo0oo()).OoooOoo(appCompatImageView);
        if (str.length() == 0) {
            AppCompatImageView appCompatImageView2 = this.binding.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(appCompatImageView2, "previewRemove");
            appCompatImageView2.setVisibility(8);
            AppCompatImageView appCompatImageView3 = this.binding.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatImageView3, "addFeedback");
            appCompatImageView3.setVisibility(0);
        } else {
            AppCompatImageView appCompatImageView4 = this.binding.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(appCompatImageView4, "previewRemove");
            appCompatImageView4.setVisibility(0);
            AppCompatImageView appCompatImageView5 = this.binding.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatImageView5, "addFeedback");
            appCompatImageView5.setVisibility(8);
        }
        AppCompatImageView appCompatImageView6 = this.binding.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(appCompatImageView6, "previewRemove");
        C6361cWbN6pumKk cwbn6pumkk = this.Wja3o2vx62;
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView6, new C6358HISPj7KHQ7(cwbn6pumkk, i, 1));
        ConstraintLayout HISPj7KHQ7 = this.binding.HISPj7KHQ7();
        C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ7, new C2516DxDJysLV5r(6, str, cwbn6pumkk));
    }
}
