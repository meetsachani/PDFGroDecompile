package oOOO0O0O.o0Oo0Oo0;

import android.content.Context;
import androidx.annotation.Nullable;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOO0o  reason: case insensitive filesystem */
public final class C4660OooOO0o implements OooO0OO {
    private final OooO0OO baseDataSourceFactory;
    private final Context context;
    @Nullable
    private C4676Oooo00o transferListener;

    public C4660OooOO0o(Context context2) {
        OooOOO oooOOO = new OooOOO();
        this.context = context2.getApplicationContext();
        this.baseDataSourceFactory = oooOOO;
    }

    public final C4656OooO0Oo createDataSource() {
        OooOOO0 oooOOO0 = new OooOOO0(this.context, this.baseDataSourceFactory.createDataSource());
        C4676Oooo00o oooo00o = this.transferListener;
        if (oooo00o != null) {
            oooOOO0.Wja3o2vx62(oooo00o);
        }
        return oooOOO0;
    }
}
