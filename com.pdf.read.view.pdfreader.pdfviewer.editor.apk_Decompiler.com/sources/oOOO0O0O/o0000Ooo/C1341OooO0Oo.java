package oOOO0O0O.o0000oOo;

import androidx.compose.ui.text.font.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8361OooOOo;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;

/* renamed from: oOOO0O0O.o0000oOo.OooO0Oo  reason: case insensitive filesystem */
public final class C1341OooO0Oo {
    private static final C8361OooOOo DropExceptionHandler = new C1340OooO0OO(C8362OooOOo0.o0000OO0, 0);
    private static final C1343OooO0o0 fontMatcher = new Object();
    private C8365OooOo0 asyncLoadScope;
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 asyncTypefaceCache;

    public C1341OooO0Oo(HISPj7KHQ7 hISPj7KHQ7) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "asyncTypefaceCache");
        C8255OooO0o0.OooOOO0(emptyCoroutineContext, "injectedContext");
        this.asyncTypefaceCache = hISPj7KHQ7;
        this.asyncLoadScope = C6887OooO0oo.HISPj7KHQ7(DropExceptionHandler.plus(emptyCoroutineContext).plus(new C8397Ooooo00((C8395OoooOoO) emptyCoroutineContext.get(C8362OooOOo0.o0000OO))));
    }
}
