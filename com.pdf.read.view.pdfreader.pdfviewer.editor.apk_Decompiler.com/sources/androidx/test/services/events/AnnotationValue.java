package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class AnnotationValue implements Parcelable {
    public static final Parcelable.Creator<AnnotationValue> CREATOR = new Parcelable.Creator<AnnotationValue>() {
        public final Object createFromParcel(Parcel parcel) {
            return new AnnotationValue(parcel);
        }

        public final Object[] newArray(int i) {
            return new AnnotationValue[i];
        }
    };
    public final ArrayList o0000OO;
    public final String o0000OO0;
    public final String o0000OOO;

    public AnnotationValue(Parcel parcel) {
        this.o0000OO0 = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.o0000OO = arrayList;
        parcel.readStringList(arrayList);
        this.o0000OOO = parcel.readString();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeStringList(this.o0000OO);
        parcel.writeString(this.o0000OOO);
    }
}
