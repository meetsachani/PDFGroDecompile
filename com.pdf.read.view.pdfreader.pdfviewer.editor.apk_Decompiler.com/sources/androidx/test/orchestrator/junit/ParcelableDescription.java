package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;

public final class ParcelableDescription implements Parcelable {
    public static final Parcelable.Creator<ParcelableDescription> CREATOR = new Parcelable.Creator<ParcelableDescription>() {
        public final Object createFromParcel(Parcel parcel) {
            return new ParcelableDescription(parcel);
        }

        public final Object[] newArray(int i) {
            return new ParcelableDescription[i];
        }
    };
    private final String className;
    private final String displayName;
    private final String methodName;

    public ParcelableDescription(Parcel parcel) {
        String readString = parcel.readString();
        String str = "";
        this.className = readString == null ? str : readString;
        String readString2 = parcel.readString();
        this.methodName = readString2 == null ? str : readString2;
        String readString3 = parcel.readString();
        this.displayName = readString3 != null ? readString3 : str;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.className);
        parcel.writeString(this.methodName);
        parcel.writeString(this.displayName);
    }
}
