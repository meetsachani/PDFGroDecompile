package oOOO0O0O.o0Oo0O0;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import java.util.List;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o0Oo0O0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4558BsUTWEAMAI implements C4143OooO0O0 {
    private static final int FIELD_CUES = 0;
    private static final int FIELD_PRESENTATION_TIME_US = 1;
    public static final C4558BsUTWEAMAI o0000OOO = new C4558BsUTWEAMAI(ImmutableList.of(), 0);
    public final long o0000OO;
    public final ImmutableList o0000OO0;

    public C4558BsUTWEAMAI(List list, long j) {
        this.o0000OO0 = ImmutableList.copyOf(list);
        this.o0000OO = j;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i = 0;
        String num = Integer.toString(0, 36);
        o00O0O builder = ImmutableList.builder();
        while (true) {
            ImmutableList immutableList = this.o0000OO0;
            if (i < immutableList.size()) {
                if (((C4567Wja3o2vx62) immutableList.get(i)).o0000OOo == null) {
                    builder.Ooooo0o((C4567Wja3o2vx62) immutableList.get(i));
                }
                i++;
            } else {
                bundle.putParcelableArrayList(num, C4651Wja3o2vx62.OoooOoO(builder.OoooooO()));
                bundle.putLong(Integer.toString(1, 36), this.o0000OO);
                return bundle;
            }
        }
    }
}
