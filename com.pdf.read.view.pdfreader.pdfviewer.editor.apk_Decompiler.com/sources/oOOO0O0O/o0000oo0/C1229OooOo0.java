package oOOO0O0O.o0000Oo0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.cWbN6pumKk;
import java.text.SimpleDateFormat;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9204DxDJysLV5r;

/* renamed from: oOOO0O0O.o0000Oo0.OooOo0  reason: case insensitive filesystem */
public final class C1229OooOo0 extends ThreadLocal {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C1229OooOo0(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object initialValue() {
        switch (this.HISPj7KHQ7) {
            case 0:
                Choreographer instance = Choreographer.getInstance();
                C8255OooO0o0.OooOO0o(instance, "getInstance()");
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    Handler createAsync = Handler.createAsync(myLooper);
                    C8255OooO0o0.OooOO0o(createAsync, "createAsync(\n           …d\")\n                    )");
                    cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(instance, createAsync);
                    return cwbn6pumkk.plus(cwbn6pumkk.o0000oO());
                }
                throw new IllegalStateException("no Looper on this thread".toString());
            case 1:
                return new PathMeasure();
            case 2:
                return new Path();
            case 3:
                return new Path();
            case 4:
                return new float[4];
            case 5:
                return new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz");
            case 6:
                return new C9204DxDJysLV5r();
            default:
                return new char[1024];
        }
    }
}
