package oOOO0O0O.o00O00oO;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* renamed from: oOOO0O0O.o00O00oO.SJowARcXwM  reason: case insensitive filesystem */
public final class C2057SJowARcXwM extends ContentObserver {
    public final /* synthetic */ C2014OooO00o HISPj7KHQ7;
    private final ContentResolver resolver;
    private final Uri settingUri;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2057SJowARcXwM(C2014OooO00o oooO00o, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.HISPj7KHQ7 = oooO00o;
        this.resolver = contentResolver;
        this.settingUri = uri;
    }

    public final void HISPj7KHQ7() {
        this.resolver.registerContentObserver(this.settingUri, false, this);
    }

    public final void Wja3o2vx62() {
        this.resolver.unregisterContentObserver(this);
    }

    public final void onChange(boolean z) {
        C2014OooO00o oooO00o = this.HISPj7KHQ7;
        oooO00o.BsUTWEAMAI(C2010BsUTWEAMAI.eyd3OXAZgV(oooO00o.context, oooO00o.audioAttributes, oooO00o.routedDevice));
    }
}
