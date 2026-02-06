package zendesk.commonui;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

class AlmostRealProgressBar$a extends View.BaseSavedState {
    public static final Parcelable.Creator<AlmostRealProgressBar$a> CREATOR = new HISPj7KHQ7(0);
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AlmostRealProgressBar$c> f6930b;

    public AlmostRealProgressBar$a(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.f6930b = arrayList;
        parcel.readTypedList(arrayList, AlmostRealProgressBar$c.CREATOR);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeTypedList(this.f6930b);
    }
}
