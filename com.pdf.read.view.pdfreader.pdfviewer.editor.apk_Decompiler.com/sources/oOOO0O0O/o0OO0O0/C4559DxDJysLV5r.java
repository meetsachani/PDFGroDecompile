package oOOO0O0O.o0Oo0O0;

import android.os.Bundle;
import android.os.Parcel;
import com.mbridge.msdk.foundation.controller.a;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Oo0O0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4559DxDJysLV5r {
    public static byte[] HISPj7KHQ7(List list) {
        ArrayList OoooOoO = C4651Wja3o2vx62.OoooOoO(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(a.q, OoooOoO);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }
}
