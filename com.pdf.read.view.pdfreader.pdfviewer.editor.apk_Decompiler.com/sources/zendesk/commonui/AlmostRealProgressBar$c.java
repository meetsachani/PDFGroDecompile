package zendesk.commonui;

import android.os.Parcel;
import android.os.Parcelable;

class AlmostRealProgressBar$c implements Parcelable, Comparable<AlmostRealProgressBar$c> {
    public static final Parcelable.Creator<AlmostRealProgressBar$c> CREATOR = new HISPj7KHQ7(1);
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final long f6931b;

    public AlmostRealProgressBar$c(Parcel parcel) {
        this.a = parcel.readInt();
        this.f6931b = parcel.readLong();
    }

    public final int compareTo(Object obj) {
        return this.a - ((AlmostRealProgressBar$c) obj).a;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeLong(this.f6931b);
    }
}
