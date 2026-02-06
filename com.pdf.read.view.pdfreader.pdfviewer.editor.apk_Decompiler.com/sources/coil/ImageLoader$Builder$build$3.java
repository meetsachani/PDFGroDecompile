package coil;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;

final class ImageLoader$Builder$build$3 extends Lambda implements Function0<OkHttpClient> {
    public static final ImageLoader$Builder$build$3 INSTANCE = new ImageLoader$Builder$build$3();

    public ImageLoader$Builder$build$3() {
        super(0);
    }

    public final OkHttpClient invoke() {
        return new OkHttpClient();
    }
}
