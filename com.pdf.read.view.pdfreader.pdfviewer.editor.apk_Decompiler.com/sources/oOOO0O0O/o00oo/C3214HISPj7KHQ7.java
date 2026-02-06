package oOOO0O0O.o00oo;

import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import java.io.IOException;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oooOO.C8790OooOo0O;
import okio.ByteString;

/* renamed from: oOOO0O0O.o00oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3214HISPj7KHQ7 {
    public final String[] HISPj7KHQ7;
    public final C8790OooOo0O Wja3o2vx62;

    public C3214HISPj7KHQ7(String[] strArr, C8790OooOo0O oooOo0O) {
        this.HISPj7KHQ7 = strArr;
        this.Wja3o2vx62 = oooOo0O;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static C3214HISPj7KHQ7 HISPj7KHQ7(String... strArr) {
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            ? obj = new Object();
            for (int i = 0; i < strArr.length; i++) {
                HISPj7KHQ7.Wja3o2vx62(obj, strArr[i]);
                obj.readByte();
                byteStringArr[i] = obj.o0ooOOo();
            }
            return new C3214HISPj7KHQ7((String[]) strArr.clone(), OooO0O0.OooOo0O(byteStringArr));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
