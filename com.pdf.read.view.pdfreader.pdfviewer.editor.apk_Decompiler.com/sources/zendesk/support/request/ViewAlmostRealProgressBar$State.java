package zendesk.support.request;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

class ViewAlmostRealProgressBar$State extends View.BaseSavedState {
    public static final Parcelable.Creator<ViewAlmostRealProgressBar$State> CREATOR = new SJowARcXwM(0);
    private final int progress;
    private final List<ViewAlmostRealProgressBar$Step> steps;

    public ViewAlmostRealProgressBar$State(Parcel parcel) {
        super(parcel);
        this.progress = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.steps = arrayList;
        parcel.readTypedList(arrayList, ViewAlmostRealProgressBar$Step.CREATOR);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.progress);
        parcel.writeTypedList(this.steps);
    }
}
