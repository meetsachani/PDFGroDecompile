package oOOO0O0O.o0Oo0OOo;

import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOO0O  reason: case insensitive filesystem */
public final class C4599OooOO0O extends C4601OooOOO {
    public final /* synthetic */ C4603OooOOOo eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4599OooOO0O(C4603OooOOOo oooOOOo) {
        super(oooOOOo);
        this.eyd3OXAZgV = oooOOOo;
    }

    public final void DxDJysLV5r(List list) {
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                break;
            }
            C4600OooOO0o oooOO0o = (C4600OooOO0o) list.get(i);
            if (oooOO0o.HISPj7KHQ7.R7N8DF4OVS(oooOO0o.Wja3o2vx62)) {
                z = true;
                break;
            }
            i++;
        }
        C4603OooOOOo oooOOOo = this.eyd3OXAZgV;
        if (oooOOOo.subtitleButton != null) {
            oooOOOo.subtitleButton.setImageDrawable(z ? oooOOOo.subtitleOnButtonDrawable : oooOOOo.subtitleOffButtonDrawable);
            oooOOOo.subtitleButton.setContentDescription(z ? oooOOOo.subtitleOnContentDescription : oooOOOo.subtitleOffContentDescription);
        }
        this.HISPj7KHQ7 = list;
    }

    /* renamed from: HISPj7KHQ7 */
    public final void onBindViewHolder(C4598OooOO0 oooOO0, int i) {
        super.onBindViewHolder(oooOO0, i);
        if (i > 0) {
            C4600OooOO0o oooOO0o = (C4600OooOO0o) this.HISPj7KHQ7.get(i - 1);
            oooOO0.eyd3OXAZgV.setVisibility(oooOO0o.HISPj7KHQ7.R7N8DF4OVS(oooOO0o.Wja3o2vx62) ? 0 : 4);
        }
    }

    public final void Wja3o2vx62(C4598OooOO0 oooOO0) {
        oooOO0.Wja3o2vx62.setText(R.string.exo_track_selection_none);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.HISPj7KHQ7.size()) {
                break;
            }
            C4600OooOO0o oooOO0o = (C4600OooOO0o) this.HISPj7KHQ7.get(i2);
            if (oooOO0o.HISPj7KHQ7.R7N8DF4OVS(oooOO0o.Wja3o2vx62)) {
                i = 4;
                break;
            }
            i2++;
        }
        oooOO0.eyd3OXAZgV.setVisibility(i);
        oooOO0.itemView.setOnClickListener(new cWbN6pumKk(this, 18));
    }

    public final void eyd3OXAZgV(String str) {
    }
}
