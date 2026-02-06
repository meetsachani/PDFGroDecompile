package oOOO0O0O.o000O0o;

import oOOO0O0O.OoooOoo.C0810OooO0o;

public abstract class DxDJysLV5r {
    private static final int Bottom = 100;
    private static final int Center = 50;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final int Proportional = -1;
    private static final int Top = 0;

    static {
        Wja3o2vx62(0);
        Wja3o2vx62(50);
        Wja3o2vx62(-1);
        Wja3o2vx62(100);
    }

    public static void Wja3o2vx62(int i) {
        if ((i < 0 || i >= 101) && i != -1) {
            throw new IllegalStateException("topRatio should be in [0..100] range or -1".toString());
        }
    }

    public static String eyd3OXAZgV(int i) {
        return i == Top ? "LineHeightStyle.Alignment.Top" : i == Center ? "LineHeightStyle.Alignment.Center" : i == Proportional ? "LineHeightStyle.Alignment.Proportional" : i == Bottom ? "LineHeightStyle.Alignment.Bottom" : C0810OooO0o.OooO0Oo("LineHeightStyle.Alignment(topPercentage = ", i, ')');
    }
}
