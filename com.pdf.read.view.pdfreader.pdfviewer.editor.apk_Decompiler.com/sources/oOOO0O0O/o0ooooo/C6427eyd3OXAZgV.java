package oOOO0O0O.o0oOooO;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import java.util.Set;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOooo0.C6432DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6427eyd3OXAZgV {
    @NotNull
    private final C6425HISPj7KHQ7 mMatisse;
    @NotNull
    private final C6432DxDJysLV5r mSelectionSpec;

    public C6427eyd3OXAZgV(C6425HISPj7KHQ7 hISPj7KHQ7, Set set) {
        this.mMatisse = hISPj7KHQ7;
        C6432DxDJysLV5r HISPj7KHQ7 = C6435eyd3OXAZgV.INSTANCE;
        HISPj7KHQ7.OooO00o = false;
        HISPj7KHQ7.OooO0OO = 2132017595;
        HISPj7KHQ7.HISPj7KHQ7 = false;
        HISPj7KHQ7.BsUTWEAMAI = 1;
        HISPj7KHQ7.OooO0O0 = 3;
        HISPj7KHQ7.Wja3o2vx62 = 0;
        HISPj7KHQ7.OooO0Oo = 0.5f;
        HISPj7KHQ7.DxDJysLV5r = new C4456OooO0O0(25);
        HISPj7KHQ7.eyd3OXAZgV = true;
        HISPj7KHQ7.OyIbF7L6XB = true;
        this.mSelectionSpec = HISPj7KHQ7;
        HISPj7KHQ7.cWbN6pumKk = set;
        HISPj7KHQ7.R7N8DF4OVS = false;
        HISPj7KHQ7.SJowARcXwM = -1;
    }

    public final void BsUTWEAMAI() {
        this.mSelectionSpec.getClass();
        this.mSelectionSpec.getClass();
        this.mSelectionSpec.BsUTWEAMAI = 10;
    }

    public final void DxDJysLV5r(C4456OooO0O0 oooO0O0) {
        this.mSelectionSpec.DxDJysLV5r = oooO0O0;
    }

    public final void HISPj7KHQ7() {
        this.mSelectionSpec.HISPj7KHQ7 = true;
    }

    public final void OyIbF7L6XB() {
        this.mSelectionSpec.OooO0Oo = 0.85f;
    }

    public final void R7N8DF4OVS() {
        this.mSelectionSpec.SJowARcXwM = -1;
    }

    public final void SJowARcXwM() {
        this.mSelectionSpec.OooO00o = true;
    }

    public final void Wja3o2vx62() {
        Activity HISPj7KHQ7 = this.mMatisse.HISPj7KHQ7();
        if (HISPj7KHQ7 != null) {
            Intent intent = new Intent(HISPj7KHQ7, MatisseActivity.class);
            Fragment Wja3o2vx62 = this.mMatisse.Wja3o2vx62();
            if (Wja3o2vx62 != null) {
                Wja3o2vx62.startActivityForResult(intent, 11);
            } else {
                HISPj7KHQ7.startActivityForResult(intent, 11);
            }
        }
    }

    public final void cWbN6pumKk() {
        this.mSelectionSpec.OyIbF7L6XB = true;
    }

    public final void eyd3OXAZgV(int i) {
        this.mSelectionSpec.Wja3o2vx62 = i;
    }
}
