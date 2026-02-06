package com.google.firebase.sessions.settings;

import android.net.Uri;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.firebase.sessions.ApplicationInfo;
import java.net.URL;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class RemoteSettingsFetcher implements CrashlyticsSettingsFetcher {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String FIREBASE_PLATFORM = "android";
    @NotNull
    private static final String FIREBASE_SESSIONS_BASE_URL_STRING = "firebase-settings.crashlytics.com";
    @NotNull
    private final ApplicationInfo appInfo;
    @NotNull
    private final String baseUrl;
    @NotNull
    private final C9869SJowARcXwM blockingDispatcher;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public RemoteSettingsFetcher(@NotNull ApplicationInfo applicationInfo, @NotNull C9869SJowARcXwM sJowARcXwM, @NotNull String str) {
        C8255OooO0o0.OooOOO0(applicationInfo, "appInfo");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "blockingDispatcher");
        C8255OooO0o0.OooOOO0(str, "baseUrl");
        this.appInfo = applicationInfo;
        this.blockingDispatcher = sJowARcXwM;
        this.baseUrl = str;
    }

    /* access modifiers changed from: private */
    public final URL settingsUrl() {
        return new URL(new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).authority(this.baseUrl).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp").appendPath(this.appInfo.getAppId()).appendPath("settings").appendQueryParameter("build_version", this.appInfo.getAndroidAppInfo().getAppBuildVersion()).appendQueryParameter("display_version", this.appInfo.getAndroidAppInfo().getVersionName()).build().toString());
    }

    @Nullable
    public Object doConfigFetch(@NotNull Map<String, String> map, @NotNull Function2<? super JSONObject, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, @NotNull Function2<? super String, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function22, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object OooO0Oo = HISPj7KHQ7.OooO0Oo(this.blockingDispatcher, new RemoteSettingsFetcher$doConfigFetch$2(this, map, function2, function22, (C9872eyd3OXAZgV<? super RemoteSettingsFetcher$doConfigFetch$2>) null), eyd3oxazgv);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteSettingsFetcher(ApplicationInfo applicationInfo, C9869SJowARcXwM sJowARcXwM, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(applicationInfo, sJowARcXwM, (i & 4) != 0 ? FIREBASE_SESSIONS_BASE_URL_STRING : str);
    }
}
