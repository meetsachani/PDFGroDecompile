package oOOO0O0O.o000Oooo;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.OoooO00.C0754OooOo0O;

/* renamed from: oOOO0O0O.o000Oooo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C1507BsUTWEAMAI {
    private static final String TAG = "ActionProvider(support)";
    private final Context mContext;
    private C1567eyd3OXAZgV mSubUiVisibilityListener;
    private C1508DxDJysLV5r mVisibilityListener;

    public C1507BsUTWEAMAI(Context context) {
        this.mContext = context;
    }

    public abstract void BsUTWEAMAI(C0754OooOo0O oooOo0O);

    public abstract boolean DxDJysLV5r();

    public abstract boolean HISPj7KHQ7();

    public abstract void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv);

    public abstract boolean R7N8DF4OVS();

    public final void SJowARcXwM(C1567eyd3OXAZgV eyd3oxazgv) {
        this.mSubUiVisibilityListener = eyd3oxazgv;
    }

    public abstract boolean Wja3o2vx62();

    public final void cWbN6pumKk() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public abstract View eyd3OXAZgV(MenuItem menuItem);
}
