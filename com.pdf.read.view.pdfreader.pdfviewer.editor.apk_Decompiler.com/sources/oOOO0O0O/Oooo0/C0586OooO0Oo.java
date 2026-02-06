package oOOO0O0O.Oooo0;

import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import oOOO0O0O.Oooo0O0.C0610BsUTWEAMAI;
import oOOO0O0O.Oooo0O0.C0611DxDJysLV5r;
import oOOO0O0O.Oooo0O0.R7N8DF4OVS;
import oOOO0O0O.Oooo0O0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo0.OooO0Oo  reason: case insensitive filesystem */
public final class C0586OooO0Oo {
    private long accentColor;
    private C0610BsUTWEAMAI defaultTab;
    private boolean isCustomAccentColorApplied;
    private boolean isOrderedSelection;
    private int maxItems;
    private SJowARcXwM mediaType = R7N8DF4OVS.HISPj7KHQ7;

    public C0586OooO0Oo() {
        int i = Build.VERSION.SDK_INT;
        this.maxItems = (i < 33 && (i < 30 || SdkExtensions.getExtensionVersion(30) < 2)) ? Integer.MAX_VALUE : MediaStore.getPickImagesMaxLimit();
        this.defaultTab = C0611DxDJysLV5r.HISPj7KHQ7;
    }

    public final void BsUTWEAMAI(long j) {
        this.accentColor = j;
    }

    public final boolean DxDJysLV5r() {
        return this.isCustomAccentColorApplied;
    }

    public final long HISPj7KHQ7() {
        return this.accentColor;
    }

    public final void OooO00o(boolean z) {
        this.isOrderedSelection = z;
    }

    public final void OyIbF7L6XB(SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<set-?>");
        this.mediaType = sJowARcXwM;
    }

    public final void R7N8DF4OVS(boolean z) {
        this.isCustomAccentColorApplied = z;
    }

    public final void SJowARcXwM(int i) {
        this.maxItems = i;
    }

    public final C0610BsUTWEAMAI Wja3o2vx62() {
        return this.defaultTab;
    }

    public final void cWbN6pumKk(C0610BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "<set-?>");
        this.defaultTab = bsUTWEAMAI;
    }

    public final SJowARcXwM eyd3OXAZgV() {
        return this.mediaType;
    }
}
