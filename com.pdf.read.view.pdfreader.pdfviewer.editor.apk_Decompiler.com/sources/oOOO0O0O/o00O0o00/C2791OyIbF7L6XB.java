package oOOO0O0O.o00o0O00;

import android.util.Log;
import androidx.window.core.VerificationMode;
import androidx.window.core.WindowStrictModeException;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00o0O00.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2791OyIbF7L6XB extends C4651Wja3o2vx62 {
    private final WindowStrictModeException exception;
    private final C2786OooO00o logger;
    private final String message = "Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1.";
    private final String tag;
    private final Object value;
    private final VerificationMode verificationMode;

    public C2791OyIbF7L6XB(Object obj, String str, C2786OooO00o oooO00o, VerificationMode verificationMode2) {
        Collection collection;
        C8255OooO0o0.OooOOO0(obj, "value");
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(oooO00o, "logger");
        C8255OooO0o0.OooOOO0(verificationMode2, "verificationMode");
        this.value = obj;
        this.tag = str;
        this.logger = oooO00o;
        this.verificationMode = verificationMode2;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(C4651Wja3o2vx62.OooOOo0(obj, "Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1."));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        C8255OooO0o0.OooOO0o(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length >= 0) {
            if (length == 0) {
                collection = EmptyList.INSTANCE;
            } else {
                int length2 = stackTrace.length;
                if (length >= length2) {
                    collection = C8179OooO0oO.o000000(stackTrace);
                } else if (length == 1) {
                    collection = C8368OooOo0o.Oooo0o0(stackTrace[length2 - 1]);
                } else {
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = length2 - length; i < length2; i++) {
                        arrayList.add(stackTrace[i]);
                    }
                    collection = arrayList;
                }
            }
            windowStrictModeException.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
            this.exception = windowStrictModeException;
            return;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested element count ", length, " is less than zero.").toString());
    }

    public final Object OooOOO() {
        int i = C2793SJowARcXwM.HISPj7KHQ7[this.verificationMode.ordinal()];
        if (i == 1) {
            throw this.exception;
        } else if (i == 2) {
            C2786OooO00o oooO00o = this.logger;
            String str = this.tag;
            String OooOOo0 = C4651Wja3o2vx62.OooOOo0(this.value, this.message);
            ((C2794Wja3o2vx62) oooO00o).getClass();
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(OooOOo0, "message");
            Log.d(str, OooOOo0);
            return null;
        } else if (i == 3) {
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
