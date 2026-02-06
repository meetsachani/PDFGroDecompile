package oOOO0O0O.o0OoOO0o;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000o0O0.C1603Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OoOO0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5034DxDJysLV5r extends C1603Wja3o2vx62 {
    public final /* synthetic */ Chip eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5034DxDJysLV5r(Chip chip, Chip chip2) {
        super(chip2);
        this.eyd3OXAZgV = chip;
    }

    public final void DxDJysLV5r(ArrayList arrayList) {
        arrayList.add(0);
        int i = Chip.o0000OO0;
        Chip chip = this.eyd3OXAZgV;
        if (chip.OyIbF7L6XB() && chip.OooO0O0() && chip.onCloseIconClickListener != null) {
            arrayList.add(1);
        }
    }

    public final void cWbN6pumKk(int i, R7N8DF4OVS r7n8df4ovs) {
        CharSequence charSequence = "";
        if (i == 1) {
            Chip chip = this.eyd3OXAZgV;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                r7n8df4ovs.OooOooo(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                r7n8df4ovs.OooOooo(context.getString(R.string.mtrl_chip_close_icon_content_description, new Object[]{charSequence}).trim());
            }
            r7n8df4ovs.OooOo0o(chip.getCloseIconTouchBoundsInt());
            r7n8df4ovs.Wja3o2vx62(BsUTWEAMAI.BsUTWEAMAI);
            r7n8df4ovs.Oooo0(chip.isEnabled());
            return;
        }
        r7n8df4ovs.OooOooo(charSequence);
        r7n8df4ovs.OooOo0o(Chip.EMPTY_BOUNDS);
    }
}
