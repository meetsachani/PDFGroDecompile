package oOOO0O0O.o0Oo0OOo;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0Oo0.C4552Ooooooo;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOOO  reason: case insensitive filesystem */
public abstract class C4601OooOOO extends OooO0OO {
    public List HISPj7KHQ7 = new ArrayList();
    public final /* synthetic */ C4603OooOOOo Wja3o2vx62;

    public C4601OooOOO(C4603OooOOOo oooOOOo) {
        this.Wja3o2vx62 = oooOOOo;
    }

    /* renamed from: HISPj7KHQ7 */
    public void onBindViewHolder(C4598OooOO0 oooOO0, int i) {
        C4209o0ooOO0 SJowARcXwM = this.Wja3o2vx62.player;
        if (SJowARcXwM != null) {
            if (i == 0) {
                Wja3o2vx62(oooOO0);
                return;
            }
            boolean z = true;
            C4600OooOO0o oooOO0o = (C4600OooOO0o) this.HISPj7KHQ7.get(i - 1);
            C4552Ooooooo HISPj7KHQ72 = oooOO0o.HISPj7KHQ7.HISPj7KHQ7();
            int i2 = 0;
            if (((C4159OooOo0o) SJowARcXwM).o0OOO0o().o000O00O.get(HISPj7KHQ72) == null || !oooOO0o.HISPj7KHQ7.R7N8DF4OVS(oooOO0o.Wja3o2vx62)) {
                z = false;
            }
            oooOO0.Wja3o2vx62.setText(oooOO0o.eyd3OXAZgV);
            if (!z) {
                i2 = 4;
            }
            oooOO0.eyd3OXAZgV.setVisibility(i2);
            oooOO0.itemView.setOnClickListener(new C4602OooOOO0(this, SJowARcXwM, HISPj7KHQ72, oooOO0o));
        }
    }

    public abstract void Wja3o2vx62(C4598OooOO0 oooOO0);

    public abstract void eyd3OXAZgV(String str);

    public final int getItemCount() {
        if (this.HISPj7KHQ7.isEmpty()) {
            return 0;
        }
        return this.HISPj7KHQ7.size() + 1;
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4598OooOO0(LayoutInflater.from(this.Wja3o2vx62.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }
}
