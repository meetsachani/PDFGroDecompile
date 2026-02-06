package zendesk.support.request;

import android.os.Parcel;
import android.os.Parcelable;

public final class SJowARcXwM implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ SJowARcXwM(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new ViewAlmostRealProgressBar$State(parcel);
            default:
                return new ViewAlmostRealProgressBar$Step(parcel);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new ViewAlmostRealProgressBar$State[i];
            default:
                return new ViewAlmostRealProgressBar$Step[i];
        }
    }
}
