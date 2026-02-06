package oOOO0O0O.o000OOO;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000OOO.OooOO0o  reason: case insensitive filesystem */
public final class C1427OooOO0o {
    private static final int MAX_CHARSEQUENCE_LENGTH = 5120;
    public CharSequence BsUTWEAMAI;
    public final ArrayList DxDJysLV5r = new ArrayList();
    public final Context HISPj7KHQ7;
    public RemoteViews OooO;
    public int OooO00o;
    public boolean OooO0O0 = true;
    public C0501eyd3OXAZgV OooO0OO;
    public boolean OooO0Oo = false;
    public Bundle OooO0o;
    public String OooO0o0;
    public int OooO0oO = 0;
    public int OooO0oo = 0;
    public RemoteViews OooOO0;
    public String OooOO0O;
    public final boolean OooOO0o;
    public final ArrayList OooOOO;
    public final Notification OooOOO0;
    public int OyIbF7L6XB;
    public CharSequence R7N8DF4OVS;
    public IconCompat SJowARcXwM;
    public final ArrayList Wja3o2vx62 = new ArrayList();
    public PendingIntent cWbN6pumKk;
    public final ArrayList eyd3OXAZgV = new ArrayList();

    public C1427OooOO0o(Context context, String str) {
        Notification notification = new Notification();
        this.OooOOO0 = notification;
        this.HISPj7KHQ7 = context;
        this.OooOO0O = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.OooO00o = 0;
        this.OooOOO = new ArrayList();
        this.OooOO0o = true;
    }

    public static CharSequence eyd3OXAZgV(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > MAX_CHARSEQUENCE_LENGTH) ? charSequence.subSequence(0, MAX_CHARSEQUENCE_LENGTH) : charSequence;
    }

    public final void BsUTWEAMAI(Uri uri) {
        Notification notification = this.OooOOO0;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = OooOO0O.HISPj7KHQ7(OooOO0O.DxDJysLV5r(OooOO0O.eyd3OXAZgV(OooOO0O.Wja3o2vx62(), 4), 5));
    }

    public final void DxDJysLV5r(int i, boolean z) {
        Notification notification = this.OooOOO0;
        if (z) {
            notification.flags = i | notification.flags;
            return;
        }
        notification.flags = (~i) & notification.flags;
    }

    public final void HISPj7KHQ7(int i, String str, PendingIntent pendingIntent) {
        int i2 = i;
        this.Wja3o2vx62.add(new OooO00o(i2 == 0 ? null : IconCompat.HISPj7KHQ7(i2, ""), (CharSequence) str, pendingIntent, new Bundle(), (OooOo[]) null, (OooOo[]) null, true, 0, true, false, false));
    }

    public final void R7N8DF4OVS(C0501eyd3OXAZgV eyd3oxazgv) {
        if (this.OooO0OO != eyd3oxazgv) {
            this.OooO0OO = eyd3oxazgv;
            if (((C1427OooOO0o) eyd3oxazgv.o0000OO) != this) {
                eyd3oxazgv.o0000OO = this;
                R7N8DF4OVS(eyd3oxazgv);
            }
        }
    }

    public final Notification Wja3o2vx62() {
        return new OooOOO0(this).HISPj7KHQ7();
    }
}
