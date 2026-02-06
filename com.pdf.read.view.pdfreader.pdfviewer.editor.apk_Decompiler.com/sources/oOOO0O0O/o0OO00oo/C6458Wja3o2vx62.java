package oOOO0O0O.o0oo00Oo;

import android.net.Uri;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.commondata.utils.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0oOoOoO.C6398OooO0Oo;
import oOOO0O0O.oO0Ooooo.C8067eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oo00Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6458Wja3o2vx62 extends C0372OooOO0o {
    public final /* synthetic */ C6459eyd3OXAZgV Wja3o2vx62;
    @NotNull
    private C6398OooO0Oo binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6458Wja3o2vx62(C6459eyd3OXAZgV eyd3oxazgv, C6398OooO0Oo oooO0Oo) {
        super(oooO0Oo.HISPj7KHQ7());
        this.Wja3o2vx62 = eyd3oxazgv;
        this.binding = oooO0Oo;
    }

    public final void HISPj7KHQ7(int i) {
        C6459eyd3OXAZgV eyd3oxazgv = this.Wja3o2vx62;
        Uri uri = (Uri) eyd3oxazgv.HISPj7KHQ7().get(i);
        C6398OooO0Oo oooO0Oo = this.binding;
        C8067eyd3OXAZgV.HISPj7KHQ7(oooO0Oo.HISPj7KHQ7, uri.toString());
        AppCompatImageView appCompatImageView = oooO0Oo.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(appCompatImageView, "ivRemove");
        HISPj7KHQ7.eyd3OXAZgV(appCompatImageView, new C2516DxDJysLV5r(15, eyd3oxazgv, uri));
    }
}
