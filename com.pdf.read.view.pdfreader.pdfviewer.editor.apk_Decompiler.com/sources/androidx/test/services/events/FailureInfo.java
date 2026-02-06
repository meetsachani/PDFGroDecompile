package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

public final class FailureInfo implements Parcelable {
    public static final Parcelable.Creator<FailureInfo> CREATOR = new Parcelable.Creator<FailureInfo>() {
        public final Object createFromParcel(Parcel parcel) {
            return new FailureInfo(parcel);
        }

        public final Object[] newArray(int i) {
            return new FailureInfo[i];
        }
    };
    public final String o0000OO;
    public final String o0000OO0;
    public final String o0000OOO;
    public final TestCaseInfo o0000OOo;

    public FailureInfo(Parcel parcel) {
        Checks.Wja3o2vx62(parcel, "source cannot be null");
        this.o0000OO0 = parcel.readString();
        this.o0000OO = parcel.readString();
        this.o0000OOO = parcel.readString();
        this.o0000OOo = (TestCaseInfo) parcel.readParcelable(TestCaseInfo.class.getClassLoader());
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
        parcel.writeParcelable(this.o0000OOo, i);
    }
}
