package oOOO0O0O.o0Oo0OOo;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00ooooo.C3574HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooO0o  reason: case insensitive filesystem */
public final class C4594OooO0o extends OooO0OO {
    public final /* synthetic */ C4603OooOOOo HISPj7KHQ7;
    private final String[] playbackSpeedTexts;
    private final float[] playbackSpeeds;
    private int selectedIndex;

    public C4594OooO0o(C4603OooOOOo oooOOOo, String[] strArr, float[] fArr) {
        this.HISPj7KHQ7 = oooOOOo;
        this.playbackSpeedTexts = strArr;
        this.playbackSpeeds = fArr;
    }

    public static /* synthetic */ void HISPj7KHQ7(C4594OooO0o oooO0o, int i) {
        int i2 = oooO0o.selectedIndex;
        C4603OooOOOo oooOOOo = oooO0o.HISPj7KHQ7;
        if (i != i2) {
            oooOOOo.setPlaybackSpeed(oooO0o.playbackSpeeds[i]);
        }
        oooOOOo.settingsWindow.dismiss();
    }

    public final String Wja3o2vx62() {
        return this.playbackSpeedTexts[this.selectedIndex];
    }

    public final void eyd3OXAZgV(float f) {
        int i = 0;
        float f2 = Float.MAX_VALUE;
        int i2 = 0;
        while (true) {
            float[] fArr = this.playbackSpeeds;
            if (i < fArr.length) {
                float abs = Math.abs(f - fArr[i]);
                if (abs < f2) {
                    i2 = i;
                    f2 = abs;
                }
                i++;
            } else {
                this.selectedIndex = i2;
                return;
            }
        }
    }

    public final int getItemCount() {
        return this.playbackSpeedTexts.length;
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C4598OooOO0 oooOO0 = (C4598OooOO0) oooOO0o;
        String[] strArr = this.playbackSpeedTexts;
        if (i < strArr.length) {
            oooOO0.Wja3o2vx62.setText(strArr[i]);
        }
        if (i == this.selectedIndex) {
            oooOO0.itemView.setSelected(true);
            oooOO0.eyd3OXAZgV.setVisibility(0);
        } else {
            oooOO0.itemView.setSelected(false);
            oooOO0.eyd3OXAZgV.setVisibility(4);
        }
        oooOO0.itemView.setOnClickListener(new C3574HISPj7KHQ7(this, i, 1));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4598OooOO0(LayoutInflater.from(this.HISPj7KHQ7.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }
}
