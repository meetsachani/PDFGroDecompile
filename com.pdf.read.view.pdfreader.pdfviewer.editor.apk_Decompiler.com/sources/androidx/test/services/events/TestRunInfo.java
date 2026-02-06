package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;

public final class TestRunInfo implements Parcelable {
    public static final Parcelable.Creator<TestRunInfo> CREATOR = new Parcelable.Creator<TestRunInfo>() {
        public final Object createFromParcel(Parcel parcel) {
            return new TestRunInfo(parcel);
        }

        public final Object[] newArray(int i) {
            return new TestRunInfo[i];
        }
    };
    public final ArrayList o0000OO;
    public final String o0000OO0;

    public TestRunInfo(Parcel parcel) {
        Checks.Wja3o2vx62(parcel, "source cannot be null");
        String readString = parcel.readString();
        Checks.Wja3o2vx62(readString, "className cannot be null");
        this.o0000OO0 = readString;
        ArrayList arrayList = new ArrayList();
        this.o0000OO = arrayList;
        parcel.readTypedList(arrayList, TestCaseInfo.CREATOR);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeTypedList(this.o0000OO);
    }
}
