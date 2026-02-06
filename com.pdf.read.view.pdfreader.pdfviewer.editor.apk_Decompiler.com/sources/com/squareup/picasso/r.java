package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.NetworkInfo;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.j;
import com.squareup.picasso.y;
import java.io.IOException;
import java.io.InputStream;

class r extends y {
    private final j a;

    /* renamed from: b  reason: collision with root package name */
    private final aa f6874b;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public r(j jVar, aa aaVar) {
        this.a = jVar;
        this.f6874b = aaVar;
    }

    public int a() {
        return 2;
    }

    public boolean b() {
        return true;
    }

    public y.a a(w wVar, int i) throws IOException {
        j.a a2 = this.a.a(wVar.d, wVar.c);
        if (a2 == null) {
            return null;
        }
        Picasso.d dVar = a2.c ? Picasso.d.DISK : Picasso.d.NETWORK;
        Bitmap b2 = a2.b();
        if (b2 != null) {
            return new y.a(b2, dVar);
        }
        InputStream a3 = a2.a();
        if (a3 == null) {
            return null;
        }
        if (dVar == Picasso.d.DISK && a2.c() == 0) {
            ag.a(a3);
            throw new a("Received response with 0 content-length header.");
        }
        if (dVar == Picasso.d.NETWORK && a2.c() > 0) {
            this.f6874b.a(a2.c());
        }
        return new y.a(a3, dVar);
    }

    public boolean a(w wVar) {
        String scheme = wVar.d.getScheme();
        return "http".equals(scheme) || TournamentShareDialogURIBuilder.scheme.equals(scheme);
    }

    public boolean a(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }
}
