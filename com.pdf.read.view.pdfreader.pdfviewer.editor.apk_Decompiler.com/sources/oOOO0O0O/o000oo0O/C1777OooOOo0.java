package oOOO0O0O.o000oo0o;

import java.util.Arrays;
import oOOO0O0O.o000oo.C1755HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oo0o.OooOOo0  reason: case insensitive filesystem */
public final class C1777OooOOo0 {
    private static final int STATE_DEFAULT = 1;
    private static final int STATE_WALKING = 2;
    private int mCurrentDepth;
    private C1784OooOoOO mCurrentNode;
    private final int[] mEmojiAsDefaultStyleExceptions;
    private C1784OooOoOO mFlushNode;
    private int mLastCodepoint;
    private final C1784OooOoOO mRootNode;
    private int mState = 1;
    private final boolean mUseEmojiAsDefaultStyle;

    public C1777OooOOo0(C1784OooOoOO oooOoOO, boolean z, int[] iArr) {
        this.mRootNode = oooOoOO;
        this.mCurrentNode = oooOoOO;
        this.mUseEmojiAsDefaultStyle = z;
        this.mEmojiAsDefaultStyleExceptions = iArr;
    }

    public final void BsUTWEAMAI() {
        this.mState = 1;
        this.mCurrentNode = this.mRootNode;
        this.mCurrentDepth = 0;
    }

    public final boolean DxDJysLV5r() {
        return this.mState == 2 && this.mCurrentNode.Wja3o2vx62() != null && (this.mCurrentDepth > 1 || R7N8DF4OVS());
    }

    public final int HISPj7KHQ7(int i) {
        C1784OooOoOO HISPj7KHQ7 = this.mCurrentNode.HISPj7KHQ7(i);
        int i2 = 1;
        if (this.mState != 2) {
            if (HISPj7KHQ7 == null) {
                BsUTWEAMAI();
                this.mLastCodepoint = i;
                return i2;
            }
            this.mState = 2;
            this.mCurrentNode = HISPj7KHQ7;
            this.mCurrentDepth = 1;
        } else if (HISPj7KHQ7 != null) {
            this.mCurrentNode = HISPj7KHQ7;
            this.mCurrentDepth++;
        } else {
            if (i == 65038) {
                BsUTWEAMAI();
            } else if (i != 65039) {
                if (this.mCurrentNode.Wja3o2vx62() != null) {
                    if (this.mCurrentDepth != 1) {
                        this.mFlushNode = this.mCurrentNode;
                        BsUTWEAMAI();
                    } else if (R7N8DF4OVS()) {
                        this.mFlushNode = this.mCurrentNode;
                        BsUTWEAMAI();
                    } else {
                        BsUTWEAMAI();
                    }
                    i2 = 3;
                } else {
                    BsUTWEAMAI();
                }
            }
            this.mLastCodepoint = i;
            return i2;
        }
        i2 = 2;
        this.mLastCodepoint = i;
        return i2;
    }

    public final boolean R7N8DF4OVS() {
        C1755HISPj7KHQ7 BsUTWEAMAI = this.mCurrentNode.Wja3o2vx62().BsUTWEAMAI();
        int HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(6);
        if ((HISPj7KHQ7 != 0 && BsUTWEAMAI.Wja3o2vx62.get(HISPj7KHQ7 + BsUTWEAMAI.HISPj7KHQ7) != 0) || this.mLastCodepoint == 65039) {
            return true;
        }
        if (this.mUseEmojiAsDefaultStyle) {
            if (this.mEmojiAsDefaultStyleExceptions == null) {
                return true;
            }
            if (Arrays.binarySearch(this.mEmojiAsDefaultStyleExceptions, this.mCurrentNode.Wja3o2vx62().Wja3o2vx62(0)) < 0) {
                return true;
            }
        }
        return false;
    }

    public final C1788OooOooo Wja3o2vx62() {
        return this.mCurrentNode.Wja3o2vx62();
    }

    public final C1788OooOooo eyd3OXAZgV() {
        return this.mFlushNode.Wja3o2vx62();
    }
}
