package zendesk.belvedere;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;

public class b$b implements Parcelable {
    public static final Parcelable.Creator<b$b> CREATOR = new C5063DxDJysLV5r(15);
    private final List<p> a;

    /* renamed from: b  reason: collision with root package name */
    private final List<q> f6927b;
    private final List<q> c;
    private final List<Integer> d;
    private final boolean e;
    private final long f;
    private final boolean g;

    public b$b(Parcel parcel) {
        this.a = parcel.createTypedArrayList(p.CREATOR);
        Parcelable.Creator<q> creator = q.CREATOR;
        this.f6927b = parcel.createTypedArrayList(creator);
        this.c = parcel.createTypedArrayList(creator);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        boolean z = false;
        this.e = parcel.readInt() == 1;
        this.f = parcel.readLong();
        this.g = parcel.readInt() == 1 ? true : z;
    }

    public final long HISPj7KHQ7() {
        return this.f;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
        parcel.writeTypedList(this.f6927b);
        parcel.writeTypedList(this.c);
        parcel.writeList(this.d);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeLong(this.f);
        parcel.writeInt(this.g ? 1 : 0);
    }
}
