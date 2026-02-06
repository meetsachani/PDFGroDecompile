package oOOO0O0O.OooOo0O;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOo0O.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C0458eyd3OXAZgV {
    private static final String TAG = "ActionProvider(support)";
    private final Context mContext;
    private C0455HISPj7KHQ7 mSubUiVisibilityListener;
    private C0457Wja3o2vx62 mVisibilityListener;

    public C0458eyd3OXAZgV(Context context) {
        this.mContext = context;
    }

    public abstract void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv);

    public final void DxDJysLV5r() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public abstract boolean HISPj7KHQ7();

    public abstract View Wja3o2vx62(MenuItem menuItem);

    public abstract boolean eyd3OXAZgV();
}
