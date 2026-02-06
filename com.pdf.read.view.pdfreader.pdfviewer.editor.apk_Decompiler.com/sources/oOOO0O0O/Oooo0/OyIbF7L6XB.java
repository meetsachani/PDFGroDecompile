package oOOO0O0O.Oooo0;

import androidx.activity.result.HISPj7KHQ7;
import java.util.Map;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;

public final class OyIbF7L6XB extends DxDJysLV5r {
    public final /* synthetic */ C0613Wja3o2vx62 DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ HISPj7KHQ7 Wja3o2vx62;
    public final /* synthetic */ String eyd3OXAZgV;

    public /* synthetic */ OyIbF7L6XB(HISPj7KHQ7 hISPj7KHQ7, String str, C0613Wja3o2vx62 wja3o2vx62, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = hISPj7KHQ7;
        this.eyd3OXAZgV = str;
        this.DxDJysLV5r = wja3o2vx62;
    }

    public final C0613Wja3o2vx62 HISPj7KHQ7() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.DxDJysLV5r;
            default:
                return this.DxDJysLV5r;
        }
    }

    public final void Wja3o2vx62(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
                Map Wja3o2vx622 = hISPj7KHQ7.keyToRc;
                String str = this.eyd3OXAZgV;
                Object obj2 = Wja3o2vx622.get(str);
                C0613Wja3o2vx62 wja3o2vx62 = this.DxDJysLV5r;
                if (obj2 != null) {
                    int intValue = ((Number) obj2).intValue();
                    hISPj7KHQ7.launchedKeys.add(str);
                    try {
                        hISPj7KHQ7.R7N8DF4OVS(intValue, wja3o2vx62, obj);
                        return;
                    } catch (Exception e) {
                        hISPj7KHQ7.launchedKeys.remove(str);
                        throw e;
                    }
                } else {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + wja3o2vx62 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
            default:
                HISPj7KHQ7 hISPj7KHQ72 = this.Wja3o2vx62;
                Map Wja3o2vx623 = hISPj7KHQ72.keyToRc;
                String str2 = this.eyd3OXAZgV;
                Object obj3 = Wja3o2vx623.get(str2);
                C0613Wja3o2vx62 wja3o2vx622 = this.DxDJysLV5r;
                if (obj3 != null) {
                    int intValue2 = ((Number) obj3).intValue();
                    hISPj7KHQ72.launchedKeys.add(str2);
                    try {
                        hISPj7KHQ72.R7N8DF4OVS(intValue2, wja3o2vx622, obj);
                        return;
                    } catch (Exception e2) {
                        hISPj7KHQ72.launchedKeys.remove(str2);
                        throw e2;
                    }
                } else {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + wja3o2vx622 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
        }
    }

    public final void eyd3OXAZgV() {
        switch (this.HISPj7KHQ7) {
            case 0:
                this.Wja3o2vx62.OooO0OO(this.eyd3OXAZgV);
                return;
            default:
                this.Wja3o2vx62.OooO0OO(this.eyd3OXAZgV);
                return;
        }
    }
}
