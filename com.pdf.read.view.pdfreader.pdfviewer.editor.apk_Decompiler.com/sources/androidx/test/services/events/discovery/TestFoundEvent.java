package androidx.test.services.events.discovery;

import android.os.Parcel;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.discovery.TestDiscoveryEvent;

public class TestFoundEvent extends TestDiscoveryEvent {
    public final TestCaseInfo o0000OO0;

    public TestFoundEvent(Parcel parcel) {
        this.o0000OO0 = new TestCaseInfo(parcel);
    }

    public final TestDiscoveryEvent.EventType HISPj7KHQ7() {
        return TestDiscoveryEvent.EventType.TEST_FOUND;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        this.o0000OO0.writeToParcel(parcel, i);
    }
}
