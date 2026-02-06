package androidx.test.services.events.run;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.services.events.FailureInfo;
import androidx.test.services.events.run.TestRunEvent;
import java.util.ArrayList;

public class TestRunFinishedEvent extends TestRunEvent {
    public final int o0000OO;
    public final int o0000OO0;
    public final long o0000OOO;
    public final ArrayList o0000OOo = new ArrayList();

    public TestRunFinishedEvent(Parcel parcel) {
        this.o0000OO0 = parcel.readInt();
        this.o0000OO = parcel.readInt();
        this.o0000OOO = parcel.readLong();
        for (Parcelable parcelable : parcel.readParcelableArray(FailureInfo[].class.getClassLoader())) {
            this.o0000OOo.add((FailureInfo) parcelable);
        }
    }

    public final TestRunEvent.EventType HISPj7KHQ7() {
        return TestRunEvent.EventType.FINISHED;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OO0);
        parcel.writeInt(this.o0000OO);
        parcel.writeLong(this.o0000OOO);
        parcel.writeParcelableArray((FailureInfo[]) this.o0000OOo.toArray(new FailureInfo[0]), i);
    }
}
