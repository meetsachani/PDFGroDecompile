package oOOO0O0O.o0OO0o0o;

import oOOO0O0O.o000O.SJowARcXwM;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o0OO0o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3991HISPj7KHQ7 {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final String SJowARcXwM;
    public final int Wja3o2vx62;
    public final SJowARcXwM cWbN6pumKk;
    public final int eyd3OXAZgV;

    public C3991HISPj7KHQ7(int i, int i2, int i3, int i4, int i5, int i6, SJowARcXwM sJowARcXwM, String str) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = i4;
        this.BsUTWEAMAI = i5;
        this.R7N8DF4OVS = i6;
        this.cWbN6pumKk = sJowARcXwM;
        this.SJowARcXwM = str;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CustomLayoutClickConfig{clickType=");
        switch (this.HISPj7KHQ7) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "PAUSE_RESUME";
                break;
            case 3:
                str = "REDIRECT";
                break;
            case 4:
                str = "PLAY_IN_FULLSCREEN";
                break;
            case 5:
                str = "TOGGLE_SOUND";
                break;
            case 6:
                str = "REPLAY";
                break;
            case 7:
                str = "CLOSE";
                break;
            case 8:
                str = "OPEN_URL";
                break;
            case 9:
                str = "INFORMATION_ICON";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", x=");
        sb.append(this.Wja3o2vx62);
        sb.append(", y=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", zIndex=");
        sb.append(this.DxDJysLV5r);
        sb.append(", width=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", height=");
        sb.append(this.R7N8DF4OVS);
        sb.append(", condition=");
        sb.append(this.cWbN6pumKk);
        sb.append(", url=");
        return OooOOO0.OooO0OO(sb, this.SJowARcXwM, '}');
    }
}
