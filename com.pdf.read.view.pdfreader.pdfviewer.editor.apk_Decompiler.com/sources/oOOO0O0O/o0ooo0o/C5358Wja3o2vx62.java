package oOOO0O0O.o0Ooo0o;

import com.google.api.BackendRule$PathTranslation;
import com.google.api.ChangeType;
import com.google.api.FieldBehavior;
import com.google.api.LabelDescriptor$ValueType;
import com.google.api.LaunchStage;
import com.google.api.MetricDescriptor$MetricKind;
import com.google.api.MetricDescriptor$ValueType;
import com.google.api.Property$PropertyType;
import com.google.api.ResourceDescriptor$History;
import oOOO0O0O.o0o00oo0.C6142OoooO0;

/* renamed from: oOOO0O0O.o0Ooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5358Wja3o2vx62 implements C6142OoooO0 {
    public static final C5358Wja3o2vx62 BsUTWEAMAI = new C5358Wja3o2vx62(3);
    public static final C5358Wja3o2vx62 DxDJysLV5r = new C5358Wja3o2vx62(2);
    public static final C5358Wja3o2vx62 OooO00o = new C5358Wja3o2vx62(8);
    public static final C5358Wja3o2vx62 OyIbF7L6XB = new C5358Wja3o2vx62(7);
    public static final C5358Wja3o2vx62 R7N8DF4OVS = new C5358Wja3o2vx62(4);
    public static final C5358Wja3o2vx62 SJowARcXwM = new C5358Wja3o2vx62(6);
    public static final C5358Wja3o2vx62 Wja3o2vx62 = new C5358Wja3o2vx62(0);
    public static final C5358Wja3o2vx62 cWbN6pumKk = new C5358Wja3o2vx62(5);
    public static final C5358Wja3o2vx62 eyd3OXAZgV = new C5358Wja3o2vx62(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C5358Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean isInRange(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return BackendRule$PathTranslation.forNumber(i) != null;
            case 1:
                return ChangeType.forNumber(i) != null;
            case 2:
                return FieldBehavior.forNumber(i) != null;
            case 3:
                return LabelDescriptor$ValueType.forNumber(i) != null;
            case 4:
                return LaunchStage.forNumber(i) != null;
            case 5:
                return MetricDescriptor$MetricKind.forNumber(i) != null;
            case 6:
                return MetricDescriptor$ValueType.forNumber(i) != null;
            case 7:
                return Property$PropertyType.forNumber(i) != null;
            default:
                return ResourceDescriptor$History.forNumber(i) != null;
        }
    }
}
