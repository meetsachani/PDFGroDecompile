package oOOO0O0O.o00o0Oo0;

import android.net.Uri;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0Oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2820DxDJysLV5r {
    private final boolean isTriggeredForDescendants;
    private final Uri uri;

    public C2820DxDJysLV5r(boolean z, Uri uri2) {
        this.uri = uri2;
        this.isTriggeredForDescendants = z;
    }

    public final Uri HISPj7KHQ7() {
        return this.uri;
    }

    public final boolean Wja3o2vx62() {
        return this.isTriggeredForDescendants;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C2820DxDJysLV5r.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C2820DxDJysLV5r dxDJysLV5r = (C2820DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.uri, dxDJysLV5r.uri) && this.isTriggeredForDescendants == dxDJysLV5r.isTriggeredForDescendants;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isTriggeredForDescendants) + (this.uri.hashCode() * 31);
    }
}
