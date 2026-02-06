package oOOO0O0O.oOOOOo0o;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import oOOO0O0O.oOOOOo.C9258HISPj7KHQ7;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo  reason: case insensitive filesystem */
public final class C9283Oooo {
    private HttpUrl baseUrl;
    private final List<DxDJysLV5r> callAdapterFactories = new ArrayList();
    private Call.Factory callFactory;
    private Executor callbackExecutor;
    private final List<C9264OooO0Oo> converterFactories = new ArrayList();
    private final Oooo0 platform;
    private boolean validateEagerly;

    public C9283Oooo() {
        Oooo0 R7N8DF4OVS = Oooo0.R7N8DF4OVS();
        this.platform = R7N8DF4OVS;
    }

    public final void DxDJysLV5r(OkHttpClient okHttpClient) {
        Objects.requireNonNull(okHttpClient, "client == null");
        this.callFactory = okHttpClient;
    }

    public final void HISPj7KHQ7(C9258HISPj7KHQ7 hISPj7KHQ7) {
        this.converterFactories.add(hISPj7KHQ7);
    }

    public final void Wja3o2vx62(String str) {
        Objects.requireNonNull(str, "baseUrl == null");
        HttpUrl httpUrl = HttpUrl.get(str);
        Objects.requireNonNull(httpUrl, "baseUrl == null");
        List<String> pathSegments = httpUrl.pathSegments();
        if ("".equals(pathSegments.get(pathSegments.size() - 1))) {
            this.baseUrl = httpUrl;
            return;
        }
        throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
    }

    public final C9294OoooO00 eyd3OXAZgV() {
        if (this.baseUrl != null) {
            Call.Factory factory = this.callFactory;
            if (factory == null) {
                factory = new OkHttpClient();
            }
            Call.Factory factory2 = factory;
            Executor executor = this.callbackExecutor;
            if (executor == null) {
                executor = this.platform.eyd3OXAZgV();
            }
            Executor executor2 = executor;
            ArrayList arrayList = new ArrayList(this.callAdapterFactories);
            arrayList.addAll(this.platform.HISPj7KHQ7(executor2));
            ArrayList arrayList2 = new ArrayList(this.platform.BsUTWEAMAI() + this.converterFactories.size() + 1);
            arrayList2.add(new C9299Wja3o2vx62());
            arrayList2.addAll(this.converterFactories);
            arrayList2.addAll(this.platform.DxDJysLV5r());
            return new C9294OoooO00(factory2, this.baseUrl, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.validateEagerly);
        }
        throw new IllegalStateException("Base URL required.");
    }

    public C9283Oooo(C9294OoooO00 ooooO00) {
        Oooo0 R7N8DF4OVS = Oooo0.R7N8DF4OVS();
        this.platform = R7N8DF4OVS;
        this.callFactory = ooooO00.HISPj7KHQ7;
        this.baseUrl = ooooO00.Wja3o2vx62;
        List list = ooooO00.eyd3OXAZgV;
        int size = list.size() - R7N8DF4OVS.BsUTWEAMAI();
        for (int i = 1; i < size; i++) {
            this.converterFactories.add((C9264OooO0Oo) list.get(i));
        }
        List list2 = ooooO00.DxDJysLV5r;
        int size2 = list2.size() - this.platform.Wja3o2vx62();
        for (int i2 = 0; i2 < size2; i2++) {
            this.callAdapterFactories.add((DxDJysLV5r) list2.get(i2));
        }
        this.callbackExecutor = ooooO00.BsUTWEAMAI;
        this.validateEagerly = ooooO00.R7N8DF4OVS;
    }
}
