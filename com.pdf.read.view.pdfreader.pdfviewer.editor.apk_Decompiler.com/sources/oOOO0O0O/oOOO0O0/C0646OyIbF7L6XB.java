package oOOO0O0O.Oooo0o0;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.o00Ooo00.BsUTWEAMAI;

/* renamed from: oOOO0O0O.Oooo0o0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C0646OyIbF7L6XB implements BsUTWEAMAI {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C0646OyIbF7L6XB(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final Bundle saveState() {
        switch (this.HISPj7KHQ7) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.Wja3o2vx62).getDelegate().getClass();
                return bundle;
            default:
                Map eyd3OXAZgV = ((C1444eyd3OXAZgV) this.Wja3o2vx62).eyd3OXAZgV();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : eyd3OXAZgV.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList(list));
                }
                return bundle2;
        }
    }
}
