package oOOO0O0O.oO0oo0Oo;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;
import oOOO0O0O.oOOOOo0o.C9300eyd3OXAZgV;
import oOOO0O0O.oOOOOo0o.OooOO0;
import oOOO0O0O.oOOOOo0o.R7N8DF4OVS;
import retrofit2.HttpException;

/* renamed from: oOOO0O0O.oO0oo0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8598Wja3o2vx62 implements OnCompleteListener, R7N8DF4OVS {
    public final /* synthetic */ C8346OooO00o o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C8598Wja3o2vx62(C8347OooO0O0 oooO0O0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0O0;
    }

    public void OooO0o0(C9300eyd3OXAZgV eyd3oxazgv, C9290Oooo0oO oooo0oO) {
        switch (this.o0000OO0) {
            case 1:
                C8255OooO0o0.OooOOO(eyd3oxazgv, NotificationCompat.CATEGORY_CALL);
                boolean eyd3OXAZgV = oooo0oO.eyd3OXAZgV();
                C8346OooO00o oooO00o = this.o0000OO;
                if (eyd3OXAZgV) {
                    Object HISPj7KHQ7 = oooo0oO.HISPj7KHQ7();
                    if (HISPj7KHQ7 == null) {
                        Object tag = eyd3oxazgv.request().tag(OooOO0.class);
                        if (tag != null) {
                            Method HISPj7KHQ72 = ((OooOO0) tag).HISPj7KHQ7();
                            StringBuilder sb = new StringBuilder("Response from ");
                            C8255OooO0o0.OooO(HISPj7KHQ72, "method");
                            Class<?> declaringClass = HISPj7KHQ72.getDeclaringClass();
                            C8255OooO0o0.OooO(declaringClass, "method.declaringClass");
                            sb.append(declaringClass.getName());
                            sb.append('.');
                            sb.append(HISPj7KHQ72.getName());
                            sb.append(" was null but response body type was declared as non-null");
                            oooO00o.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new KotlinNullPointerException(sb.toString()))));
                            return;
                        }
                        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
                        C8255OooO0o0.o000oOoO(kotlinNullPointerException, C8255OooO0o0.class.getName());
                        throw kotlinNullPointerException;
                    }
                    oooO00o.resumeWith(Result.m4391constructorimpl(HISPj7KHQ7));
                    return;
                }
                oooO00o.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new HttpException(oooo0oO))));
                return;
            case 2:
                C8255OooO0o0.OooOOO(eyd3oxazgv, NotificationCompat.CATEGORY_CALL);
                boolean eyd3OXAZgV2 = oooo0oO.eyd3OXAZgV();
                C8346OooO00o oooO00o2 = this.o0000OO;
                if (eyd3OXAZgV2) {
                    oooO00o2.resumeWith(Result.m4391constructorimpl(oooo0oO.HISPj7KHQ7()));
                    return;
                } else {
                    oooO00o2.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new HttpException(oooo0oO))));
                    return;
                }
            default:
                C8255OooO0o0.OooOOO(eyd3oxazgv, NotificationCompat.CATEGORY_CALL);
                this.o0000OO.resumeWith(Result.m4391constructorimpl(oooo0oO));
                return;
        }
    }

    public void OooO0oO(C9300eyd3OXAZgV eyd3oxazgv, Throwable th) {
        switch (this.o0000OO0) {
            case 1:
                C8255OooO0o0.OooOOO(eyd3oxazgv, NotificationCompat.CATEGORY_CALL);
                C8255OooO0o0.OooOOO(th, "t");
                this.o0000OO.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
                return;
            case 2:
                C8255OooO0o0.OooOOO(eyd3oxazgv, NotificationCompat.CATEGORY_CALL);
                C8255OooO0o0.OooOOO(th, "t");
                this.o0000OO.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
                return;
            default:
                C8255OooO0o0.OooOOO(eyd3oxazgv, NotificationCompat.CATEGORY_CALL);
                C8255OooO0o0.OooOOO(th, "t");
                this.o0000OO.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
                return;
        }
    }

    public void onComplete(Task task) {
        Exception exception = task.getException();
        C8346OooO00o oooO00o = this.o0000OO;
        if (exception != null) {
            oooO00o.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(exception)));
        } else if (task.isCanceled()) {
            oooO00o.DxDJysLV5r((Throwable) null);
        } else {
            oooO00o.resumeWith(Result.m4391constructorimpl(task.getResult()));
        }
    }
}
