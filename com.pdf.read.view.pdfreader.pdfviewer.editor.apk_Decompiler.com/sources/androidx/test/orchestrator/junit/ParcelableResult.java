package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public final class ParcelableResult implements Parcelable {
    public static final Parcelable.Creator<ParcelableResult> CREATOR = new Parcelable.Creator<ParcelableResult>() {
        public final Object createFromParcel(Parcel parcel) {
            return new ParcelableResult(parcel);
        }

        public final Object[] newArray(int i) {
            return new ParcelableResult[i];
        }
    };
    private final List<ParcelableFailure> failures = new ArrayList();

    public ParcelableResult(Parcel parcel) {
        for (Object obj : parcel.readArray(ParcelableFailure[].class.getClassLoader())) {
            this.failures.add((ParcelableFailure) obj);
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeArray(this.failures.toArray());
    }
}
