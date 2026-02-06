package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;

final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new Wja3o2vx62(4);
    public final String o0000OO;
    public final String o0000OO0;
    public final boolean o0000OOO;
    public final int o0000OOo;
    public final String o0000Oo;
    public final int o0000Oo0;
    public final boolean o0000OoO;
    public final int o0000o;
    public final boolean o0000o0;
    public final boolean o0000o0O;
    public final boolean o0000o0o;
    public final String o0000oO0;
    public final int o0000oOO;
    public final boolean o0000oOo;

    public FragmentState(Fragment fragment) {
        this.o0000OO0 = fragment.getClass().getName();
        this.o0000OO = fragment.mWho;
        this.o0000OOO = fragment.mFromLayout;
        this.o0000OOo = fragment.mFragmentId;
        this.o0000Oo0 = fragment.mContainerId;
        this.o0000Oo = fragment.mTag;
        this.o0000OoO = fragment.mRetainInstance;
        this.o0000o0 = fragment.mRemoving;
        this.o0000o0O = fragment.mDetached;
        this.o0000o0o = fragment.mHidden;
        this.o0000o = fragment.mMaxState.ordinal();
        this.o0000oO0 = fragment.mTargetWho;
        this.o0000oOO = fragment.mTargetRequestCode;
        this.o0000oOo = fragment.mUserVisibleHint;
    }

    public final Fragment HISPj7KHQ7(C0362OooO0oO oooO0oO, ClassLoader classLoader) {
        Fragment Wja3o2vx62 = oooO0oO.Wja3o2vx62(classLoader, this.o0000OO0);
        Wja3o2vx62.mWho = this.o0000OO;
        Wja3o2vx62.mFromLayout = this.o0000OOO;
        Wja3o2vx62.mRestored = true;
        Wja3o2vx62.mFragmentId = this.o0000OOo;
        Wja3o2vx62.mContainerId = this.o0000Oo0;
        Wja3o2vx62.mTag = this.o0000Oo;
        Wja3o2vx62.mRetainInstance = this.o0000OoO;
        Wja3o2vx62.mRemoving = this.o0000o0;
        Wja3o2vx62.mDetached = this.o0000o0O;
        Wja3o2vx62.mHidden = this.o0000o0o;
        Wja3o2vx62.mMaxState = Lifecycle.State.values()[this.o0000o];
        Wja3o2vx62.mTargetWho = this.o0000oO0;
        Wja3o2vx62.mTargetRequestCode = this.o0000oOO;
        Wja3o2vx62.mUserVisibleHint = this.o0000oOo;
        return Wja3o2vx62;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.o0000OO0);
        sb.append(" (");
        sb.append(this.o0000OO);
        sb.append(")}:");
        if (this.o0000OOO) {
            sb.append(" fromLayout");
        }
        int i = this.o0000Oo0;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.o0000Oo;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.o0000OoO) {
            sb.append(" retainInstance");
        }
        if (this.o0000o0) {
            sb.append(" removing");
        }
        if (this.o0000o0O) {
            sb.append(" detached");
        }
        if (this.o0000o0o) {
            sb.append(" hidden");
        }
        String str2 = this.o0000oO0;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.o0000oOO);
        }
        if (this.o0000oOo) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeInt(this.o0000OOO ? 1 : 0);
        parcel.writeInt(this.o0000OOo);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeString(this.o0000Oo);
        parcel.writeInt(this.o0000OoO ? 1 : 0);
        parcel.writeInt(this.o0000o0 ? 1 : 0);
        parcel.writeInt(this.o0000o0O ? 1 : 0);
        parcel.writeInt(this.o0000o0o ? 1 : 0);
        parcel.writeInt(this.o0000o);
        parcel.writeString(this.o0000oO0);
        parcel.writeInt(this.o0000oOO);
        parcel.writeInt(this.o0000oOo ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.o0000OO0 = parcel.readString();
        this.o0000OO = parcel.readString();
        boolean z = false;
        this.o0000OOO = parcel.readInt() != 0;
        this.o0000OOo = parcel.readInt();
        this.o0000Oo0 = parcel.readInt();
        this.o0000Oo = parcel.readString();
        this.o0000OoO = parcel.readInt() != 0;
        this.o0000o0 = parcel.readInt() != 0;
        this.o0000o0O = parcel.readInt() != 0;
        this.o0000o0o = parcel.readInt() != 0;
        this.o0000o = parcel.readInt();
        this.o0000oO0 = parcel.readString();
        this.o0000oOO = parcel.readInt();
        this.o0000oOo = parcel.readInt() != 0 ? true : z;
    }
}
