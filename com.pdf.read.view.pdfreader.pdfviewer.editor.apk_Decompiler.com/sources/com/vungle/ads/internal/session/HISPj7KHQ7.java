package com.vungle.ads.internal.session;

import android.content.Context;
import com.facebook.OooO0O0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.collections.EmptyList;
import kotlin.reflect.KTypeProjection;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00oO0.o0000OOO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO00o.C7760HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.C7770eyd3OXAZgV;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 {
    @NotNull
    public static final C7760HISPj7KHQ7 Companion = new C7760HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String FILENAME = "unclosed_ad";
    @NotNull
    private static final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(UnclosedAdDetector$Companion$json$1.INSTANCE);
    @NotNull
    private final Context context;
    @NotNull
    private final C7768HISPj7KHQ7 executors;
    @NotNull
    private File file;
    @NotNull
    private final OooOO0O pathProvider;
    private boolean ready;
    @NotNull
    private final String sessionId;
    @NotNull
    private final CopyOnWriteArrayList<o0000OOO> unclosedAdList = new CopyOnWriteArrayList<>();

    public HISPj7KHQ7(@NotNull Context context2, @NotNull String str, @NotNull C7768HISPj7KHQ7 hISPj7KHQ7, @NotNull OooOO0O oooOO0O) {
        boolean z;
        Object obj;
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(str, "sessionId");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "executors");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        this.context = context2;
        this.sessionId = str;
        this.executors = hISPj7KHQ7;
        this.pathProvider = oooOO0O;
        this.file = oooOO0O.getUnclosedAdFile(FILENAME);
        if (!this.file.exists()) {
            try {
                obj = Result.m4391constructorimpl(Boolean.valueOf(this.file.createNewFile()));
            } catch (Throwable th) {
                obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
            Throwable r3 = Result.m4394exceptionOrNullimpl(obj);
            if (r3 != null) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e("UnclosedAdDetector", "Fail to create unclosed ad file: " + r3.getMessage());
            }
            z = Result.m4398isSuccessimpl(obj);
        } else {
            z = true;
        }
        this.ready = z;
    }

    private final <T> T decodeJson(String str) {
        json.DxDJysLV5r();
        C8255OooO0o0.OoooOoo();
        throw null;
    }

    private final List<o0000OOO> readUnclosedAdFromFile() {
        return !this.ready ? EmptyList.INSTANCE : (List) new C7770eyd3OXAZgV(((R7N8DF4OVS) this.executors).getIoExecutor().submit(new OooO0O0(this, 8))).get(1000, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    /* renamed from: readUnclosedAdFromFile$lambda-4  reason: not valid java name */
    public static final List m4377readUnclosedAdFromFile$lambda4(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "this$0");
        try {
            String readString = OooO00o.INSTANCE.readString(hISPj7KHQ7.file);
            if (readString != null) {
                if (readString.length() != 0) {
                    C8639Wja3o2vx62 wja3o2vx62 = json;
                    return (List) wja3o2vx62.HISPj7KHQ7(readString, C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0o0(KTypeProjection.Companion.invariant(C8256OooO0oO.OooO0Oo(o0000OOO.class)))));
                }
            }
            return new ArrayList();
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e("UnclosedAdDetector", "Fail to read unclosed ad file " + e.getMessage());
            return new ArrayList();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: retrieveUnclosedAd$lambda-3  reason: not valid java name */
    public static final void m4378retrieveUnclosedAd$lambda3(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "this$0");
        try {
            OooO00o.deleteAndLogIfFailed(hISPj7KHQ7.file);
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e("UnclosedAdDetector", "Fail to delete file " + e.getMessage());
        }
    }

    private final void writeUnclosedAdToFile(List<o0000OOO> list) {
        if (this.ready) {
            try {
                C8639Wja3o2vx62 wja3o2vx62 = json;
                ((R7N8DF4OVS) this.executors).getIoExecutor().execute(new oOOO0O0O.oO000O0O.OooOO0O(4, this, wja3o2vx62.Wja3o2vx62(C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0o0(KTypeProjection.Companion.invariant(C8256OooO0oO.OooO0Oo(o0000OOO.class)))), list)));
            } catch (Throwable th) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e("UnclosedAdDetector", "Fail to write unclosed ad file " + th.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: writeUnclosedAdToFile$lambda-5  reason: not valid java name */
    public static final void m4379writeUnclosedAdToFile$lambda5(HISPj7KHQ7 hISPj7KHQ7, String str) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "this$0");
        C8255OooO0o0.OooOOO0(str, "$jsonContent");
        OooO00o.INSTANCE.writeString(hISPj7KHQ7.file, str);
    }

    public final void addUnclosedAd(@NotNull o0000OOO o0000ooo) {
        C8255OooO0o0.OooOOO0(o0000ooo, "ad");
        if (this.ready) {
            o0000ooo.setSessionId(this.sessionId);
            this.unclosedAdList.add(o0000ooo);
            writeUnclosedAdToFile(this.unclosedAdList);
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final C7768HISPj7KHQ7 getExecutors() {
        return this.executors;
    }

    @NotNull
    public final OooOO0O getPathProvider() {
        return this.pathProvider;
    }

    public final void removeUnclosedAd(@NotNull o0000OOO o0000ooo) {
        C8255OooO0o0.OooOOO0(o0000ooo, "ad");
        if (this.ready && this.unclosedAdList.contains(o0000ooo)) {
            this.unclosedAdList.remove(o0000ooo);
            writeUnclosedAdToFile(this.unclosedAdList);
        }
    }

    @NotNull
    public final List<o0000OOO> retrieveUnclosedAd() {
        ArrayList arrayList = new ArrayList();
        if (!this.ready) {
            return arrayList;
        }
        List<o0000OOO> readUnclosedAdFromFile = readUnclosedAdFromFile();
        if (readUnclosedAdFromFile != null) {
            arrayList.addAll(readUnclosedAdFromFile);
        }
        ((R7N8DF4OVS) this.executors).getIoExecutor().execute(new C6600OooOo00((Object) this, 19));
        return arrayList;
    }
}
