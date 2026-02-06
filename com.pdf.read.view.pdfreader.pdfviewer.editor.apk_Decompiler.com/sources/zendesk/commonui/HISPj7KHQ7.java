package zendesk.commonui;

import android.os.Parcel;
import android.os.Parcelable;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new AlmostRealProgressBar$a(parcel);
            default:
                return new AlmostRealProgressBar$c(parcel);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new AlmostRealProgressBar$a[i];
            default:
                return new AlmostRealProgressBar$c[i];
        }
    }
}
