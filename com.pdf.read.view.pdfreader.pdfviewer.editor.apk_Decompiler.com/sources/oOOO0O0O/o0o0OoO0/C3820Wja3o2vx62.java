package oOOO0O0O.o0O0OoO0;

import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0O0OOo.C3795HISPj7KHQ7;
import oOOO0O0O.o0O0OOo.C3796Wja3o2vx62;
import oOOO0O0O.o0O0Oo0O.C3817HISPj7KHQ7;
import oOOO0O0O.o0O0Oooo.C3823HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oo0OOoo.HISPj7KHQ7;
import oOOO0O0O.oo0OOoo.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O0OoO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3820Wja3o2vx62 implements C3796Wja3o2vx62 {
    private String Da = null;
    private String EM = "video_default";
    private String Eq = "video_splash";
    private String Is = "video_reward_full";
    private String VH = null;
    private String bTR = null;
    private String eV = null;
    private String rJU = null;
    private String vDE = "video_brand";

    public static HashSet BsUTWEAMAI() {
        HashSet hashSet = new HashSet();
        for (C3823HISPj7KHQ7 hISPj7KHQ7 : C3823HISPj7KHQ7.o0000OO0.values()) {
            if (!(hISPj7KHQ7 == null || hISPj7KHQ7.Wja3o2vx62() == null)) {
                Eq Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
                hashSet.add(C9591OooOO0o.OoooO0(Wja3o2vx62.eV(), Wja3o2vx62.uQ()).getAbsolutePath());
                hashSet.add(C9591OooOO0o.Wja3o2vx62(Wja3o2vx62.eV(), Wja3o2vx62.uQ()).getAbsolutePath());
            }
        }
        for (Wja3o2vx62 wja3o2vx62 : HISPj7KHQ7.HISPj7KHQ7.values()) {
            if (!(wja3o2vx62 == null || wja3o2vx62.eyd3OXAZgV() == null)) {
                Eq eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
                hashSet.add(C9591OooOO0o.OoooO0(eyd3OXAZgV.eV(), eyd3OXAZgV.uQ()).getAbsolutePath());
                hashSet.add(C9591OooOO0o.Wja3o2vx62(eyd3OXAZgV.eV(), eyd3OXAZgV.uQ()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    public final void DxDJysLV5r(String str) {
        this.eV = str;
    }

    public final synchronized void HISPj7KHQ7() {
        try {
            Iterator it2 = R7N8DF4OVS().iterator();
            HashSet hashSet = null;
            while (it2.hasNext()) {
                C3795HISPj7KHQ7 hISPj7KHQ7 = (C3795HISPj7KHQ7) it2.next();
                File[] HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
                if (HISPj7KHQ7 != null && HISPj7KHQ7.length >= hISPj7KHQ7.Wja3o2vx62()) {
                    if (hashSet == null) {
                        hashSet = BsUTWEAMAI();
                    }
                    int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62() - 2;
                    if (Wja3o2vx62 < 0) {
                        Wja3o2vx62 = 0;
                    }
                    File[] HISPj7KHQ72 = hISPj7KHQ7.HISPj7KHQ7();
                    if (Wja3o2vx62 >= 0 && HISPj7KHQ72 != null) {
                        try {
                            if (HISPj7KHQ72.length > Wja3o2vx62) {
                                List asList = Arrays.asList(HISPj7KHQ72);
                                Collections.sort(asList, new OyIbF7L6XB(15));
                                while (Wja3o2vx62 < asList.size()) {
                                    if (!hashSet.contains(((File) asList.get(Wja3o2vx62)).getAbsolutePath())) {
                                        ((File) asList.get(Wja3o2vx62)).delete();
                                    }
                                    Wja3o2vx62++;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final ArrayList R7N8DF4OVS() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3795HISPj7KHQ7(new File(eyd3OXAZgV()).listFiles(), C3817HISPj7KHQ7.Wja3o2vx62));
        arrayList.add(new C3795HISPj7KHQ7(new File(cWbN6pumKk()).listFiles(), C3817HISPj7KHQ7.HISPj7KHQ7));
        if (this.bTR == null) {
            this.bTR = this.eV + File.separator + this.vDE;
            File file = new File(this.bTR);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        arrayList.add(new C3795HISPj7KHQ7(new File(this.bTR).listFiles(), C3817HISPj7KHQ7.eyd3OXAZgV));
        arrayList.add(new C3795HISPj7KHQ7(new File(Wja3o2vx62()).listFiles(), C3817HISPj7KHQ7.DxDJysLV5r));
        return arrayList;
    }

    public final String Wja3o2vx62() {
        if (this.VH == null) {
            this.VH = this.eV + File.separator + this.EM;
            File file = new File(this.VH);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.VH;
    }

    public final String cWbN6pumKk() {
        if (this.Da == null) {
            this.Da = this.eV + File.separator + this.Eq;
            File file = new File(this.Da);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.Da;
    }

    public final String eyd3OXAZgV() {
        if (this.rJU == null) {
            this.rJU = this.eV + File.separator + this.Is;
            File file = new File(this.rJU);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.rJU;
    }
}
