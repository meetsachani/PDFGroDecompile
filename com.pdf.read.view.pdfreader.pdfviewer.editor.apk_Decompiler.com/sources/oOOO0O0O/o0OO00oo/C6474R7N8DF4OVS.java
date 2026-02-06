package oOOO0O0O.o0oo00oO;

import java.io.File;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;

/* renamed from: oOOO0O0O.o0oo00oO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6474R7N8DF4OVS implements C6414cWbN6pumKk {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ SJowARcXwM Wja3o2vx62;

    public /* synthetic */ C6474R7N8DF4OVS(SJowARcXwM sJowARcXwM, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = sJowARcXwM;
    }

    public final void HISPj7KHQ7(File file, long j) {
        switch (this.HISPj7KHQ7) {
            case 0:
                SJowARcXwM.cWbN6pumKk(this.Wja3o2vx62, j);
                return;
            case 1:
                SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
                sJowARcXwM.context.runOnUiThread(new C6469BsUTWEAMAI(sJowARcXwM, j, 1));
                return;
            case 2:
                SJowARcXwM.cWbN6pumKk(this.Wja3o2vx62, j);
                return;
            case 3:
                SJowARcXwM.cWbN6pumKk(this.Wja3o2vx62, j);
                return;
            case 4:
                SJowARcXwM sJowARcXwM2 = this.Wja3o2vx62;
                sJowARcXwM2.context.runOnUiThread(new C6469BsUTWEAMAI(sJowARcXwM2, j, 2));
                return;
            case 5:
                SJowARcXwM sJowARcXwM3 = this.Wja3o2vx62;
                sJowARcXwM3.context.runOnUiThread(new C6469BsUTWEAMAI(sJowARcXwM3, j, 3));
                return;
            default:
                SJowARcXwM.cWbN6pumKk(this.Wja3o2vx62, j);
                return;
        }
    }

    public final void onFailure(Exception exc) {
        switch (this.HISPj7KHQ7) {
            case 0:
                SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
                SJowARcXwM.R7N8DF4OVS(sJowARcXwM, sJowARcXwM.onProgressError);
                return;
            case 1:
                SJowARcXwM sJowARcXwM2 = this.Wja3o2vx62;
                sJowARcXwM2.context.runOnUiThread(new cWbN6pumKk(sJowARcXwM2, 0));
                return;
            case 2:
                SJowARcXwM sJowARcXwM3 = this.Wja3o2vx62;
                sJowARcXwM3.context.runOnUiThread(new cWbN6pumKk(sJowARcXwM3, 1));
                return;
            case 3:
                SJowARcXwM sJowARcXwM4 = this.Wja3o2vx62;
                SJowARcXwM.R7N8DF4OVS(sJowARcXwM4, sJowARcXwM4.onProgressError);
                return;
            case 4:
                SJowARcXwM sJowARcXwM5 = this.Wja3o2vx62;
                sJowARcXwM5.context.runOnUiThread(new cWbN6pumKk(sJowARcXwM5, 2));
                return;
            case 5:
                SJowARcXwM sJowARcXwM6 = this.Wja3o2vx62;
                sJowARcXwM6.context.runOnUiThread(new cWbN6pumKk(sJowARcXwM6, 3));
                return;
            default:
                SJowARcXwM sJowARcXwM7 = this.Wja3o2vx62;
                SJowARcXwM.R7N8DF4OVS(sJowARcXwM7, sJowARcXwM7.onProgressError);
                return;
        }
    }
}
