package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;

public class IconCompat extends CustomVersionedParcelable {
    private static final float ADAPTIVE_ICON_INSET_FACTOR = 0.25f;
    private static final int AMBIENT_SHADOW_ALPHA = 30;
    private static final float BLUR_FACTOR = 0.010416667f;
    private static final float DEFAULT_VIEW_PORT_SCALE = 0.6666667f;
    private static final float ICON_DIAMETER_FACTOR = 0.9166667f;
    private static final int KEY_SHADOW_ALPHA = 61;
    private static final float KEY_SHADOW_OFFSET_FACTOR = 0.020833334f;
    public static final PorterDuff.Mode OooO0O0 = PorterDuff.Mode.SRC_IN;
    private static final String TAG = "IconCompat";
    public int BsUTWEAMAI;
    public Parcelable DxDJysLV5r;
    public int HISPj7KHQ7;
    public String OooO00o;
    public String OyIbF7L6XB;
    public int R7N8DF4OVS;
    public PorterDuff.Mode SJowARcXwM;
    public Object Wja3o2vx62;
    public ColorStateList cWbN6pumKk;
    public byte[] eyd3OXAZgV;

    public IconCompat() {
        this.HISPj7KHQ7 = -1;
        this.eyd3OXAZgV = null;
        this.DxDJysLV5r = null;
        this.BsUTWEAMAI = 0;
        this.R7N8DF4OVS = 0;
        this.cWbN6pumKk = null;
        this.SJowARcXwM = OooO0O0;
        this.OyIbF7L6XB = null;
    }

    public static IconCompat HISPj7KHQ7(int i, String str) {
        str.getClass();
        if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.BsUTWEAMAI = i;
            iconCompat.Wja3o2vx62 = str;
            iconCompat.OooO00o = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0084  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Icon DxDJysLV5r(android.content.Context r5) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            int r1 = r4.HISPj7KHQ7
            switch(r1) {
                case -1: goto L_0x0131;
                case 0: goto L_0x0007;
                case 1: goto L_0x0118;
                case 2: goto L_0x00d3;
                case 3: goto L_0x00c6;
                case 4: goto L_0x00bd;
                case 5: goto L_0x00b4;
                case 6: goto L_0x000f;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type"
            r5.<init>(r0)
            throw r5
        L_0x000f:
            r1 = 30
            if (r0 < r1) goto L_0x001d
            android.net.Uri r5 = r4.eyd3OXAZgV()
            android.graphics.drawable.Icon r5 = oOOO0O0O.o000OOo0.HISPj7KHQ7.Wja3o2vx62(r5)
            goto L_0x0120
        L_0x001d:
            if (r5 == 0) goto L_0x009c
            android.net.Uri r0 = r4.eyd3OXAZgV()
            java.lang.String r1 = r0.getScheme()
            java.lang.String r2 = "content"
            boolean r2 = r2.equals(r1)
            java.lang.String r3 = "IconCompat"
            if (r2 != 0) goto L_0x005c
            java.lang.String r2 = "file"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x003a
            goto L_0x005c
        L_0x003a:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0049 }
            java.io.File r1 = new java.io.File     // Catch:{ FileNotFoundException -> 0x0049 }
            java.lang.Object r2 = r4.Wja3o2vx62     // Catch:{ FileNotFoundException -> 0x0049 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ FileNotFoundException -> 0x0049 }
            r1.<init>(r2)     // Catch:{ FileNotFoundException -> 0x0049 }
            r5.<init>(r1)     // Catch:{ FileNotFoundException -> 0x0049 }
            goto L_0x0078
        L_0x0049:
            r5 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to load image from path: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.w(r3, r0, r5)
            goto L_0x0077
        L_0x005c:
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch:{ Exception -> 0x0065 }
            java.io.InputStream r5 = r5.openInputStream(r0)     // Catch:{ Exception -> 0x0065 }
            goto L_0x0078
        L_0x0065:
            r5 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to load image from URI: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.w(r3, r0, r5)
        L_0x0077:
            r5 = 0
        L_0x0078:
            if (r5 == 0) goto L_0x0084
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(r5)
            goto L_0x0120
        L_0x0084:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot load adaptive icon from uri: "
            r0.<init>(r1)
            android.net.Uri r1 = r4.eyd3OXAZgV()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x009c:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
            r0.<init>(r1)
            android.net.Uri r1 = r4.eyd3OXAZgV()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x00b4:
            java.lang.Object r5 = r4.Wja3o2vx62
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(r5)
            goto L_0x0120
        L_0x00bd:
            java.lang.Object r5 = r4.Wja3o2vx62
            java.lang.String r5 = (java.lang.String) r5
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithContentUri(r5)
            goto L_0x0120
        L_0x00c6:
            java.lang.Object r5 = r4.Wja3o2vx62
            byte[] r5 = (byte[]) r5
            int r0 = r4.BsUTWEAMAI
            int r1 = r4.R7N8DF4OVS
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithData(r5, r0, r1)
            goto L_0x0120
        L_0x00d3:
            r5 = -1
            if (r1 != r5) goto L_0x00df
            java.lang.Object r5 = r4.Wja3o2vx62
            android.graphics.drawable.Icon r5 = (android.graphics.drawable.Icon) r5
            java.lang.String r5 = r5.getResPackage()
            goto L_0x00fd
        L_0x00df:
            r0 = 2
            if (r1 != r0) goto L_0x0104
            java.lang.String r0 = r4.OooO00o
            if (r0 == 0) goto L_0x00f0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x00ed
            goto L_0x00f0
        L_0x00ed:
            java.lang.String r5 = r4.OooO00o
            goto L_0x00fd
        L_0x00f0:
            java.lang.Object r0 = r4.Wja3o2vx62
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = ":"
            java.lang.String[] r5 = r0.split(r1, r5)
            r0 = 0
            r5 = r5[r0]
        L_0x00fd:
            int r0 = r4.BsUTWEAMAI
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithResource(r5, r0)
            goto L_0x0120
        L_0x0104:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "called getResPackage() on "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x0118:
            java.lang.Object r5 = r4.Wja3o2vx62
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithBitmap(r5)
        L_0x0120:
            android.content.res.ColorStateList r0 = r4.cWbN6pumKk
            if (r0 == 0) goto L_0x0127
            r5.setTintList(r0)
        L_0x0127:
            android.graphics.PorterDuff$Mode r0 = r4.SJowARcXwM
            android.graphics.PorterDuff$Mode r1 = OooO0O0
            if (r0 == r1) goto L_0x0135
            r5.setTintMode(r0)
            goto L_0x0135
        L_0x0131:
            java.lang.Object r5 = r4.Wja3o2vx62
            android.graphics.drawable.Icon r5 = (android.graphics.drawable.Icon) r5
        L_0x0135:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.DxDJysLV5r(android.content.Context):android.graphics.drawable.Icon");
    }

    public final int Wja3o2vx62() {
        int i = this.HISPj7KHQ7;
        if (i == -1) {
            return ((Icon) this.Wja3o2vx62).getResId();
        }
        if (i == 2) {
            return this.BsUTWEAMAI;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri eyd3OXAZgV() {
        int i = this.HISPj7KHQ7;
        if (i == -1) {
            return ((Icon) this.Wja3o2vx62).getUri();
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.Wja3o2vx62);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.HISPj7KHQ7 == -1) {
            return String.valueOf(this.Wja3o2vx62);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.HISPj7KHQ7) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.HISPj7KHQ7) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.Wja3o2vx62).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.Wja3o2vx62).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.OooO00o);
                sb.append(" id=");
                sb.append(String.format("0x%08x", new Object[]{Integer.valueOf(Wja3o2vx62())}));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.BsUTWEAMAI);
                if (this.R7N8DF4OVS != 0) {
                    sb.append(" off=");
                    sb.append(this.R7N8DF4OVS);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.Wja3o2vx62);
                break;
        }
        if (this.cWbN6pumKk != null) {
            sb.append(" tint=");
            sb.append(this.cWbN6pumKk);
        }
        if (this.SJowARcXwM != OooO0O0) {
            sb.append(" mode=");
            sb.append(this.SJowARcXwM);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i) {
        this.eyd3OXAZgV = null;
        this.DxDJysLV5r = null;
        this.BsUTWEAMAI = 0;
        this.R7N8DF4OVS = 0;
        this.cWbN6pumKk = null;
        this.SJowARcXwM = OooO0O0;
        this.OyIbF7L6XB = null;
        this.HISPj7KHQ7 = i;
    }
}
