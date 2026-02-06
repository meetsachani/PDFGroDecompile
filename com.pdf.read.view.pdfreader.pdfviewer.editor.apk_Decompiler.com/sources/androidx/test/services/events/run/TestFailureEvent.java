package androidx.test.services.events.run;

import android.os.Parcel;
import androidx.test.services.events.FailureInfo;
import androidx.test.services.events.run.TestRunEvent;

public class TestFailureEvent extends TestRunEventWithTestCase {
    public final FailureInfo o0000OO;

    public TestFailureEvent(Parcel parcel) {
        super(parcel);
        this.o0000OO = new FailureInfo(parcel);
    }

    public TestRunEvent.EventType HISPj7KHQ7() {
        return TestRunEvent.EventType.TEST_FAILURE;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, 0);
        this.o0000OO.writeToParcel(parcel, 0);
    }
}
