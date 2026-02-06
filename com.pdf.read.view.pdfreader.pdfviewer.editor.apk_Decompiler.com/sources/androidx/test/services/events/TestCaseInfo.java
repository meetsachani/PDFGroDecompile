package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;

public final class TestCaseInfo implements Parcelable {
    public static final Parcelable.Creator<TestCaseInfo> CREATOR = new Parcelable.Creator<TestCaseInfo>() {
        public final Object createFromParcel(Parcel parcel) {
            return new TestCaseInfo(parcel);
        }

        public final Object[] newArray(int i) {
            return new TestCaseInfo[i];
        }
    };
    public final String o0000OO;
    public final String o0000OO0;
    public final ArrayList o0000OOO;
    public final ArrayList o0000OOo;

    public TestCaseInfo(Parcel parcel) {
        Checks.Wja3o2vx62(parcel, "source cannot be null");
        String readString = parcel.readString();
        Checks.Wja3o2vx62(readString, "className cannot be null");
        this.o0000OO0 = readString;
        String readString2 = parcel.readString();
        Checks.Wja3o2vx62(readString2, "methodName cannot be null");
        this.o0000OO = readString2;
        ArrayList arrayList = new ArrayList();
        this.o0000OOO = arrayList;
        Parcelable.Creator<AnnotationInfo> creator = AnnotationInfo.CREATOR;
        parcel.readTypedList(arrayList, creator);
        ArrayList arrayList2 = new ArrayList();
        this.o0000OOo = arrayList2;
        parcel.readTypedList(arrayList2, creator);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeTypedList(this.o0000OOO);
        parcel.writeTypedList(this.o0000OOo);
    }
}
