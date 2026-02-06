package oOOO0O0O.o000OOO;

import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* renamed from: oOOO0O0O.o000OOO.OooOo0O  reason: case insensitive filesystem */
public final class C1433OooOo0O {
    private static final String ICON_KEY = "icon";
    private static final String IS_BOT_KEY = "isBot";
    private static final String IS_IMPORTANT_KEY = "isImportant";
    private static final String KEY_KEY = "key";
    private static final String NAME_KEY = "name";
    private static final String URI_KEY = "uri";
    public boolean BsUTWEAMAI;
    public String DxDJysLV5r;
    public CharSequence HISPj7KHQ7;
    public boolean R7N8DF4OVS;
    public IconCompat Wja3o2vx62;
    public String eyd3OXAZgV;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1433OooOo0O)) {
            return false;
        }
        C1433OooOo0O oooOo0O = (C1433OooOo0O) obj;
        String str = this.DxDJysLV5r;
        String str2 = oooOo0O.DxDJysLV5r;
        return (str == null && str2 == null) ? Objects.equals(Objects.toString(this.HISPj7KHQ7), Objects.toString(oooOo0O.HISPj7KHQ7)) && Objects.equals(this.eyd3OXAZgV, oooOo0O.eyd3OXAZgV) && Boolean.valueOf(this.BsUTWEAMAI).equals(Boolean.valueOf(oooOo0O.BsUTWEAMAI)) && Boolean.valueOf(this.R7N8DF4OVS).equals(Boolean.valueOf(oooOo0O.R7N8DF4OVS)) : Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.DxDJysLV5r;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(new Object[]{this.HISPj7KHQ7, this.eyd3OXAZgV, Boolean.valueOf(this.BsUTWEAMAI), Boolean.valueOf(this.R7N8DF4OVS)});
    }
}
