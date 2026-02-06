package oOOO0O0O.oOOOOo0o;

import kotlin.Unit;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9263HISPj7KHQ7 implements C9265OooO0o0 {
    public static final C9263HISPj7KHQ7 o0000OO = new C9263HISPj7KHQ7(0);
    public static final C9263HISPj7KHQ7 o0000OOO = new C9263HISPj7KHQ7(1);
    public static final C9263HISPj7KHQ7 o0000OOo = new C9263HISPj7KHQ7(2);
    public static final C9263HISPj7KHQ7 o0000Oo = new C9263HISPj7KHQ7(4);
    public static final C9263HISPj7KHQ7 o0000Oo0 = new C9263HISPj7KHQ7(3);
    public static final C9263HISPj7KHQ7 o0000OoO = new C9263HISPj7KHQ7(5);
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9263HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
    public final Object convert(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ResponseBody responseBody = (ResponseBody) obj;
                try {
                    ? obj2 = new Object();
                    responseBody.source().OooO0o(obj2);
                    return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), (C8770OooO0O0) obj2);
                } finally {
                    responseBody.close();
                }
            case 1:
                return (RequestBody) obj;
            case 2:
                return (ResponseBody) obj;
            case 3:
                return obj.toString();
            case 4:
                ((ResponseBody) obj).close();
                return Unit.INSTANCE;
            default:
                ((ResponseBody) obj).close();
                return null;
        }
    }
}
