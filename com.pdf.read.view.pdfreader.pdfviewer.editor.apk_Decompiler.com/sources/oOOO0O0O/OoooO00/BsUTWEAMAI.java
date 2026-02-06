package oOOO0O0O.OoooO00;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.work.WorkInfo$State;
import androidx.work.impl.model.WorkProgress;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import com.five_corp.ad.internal.ad_check.b;
import com.five_corp.ad.internal.ad_check.c;
import com.five_corp.ad.internal.n;
import com.ironsource.ko;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import oOOO0O0O.o000Oooo.C1555OooooO0;
import oOOO0O0O.o000Oooo.C1558Oooooo;
import oOOO0O0O.o000Oooo.C1574ooOO;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o00o0oO.C2897OooO0Oo;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oOO.C2930OooOOO;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0.C3974DxDJysLV5r;
import oOOO0O0O.o0OO0o00.C3983OooO0oO;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oOo0000O.C9638OoooOoO;
import oOOO0O0O.oOo0000O.C9649Wja3o2vx62;
import oOOO0O0O.oOo0000O.o00O0O0;
import oOOO0O0O.oOo0000O.o00O0O0O;
import oOOO0O0O.oOo0000O.o00O0OO0;
import oOOO0O0O.oOo0000O.o0O0ooO;
import org.json.JSONException;

public final class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ BsUTWEAMAI(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.o0000OO0 = i;
        this.o0000Oo0 = obj;
        this.o0000OO = obj2;
        this.o0000OOO = obj3;
        this.o0000OOo = obj4;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) this.o0000OO;
                if (r7n8df4ovs != null) {
                    eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.o0000Oo0;
                    ((cWbN6pumKk) eyd3oxazgv.o0000OO).o0000Oo = true;
                    r7n8df4ovs.Wja3o2vx62.BsUTWEAMAI(false);
                    ((cWbN6pumKk) eyd3oxazgv.o0000OO).o0000Oo = false;
                }
                MenuItem menuItem = (MenuItem) this.o0000OOO;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((C0744OooO0Oo) this.o0000OOo).OooOOo(menuItem, (C0749OooOOOo) null, 4);
                    return;
                }
                return;
            case 1:
                C1558Oooooo.OyIbF7L6XB((View) this.o0000OO, (C1574ooOO) this.o0000OOO, (C1555OooooO0) this.o0000OOo);
                ((ValueAnimator) this.o0000Oo0).start();
                return;
            case 2:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OOo;
                UUID uuid = (UUID) this.o0000OO;
                String uuid2 = uuid.toString();
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str = C2930OooOOO.eyd3OXAZgV;
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                C2847cWbN6pumKk cwbn6pumkk = (C2847cWbN6pumKk) this.o0000OOO;
                sb.append(cwbn6pumkk);
                sb.append(")");
                BsUTWEAMAI.HISPj7KHQ7(str, sb.toString());
                C2930OooOOO oooOOO = (C2930OooOOO) this.o0000Oo0;
                oooOOO.HISPj7KHQ7.R7N8DF4OVS();
                try {
                    WorkSpec OooO0O0 = ((C2901OooO0oo) oooOOO.HISPj7KHQ7.OooOoo0()).OooO0O0(uuid2);
                    if (OooO0O0 != null) {
                        if (OooO0O0.Wja3o2vx62 == WorkInfo$State.RUNNING) {
                            ((C2897OooO0Oo) oooOOO.HISPj7KHQ7.OooOoOO()).eyd3OXAZgV(new WorkProgress(uuid2, cwbn6pumkk));
                        } else {
                            C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                            BsUTWEAMAI2.OooO0O0(str, "Ignoring setProgressAsync(...). WorkSpec (" + uuid2 + ") is not in a RUNNING state.");
                        }
                        wja3o2vx62.OooO00o((Object) null);
                        oooOOO.HISPj7KHQ7.OooOo0();
                        oooOOO.HISPj7KHQ7.OooO00o();
                        return;
                    }
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                } catch (Throwable th) {
                    oooOOO.HISPj7KHQ7.OooO00o();
                    throw th;
                }
            case 3:
                oOOO0O0O.o0OO.BsUTWEAMAI bsUTWEAMAI = (oOOO0O0O.o0OO.BsUTWEAMAI) this.o0000OO;
                C3983OooO0oO oooO0oO = (C3983OooO0oO) this.o0000Oo0;
                b bVar = (b) this.o0000OOO;
                try {
                    int i = C3983OooO0oO.OyIbF7L6XB;
                    C4023Wja3o2vx62 Wja3o2vx62 = oooO0oO.Wja3o2vx62.Wja3o2vx62(oooO0oO.HISPj7KHQ7.R7N8DF4OVS(bsUTWEAMAI), ko.f4878b, oooO0oO.HISPj7KHQ7.DxDJysLV5r(bsUTWEAMAI).toString(), "application/json;charset=utf-8");
                    if (!Wja3o2vx62.o0000OO0) {
                        bVar.a((cWbN6pumKk) Wja3o2vx62.o0000OO);
                        return;
                    }
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) Wja3o2vx62.o0000OOO;
                    int i2 = hISPj7KHQ7.HISPj7KHQ7;
                    if (i2 == 403) {
                        bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_BAD_APP_ID, (String) null, (Throwable) null));
                        return;
                    } else if (i2 / 100 == 5) {
                        bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_NETWORK_SERVER_ERROR, (String) null, (Throwable) null));
                        return;
                    } else if (i2 / 100 == 4) {
                        bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_NETWORK_CLIENT_ERROR, (String) null, (Throwable) null));
                        return;
                    } else {
                        String str2 = hISPj7KHQ7.Wja3o2vx62;
                        if (str2 == null) {
                            byte[] bArr = hISPj7KHQ7.eyd3OXAZgV;
                            str2 = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
                        }
                        if (str2 == null) {
                            bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_NETWORK_RESPONSE_ERROR, (String) null, (Throwable) null));
                            return;
                        } else if (str2.isEmpty()) {
                            bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_NO_FILL, (String) null, (Throwable) null));
                            return;
                        } else {
                            try {
                                C3974DxDJysLV5r BsUTWEAMAI3 = C4651Wja3o2vx62.BsUTWEAMAI(str2);
                                int HISPj7KHQ7 = C3968OooO0oO.HISPj7KHQ7(BsUTWEAMAI3.HISPj7KHQ7);
                                if (HISPj7KHQ7 == 0) {
                                    bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_SERVER_RESPONDS_NOT_TO_SHOW_AD, (String) null, (Throwable) null));
                                    return;
                                } else if (HISPj7KHQ7 == 1) {
                                    bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_SUPPRESSED, (String) null, (Throwable) null));
                                    return;
                                } else if (HISPj7KHQ7 == 2) {
                                    ArrayList arrayList = BsUTWEAMAI3.Wja3o2vx62;
                                    Objects.requireNonNull(arrayList);
                                    ((c) this.o0000OOo).a(arrayList);
                                    return;
                                } else {
                                    return;
                                }
                            } catch (JSONException e) {
                                int i3 = C3983OooO0oO.OyIbF7L6XB;
                                e.toString();
                                bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_JSON_ERROR, (String) null, e));
                                return;
                            } catch (com.five_corp.ad.internal.exception.b e2) {
                                int i4 = C3983OooO0oO.OyIbF7L6XB;
                                e2.toString();
                                bVar.a(new cWbN6pumKk(e2.a, (String) null, e2));
                                return;
                            }
                        }
                    }
                } catch (Exception e3) {
                    int i5 = C3983OooO0oO.OyIbF7L6XB;
                    e3.toString();
                    Log.getStackTraceString(e3);
                    bVar.a(new cWbN6pumKk(n.AD_CHECK_ERROR_AD_CHECK_RESPONSE_UNKNOWN_ERROR, (String) null, e3));
                    return;
                }
            case 4:
                ((C9649Wja3o2vx62) this.o0000Oo0).OooOOO0((C7622o0000oO) this.o0000OO, (ClientStreamListener$RpcProgress) this.o0000OOO, (o0OO00O) this.o0000OOo);
                return;
            case 5:
                ((C9638OoooOoO) this.o0000Oo0).realListener.OooO0Oo((C7622o0000oO) this.o0000OO, (ClientStreamListener$RpcProgress) this.o0000OOO, (o0OO00O) this.o0000OOo);
                return;
            case 6:
                o0O0ooO o0o0ooo = (o0O0ooO) this.o0000Oo0;
                o0o0ooo.isClosed = true;
                o0o0ooo.masterListener.OooO0Oo((C7622o0000oO) this.o0000OO, (ClientStreamListener$RpcProgress) this.o0000OOO, (o0OO00O) this.o0000OOo);
                return;
            default:
                synchronized (((o00O0OO0) this.o0000Oo0)) {
                    try {
                        if (((o00O0O0) this.o0000OO).Wja3o2vx62 == 0) {
                            ((o00O0O0O) this.o0000OOO).eyd3OXAZgV(this.o0000OOo);
                            ((o00O0OO0) this.o0000Oo0).instances.remove((o00O0O0O) this.o0000OOO);
                            if (((o00O0OO0) this.o0000Oo0).instances.isEmpty()) {
                                ((o00O0OO0) this.o0000Oo0).destroyer.shutdown();
                                ((o00O0OO0) this.o0000Oo0).destroyer = null;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public BsUTWEAMAI(View view, C1574ooOO oooo, C1555OooooO0 oooooO0, ValueAnimator valueAnimator) {
        this.o0000OO0 = 1;
        this.o0000OO = view;
        this.o0000OOO = oooo;
        this.o0000OOo = oooooO0;
        this.o0000Oo0 = valueAnimator;
    }
}
