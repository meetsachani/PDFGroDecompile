package oOOO0O0O.o0o00O0;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.google.firebase.encoders.proto.ProtobufEncoder;

/* renamed from: oOOO0O0O.o0o00O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4769HISPj7KHQ7 implements ObjectEncoder {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4769HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void encode(Object obj, Object obj2) {
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        switch (this.HISPj7KHQ7) {
            case 0:
                JsonDataEncoderBuilder.lambda$static$0(obj, objectEncoderContext);
                return;
            default:
                ProtobufEncoder.Builder.lambda$static$0(obj, objectEncoderContext);
                return;
        }
    }
}
