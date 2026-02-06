package oOOO0O0O.o00OoOO0;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import com.artifex.sonui.editor.NUIDocView;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager;
import com.grow.common.utilities.debug.collector.AdDataCollector;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.o0oOOoo.C6328HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00OoOO0.Oooo0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C2490Oooo0o0 implements Function0 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2490Oooo0o0(int i) {
        this.o0000OO0 = i;
    }

    public final Object invoke() {
        Class<?> returnType;
        switch (this.o0000OO0) {
            case 0:
                return Boolean.TRUE;
            case 1:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", (Class[]) null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 2:
                try {
                    Method method = (Method) C2641eyd3OXAZgV.getThreadSessionMethod$delegate.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", new Class[]{cls, SQLiteTransactionListener.class, cls, CancellationSignal.class});
                } catch (Throwable unused2) {
                    return null;
                }
            case 3:
                return NUIDocView.lambda$loadAds$24();
            case 4:
                return NUIDocView.lambda$loadAds$25();
            case 5:
                return AdModuleController.instance_delegate$lambda$26();
            case 6:
                return Unit.INSTANCE;
            case 7:
                return Unit.INSTANCE;
            case 8:
                return AppOpenAdManager.loadOpenAd$lambda$0();
            case 9:
                return AppOpenAdManager.showAdIfAvailable$lambda$11();
            case 10:
                return Unit.INSTANCE;
            case 11:
                return Unit.INSTANCE;
            case 12:
                return Unit.INSTANCE;
            case 13:
                return Unit.INSTANCE;
            case 14:
                return Unit.INSTANCE;
            case 15:
                return Unit.INSTANCE;
            case 16:
                return Unit.INSTANCE;
            case 17:
                return Unit.INSTANCE;
            case 18:
                return Unit.INSTANCE;
            case 19:
                return Unit.INSTANCE;
            case 20:
                return Unit.INSTANCE;
            case 21:
                return Unit.INSTANCE;
            case 22:
                return Unit.INSTANCE;
            case 23:
                return Unit.INSTANCE;
            case 24:
                return Unit.INSTANCE;
            case 25:
                return Unit.INSTANCE;
            case 26:
                return Unit.INSTANCE;
            case 27:
                return new Object();
            case 28:
                return C6328HISPj7KHQ7.HISPj7KHQ7();
            default:
                return AdDataCollector.adControllerInstance_delegate$lambda$2();
        }
    }
}
