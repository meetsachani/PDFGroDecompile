package oOOO0O0O.o00OoO;

import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter$StateRestorationPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0oooo00.C7116OooO0oO;

/* renamed from: oOOO0O0O.o00OoO.OooO0Oo  reason: case insensitive filesystem */
public final class C2382OooO0Oo extends OooO0OO {
    private final C2383OooO0o mController;

    public C2382OooO0Oo(OooO0OO... oooO0OOArr) {
        C2381OooO0OO oooO0OO = C2381OooO0OO.Wja3o2vx62;
        List<OooO0OO> asList = Arrays.asList(oooO0OOArr);
        this.mController = new C2383OooO0o(this, oooO0OO);
        for (OooO0OO Wja3o2vx62 : asList) {
            this.mController.Wja3o2vx62(Wja3o2vx62);
        }
        super.setHasStableIds(this.mController.OooO00o());
    }

    public final void DxDJysLV5r(OooO0OO oooO0OO) {
        this.mController.OooOOO(oooO0OO);
    }

    public final void HISPj7KHQ7(C7116OooO0oO oooO0oO) {
        this.mController.HISPj7KHQ7(0, oooO0oO);
    }

    public final List Wja3o2vx62() {
        return Collections.unmodifiableList(this.mController.R7N8DF4OVS());
    }

    public final void eyd3OXAZgV(RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy) {
        super.setStateRestorationPolicy(recyclerView$Adapter$StateRestorationPolicy);
    }

    public final int findRelativeAdapterPositionIn(OooO0OO oooO0OO, C0372OooOO0o oooOO0o, int i) {
        return this.mController.cWbN6pumKk(oooO0OO, oooOO0o, i);
    }

    public final int getItemCount() {
        return this.mController.SJowARcXwM();
    }

    public final long getItemId(int i) {
        C2383OooO0o oooO0o = this.mController;
        C2384OooO0o0 BsUTWEAMAI = oooO0o.BsUTWEAMAI(i);
        long Wja3o2vx62 = BsUTWEAMAI.HISPj7KHQ7.Wja3o2vx62(BsUTWEAMAI.Wja3o2vx62);
        oooO0o.OooOOO0(BsUTWEAMAI);
        return Wja3o2vx62;
    }

    public final int getItemViewType(int i) {
        C2383OooO0o oooO0o = this.mController;
        C2384OooO0o0 BsUTWEAMAI = oooO0o.BsUTWEAMAI(i);
        int eyd3OXAZgV = BsUTWEAMAI.HISPj7KHQ7.eyd3OXAZgV(BsUTWEAMAI.Wja3o2vx62);
        oooO0o.OooOOO0(BsUTWEAMAI);
        return eyd3OXAZgV;
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.mController.OooO0O0(recyclerView);
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        this.mController.OooO0OO(oooOO0o, i);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.mController.OooO0o0(viewGroup, i);
    }

    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mController.OooO0o(recyclerView);
    }

    public final boolean onFailedToRecycleView(C0372OooOO0o oooOO0o) {
        return this.mController.OooO0oO(oooOO0o);
    }

    public final void onViewAttachedToWindow(C0372OooOO0o oooOO0o) {
        this.mController.OyIbF7L6XB(oooOO0o).HISPj7KHQ7.onViewAttachedToWindow(oooOO0o);
    }

    public final void onViewDetachedFromWindow(C0372OooOO0o oooOO0o) {
        this.mController.OyIbF7L6XB(oooOO0o).HISPj7KHQ7.onViewDetachedFromWindow(oooOO0o);
    }

    public final void onViewRecycled(C0372OooOO0o oooOO0o) {
        this.mController.OooOO0o(oooOO0o);
    }

    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    public final void setStateRestorationPolicy(RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }
}
