package oOOO0O0O.o00oOoo0;

import android.graphics.Matrix;
import com.airbnb.lottie.LottieAnimationView;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

/* renamed from: oOOO0O0O.o00oOoo0.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C3174DxDJysLV5r implements C3188OooOOO {
    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        int i = LottieAnimationView.o0000OO0;
        Matrix matrix = C3320OooO0OO.HISPj7KHQ7;
        if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
            C3316DxDJysLV5r.DxDJysLV5r("Unable to load composition.", th);
            return;
        }
        throw new IllegalStateException("Unable to parse composition", th);
    }
}
