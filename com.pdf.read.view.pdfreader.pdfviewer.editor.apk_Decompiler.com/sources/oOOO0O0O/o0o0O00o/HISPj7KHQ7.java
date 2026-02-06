package oOOO0O0O.o0O0o00o;

import android.util.Log;
import com.crashlytics.android.answers.Answers;

public final class HISPj7KHQ7 implements DxDJysLV5r {
    private final Answers a;

    public HISPj7KHQ7(Answers answers) {
        this.a = answers;
    }

    public static HISPj7KHQ7 HISPj7KHQ7() {
        Answers instance = Answers.getInstance();
        if (instance != null) {
            return new HISPj7KHQ7(instance);
        }
        throw new IllegalStateException("Answers must be initialized before logging kit events");
    }

    public final void OooO0OO(eyd3OXAZgV eyd3oxazgv) {
        try {
            this.a.logCustom(eyd3oxazgv.HISPj7KHQ7());
        } catch (Throwable th) {
            Log.w("AnswersKitEventLogger", "Unexpected error sending Answers event", th);
        }
    }
}
