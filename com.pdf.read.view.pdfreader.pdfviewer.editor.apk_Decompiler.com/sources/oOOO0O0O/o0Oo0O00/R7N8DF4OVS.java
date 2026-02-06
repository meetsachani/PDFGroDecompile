package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.FiveAdCustomLayoutEventListener;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdNativeEventListener;
import com.five_corp.ad.internal.l;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;

public final /* synthetic */ class R7N8DF4OVS implements l {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ FiveAdInterface eyd3OXAZgV;

    public /* synthetic */ R7N8DF4OVS(Object obj, FiveAdInterface fiveAdInterface, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = fiveAdInterface;
    }

    public final void a() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onRemove((OooO0OO) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onRemove((OyIbF7L6XB) this.eyd3OXAZgV);
                return;
        }
    }
}
