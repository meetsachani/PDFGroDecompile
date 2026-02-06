package oOOO0O0O.o00OO0o;

import android.os.Bundle;
import android.os.Parcel;
import com.mbridge.msdk.foundation.controller.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00O00.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OO0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2272Wja3o2vx62 {
    public static byte[] HISPj7KHQ7(long j, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Wja3o2vx62) it2.next()).Wja3o2vx62());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(a.q, arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }
}
