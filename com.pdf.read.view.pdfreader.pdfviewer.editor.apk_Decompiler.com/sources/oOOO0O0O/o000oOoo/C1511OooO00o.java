package oOOO0O0O.o000Oooo;

import android.content.ClipData;
import android.view.ContentInfo;
import oOOO0O0O.o00000Oo.C1110Oooo00o;

/* renamed from: oOOO0O0O.o000Oooo.OooO00o  reason: case insensitive filesystem */
public final class C1511OooO00o implements C1512OooO0O0 {
    private final ContentInfo mWrapped;

    public C1511OooO00o(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.mWrapped = C1110Oooo00o.OooO0o(contentInfo);
    }

    public final ContentInfo HISPj7KHQ7() {
        return this.mWrapped;
    }

    public final ClipData Wja3o2vx62() {
        return this.mWrapped.getClip();
    }

    public final int eyd3OXAZgV() {
        return this.mWrapped.getFlags();
    }

    public final int getSource() {
        return this.mWrapped.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.mWrapped + "}";
    }
}
