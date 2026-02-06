package oOOO0O0O.o0oooo0O;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OoO0o0.C5020SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo0O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7134Wja3o2vx62 extends C5020SJowARcXwM implements DialogInterface.OnDismissListener {
    @Nullable
    private C2695HISPj7KHQ7 mBinding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7134Wja3o2vx62(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "mContext");
    }

    public final C2695HISPj7KHQ7 OooO0o() {
        return this.mBinding;
    }

    public abstract C2695HISPj7KHQ7 OooO0o0();

    public final void OooO0oO(C2695HISPj7KHQ7 hISPj7KHQ7) {
        this.mBinding = hISPj7KHQ7;
    }

    public void onCreate(Bundle bundle) {
        View Wja3o2vx62;
        Window window;
        super.onCreate(bundle);
        C2695HISPj7KHQ7 OooO0o0 = OooO0o0();
        this.mBinding = OooO0o0;
        View Wja3o2vx622 = OooO0o0.Wja3o2vx62();
        if (Wja3o2vx622 != null) {
            setContentView(Wja3o2vx622);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        if (window2 != null) {
            C3038OoooO.OooOO0o(window2, 0);
        }
        if (window2 != null) {
            window2.setGravity(80);
        }
        if (window2 != null) {
            window2.addFlags(Integer.MIN_VALUE);
        }
        C2695HISPj7KHQ7 hISPj7KHQ7 = this.mBinding;
        if (!(hISPj7KHQ7 == null || (Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62()) == null || (window = getWindow()) == null)) {
            C8064SJowARcXwM.DxDJysLV5r(Wja3o2vx62, window);
        }
        setOnDismissListener(this);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.mBinding = null;
    }
}
