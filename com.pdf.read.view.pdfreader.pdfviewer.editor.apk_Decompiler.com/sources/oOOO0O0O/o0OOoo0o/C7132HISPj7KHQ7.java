package oOOO0O0O.o0oooo0O;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7132HISPj7KHQ7 extends Dialog implements DialogInterface.OnDismissListener {
    @Nullable
    private C2695HISPj7KHQ7 mBinding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7132HISPj7KHQ7(Context context, int i) {
        super(context, i);
        C8255OooO0o0.OooOOO0(context, "mContext");
    }

    public abstract C2695HISPj7KHQ7 HISPj7KHQ7();

    public abstract void Wja3o2vx62();

    public final C2695HISPj7KHQ7 eyd3OXAZgV() {
        return this.mBinding;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2695HISPj7KHQ7 HISPj7KHQ7 = HISPj7KHQ7();
        this.mBinding = HISPj7KHQ7;
        setContentView(HISPj7KHQ7.Wja3o2vx62());
        setOnDismissListener(this);
        Wja3o2vx62();
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.mBinding = null;
    }
}
