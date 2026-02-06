package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

public final class ErrorInfo implements Parcelable {
    public static final Parcelable.Creator<ErrorInfo> CREATOR = new Parcelable.Creator<ErrorInfo>() {
        public final Object createFromParcel(Parcel parcel) {
            return new ErrorInfo(parcel);
        }

        public final Object[] newArray(int i) {
            return new ErrorInfo[i];
        }
    };
    public final String o0000OO;
    public final String o0000OO0;
    public final String o0000OOO;

    public ErrorInfo(Parcel parcel) {
        Checks.Wja3o2vx62(parcel, "source cannot be null");
        this.o0000OO0 = parcel.readString();
        this.o0000OO = parcel.readString();
        String readString = parcel.readString();
        Checks.Wja3o2vx62(readString, "stackTrace cannot be null");
        this.o0000OOO = readString;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
    }
}
