package oOOO0O0O.o0O00Ooo;

import android.content.res.Resources;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O00Ooo.OooOO0  reason: case insensitive filesystem */
public final class C3667OooOO0 implements BsUTWEAMAI {
    @Nullable
    private Object data;
    private final int resourceId;
    private final OooOO0O resourceOpener;
    private final Resources resources;
    @Nullable
    private final Resources.Theme theme;

    public C3667OooOO0(Resources.Theme theme2, Resources resources2, OooOO0O oooOO0O, int i) {
        this.theme = theme2;
        this.resources = resources2;
        this.resourceOpener = oooOO0O;
        this.resourceId = i;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public final Class HISPj7KHQ7() {
        return this.resourceOpener.HISPj7KHQ7();
    }

    public final void Wja3o2vx62() {
        Object obj = this.data;
        if (obj != null) {
            try {
                this.resourceOpener.eyd3OXAZgV(obj);
            } catch (IOException unused) {
            }
        }
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            Object DxDJysLV5r = this.resourceOpener.DxDJysLV5r(this.resourceId, this.theme, this.resources);
            this.data = DxDJysLV5r;
            dxDJysLV5r.OyIbF7L6XB(DxDJysLV5r);
        } catch (Resources.NotFoundException e) {
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
