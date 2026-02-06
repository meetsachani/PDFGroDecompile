package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

public final class TestStatus implements Parcelable {
    public static final Parcelable.Creator<TestStatus> CREATOR = new Parcelable.Creator<TestStatus>() {
        public final Object createFromParcel(Parcel parcel) {
            return new TestStatus(parcel);
        }

        public final Object[] newArray(int i) {
            return new TestStatus[i];
        }
    };
    public final Status o0000OO0;

    public enum Status {
        CANCELLED,
        IGNORED,
        SKIPPED,
        ABORTED,
        PASSED,
        FAILED
    }

    public TestStatus(Parcel parcel) {
        Checks.Wja3o2vx62(parcel, "source cannot be null");
        String readString = parcel.readString();
        Checks.Wja3o2vx62(readString, "status cannot be null");
        this.o0000OO0 = Status.valueOf(readString);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0.name());
    }
}
