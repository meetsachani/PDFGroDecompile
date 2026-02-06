package androidx.test.services.events.discovery;

import android.os.Parcel;
import androidx.test.services.events.ErrorInfo;
import androidx.test.services.events.TimeStamp;
import androidx.test.services.events.discovery.TestDiscoveryEvent;

public class TestDiscoveryErrorEvent extends TestDiscoveryEvent {
    public final TimeStamp o0000OO;
    public final ErrorInfo o0000OO0;

    public TestDiscoveryErrorEvent(Parcel parcel) {
        this.o0000OO0 = new ErrorInfo(parcel);
        this.o0000OO = new TimeStamp(parcel);
    }

    public final TestDiscoveryEvent.EventType HISPj7KHQ7() {
        return TestDiscoveryEvent.EventType.ERROR;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        this.o0000OO0.writeToParcel(parcel, i);
        this.o0000OO.writeToParcel(parcel, i);
    }
}
