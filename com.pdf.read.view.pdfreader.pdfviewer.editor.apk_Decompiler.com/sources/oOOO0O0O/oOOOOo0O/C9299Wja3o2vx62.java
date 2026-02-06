package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import oOOO0O0O.oOOOOoO0.OooOOO;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9299Wja3o2vx62 extends C9264OooO0Oo {
    private boolean checkForKotlinUnit = true;

    public final C9265OooO0o0 HISPj7KHQ7(Type type) {
        if (RequestBody.class.isAssignableFrom(C9298OoooOOo.BsUTWEAMAI(type))) {
            return C9263HISPj7KHQ7.o0000OOO;
        }
        return null;
    }

    public final C9265OooO0o0 Wja3o2vx62(Type type, Annotation[] annotationArr, C9294OoooO00 ooooO00) {
        if (type == ResponseBody.class) {
            return C9298OoooOOo.SJowARcXwM(OooOOO.class, annotationArr) ? C9263HISPj7KHQ7.o0000OOo : C9263HISPj7KHQ7.o0000OO;
        }
        if (type == Void.class) {
            return C9263HISPj7KHQ7.o0000OoO;
        }
        if (!this.checkForKotlinUnit || type != Unit.class) {
            return null;
        }
        try {
            return C9263HISPj7KHQ7.o0000Oo;
        } catch (NoClassDefFoundError unused) {
            this.checkForKotlinUnit = false;
            return null;
        }
    }
}
