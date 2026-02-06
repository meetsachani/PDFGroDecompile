package oOOO0O0O.o0OO0ooo;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import com.five_corp.ad.internal.cache.e;
import com.five_corp.ad.internal.cache.m;
import com.five_corp.ad.internal.n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0oo0.R7N8DF4OVS;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OO0ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4014eyd3OXAZgV implements m {
    public boolean BsUTWEAMAI = false;
    public final Object DxDJysLV5r = new Object();
    public final C4007BsUTWEAMAI HISPj7KHQ7;
    public WeakReference R7N8DF4OVS = null;
    public final String Wja3o2vx62;
    public R7N8DF4OVS cWbN6pumKk = new R7N8DF4OVS();
    public final Handler eyd3OXAZgV;

    public C4014eyd3OXAZgV(C4007BsUTWEAMAI bsUTWEAMAI, String str, Handler handler) {
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = handler;
    }

    public final void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk) {
        ArrayList arrayList;
        synchronized (this.DxDJysLV5r) {
            this.BsUTWEAMAI = false;
            R7N8DF4OVS r7n8df4ovs = this.cWbN6pumKk;
            r7n8df4ovs.getClass();
            arrayList = new ArrayList();
            r7n8df4ovs.Wja3o2vx62(arrayList);
            this.cWbN6pumKk = new R7N8DF4OVS();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.eyd3OXAZgV.post(new oOOO0O0O.OooOO0o.R7N8DF4OVS(25, (Object) (e) it2.next(), (Object) cwbn6pumkk));
        }
    }

    public final void a(cWbN6pumKk cwbn6pumkk) {
        HISPj7KHQ7(cwbn6pumkk);
    }

    public final void a(String str) {
        C4023Wja3o2vx62 wja3o2vx62;
        ArrayList arrayList;
        try {
            Bitmap decodeFile = BitmapFactory.decodeFile(str);
            if (decodeFile == null) {
                String str2 = this.Wja3o2vx62;
                wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.BITMAP_FACTORY_DECODE_FAIL_BYTE_ARRAY_INVALID_IMAGE, "BitmapFactory.decodeFile return null: URL: " + str2 + ".", (Throwable) null), (Object) null);
            } else {
                wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, decodeFile);
            }
        } catch (OutOfMemoryError e) {
            wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.BITMAP_FACTORY_DECODE_FAIL_BYTE_ARRAY_OUT_OF_MEMORY_ERROR, OooOOO0.OooO00o("BitmapFactory.decodeFile raise OutOfMemoryError: URL: ", this.Wja3o2vx62, "."), e), (Object) null);
        }
        if (!wja3o2vx62.o0000OO0) {
            HISPj7KHQ7((cWbN6pumKk) wja3o2vx62.o0000OO);
            return;
        }
        synchronized (this.DxDJysLV5r) {
            this.BsUTWEAMAI = false;
            this.R7N8DF4OVS = new WeakReference((Bitmap) wja3o2vx62.o0000OOO);
            R7N8DF4OVS r7n8df4ovs = this.cWbN6pumKk;
            r7n8df4ovs.getClass();
            arrayList = new ArrayList();
            r7n8df4ovs.Wja3o2vx62(arrayList);
            this.cWbN6pumKk = new R7N8DF4OVS();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.eyd3OXAZgV.post(new oOOO0O0O.OooOO0o.R7N8DF4OVS(26, (Object) (e) it2.next(), (Object) (Bitmap) wja3o2vx62.o0000OOO));
        }
    }
}
