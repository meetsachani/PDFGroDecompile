package oOOO0O0O.o00O0000;

import androidx.lifecycle.Observer;
import java.io.PrintWriter;
import oOOO0O0O.o0O0ooO.BsUTWEAMAI;

public final class DxDJysLV5r implements Observer {
    private final HISPj7KHQ7 mCallback;
    private boolean mDeliveredData = false;
    private final BsUTWEAMAI mLoader;

    public DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, HISPj7KHQ7 hISPj7KHQ7) {
        this.mLoader = bsUTWEAMAI;
        this.mCallback = hISPj7KHQ7;
    }

    public final void HISPj7KHQ7(String str, PrintWriter printWriter) {
        printWriter.print(str);
        printWriter.print("mDeliveredData=");
        printWriter.println(this.mDeliveredData);
    }

    public final boolean Wja3o2vx62() {
        return this.mDeliveredData;
    }

    public final void eyd3OXAZgV() {
        if (this.mDeliveredData) {
            this.mCallback.HISPj7KHQ7();
        }
    }

    public final void onChanged(Object obj) {
        this.mCallback.Wja3o2vx62(obj);
        this.mDeliveredData = true;
    }

    public final String toString() {
        return this.mCallback.toString();
    }
}
