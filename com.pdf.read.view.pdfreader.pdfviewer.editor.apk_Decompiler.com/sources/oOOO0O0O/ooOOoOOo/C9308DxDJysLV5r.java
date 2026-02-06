package oOOO0O0O.oOOOOoOO;

import android.content.Intent;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.OooOO0.OooO0OO;
import oOOO0O0O.OooOO0.OyIbF7L6XB;
import oOOO0O0O.OooOO0.cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import zendesk.belvedere.b$b;

/* renamed from: oOOO0O0O.oOOOOoOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9308DxDJysLV5r extends cWbN6pumKk {
    private WeakReference<OyIbF7L6XB> a = new WeakReference<>((Object) null);

    /* renamed from: b  reason: collision with root package name */
    private List<WeakReference<Object>> f6920b = new ArrayList();
    private List<WeakReference<Object>> c = new ArrayList();
    private BsUTWEAMAI d;
    /* access modifiers changed from: private */
    public b$b e = null;
    private boolean f = false;
    private OooO0o g;

    public final void OooO00o(Bundle bundle) {
        super.OooO00o(bundle);
        this.o000O0O0 = true;
        this.g = new OooO0o(DxDJysLV5r());
    }

    public final void OooO0OO() {
        this.o0000Oo0 = true;
        this.f = false;
    }

    public final void OooO0Oo(int i, String[] strArr, int[] iArr) {
        this.g.getClass();
        if (i == 9842) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                if (i3 == 0) {
                    hashMap.put(strArr[i2], Boolean.TRUE);
                } else if (i3 == -1) {
                    hashMap.put(strArr[i2], Boolean.FALSE);
                    String str = strArr[i2];
                    OooO0OO oooO0OO = this.o000;
                    if (!(oooO0OO != null ? ((OyIbF7L6XB) oooO0OO).o0000OOO.shouldShowRequestPermissionRationale(str) : false)) {
                        arrayList.add(strArr[i2]);
                    }
                }
            }
        }
    }

    public final void OooOo0() {
        for (WeakReference<Object> weakReference : this.f6920b) {
            C2371HISPj7KHQ7.OooOo00(weakReference.get());
        }
    }

    public final void OooOo0O(OyIbF7L6XB oyIbF7L6XB) {
        this.a = new WeakReference<>(oyIbF7L6XB);
    }

    public final void OyIbF7L6XB(int i, int i2, Intent intent) {
        C9309HISPj7KHQ7.HISPj7KHQ7(DxDJysLV5r()).Wja3o2vx62(i, i2, intent, new C9315eyd3OXAZgV(this));
    }
}
