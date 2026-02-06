package oOOO0O0O.o000oo0o;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: oOOO0O0O.o000oo0o.OooO0oo  reason: case insensitive filesystem */
public final class C1773OooO0oo implements DefaultLifecycleObserver {
    public final /* synthetic */ EmojiCompatInitializer o0000OO;
    public final /* synthetic */ Lifecycle o0000OO0;

    public C1773OooO0oo(EmojiCompatInitializer emojiCompatInitializer, Lifecycle lifecycle) {
        this.o0000OO = emojiCompatInitializer;
        this.o0000OO0 = lifecycle;
    }

    public final void onResume(LifecycleOwner lifecycleOwner) {
        this.o0000OO.getClass();
        C1793Wja3o2vx62.HISPj7KHQ7(Looper.getMainLooper()).postDelayed(new C1774OooOO0o(0), 500);
        this.o0000OO0.removeObserver(this);
    }
}
