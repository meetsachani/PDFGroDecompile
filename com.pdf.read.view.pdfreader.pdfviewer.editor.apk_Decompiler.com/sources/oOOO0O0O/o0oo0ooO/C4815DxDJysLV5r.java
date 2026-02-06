package oOOO0O0O.o0oO0Ooo;

import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.StrictMode;
import android.widget.Toast;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlinx.coroutines.android.HISPj7KHQ7;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0oOooo0.C6433HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oo00O0.C6453HISPj7KHQ7;
import oOOO0O0O.o0oo0O0O.C6492R7N8DF4OVS;
import oOOO0O0O.o0oo0O0O.C6496eyd3OXAZgV;
import oOOO0O0O.oO00OOoo.C7320BsUTWEAMAI;
import oOOO0O0O.oO00OOoo.C7323OooO00o;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooo0.OooO;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OoOO0.C7961HISPj7KHQ7;
import oOOO0O0O.oO0Ooo0.C7997OooO0oO;
import oOOO0O0O.oO0Ooo0.C7998OooO0oo;
import oOOO0O0O.oO0o.OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oo0O0.C8585HISPj7KHQ7;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import oOOO0O0O.oOOOOoOO.C9308DxDJysLV5r;
import oOOO0O0O.oOOOOoOO.C9314Wja3o2vx62;
import oOOO0O0O.oOOOOoOO.C9315eyd3OXAZgV;
import oOOO0O0O.oOo0000O.C9630OoooO;
import oOOO0O0O.oOo0000O.C9633OoooO0O;
import oOOO0O0O.oOo0000O.C9635OoooOOO;
import oOOO0O0O.oOo0000O.C9638OoooOoO;
import oOOO0O0O.oOo0000O.C9639OoooOoo;
import oOOO0O0O.oOo0000O.C9690o000o00O;
import oOOO0O0O.oOo0000O.C9720o00O0Oo0;
import oOOO0O0O.oOo0000O.OooO00o;
import oOOO0O0O.oOo0000O.OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import zendesk.belvedere.q;

/* renamed from: oOOO0O0O.o0oO0Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4815DxDJysLV5r implements Runnable {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;

    public /* synthetic */ C4815DxDJysLV5r(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C4814BsUTWEAMAI bsUTWEAMAI = (C4814BsUTWEAMAI) this.o0000OOO;
                if (bsUTWEAMAI.o0000OO) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.o0000OO).run();
                    return;
                } catch (Throwable th) {
                    bsUTWEAMAI.o0000OO0.R7N8DF4OVS(th);
                    return;
                }
            case 1:
                MatisseActivity matisseActivity = (MatisseActivity) this.o0000OOO;
                int DxDJysLV5r = matisseActivity.mAlbumCollection.DxDJysLV5r();
                Cursor cursor = (Cursor) this.o0000OO;
                cursor.moveToPosition(DxDJysLV5r);
                C6453HISPj7KHQ7 OooO = matisseActivity.mAlbumsSpinner;
                int DxDJysLV5r2 = matisseActivity.mAlbumCollection.DxDJysLV5r();
                OooO.getClass();
                OooO.eyd3OXAZgV(DxDJysLV5r2, matisseActivity);
                Album.Companion.getClass();
                Album HISPj7KHQ7 = C6433HISPj7KHQ7.HISPj7KHQ7(cursor);
                if (HISPj7KHQ7.isAll()) {
                    C6435eyd3OXAZgV.INSTANCE.getClass();
                }
                matisseActivity.OooOOO(HISPj7KHQ7);
                C7961HISPj7KHQ7.HISPj7KHQ7(matisseActivity);
                return;
            case 2:
                List list = (List) this.o0000OO;
                Iterator it2 = list.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C6496eyd3OXAZgV eyd3oxazgv = (C6496eyd3OXAZgV) this.o0000OOO;
                    if (hasNext) {
                        eyd3oxazgv.OooO0OO((C6492R7N8DF4OVS) it2.next());
                    } else {
                        list.clear();
                        eyd3oxazgv.eyd3OXAZgV.remove(list);
                        return;
                    }
                }
            case 3:
                C7320BsUTWEAMAI bsUTWEAMAI2 = (C7320BsUTWEAMAI) this.o0000OO;
                try {
                    bsUTWEAMAI2.Wja3o2vx62(DxDJysLV5r.OooOOO0((C7323OooO00o) this.o0000OOO));
                } catch (CancellationException unused) {
                    bsUTWEAMAI2.cancel(false);
                } catch (ExecutionException e) {
                    bsUTWEAMAI2.eyd3OXAZgV(e.getCause());
                } catch (Throwable th2) {
                    bsUTWEAMAI2.outputFuture = null;
                    throw th2;
                }
                bsUTWEAMAI2.outputFuture = null;
                return;
            case 4:
                ((BlockingQueue) this.o0000OOO).add((C7323OooO00o) this.o0000OO);
                return;
            case 5:
                ((C7798OyIbF7L6XB) ((C7784OooO0OO) this.o0000OOO)).Wja3o2vx62((C7783OooO0O0) this.o0000OO);
                return;
            case 6:
                C7801Wja3o2vx62 wja3o2vx62 = (C7801Wja3o2vx62) this.o0000OOO;
                try {
                    ((Runnable) this.o0000OO).run();
                    return;
                } finally {
                    wja3o2vx62.onComplete();
                }
            case 7:
                ((C7997OooO0oO) this.o0000OO).o0000OOo = true;
                ((C7998OooO0oo) this.o0000OOO).o0000OO0.remove((C7997OooO0oO) this.o0000OO);
                return;
            case 8:
                ((OyIbF7L6XB) this.o0000OOO).OyIbF7L6XB((Drawable) this.o0000OO);
                return;
            case 9:
                Unit unit = Unit.INSTANCE;
                ((C8346OooO00o) this.o0000OO).OooOO0o((HISPj7KHQ7) this.o0000OOO, unit);
                return;
            case 10:
                Unit unit2 = Unit.INSTANCE;
                ((C8586R7N8DF4OVS) this.o0000OO).DxDJysLV5r((C8585HISPj7KHQ7) this.o0000OOO, unit2);
                return;
            case 11:
                C8275HISPj7KHQ7.Oooo0o0((C9872eyd3OXAZgV) this.o0000OO).resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7((Exception) this.o0000OOO)));
                return;
            case 12:
                C9315eyd3OXAZgV eyd3oxazgv2 = (C9315eyd3OXAZgV) ((C9314Wja3o2vx62) this.o0000OOO);
                eyd3oxazgv2.getClass();
                List list2 = (List) this.o0000OO;
                ArrayList arrayList = new ArrayList(list2.size());
                Iterator it3 = list2.iterator();
                while (true) {
                    boolean hasNext2 = it3.hasNext();
                    C9308DxDJysLV5r dxDJysLV5r = eyd3oxazgv2.HISPj7KHQ7;
                    if (hasNext2) {
                        q qVar = (q) it3.next();
                        if (qVar.SJowARcXwM() <= dxDJysLV5r.e.HISPj7KHQ7() || dxDJysLV5r.e.HISPj7KHQ7() == -1) {
                            arrayList.add(qVar);
                        }
                    } else {
                        if (arrayList.size() != list2.size()) {
                            Toast.makeText(dxDJysLV5r.DxDJysLV5r(), 2131623988, 0).show();
                        }
                        dxDJysLV5r.OooOo0();
                        return;
                    }
                }
                break;
            case 13:
                ((zendesk.support.requestlist.HISPj7KHQ7) this.o0000OO).o0000OO.Wja3o2vx62(C7546HISPj7KHQ7.eyd3OXAZgV((List) this.o0000OOO));
                return;
            case 14:
                OooO00o oooO00o = (OooO00o) this.o0000OOO;
                try {
                    oooO00o.deframer.Wja3o2vx62((OooO) ((C9690o000o00O) this.o0000OO));
                    return;
                } catch (Throwable th3) {
                    oooO00o.appListener.eyd3OXAZgV(th3);
                    oooO00o.deframer.close();
                    return;
                }
            case 15:
                ((OooO0OO) this.o0000OOO).storedListener.eyd3OXAZgV((Throwable) this.o0000OO);
                return;
            case 16:
                ((C9630OoooO) this.o0000OOO).SJowARcXwM(C7622o0000oO.DxDJysLV5r.OooO0OO(((StringBuilder) this.o0000OO).toString()), true);
                return;
            case 17:
                C7558OooO0o0 R7N8DF4OVS = ((C9630OoooO) this.o0000OOO).realCall;
                C7622o0000oO o0000oo = (C7622o0000oO) this.o0000OO;
                R7N8DF4OVS.HISPj7KHQ7(o0000oo.OyIbF7L6XB(), o0000oo.cWbN6pumKk());
                return;
            case 18:
                ((C9630OoooO) this.o0000OOO).realCall.DxDJysLV5r(this.o0000OO);
                return;
            case 19:
                ((C9633OoooO0O) this.o0000OOO).realListener.Wja3o2vx62((o0OO00O) this.o0000OO);
                return;
            case 20:
                ((C9633OoooO0O) this.o0000OOO).realListener.eyd3OXAZgV((o0O0O00) this.o0000OO);
                return;
            case 21:
                ((C9635OoooOOO) this.o0000OOO).listener.OooO0oO((C7622o0000oO) this.o0000OO);
                return;
            case 22:
                ((C9639OoooOoo) this.o0000OOO).realStream.BsUTWEAMAI((C7566OooOOOO) this.o0000OO);
                return;
            case 23:
                ((C9639OoooOoo) this.o0000OOO).realStream.OooOO0o((C7576OooOoO) this.o0000OO);
                return;
            case 24:
                ((C9639OoooOoo) this.o0000OOO).realStream.OooOO0((C7575OooOo0o) this.o0000OO);
                return;
            case 25:
                ((C9639OoooOoo) this.o0000OOO).realStream.OooO((String) this.o0000OO);
                return;
            case 26:
                ((C9639OoooOoo) this.o0000OOO).realStream.OooOOO((C7661HISPj7KHQ7) ((InputStream) this.o0000OO));
                return;
            case 27:
                ((C9639OoooOoo) this.o0000OOO).realStream.SJowARcXwM((C7622o0000oO) this.o0000OO);
                return;
            case 28:
                ((C9638OoooOoO) this.o0000OOO).realListener.HISPj7KHQ7((C9720o00O0Oo0) this.o0000OO);
                return;
            default:
                ((C9638OoooOoO) this.o0000OOO).realListener.Wja3o2vx62((o0OO00O) this.o0000OO);
                return;
        }
    }

    public /* synthetic */ C4815DxDJysLV5r(Object obj, int i, Object obj2, boolean z) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }
}
