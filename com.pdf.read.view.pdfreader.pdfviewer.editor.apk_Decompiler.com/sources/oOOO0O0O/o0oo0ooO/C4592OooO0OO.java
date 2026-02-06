package oOOO0O0O.o0Oo0OOo;

import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0oOoo00.C4858SJowARcXwM;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooO0OO  reason: case insensitive filesystem */
public final class C4592OooO0OO extends C4601OooOOO {
    public final /* synthetic */ C4603OooOOOo eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4592OooO0OO(C4603OooOOOo oooOOOo) {
        super(oooOOOo);
        this.eyd3OXAZgV = oooOOOo;
    }

    public final boolean DxDJysLV5r(C4858SJowARcXwM sJowARcXwM) {
        for (int i = 0; i < this.HISPj7KHQ7.size(); i++) {
            if (sJowARcXwM.o000O00O.containsKey(((C4600OooOO0o) this.HISPj7KHQ7.get(i)).HISPj7KHQ7.HISPj7KHQ7())) {
                return true;
            }
        }
        return false;
    }

    public final void Wja3o2vx62(C4598OooOO0 oooOO0) {
        oooOO0.Wja3o2vx62.setText(R.string.exo_track_selection_auto);
        C4209o0ooOO0 SJowARcXwM = this.eyd3OXAZgV.player;
        SJowARcXwM.getClass();
        oooOO0.eyd3OXAZgV.setVisibility(DxDJysLV5r(((C4159OooOo0o) SJowARcXwM).o0OOO0o()) ? 4 : 0);
        oooOO0.itemView.setOnClickListener(new cWbN6pumKk(this, 16));
    }

    public final void eyd3OXAZgV(String str) {
        this.eyd3OXAZgV.settingsAdapter.HISPj7KHQ7(1, str);
    }
}
