package oOOO0O0O.o00OoO;

import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;

/* renamed from: oOOO0O0O.o00OoO.OoooO0O  reason: case insensitive filesystem */
public final class C2423OoooO0O {
    public final OooO0OO HISPj7KHQ7;
    public final C2383OooO0o Wja3o2vx62;
    public int eyd3OXAZgV;
    private C2427OoooOo0 mAdapterObserver = new C2421OoooO0(this, 0);
    private final o0OO00O mStableIdLookup;
    private final C2447o00000o0 mViewTypeLookup;

    public C2423OoooO0O(OooO0OO oooO0OO, C2383OooO0o oooO0o, o0000Ooo o0000ooo, o0OO00O o0oo00o) {
        this.HISPj7KHQ7 = oooO0OO;
        this.Wja3o2vx62 = oooO0o;
        C2446o00000Oo o00000oo = (C2446o00000Oo) o0000ooo;
        o00000oo.getClass();
        this.mViewTypeLookup = new o00000OO(o00000oo, this);
        this.mStableIdLookup = o0oo00o;
        this.eyd3OXAZgV = oooO0OO.getItemCount();
        oooO0OO.registerAdapterDataObserver(this.mAdapterObserver);
    }

    public final C0372OooOO0o DxDJysLV5r(ViewGroup viewGroup, int i) {
        return this.HISPj7KHQ7.onCreateViewHolder(viewGroup, this.mViewTypeLookup.HISPj7KHQ7(i));
    }

    public final void HISPj7KHQ7() {
        this.HISPj7KHQ7.unregisterAdapterDataObserver(this.mAdapterObserver);
        this.mViewTypeLookup.dispose();
    }

    public final long Wja3o2vx62(int i) {
        return this.mStableIdLookup.OooO0oo(this.HISPj7KHQ7.getItemId(i));
    }

    public final int eyd3OXAZgV(int i) {
        return this.mViewTypeLookup.Wja3o2vx62(this.HISPj7KHQ7.getItemViewType(i));
    }
}
