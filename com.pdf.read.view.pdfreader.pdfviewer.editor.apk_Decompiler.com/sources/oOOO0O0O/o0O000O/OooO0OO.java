package oOOO0O0O.o0O000o;

import java.util.Calendar;

public final class OooO0OO implements C3591Wja3o2vx62 {
    public static final OooO0OO DxDJysLV5r = new OooO0OO(2);
    public static final OooO0OO Wja3o2vx62 = new OooO0OO(0);
    public static final OooO0OO eyd3OXAZgV = new OooO0OO(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ OooO0OO(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void HISPj7KHQ7(StringBuffer stringBuffer, int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                stringBuffer.append((char) ((i / 10) + 48));
                stringBuffer.append((char) ((i % 10) + 48));
                return;
            case 1:
                stringBuffer.append((char) ((i / 10) + 48));
                stringBuffer.append((char) ((i % 10) + 48));
                return;
            default:
                if (i >= 10) {
                    stringBuffer.append((char) ((i / 10) + 48));
                    i %= 10;
                }
                stringBuffer.append((char) (i + 48));
                return;
        }
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7(stringBuffer, calendar.get(2) + 1);
                return;
            case 1:
                HISPj7KHQ7(stringBuffer, calendar.get(1));
                return;
            default:
                HISPj7KHQ7(stringBuffer, calendar.get(2) + 1);
                return;
        }
    }

    public final int a() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return 2;
            case 1:
                return 2;
            default:
                return 2;
        }
    }
}
