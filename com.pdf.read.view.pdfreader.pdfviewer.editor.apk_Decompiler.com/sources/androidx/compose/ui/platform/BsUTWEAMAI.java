package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000oo0.C1370OooO;
import oOOO0O0O.o0000oo0.C1382OooOOO;

public abstract class BsUTWEAMAI {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static Function1<? super C1370OooO, ? extends C1382OooOOO> textInputServiceFactory = AndroidComposeView_androidKt$textInputServiceFactory$1.INSTANCE;

    public static final void HISPj7KHQ7(float[] fArr, float[] fArr2) {
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        float Wja3o2vx62 = Wja3o2vx62(0, 0, fArr4, fArr3);
        float Wja3o2vx622 = Wja3o2vx62(0, 1, fArr4, fArr3);
        float Wja3o2vx623 = Wja3o2vx62(0, 2, fArr4, fArr3);
        float Wja3o2vx624 = Wja3o2vx62(0, 3, fArr4, fArr3);
        float Wja3o2vx625 = Wja3o2vx62(1, 0, fArr4, fArr3);
        float Wja3o2vx626 = Wja3o2vx62(1, 1, fArr4, fArr3);
        float Wja3o2vx627 = Wja3o2vx62(1, 2, fArr4, fArr3);
        float Wja3o2vx628 = Wja3o2vx62(1, 3, fArr4, fArr3);
        float Wja3o2vx629 = Wja3o2vx62(2, 0, fArr4, fArr3);
        float Wja3o2vx6210 = Wja3o2vx62(2, 1, fArr4, fArr3);
        float Wja3o2vx6211 = Wja3o2vx62(2, 2, fArr4, fArr3);
        float Wja3o2vx6212 = Wja3o2vx62(2, 3, fArr4, fArr3);
        float Wja3o2vx6213 = Wja3o2vx62(3, 0, fArr4, fArr3);
        float Wja3o2vx6214 = Wja3o2vx62(3, 1, fArr4, fArr3);
        float Wja3o2vx6215 = Wja3o2vx62(3, 2, fArr4, fArr3);
        float Wja3o2vx6216 = Wja3o2vx62(3, 3, fArr4, fArr3);
        fArr3[0] = Wja3o2vx62;
        fArr3[1] = Wja3o2vx622;
        fArr3[2] = Wja3o2vx623;
        fArr3[3] = Wja3o2vx624;
        fArr3[4] = Wja3o2vx625;
        fArr3[5] = Wja3o2vx626;
        fArr3[6] = Wja3o2vx627;
        fArr3[7] = Wja3o2vx628;
        fArr3[8] = Wja3o2vx629;
        fArr3[9] = Wja3o2vx6210;
        fArr3[10] = Wja3o2vx6211;
        fArr3[11] = Wja3o2vx6212;
        fArr3[12] = Wja3o2vx6213;
        fArr3[13] = Wja3o2vx6214;
        fArr3[14] = Wja3o2vx6215;
        fArr3[15] = Wja3o2vx6216;
    }

    public static final float Wja3o2vx62(int i, int i2, float[] fArr, float[] fArr2) {
        int i3 = i * 4;
        float f = (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + f;
    }

    public static final Function1 eyd3OXAZgV() {
        return textInputServiceFactory;
    }
}
