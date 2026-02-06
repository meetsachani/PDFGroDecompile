package oOOO0O0O.o0O0ooO;

import android.database.Cursor;
import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;

public final class HISPj7KHQ7 extends C3454OooO0Oo implements Runnable {
    private final CountDownLatch mDone = new CountDownLatch(1);
    public final /* synthetic */ Wja3o2vx62 o0000OOo;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.o0000OOo = wja3o2vx62;
    }

    public final void BsUTWEAMAI(Object obj) {
        try {
            Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
            if (wja3o2vx62.OyIbF7L6XB != this) {
                Cursor cursor = (Cursor) obj;
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (wja3o2vx62.OooO00o == this) {
                    SystemClock.uptimeMillis();
                    wja3o2vx62.OooO00o = null;
                    wja3o2vx62.eyd3OXAZgV();
                }
            } else if (wja3o2vx62.BsUTWEAMAI) {
                Cursor cursor2 = (Cursor) obj;
                if (cursor2 != null && !cursor2.isClosed()) {
                    cursor2.close();
                }
            } else {
                wja3o2vx62.SJowARcXwM = false;
                SystemClock.uptimeMillis();
                wja3o2vx62.OyIbF7L6XB = null;
                ((eyd3OXAZgV) wja3o2vx62).BsUTWEAMAI((Cursor) obj);
            }
        } finally {
            this.mDone.countDown();
        }
    }

    public final void DxDJysLV5r(Object obj) {
        try {
            Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
            wja3o2vx62.getClass();
            Cursor cursor = (Cursor) obj;
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            if (wja3o2vx62.OooO00o == this) {
                SystemClock.uptimeMillis();
                wja3o2vx62.OooO00o = null;
                wja3o2vx62.eyd3OXAZgV();
            }
        } finally {
            this.mDone.countDown();
        }
    }

    public final void run() {
        this.o0000OOo.eyd3OXAZgV();
    }
}
