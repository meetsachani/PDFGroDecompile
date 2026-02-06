package androidx.test.services.events.run;

import android.os.Parcel;
import androidx.test.services.events.TestCaseInfo;

public abstract class TestRunEventWithTestCase extends TestRunEvent {
    public final TestCaseInfo o0000OO0;

    public TestRunEventWithTestCase(Parcel parcel) {
        this.o0000OO0 = new TestCaseInfo(parcel);
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        this.o0000OO0.writeToParcel(parcel, i);
    }
}
