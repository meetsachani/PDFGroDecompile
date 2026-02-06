package oOOO0O0O.o0OOO0O0;

import android.os.Handler;
import android.os.HandlerThread;
import com.five_corp.ad.CreativeType;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;

public final class DxDJysLV5r {
    public final int BsUTWEAMAI = 3;
    public final C3711cWbN6pumKk DxDJysLV5r;
    public final Handler HISPj7KHQ7;
    public final cWbN6pumKk OooO00o = new cWbN6pumKk(500);
    public final cWbN6pumKk OyIbF7L6XB = new cWbN6pumKk(1000);
    public Object R7N8DF4OVS = null;
    public final ArrayList SJowARcXwM = new ArrayList();
    public final SJowARcXwM Wja3o2vx62;
    public boolean cWbN6pumKk = false;
    public final Wja3o2vx62 eyd3OXAZgV;

    public DxDJysLV5r(SJowARcXwM sJowARcXwM, Wja3o2vx62 wja3o2vx62, C3711cWbN6pumKk cwbn6pumkk) {
        HandlerThread handlerThread = new HandlerThread("AuxiliaryResourceCacheDownloadManager");
        handlerThread.start();
        this.HISPj7KHQ7 = new Handler(handlerThread.getLooper());
        this.Wja3o2vx62 = sJowARcXwM;
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = cwbn6pumkk;
    }

    public static R7N8DF4OVS HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, C2446o00000Oo o00000oo) {
        dxDJysLV5r.getClass();
        oOOO0O0O.o0OO.DxDJysLV5r dxDJysLV5r2 = (oOOO0O0O.o0OO.DxDJysLV5r) ((WeakReference) o00000oo.o0000OO).get();
        C3975HISPj7KHQ7 hISPj7KHQ7 = dxDJysLV5r2 != null ? dxDJysLV5r2.HISPj7KHQ7 : null;
        if (hISPj7KHQ7 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = hISPj7KHQ7.OooOOo.iterator();
        while (it2.hasNext()) {
            C3979cWbN6pumKk cwbn6pumkk = (C3979cWbN6pumKk) it2.next();
            if (!cwbn6pumkk.equals(hISPj7KHQ7.OyIbF7L6XB) || hISPj7KHQ7.HISPj7KHQ7 != CreativeType.MOVIE || hISPj7KHQ7.OooOo00 == 1) {
                arrayList.add(cwbn6pumkk);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new R7N8DF4OVS(hISPj7KHQ7.Wja3o2vx62, o00000oo, dxDJysLV5r.eyd3OXAZgV, arrayList, dxDJysLV5r.Wja3o2vx62);
    }

    public static void Wja3o2vx62(DxDJysLV5r dxDJysLV5r) {
        dxDJysLV5r.R7N8DF4OVS = null;
        if (dxDJysLV5r.cWbN6pumKk && !dxDJysLV5r.OooO00o.Wja3o2vx62.isEmpty()) {
            Iterator it2 = dxDJysLV5r.SJowARcXwM.iterator();
            while (it2.hasNext()) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) it2.next();
                Iterator it3 = bsUTWEAMAI.eyd3OXAZgV.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((R7N8DF4OVS) it3.next()).HISPj7KHQ7.o0000OO0 == 2) {
                            break;
                        }
                    } else {
                        synchronized (bsUTWEAMAI.R7N8DF4OVS) {
                            try {
                                if (!bsUTWEAMAI.OooO0O0) {
                                    Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.cWbN6pumKk;
                                    bsUTWEAMAI.OooO0O0 = true;
                                    if (wja3o2vx62 != null) {
                                        wja3o2vx62.SJowARcXwM();
                                    }
                                }
                            } finally {
                                while (true) {
                                }
                            }
                        }
                    }
                }
            }
        } else if (!dxDJysLV5r.cWbN6pumKk) {
            dxDJysLV5r.cWbN6pumKk = true;
            dxDJysLV5r.OyIbF7L6XB.HISPj7KHQ7();
            dxDJysLV5r.OooO00o.HISPj7KHQ7();
            dxDJysLV5r.eyd3OXAZgV((BsUTWEAMAI) null);
        }
    }

    public final void eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        long j;
        long j2;
        C3979cWbN6pumKk cwbn6pumkk;
        C4007BsUTWEAMAI OyIbF7L6XB2;
        cWbN6pumKk cwbn6pumkk2;
        C4023Wja3o2vx62 wja3o2vx62;
        C4023Wja3o2vx62 wja3o2vx622;
        C4007BsUTWEAMAI OyIbF7L6XB3;
        boolean z;
        if (bsUTWEAMAI != null) {
            this.SJowARcXwM.remove(bsUTWEAMAI);
        }
        while (this.SJowARcXwM.size() < this.BsUTWEAMAI) {
            cWbN6pumKk cwbn6pumkk3 = !this.OooO00o.Wja3o2vx62.isEmpty() ? this.OooO00o : !this.OyIbF7L6XB.Wja3o2vx62.isEmpty() ? this.OyIbF7L6XB : null;
            if (cwbn6pumkk3 != null) {
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) cwbn6pumkk3.Wja3o2vx62.peekFirst();
                if (((WeakReference) r7n8df4ovs.HISPj7KHQ7.o0000OO).get() != null) {
                    while (true) {
                        if (r7n8df4ovs.BsUTWEAMAI.isEmpty()) {
                            break;
                        }
                        cwbn6pumkk = (C3979cWbN6pumKk) r7n8df4ovs.BsUTWEAMAI.pollFirst();
                        Wja3o2vx62 wja3o2vx623 = r7n8df4ovs.DxDJysLV5r;
                        synchronized (wja3o2vx623.BsUTWEAMAI) {
                            OyIbF7L6XB3 = wja3o2vx623.OyIbF7L6XB(cwbn6pumkk);
                        }
                        synchronized (OyIbF7L6XB3.HISPj7KHQ7) {
                            try {
                                z = !OyIbF7L6XB3.BsUTWEAMAI && OyIbF7L6XB3.DxDJysLV5r;
                            } catch (Throwable th) {
                                while (true) {
                                    throw th;
                                }
                            }
                        }
                        if (!z) {
                            r7n8df4ovs.cWbN6pumKk.add(cwbn6pumkk);
                            break;
                        }
                    }
                    while (true) {
                    }
                }
                cwbn6pumkk = null;
                if (cwbn6pumkk != null) {
                    Iterator it2 = this.SJowARcXwM.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) it2.next();
                            if (bsUTWEAMAI2.HISPj7KHQ7.equals(cwbn6pumkk)) {
                                bsUTWEAMAI2.eyd3OXAZgV.add(r7n8df4ovs);
                                break;
                            }
                        } else {
                            Wja3o2vx62 wja3o2vx624 = this.eyd3OXAZgV;
                            synchronized (wja3o2vx624.BsUTWEAMAI) {
                                OyIbF7L6XB2 = wja3o2vx624.OyIbF7L6XB(cwbn6pumkk);
                            }
                            BsUTWEAMAI bsUTWEAMAI3 = new BsUTWEAMAI(cwbn6pumkk, OyIbF7L6XB2, r7n8df4ovs, this.DxDJysLV5r, this);
                            synchronized (bsUTWEAMAI3.R7N8DF4OVS) {
                                try {
                                    cwbn6pumkk2 = bsUTWEAMAI3.cWbN6pumKk != null ? new cWbN6pumKk(n.AUXILIARY_RESOURCE_CACHE_DOWNLOADER_START_TWICE, (String) null, (Throwable) null) : null;
                                } finally {
                                    while (true) {
                                    }
                                }
                            }
                            if (cwbn6pumkk2 != null) {
                                bsUTWEAMAI3.eyd3OXAZgV(cwbn6pumkk2);
                            } else {
                                synchronized (OyIbF7L6XB2.HISPj7KHQ7) {
                                    try {
                                        if (OyIbF7L6XB2.BsUTWEAMAI) {
                                            wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.LOCAL_CACHE_FILE_GET_DOWNLOADED_FILE_SIZE_BYTE_ALREADY_DELETED, (String) null, (Throwable) null), (Object) null);
                                        } else {
                                            R7N8DF4OVS r7n8df4ovs2 = OyIbF7L6XB2.eyd3OXAZgV;
                                            C4023Wja3o2vx62 OooO0oO = ((com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r7n8df4ovs2.o0000OO).OooO0oO((String) r7n8df4ovs2.o0000OOO);
                                            if (!OooO0oO.o0000OO0) {
                                                wja3o2vx622 = new C4023Wja3o2vx62(false, (cWbN6pumKk) OooO0oO.o0000OO, (Object) null);
                                            } else if (((Boolean) OooO0oO.o0000OOO).booleanValue()) {
                                                com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx625 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r7n8df4ovs2.o0000OO;
                                                wja3o2vx625.getClass();
                                                File file = new File((File) wja3o2vx625.o0000OO, (String) r7n8df4ovs2.o0000OOO);
                                                try {
                                                    wja3o2vx622 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, Integer.valueOf((int) file.length()));
                                                } catch (SecurityException e) {
                                                    wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.FIVE_DIRECTORY_FILE_LENGTH_EXCEPTION, "File path: " + file.getAbsolutePath(), e), (Object) null);
                                                }
                                            } else {
                                                wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, 0);
                                            }
                                            wja3o2vx62 = wja3o2vx622;
                                        }
                                    } catch (Throwable th2) {
                                        while (true) {
                                            throw th2;
                                        }
                                    }
                                }
                                if (!wja3o2vx62.o0000OO0) {
                                    bsUTWEAMAI3.eyd3OXAZgV((cWbN6pumKk) wja3o2vx62.o0000OO);
                                } else {
                                    int intValue = ((Integer) wja3o2vx62.o0000OOO).intValue();
                                    Wja3o2vx62 wja3o2vx626 = new Wja3o2vx62(cwbn6pumkk, bsUTWEAMAI3, bsUTWEAMAI3.DxDJysLV5r);
                                    synchronized (bsUTWEAMAI3.R7N8DF4OVS) {
                                        bsUTWEAMAI3.cWbN6pumKk = wja3o2vx626;
                                        bsUTWEAMAI3.OyIbF7L6XB = intValue;
                                    }
                                    ((Handler) wja3o2vx626.DxDJysLV5r).post(new OooO0OO(wja3o2vx626, intValue, 6));
                                }
                            }
                            this.SJowARcXwM.add(bsUTWEAMAI3);
                        }
                    }
                } else {
                    cwbn6pumkk3.Wja3o2vx62.pollFirst();
                }
            } else if (this.SJowARcXwM.size() == 0) {
                this.cWbN6pumKk = false;
                int i = 10;
                if (!this.OooO00o.eyd3OXAZgV.isEmpty()) {
                    cWbN6pumKk cwbn6pumkk4 = this.OooO00o;
                    if (cwbn6pumkk4.eyd3OXAZgV.isEmpty()) {
                        j2 = cwbn6pumkk4.HISPj7KHQ7;
                    } else {
                        Iterator it3 = cwbn6pumkk4.eyd3OXAZgV.iterator();
                        while (it3.hasNext()) {
                            i = Math.min(i, ((R7N8DF4OVS) it3.next()).OyIbF7L6XB);
                        }
                        j2 = cwbn6pumkk4.HISPj7KHQ7;
                    }
                    long j3 = j2 << i;
                    Object obj = new Object();
                    this.R7N8DF4OVS = obj;
                    this.HISPj7KHQ7.postDelayed(new oOOO0O0O.OooOO0o.R7N8DF4OVS(this, 27, obj, false), j3);
                    return;
                } else if (!this.OyIbF7L6XB.eyd3OXAZgV.isEmpty()) {
                    cWbN6pumKk cwbn6pumkk5 = this.OyIbF7L6XB;
                    if (cwbn6pumkk5.eyd3OXAZgV.isEmpty()) {
                        j = cwbn6pumkk5.HISPj7KHQ7;
                    } else {
                        Iterator it4 = cwbn6pumkk5.eyd3OXAZgV.iterator();
                        while (it4.hasNext()) {
                            i = Math.min(i, ((R7N8DF4OVS) it4.next()).OyIbF7L6XB);
                        }
                        j = cwbn6pumkk5.HISPj7KHQ7;
                    }
                    long j4 = j << i;
                    Object obj2 = new Object();
                    this.R7N8DF4OVS = obj2;
                    this.HISPj7KHQ7.postDelayed(new oOOO0O0O.OooOO0o.R7N8DF4OVS(this, 27, obj2, false), j4);
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
