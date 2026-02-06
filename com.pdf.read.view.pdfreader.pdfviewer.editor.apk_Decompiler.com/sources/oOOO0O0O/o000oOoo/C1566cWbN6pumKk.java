package oOOO0O0O.o000Oooo;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import oOOO0O0O.o00000Oo.C1110Oooo00o;

/* renamed from: oOOO0O0O.o000Oooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1566cWbN6pumKk implements C1564SJowARcXwM {
    private final ContentInfo.Builder mPlatformBuilder;

    public C1566cWbN6pumKk(ClipData clipData, int i) {
        this.mPlatformBuilder = C1110Oooo00o.OooO0Oo(clipData, i);
    }

    public final void HISPj7KHQ7(Uri uri) {
        this.mPlatformBuilder.setLinkUri(uri);
    }

    public final void Wja3o2vx62(int i) {
        this.mPlatformBuilder.setFlags(i);
    }

    public final C1514OooO0Oo build() {
        return new C1514OooO0Oo(new C1511OooO00o(this.mPlatformBuilder.build()));
    }

    public final void setExtras(Bundle bundle) {
        this.mPlatformBuilder.setExtras(bundle);
    }
}
