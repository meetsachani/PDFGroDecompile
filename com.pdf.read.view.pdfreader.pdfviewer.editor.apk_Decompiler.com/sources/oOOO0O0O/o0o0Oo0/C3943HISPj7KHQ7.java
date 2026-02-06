package oOOO0O0O.o0O0oo0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Base64;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0O0oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3943HISPj7KHQ7 implements Callable {
    @NotNull
    private final WeakReference<View> rootView;

    public C3943HISPj7KHQ7(View view) {
        this.rootView = new WeakReference<>(view);
    }

    public final Object call() {
        View view = this.rootView.get();
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return "";
        }
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
        C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(view.width,…t, Bitmap.Config.RGB_565)");
        view.draw(new Canvas(createBitmap));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        C8255OooO0o0.OooOO0o(encodeToString, "encodeToString(outputStr…eArray(), Base64.NO_WRAP)");
        return encodeToString;
    }
}
