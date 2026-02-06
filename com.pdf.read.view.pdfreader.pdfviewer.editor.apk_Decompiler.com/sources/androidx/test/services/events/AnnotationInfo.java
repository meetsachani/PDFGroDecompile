package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class AnnotationInfo implements Parcelable {
    public static final Parcelable.Creator<AnnotationInfo> CREATOR = new Parcelable.Creator<AnnotationInfo>() {
        public final Object createFromParcel(Parcel parcel) {
            return new AnnotationInfo(parcel);
        }

        public final Object[] newArray(int i) {
            return new AnnotationInfo[i];
        }
    };
    public final ArrayList o0000OO;
    public final String o0000OO0;

    public AnnotationInfo(Parcel parcel) {
        this.o0000OO0 = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.o0000OO = arrayList;
        parcel.readTypedList(arrayList, AnnotationValue.CREATOR);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeTypedList(this.o0000OO);
    }
}
