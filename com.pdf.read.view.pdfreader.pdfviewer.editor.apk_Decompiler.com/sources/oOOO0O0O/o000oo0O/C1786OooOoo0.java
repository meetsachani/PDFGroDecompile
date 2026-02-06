package oOOO0O0O.o000oo0o;

import android.graphics.Typeface;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000oo.C1755HISPj7KHQ7;
import oOOO0O0O.o000oo.C1756Wja3o2vx62;

/* renamed from: oOOO0O0O.o000oo0o.OooOoo0  reason: case insensitive filesystem */
public final class C1786OooOoo0 {
    private static final int DEFAULT_ROOT_SIZE = 1024;
    private static final String S_TRACE_CREATE_REPO = "EmojiCompat.MetadataRepo.create";
    private final char[] mEmojiCharArray;
    private final C1756Wja3o2vx62 mMetadataList;
    private final C1784OooOoOO mRootNode = new C1784OooOoOO(1024);
    private final Typeface mTypeface;

    public C1786OooOoo0(Typeface typeface, C1756Wja3o2vx62 wja3o2vx62) {
        int i;
        int i2;
        this.mTypeface = typeface;
        this.mMetadataList = wja3o2vx62;
        int HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7(6);
        if (HISPj7KHQ7 != 0) {
            int i3 = HISPj7KHQ7 + wja3o2vx62.HISPj7KHQ7;
            i = wja3o2vx62.Wja3o2vx62.getInt(wja3o2vx62.Wja3o2vx62.getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.mEmojiCharArray = new char[(i * 2)];
        int HISPj7KHQ72 = wja3o2vx62.HISPj7KHQ7(6);
        if (HISPj7KHQ72 != 0) {
            int i4 = HISPj7KHQ72 + wja3o2vx62.HISPj7KHQ7;
            i2 = wja3o2vx62.Wja3o2vx62.getInt(wja3o2vx62.Wja3o2vx62.getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            C1788OooOooo oooOooo = new C1788OooOooo(this, i5);
            C1755HISPj7KHQ7 BsUTWEAMAI = oooOooo.BsUTWEAMAI();
            int HISPj7KHQ73 = BsUTWEAMAI.HISPj7KHQ7(4);
            Character.toChars(HISPj7KHQ73 != 0 ? BsUTWEAMAI.Wja3o2vx62.getInt(HISPj7KHQ73 + BsUTWEAMAI.HISPj7KHQ7) : 0, this.mEmojiCharArray, i5 * 2);
            eyd3OXAZgV.OooO00o(oooOooo.eyd3OXAZgV() > 0, "invalid metadata codepoint length");
            this.mRootNode.eyd3OXAZgV(oooOooo, 0, oooOooo.eyd3OXAZgV() - 1);
        }
    }

    public final Typeface BsUTWEAMAI() {
        return this.mTypeface;
    }

    public final C1784OooOoOO DxDJysLV5r() {
        return this.mRootNode;
    }

    public final char[] HISPj7KHQ7() {
        return this.mEmojiCharArray;
    }

    public final C1756Wja3o2vx62 Wja3o2vx62() {
        return this.mMetadataList;
    }

    public final int eyd3OXAZgV() {
        C1756Wja3o2vx62 wja3o2vx62 = this.mMetadataList;
        int HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7(4);
        if (HISPj7KHQ7 != 0) {
            return wja3o2vx62.Wja3o2vx62.getInt(HISPj7KHQ7 + wja3o2vx62.HISPj7KHQ7);
        }
        return 0;
    }
}
