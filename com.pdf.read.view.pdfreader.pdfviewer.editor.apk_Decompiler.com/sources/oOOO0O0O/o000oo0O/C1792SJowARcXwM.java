package oOOO0O0O.o000oo0o;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o000oo0o.SJowARcXwM  reason: case insensitive filesystem */
public final class C1792SJowARcXwM extends C1790OyIbF7L6XB {
    private volatile C1786OooOoo0 mMetadataRepo;
    private volatile C1776OooOOo mProcessor;

    public final void DxDJysLV5r(C1786OooOoo0 oooOoo0) {
        this.mMetadataRepo = oooOoo0;
        C1786OooOoo0 oooOoo02 = this.mMetadataRepo;
        OooO0o HISPj7KHQ7 = this.HISPj7KHQ7.mSpanFactory;
        C1769OooO0O0 Wja3o2vx62 = this.HISPj7KHQ7.mGlyphChecker;
        this.HISPj7KHQ7.getClass();
        this.HISPj7KHQ7.getClass();
        this.mProcessor = new C1776OooOOo(oooOoo02, HISPj7KHQ7, Wja3o2vx62, Build.VERSION.SDK_INT >= 34 ? OooOOO0.HISPj7KHQ7() : C5505OooOOO0.o00o0O());
        this.HISPj7KHQ7.OooO0O0();
    }

    public final void HISPj7KHQ7() {
        C1772OooO0oO oooO0oO = this.HISPj7KHQ7;
        try {
            oooO0oO.HISPj7KHQ7.HISPj7KHQ7(new C1794cWbN6pumKk(this));
        } catch (Throwable th) {
            oooO0oO.OooO00o(th);
        }
    }

    public final CharSequence Wja3o2vx62(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        return this.mProcessor.eyd3OXAZgV(charSequence, i, i2, i3, z);
    }

    public final void eyd3OXAZgV(EditorInfo editorInfo) {
        editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.mMetadataRepo.eyd3OXAZgV());
        Bundle bundle = editorInfo.extras;
        this.HISPj7KHQ7.getClass();
        bundle.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
