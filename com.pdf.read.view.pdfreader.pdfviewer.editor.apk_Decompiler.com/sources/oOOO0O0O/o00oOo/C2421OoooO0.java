package oOOO0O0O.o00OoO;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView$Adapter$StateRestorationPolicy;
import com.grow.pdfpro.views.EmptyRecyclerView;
import oOOO0O0O.o00o00O0.C2701R7N8DF4OVS;
import oOOO0O0O.o0oOO0Oo.C5587OooO;

/* renamed from: oOOO0O0O.o00OoO.OoooO0  reason: case insensitive filesystem */
public final class C2421OoooO0 extends C2427OoooOo0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C2421OoooO0(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onChanged() {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                C2423OoooO0O ooooO0O = (C2423OoooO0O) obj;
                ooooO0O.eyd3OXAZgV = ooooO0O.HISPj7KHQ7.getItemCount();
                ooooO0O.Wja3o2vx62.OooO0Oo();
                return;
            case 1:
                ((C2701R7N8DF4OVS) obj).DxDJysLV5r(true);
                return;
            case 2:
                ((C5587OooO) obj).eyd3OXAZgV();
                return;
            case 3:
                ((EmptyRecyclerView) obj).HISPj7KHQ7();
                return;
            default:
                int i = com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EmptyRecyclerView.o0000OO0;
                ((com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EmptyRecyclerView) obj).HISPj7KHQ7();
                return;
        }
    }

    public void onItemRangeChanged(int i, int i2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C2423OoooO0O ooooO0O = (C2423OoooO0O) this.Wja3o2vx62;
                ooooO0O.Wja3o2vx62.OooO0oo(ooooO0O, i, i2, (Object) null);
                return;
            case 1:
                onChanged();
                return;
            case 2:
                ((C5587OooO) this.Wja3o2vx62).eyd3OXAZgV();
                return;
            default:
                return;
        }
    }

    public final void onItemRangeInserted(int i, int i2) {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                C2423OoooO0O ooooO0O = (C2423OoooO0O) obj;
                ooooO0O.eyd3OXAZgV += i2;
                C2383OooO0o oooO0o = ooooO0O.Wja3o2vx62;
                oooO0o.OooO(ooooO0O, i, i2);
                if (ooooO0O.eyd3OXAZgV > 0 && ooooO0O.HISPj7KHQ7.getStateRestorationPolicy() == RecyclerView$Adapter$StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                    oooO0o.eyd3OXAZgV();
                    return;
                }
                return;
            case 1:
                onChanged();
                return;
            case 2:
                ((C5587OooO) obj).eyd3OXAZgV();
                return;
            case 3:
                ((EmptyRecyclerView) obj).HISPj7KHQ7();
                return;
            default:
                Log.i("hiwhitley", "onItemRangeInserted" + i2);
                int i3 = com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EmptyRecyclerView.o0000OO0;
                ((com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EmptyRecyclerView) obj).HISPj7KHQ7();
                return;
        }
    }

    public void onItemRangeMoved(int i, int i2, int i3) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C2423OoooO0O ooooO0O = (C2423OoooO0O) this.Wja3o2vx62;
                ooooO0O.Wja3o2vx62.OooOO0(ooooO0O, i, i2);
                return;
            case 1:
                onChanged();
                return;
            case 2:
                ((C5587OooO) this.Wja3o2vx62).eyd3OXAZgV();
                return;
            default:
                return;
        }
    }

    public final void onItemRangeRemoved(int i, int i2) {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                C2423OoooO0O ooooO0O = (C2423OoooO0O) obj;
                ooooO0O.eyd3OXAZgV -= i2;
                C2383OooO0o oooO0o = ooooO0O.Wja3o2vx62;
                oooO0o.OooOO0O(ooooO0O, i, i2);
                if (ooooO0O.eyd3OXAZgV < 1 && ooooO0O.HISPj7KHQ7.getStateRestorationPolicy() == RecyclerView$Adapter$StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                    oooO0o.eyd3OXAZgV();
                    return;
                }
                return;
            case 1:
                onChanged();
                return;
            case 2:
                ((C5587OooO) obj).eyd3OXAZgV();
                return;
            case 3:
                ((EmptyRecyclerView) obj).HISPj7KHQ7();
                return;
            default:
                int i3 = com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EmptyRecyclerView.o0000OO0;
                ((com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EmptyRecyclerView) obj).HISPj7KHQ7();
                return;
        }
    }

    public void onStateRestorationPolicyChanged() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((C2423OoooO0O) this.Wja3o2vx62).Wja3o2vx62.eyd3OXAZgV();
                return;
            default:
                super.onStateRestorationPolicyChanged();
                return;
        }
    }

    public void onItemRangeChanged(int i, int i2, Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C2423OoooO0O ooooO0O = (C2423OoooO0O) this.Wja3o2vx62;
                ooooO0O.Wja3o2vx62.OooO0oo(ooooO0O, i, i2, obj);
                return;
            case 1:
                onChanged();
                return;
            case 2:
                ((C5587OooO) this.Wja3o2vx62).eyd3OXAZgV();
                return;
            default:
                super.onItemRangeChanged(i, i2, obj);
                return;
        }
    }
}
