package com.applovin.impl.sdk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.a2;
import com.applovin.impl.b7;
import com.applovin.impl.d4;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdType;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import org.json.JSONObject;

public class c {

    /* renamed from: b  reason: collision with root package name */
    private static final File f3496b = new File(k.o().getFilesDir(), "al/persisted-ads");
    private final k a;

    public static class a implements d4 {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final AppLovinAdType f3497b;
        private final boolean c;
        private final long d;
        private final long e;

        public a(String str, AppLovinAdType appLovinAdType, boolean z, long j, long j2) {
            this.a = str;
            this.f3497b = appLovinAdType;
            this.c = z;
            this.d = j;
            this.e = j2;
        }

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public long b() {
            return this.e;
        }

        public long c() {
            return this.d;
        }

        public String d() {
            return this.a + "_" + this.f3497b;
        }

        public String e() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.a((Object) this)) {
                return false;
            }
            String e2 = e();
            String e3 = aVar.e();
            if (e2 != null ? !e2.equals(e3) : e3 != null) {
                return false;
            }
            AppLovinAdType f = f();
            AppLovinAdType f2 = aVar.f();
            return f != null ? f.equals(f2) : f2 == null;
        }

        public AppLovinAdType f() {
            return this.f3497b;
        }

        public boolean g() {
            return this.c;
        }

        public int hashCode() {
            String e2 = e();
            int i = 43;
            int hashCode = e2 == null ? 43 : e2.hashCode();
            AppLovinAdType f = f();
            int i2 = (hashCode + 59) * 59;
            if (f != null) {
                i = f.hashCode();
            }
            return i2 + i;
        }

        public String toString() {
            return "AdPersistenceFileService.PersistedAdFilePath(id=" + e() + ", type=" + f() + ", isAdServerAd=" + g() + ", expiryTimeMillis=" + c() + ", appLaunchTimestamp=" + b() + ")";
        }

        public static a a(com.applovin.impl.sdk.ad.b bVar) {
            return a(bVar, 0, 0);
        }

        public static a a(com.applovin.impl.sdk.ad.b bVar, long j, long j2) {
            if (bVar == null) {
                return null;
            }
            return new a(StringUtils.isValidString(bVar.M()) ? bVar.M() : UUID.randomUUID().toString(), bVar.getType(), bVar instanceof com.applovin.impl.sdk.ad.a, SystemClock.elapsedRealtime() + j, j2);
        }

        public static a a(JSONObject jSONObject, k kVar) {
            String string = JsonUtils.getString(jSONObject, "id", "");
            String string2 = JsonUtils.getString(jSONObject, "type", "");
            Boolean bool = JsonUtils.getBoolean(jSONObject, "is_ad_server_ad", (Boolean) null);
            long j = JsonUtils.getLong(jSONObject, "expiry_time_millis", 0);
            long j2 = JsonUtils.getLong(jSONObject, "app_launch_timestamp", 0);
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || bool == null) {
                return null;
            }
            return new a(string, AppLovinAdType.fromString(string2), bool.booleanValue(), j, j2);
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "id", this.a);
            JsonUtils.putString(jSONObject, "type", this.f3497b.toString());
            JsonUtils.putBoolean(jSONObject, "is_ad_server_ad", this.c);
            JsonUtils.putLong(jSONObject, "expiry_time_millis", this.d);
            JsonUtils.putLong(jSONObject, "app_launch_timestamp", this.e);
            return jSONObject;
        }
    }

    public interface b {
        void a(a aVar);
    }

    /* renamed from: com.applovin.impl.sdk.c$c  reason: collision with other inner class name */
    public interface C0018c {
        void a(com.applovin.impl.sdk.ad.b bVar, String str);
    }

    public c(k kVar) {
        this.a = kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.ad.b bVar, b bVar2) {
        a a2 = a.a(bVar, ((Long) this.a.a(l4.V0)).longValue(), k.n());
        File a3 = a(a2);
        if (a3 == null) {
            a("Could not persist incompatible ad", bVar, bVar2);
            return;
        }
        try {
            JSONObject a4 = bVar.a();
            if (a4 == null) {
                a("Could not serialize ad for persistence", bVar, bVar2);
                return;
            }
            if (this.a.H().a((InputStream) new ByteArrayInputStream(a4.toString().getBytes(C.UTF8_NAME)), a3, true)) {
                a(a2, bVar, bVar2);
            } else {
                a("Failed to write persisted ad to disk", bVar, bVar2);
            }
        } catch (Throwable th) {
            a("Ad could not be persisted", bVar, bVar2);
            this.a.E().a("AdPersistenceFileService", th, CollectionUtils.map("error_message", "Ad could not be persisted"));
        }
    }

    public void b(com.applovin.impl.sdk.ad.b bVar, b bVar2) {
        if (!b()) {
            a("Ad Persistence directory could not be created", bVar, bVar2);
        } else {
            this.a.q0().a((w4) new f6(this.a, "persistAd", new C3429HISPj7KHQ7(this, 2, bVar, bVar2)), r5.b.CACHING);
        }
    }

    private boolean b() {
        File file = f3496b;
        if (!file.exists()) {
            return file.mkdir();
        }
        return true;
    }

    public void b(a aVar) {
        File a2 = a(aVar);
        if (a2 != null) {
            a2.delete();
        }
    }

    public void a(a aVar, C0018c cVar) {
        File a2 = a(aVar);
        if (a2 == null || !a2.exists()) {
            cVar.a((com.applovin.impl.sdk.ad.b) null, "Persisted ad could not be retrieved: Retrieval failed");
        } else {
            this.a.q0().a((w4) new f6(this.a, "retrievePersistedAd", new C3377HISPj7KHQ7((Object) this, (Object) a2, (Object) cVar, (Object) aVar, 11)), r5.b.OTHER);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(File file, C0018c cVar, a aVar) {
        com.applovin.impl.sdk.ad.b bVar;
        String f = this.a.H().f(file);
        if (f == null) {
            cVar.a((com.applovin.impl.sdk.ad.b) null, "Persisted ad could not be retrieved: Read failed");
            return;
        }
        try {
            JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(f, new JSONObject());
            JsonUtils.putBoolean(JsonUtils.getJSONObject(jsonObjectFromJsonString, "full_response", new JSONObject()), "is_persisted_ad", true);
            if (aVar.g()) {
                bVar = com.applovin.impl.sdk.ad.a.a(jsonObjectFromJsonString, this.a);
            } else {
                bVar = b7.a(jsonObjectFromJsonString, this.a);
            }
            if (bVar == null) {
                cVar.a((com.applovin.impl.sdk.ad.b) null, "Persisted ad could not be retrieved: Deserialization failed");
            } else {
                cVar.a(bVar, (String) null);
            }
        } catch (Throwable th) {
            cVar.a((com.applovin.impl.sdk.ad.b) null, "Persisted ad could not be retrieved: Deserialization failed");
            this.a.E().a("AdPersistenceFileService", th, CollectionUtils.map("error_message", "Persisted ad could not be retrieved: Deserialization failed"));
        }
    }

    private File a(a aVar) {
        if (aVar == null) {
            return null;
        }
        return new File(f3496b.getAbsolutePath() + RemoteSettings.FORWARD_SLASH_STRING + aVar.d());
    }

    private void a(a aVar, com.applovin.impl.sdk.ad.b bVar, b bVar2) {
        if (bVar2 != null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdPersistenceFileService", "Ad was persisted successfully");
            }
            bVar2.a(aVar);
            this.a.g().a(y1.F, bVar);
        }
    }

    private void a(String str, com.applovin.impl.sdk.ad.b bVar, b bVar2) {
        if (bVar2 != null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdPersistenceFileService", str);
            }
            bVar2.a((a) null);
            Map a2 = a2.a((AppLovinAdImpl) bVar);
            CollectionUtils.putStringIfValid("error_message", str, a2);
            this.a.g().d(y1.G, a2);
        }
    }

    public void a(List list) {
        File[] listFiles = f3496b.listFiles();
        if (listFiles != null) {
            boolean z = false;
            for (File file : listFiles) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((a) it2.next()).d().equals(file.getName())) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    public void a() {
        File[] listFiles;
        File file = f3496b;
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File delete : listFiles) {
                delete.delete();
            }
        }
    }
}
