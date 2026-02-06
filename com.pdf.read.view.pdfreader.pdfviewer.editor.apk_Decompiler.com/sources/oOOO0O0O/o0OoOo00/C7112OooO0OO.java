package oOOO0O0O.o0oooo00;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.commondata.utils.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.oO000Ooo.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.OooO0OO  reason: case insensitive filesystem */
public final class C7112OooO0OO extends C0372OooOO0o {
    public final /* synthetic */ C7113OooO0Oo Wja3o2vx62;
    @NotNull
    private final OooOo00 binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7112OooO0OO(C7113OooO0Oo oooO0Oo, OooOo00 oooOo00) {
        super(oooOo00.HISPj7KHQ7());
        this.Wja3o2vx62 = oooO0Oo;
        this.binding = oooOo00;
    }

    public final void HISPj7KHQ7(C7111OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "fileType");
        this.binding.eyd3OXAZgV.setText(oooO0O0.HISPj7KHQ7());
        if (oooO0O0.Wja3o2vx62()) {
            TextView textView = this.binding.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(textView, "btnSetDefault");
            HISPj7KHQ7.Wja3o2vx62(textView);
            AppCompatImageView appCompatImageView = this.binding.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(appCompatImageView, "clTick");
            HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
        } else {
            TextView textView2 = this.binding.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(textView2, "btnSetDefault");
            HISPj7KHQ7.DxDJysLV5r(textView2);
            AppCompatImageView appCompatImageView2 = this.binding.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(appCompatImageView2, "clTick");
            HISPj7KHQ7.HISPj7KHQ7(appCompatImageView2);
        }
        ConstraintLayout HISPj7KHQ7 = this.binding.HISPj7KHQ7();
        C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
        HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ7, new C2516DxDJysLV5r(23, oooO0O0, this.Wja3o2vx62));
    }
}
