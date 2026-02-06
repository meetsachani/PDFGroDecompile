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
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

/* renamed from: oOOO0O0O.o0Ooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5357HISPj7KHQ7 implements C6143OoooO00 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C5357HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final C6132Oooo findValueByNumber(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return BackendRule$PathTranslation.forNumber(i);
            case 1:
                return ChangeType.forNumber(i);
            case 2:
                return FieldBehavior.forNumber(i);
            case 3:
                return LabelDescriptor$ValueType.forNumber(i);
            case 4:
                return LaunchStage.forNumber(i);
            case 5:
                return MetricDescriptor$MetricKind.forNumber(i);
            case 6:
                return MetricDescriptor$ValueType.forNumber(i);
            case 7:
                return Property$PropertyType.forNumber(i);
            default:
                return ResourceDescriptor$History.forNumber(i);
        }
    }
}
