package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2", f = "MediaCacheRepository.kt", l = {373}, m = "invokeSuspend")
public final class j$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super cWbN6pumKk>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6483b;
    public Object c;
    public Object d;
    public int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ SJowARcXwM g;
    public final /* synthetic */ String h;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2$1$1", f = "MediaCacheRepository.kt", l = {228}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SJowARcXwM f6484b;
        public final /* synthetic */ String c;
        public final /* synthetic */ File d;
        public final /* synthetic */ String e;
        public final /* synthetic */ Wja3o2vx62 f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(SJowARcXwM sJowARcXwM, String str, File file, String str2, Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6484b = sJowARcXwM;
            this.c = str;
            this.d = file;
            this.e = str2;
            this.f = wja3o2vx62;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6484b, this.c, this.d, this.e, this.f, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                HISPj7KHQ7 hISPj7KHQ7 = this.f6484b.eyd3OXAZgV;
                String str = this.c;
                File file = this.d;
                String str2 = this.e;
                Wja3o2vx62 wja3o2vx62 = this.f;
                this.a = 1;
                hISPj7KHQ7.getClass();
                if (HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new b$b(hISPj7KHQ7, str, file, wja3o2vx62, str2, (C9872eyd3OXAZgV<? super b$b>) null), this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f6484b.cWbN6pumKk.remove(this.c);
            this.f6484b.SJowARcXwM.remove(this.c);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j$d(String str, SJowARcXwM sJowARcXwM, String str2, C9872eyd3OXAZgV<? super j$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f = str;
        this.g = sJowARcXwM;
        this.h = str2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return ((j$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new j$d(this.f, this.g, this.h, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        String str2;
        SJowARcXwM sJowARcXwM;
        C8593HISPj7KHQ7 hISPj7KHQ7;
        Object obj2;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.e;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Streaming media for: " + this.f, (Throwable) null, false, 12, (Object) null);
            if (this.f.length() == 0) {
                return new DxDJysLV5r(DxDJysLV5r.OooO0O0);
            }
            ConcurrentHashMap concurrentHashMap = this.g.R7N8DF4OVS;
            String str3 = this.f;
            Object obj4 = concurrentHashMap.get(str3);
            if (obj4 == null) {
                Object HISPj7KHQ7 = C8596eyd3OXAZgV.HISPj7KHQ7();
                Object putIfAbsent = concurrentHashMap.putIfAbsent(str3, HISPj7KHQ7);
                obj4 = HISPj7KHQ7;
                if (putIfAbsent != null) {
                    obj4 = putIfAbsent;
                }
            }
            hISPj7KHQ7 = (C8593HISPj7KHQ7) obj4;
            SJowARcXwM sJowARcXwM2 = this.g;
            String str4 = this.f;
            String str5 = this.h;
            this.a = hISPj7KHQ7;
            this.f6483b = sJowARcXwM2;
            this.c = str4;
            this.d = str5;
            this.e = 1;
            if (hISPj7KHQ7.Wja3o2vx62((Object) null, this) == obj3) {
                return obj3;
            }
            sJowARcXwM = sJowARcXwM2;
            str2 = str4;
            str = str5;
        } else if (i == 1) {
            hISPj7KHQ7 = (C8593HISPj7KHQ7) this.a;
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            str = (String) this.d;
            str2 = (String) this.c;
            sJowARcXwM = (SJowARcXwM) this.f6483b;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            OooOOO0 Wja3o2vx62 = sJowARcXwM.Wja3o2vx62();
            if (Wja3o2vx62 instanceof OooOO0O) {
                return ((OooOO0O) Wja3o2vx62).HISPj7KHQ7;
            }
            if (Wja3o2vx62 instanceof C6861OooOO0o) {
                File file = new File((File) ((C6861OooOO0o) Wja3o2vx62).HISPj7KHQ7, C9591OooOO0o.OyIbF7L6XB(str2));
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger2, "MediaCacheRepository", "Going to download the media file to location: " + file.getAbsolutePath(), (Throwable) null, false, 12, (Object) null);
                ConcurrentHashMap concurrentHashMap2 = sJowARcXwM.SJowARcXwM;
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) concurrentHashMap2.get(str2);
                HashSet hashSet = sJowARcXwM.cWbN6pumKk;
                boolean contains = hashSet.contains(str2);
                R7N8DF4OVS r7n8df4ovs = SJowARcXwM.HISPj7KHQ7;
                if (contains) {
                    MolocoLogger.info$default(molocoLogger2, "MediaCacheRepository", "Media file is already being downloaded, so returning in progress status for url: ".concat(str2), (Throwable) null, false, 12, (Object) null);
                    if (wja3o2vx62 == null || (obj2 = wja3o2vx62.HISPj7KHQ7) == null) {
                        obj2 = new BsUTWEAMAI(file, r7n8df4ovs);
                    }
                    hISPj7KHQ7.OyIbF7L6XB((Object) null);
                    return obj2;
                } else if (sJowARcXwM.eyd3OXAZgV.cWbN6pumKk(file)) {
                    eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(file);
                    hISPj7KHQ7.OyIbF7L6XB((Object) null);
                    return eyd3oxazgv;
                } else {
                    MolocoLogger.info$default(molocoLogger2, "MediaCacheRepository", "Media file needs to be downloaded: ".concat(str2), (Throwable) null, false, 12, (Object) null);
                    hashSet.add(str2);
                    Object obj5 = concurrentHashMap2.get(str2);
                    if (obj5 == null) {
                        obj5 = new Wja3o2vx62(new BsUTWEAMAI(file, r7n8df4ovs));
                        Object putIfAbsent2 = concurrentHashMap2.putIfAbsent(str2, obj5);
                        if (putIfAbsent2 != null) {
                            obj5 = putIfAbsent2;
                        }
                    }
                    Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) obj5;
                    HISPj7KHQ7.SJowARcXwM(sJowARcXwM.BsUTWEAMAI, (C9869SJowARcXwM) null, (CoroutineStart) null, new a(sJowARcXwM, str2, file, str, wja3o2vx622, (C9872eyd3OXAZgV<? super a>) null), 3);
                    cWbN6pumKk cwbn6pumkk = wja3o2vx622.HISPj7KHQ7;
                    hISPj7KHQ7.OyIbF7L6XB((Object) null);
                    return cwbn6pumkk;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } finally {
            hISPj7KHQ7.OyIbF7L6XB((Object) null);
        }
    }
}
