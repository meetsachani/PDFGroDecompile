package oOOO0O0O.o000Oooo;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000Oooo.OooO0OO  reason: case insensitive filesystem */
public final class C1513OooO0OO implements C1512OooO0O0 {
    private final ClipData mClip;
    private final Bundle mExtras;
    private final int mFlags;
    private final Uri mLinkUri;
    private final int mSource;

    public C1513OooO0OO(C1562OyIbF7L6XB oyIbF7L6XB) {
        ClipData clipData = oyIbF7L6XB.HISPj7KHQ7;
        clipData.getClass();
        this.mClip = clipData;
        int i = oyIbF7L6XB.Wja3o2vx62;
        if (i < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        } else if (i <= 5) {
            this.mSource = i;
            int i2 = oyIbF7L6XB.eyd3OXAZgV;
            if ((i2 & 1) == i2) {
                this.mFlags = i2;
                this.mLinkUri = oyIbF7L6XB.DxDJysLV5r;
                this.mExtras = oyIbF7L6XB.BsUTWEAMAI;
                return;
            }
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        } else {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
    }

    public final ContentInfo HISPj7KHQ7() {
        return null;
    }

    public final ClipData Wja3o2vx62() {
        return this.mClip;
    }

    public final int eyd3OXAZgV() {
        return this.mFlags;
    }

    public final int getSource() {
        return this.mSource;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
        sb.append(this.mClip.getDescription());
        sb.append(", source=");
        int i = this.mSource;
        sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sb.append(", flags=");
        int i2 = this.mFlags;
        sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
        String str2 = "";
        if (this.mLinkUri == null) {
            str = str2;
        } else {
            str = ", hasLinkUri(" + this.mLinkUri.toString().length() + ")";
        }
        sb.append(str);
        if (this.mExtras != null) {
            str2 = ", hasExtras";
        }
        return C2371HISPj7KHQ7.OooO0oO(sb, str2, "}");
    }
}
