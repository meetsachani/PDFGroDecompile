package oOOO0O0O.oO0OO00O;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO000O0O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OO00O.OooO0Oo  reason: case insensitive filesystem */
public final class C7751OooO0Oo {
    @NotNull
    public static final OooO0OO Companion = new OooO0OO((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String FILE_SCHEME = "file://";
    private static final String TAG = C7751OooO0Oo.class.getSimpleName();
    /* access modifiers changed from: private */
    @NotNull
    public static final C7751OooO0Oo instance = new C7751OooO0Oo();
    @Nullable
    private Executor ioExecutor;

    private C7751OooO0Oo() {
    }

    /* access modifiers changed from: private */
    /* renamed from: displayImage$lambda-0  reason: not valid java name */
    public static final void m4415displayImage$lambda0(String str, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "$onImageLoaded");
        if (C8337OooOOo0.o0ooOOo(str, "file://", false)) {
            String substring = str.substring(7);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
            Bitmap decodeFile = BitmapFactory.decodeFile(substring);
            if (decodeFile != null) {
                function1.invoke(decodeFile);
                return;
            }
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo.w(str2, "decode bitmap failed.");
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: getImageSize$lambda-1  reason: not valid java name */
    public static final void m4416getImageSize$lambda1(String str, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "$onImageSizeLoaded");
        if (C8337OooOOo0.o0ooOOo(str, "file://", false)) {
            String substring = str.substring(7);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(substring, options);
            function2.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        }
    }

    public final void displayImage(@Nullable String str, @NotNull Function1<? super Bitmap, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "onImageLoaded");
        if (this.ioExecutor == null) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo.w(str2, "ImageLoader not initialized.");
        } else if (str == null || str.length() == 0) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            String str3 = TAG;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            oooO0oo2.w(str3, "the uri is required.");
        } else {
            Executor executor = this.ioExecutor;
            if (executor != null) {
                executor.execute(new OooOO0O(3, str, function1));
            }
        }
    }

    public final void getImageSize(@Nullable String str, @NotNull Function2<? super Integer, ? super Integer, Unit> function2) {
        C8255OooO0o0.OooOOO0(function2, "onImageSizeLoaded");
        if (this.ioExecutor == null) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo.w(str2, "ImageLoader not initialized.");
        } else if (str == null || str.length() == 0) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            String str3 = TAG;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            oooO0oo2.w(str3, "the uri is required.");
        } else {
            Executor executor = this.ioExecutor;
            if (executor != null) {
                executor.execute(new OooOO0O(2, str, function2));
            }
        }
    }

    public final void init(@NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(executor, "ioExecutor");
        this.ioExecutor = executor;
    }
}
