package oOOO0O0O.Oooo0;

import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import oOOO0O0O.Oooo0O0.C0610BsUTWEAMAI;
import oOOO0O0O.Oooo0O0.C0611DxDJysLV5r;
import oOOO0O0O.Oooo0O0.R7N8DF4OVS;
import oOOO0O0O.Oooo0O0.SJowARcXwM;

public final class OooO0OO {
    private long accentColor;
    private C0610BsUTWEAMAI defaultTab;
    private boolean isCustomAccentColorApplied;
    private boolean isOrderedSelection;
    private int maxItems;
    private SJowARcXwM mediaType = R7N8DF4OVS.HISPj7KHQ7;

    public OooO0OO() {
        int i = Build.VERSION.SDK_INT;
        this.maxItems = (i < 33 && (i < 30 || SdkExtensions.getExtensionVersion(30) < 2)) ? Integer.MAX_VALUE : MediaStore.getPickImagesMaxLimit();
        this.defaultTab = C0611DxDJysLV5r.HISPj7KHQ7;
    }

    public final void BsUTWEAMAI(boolean z) {
        this.isOrderedSelection = z;
    }

    public final void DxDJysLV5r(SJowARcXwM sJowARcXwM) {
        this.mediaType = sJowARcXwM;
    }

    public final C0586OooO0Oo HISPj7KHQ7() {
        C0586OooO0Oo oooO0Oo = new C0586OooO0Oo();
        oooO0Oo.OyIbF7L6XB(this.mediaType);
        oooO0Oo.SJowARcXwM(this.maxItems);
        oooO0Oo.OooO00o(this.isOrderedSelection);
        oooO0Oo.cWbN6pumKk(this.defaultTab);
        oooO0Oo.R7N8DF4OVS(this.isCustomAccentColorApplied);
        oooO0Oo.BsUTWEAMAI(this.accentColor);
        return oooO0Oo;
    }

    public final void Wja3o2vx62(C0610BsUTWEAMAI bsUTWEAMAI) {
        this.defaultTab = bsUTWEAMAI;
    }

    public final void eyd3OXAZgV(int i) {
        this.maxItems = i;
    }
}
