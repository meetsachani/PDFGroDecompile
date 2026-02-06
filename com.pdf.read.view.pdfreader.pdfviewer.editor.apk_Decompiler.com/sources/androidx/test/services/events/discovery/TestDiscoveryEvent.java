package androidx.test.services.events.discovery;

import android.os.Parcel;
import android.os.Parcelable;

public abstract class TestDiscoveryEvent implements Parcelable {
    public static final Parcelable.Creator<TestDiscoveryEvent> CREATOR = new TestDiscoveryEventFactory();

    public enum EventType {
        STARTED,
        TEST_FOUND,
        ERROR,
        FINISHED
    }

    public abstract EventType HISPj7KHQ7();

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(HISPj7KHQ7().name());
    }
}
