package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.internal.c;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.internal.f;
import com.iab.omid.library.mmadbridge.internal.i;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.publisher.b;
import com.iab.omid.library.mmadbridge.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

public class a extends AdSession {
    private final AdSessionContext a;

    /* renamed from: b  reason: collision with root package name */
    private final AdSessionConfiguration f4262b;
    private final f c;
    private com.iab.omid.library.mmadbridge.weakreference.a d;
    private AdSessionStatePublisher e;
    private boolean f;
    private boolean g;
    private final String h;
    private boolean i;
    private boolean j;
    private PossibleObstructionListener k;

    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (!this.g) {
            this.c.a(view, friendlyObstructionPurpose, str);
        }
    }

    public View c() {
        return (View) this.d.get();
    }

    public List<e> d() {
        return this.c.a();
    }

    public boolean e() {
        return this.k != null;
    }

    public void error(ErrorType errorType, String str) {
        if (!this.g) {
            g.a((Object) errorType, "Error type is null");
            g.a(str, "Message is null");
            getAdSessionStatePublisher().a(errorType, str);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        return this.f && !this.g;
    }

    public void finish() {
        if (!this.g) {
            this.d.clear();
            removeAllFriendlyObstructions();
            this.g = true;
            getAdSessionStatePublisher().f();
            c.c().b(this);
            getAdSessionStatePublisher().b();
            this.e = null;
            this.k = null;
        }
    }

    public boolean g() {
        return this.g;
    }

    public String getAdSessionId() {
        return this.h;
    }

    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.e;
    }

    public boolean h() {
        return this.f4262b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f4262b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f;
    }

    public void k() {
        a();
        getAdSessionStatePublisher().g();
        this.i = true;
    }

    public void l() {
        b();
        getAdSessionStatePublisher().h();
        this.j = true;
    }

    public void registerAdView(View view) {
        if (!this.g) {
            g.a((Object) view, "AdView is null");
            if (c() != view) {
                b(view);
                getAdSessionStatePublisher().a();
                a(view);
            }
        }
    }

    public void removeAllFriendlyObstructions() {
        if (!this.g) {
            this.c.b();
        }
    }

    public void removeFriendlyObstruction(View view) {
        if (!this.g) {
            this.c.c(view);
        }
    }

    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.k = possibleObstructionListener;
    }

    public void start() {
        if (!this.f) {
            this.f = true;
            c.c().c(this);
            this.e.a(i.c().b());
            this.e.a(com.iab.omid.library.mmadbridge.internal.a.a().b());
            this.e.a(this, this.a);
        }
    }

    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.c = new f();
        this.f = false;
        this.g = false;
        this.f4262b = adSessionConfiguration;
        this.a = adSessionContext;
        this.h = str;
        b((View) null);
        this.e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.mmadbridge.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.e.i();
        c.c().a(this);
        this.e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> b2 = c.c().b();
        if (b2 != null && !b2.isEmpty()) {
            for (a next : b2) {
                if (next != this && next.c() == view) {
                    next.d.clear();
                }
            }
        }
    }

    private void b(View view) {
        this.d = new com.iab.omid.library.mmadbridge.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.mmadbridge.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            for (com.iab.omid.library.mmadbridge.weakreference.a aVar : list) {
                View view = (View) aVar.get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.k.onPossibleObstructionsDetected(this.h, arrayList);
        }
    }

    public void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.j = true;
    }
}
