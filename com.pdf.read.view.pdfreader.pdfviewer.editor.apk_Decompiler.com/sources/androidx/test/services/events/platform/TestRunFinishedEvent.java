package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.test.services.events.TestRunInfo;
import androidx.test.services.events.TestStatus;
import androidx.test.services.events.TimeStamp;
import androidx.test.services.events.platform.TestPlatformEvent;

public class TestRunFinishedEvent extends TestPlatformEvent {
    public final TestStatus o0000OO;
    public final TestRunInfo o0000OO0;
    public final TimeStamp o0000OOO;

    public TestRunFinishedEvent(Parcel parcel) {
        this.o0000OO0 = new TestRunInfo(parcel);
        this.o0000OO = new TestStatus(parcel);
        this.o0000OOO = new TimeStamp(parcel);
    }

    public final TestPlatformEvent.EventType HISPj7KHQ7() {
        return TestPlatformEvent.EventType.TEST_RUN_FINISHED;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        this.o0000OO0.writeToParcel(parcel, i);
        this.o0000OO.writeToParcel(parcel, i);
        this.o0000OOO.writeToParcel(parcel, i);
    }
}
