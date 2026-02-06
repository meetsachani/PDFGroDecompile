package zendesk.support.request;

import android.os.Parcel;
import android.os.Parcelable;

class ViewAlmostRealProgressBar$Step implements Parcelable, Comparable<ViewAlmostRealProgressBar$Step> {
    public static final Parcelable.Creator<ViewAlmostRealProgressBar$Step> CREATOR = new SJowARcXwM(1);
    private final int target;
    private final long time;

    public ViewAlmostRealProgressBar$Step(Parcel parcel) {
        this.target = parcel.readInt();
        this.time = parcel.readLong();
    }

    public final int compareTo(Object obj) {
        return this.target - ((ViewAlmostRealProgressBar$Step) obj).target;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.target);
        parcel.writeLong(this.time);
    }
}
