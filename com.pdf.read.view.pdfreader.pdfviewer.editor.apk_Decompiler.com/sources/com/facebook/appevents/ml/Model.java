package com.facebook.appevents.ml;

import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Model {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int SEQ_LEN = 128;
    @NotNull
    private static final Map<String, String> mapping = HISPj7KHQ7.cWbN6pumKk(new Pair("embedding.weight", "embed.weight"), new Pair("dense1.weight", "fc1.weight"), new Pair("dense2.weight", "fc2.weight"), new Pair("dense3.weight", "fc3.weight"), new Pair("dense1.bias", "fc1.bias"), new Pair("dense2.bias", "fc2.bias"), new Pair("dense3.bias", "fc3.bias"));
    @NotNull
    private final MTensor convs0Bias;
    @NotNull
    private final MTensor convs0Weight;
    @NotNull
    private final MTensor convs1Bias;
    @NotNull
    private final MTensor convs1Weight;
    @NotNull
    private final MTensor convs2Bias;
    @NotNull
    private final MTensor convs2Weight;
    @NotNull
    private final MTensor embedding;
    @NotNull
    private final MTensor fc1Bias;
    @NotNull
    private final MTensor fc1Weight;
    @NotNull
    private final MTensor fc2Bias;
    @NotNull
    private final MTensor fc2Weight;
    @NotNull
    private final Map<String, MTensor> finalWeights;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @Nullable
        public final Model build(@NotNull File file) {
            HashMap hashMap;
            C8255OooO0o0.OooOOO0(file, "file");
            Map<String, MTensor> parseModelWeights = Utils.parseModelWeights(file);
            if (parseModelWeights != null) {
                hashMap = new HashMap();
                Map access$getMapping$cp = Model.access$getMapping$cp();
                Iterator<Map.Entry<String, MTensor>> it2 = parseModelWeights.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry next = it2.next();
                    String str = (String) next.getKey();
                    if (access$getMapping$cp.containsKey(next.getKey()) && (str = (String) access$getMapping$cp.get(next.getKey())) == null) {
                        break;
                    }
                    hashMap.put(str, next.getValue());
                }
            }
            hashMap = null;
            if (hashMap == null) {
                return null;
            }
            try {
                return new Model(hashMap, (C8263OyIbF7L6XB) null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public Model(Map map, C8263OyIbF7L6XB oyIbF7L6XB) {
        Object obj = map.get("embed.weight");
        if (obj != null) {
            this.embedding = (MTensor) obj;
            Object obj2 = map.get("convs.0.weight");
            if (obj2 != null) {
                this.convs0Weight = Operator.transpose3D((MTensor) obj2);
                Object obj3 = map.get("convs.1.weight");
                if (obj3 != null) {
                    this.convs1Weight = Operator.transpose3D((MTensor) obj3);
                    Object obj4 = map.get("convs.2.weight");
                    if (obj4 != null) {
                        this.convs2Weight = Operator.transpose3D((MTensor) obj4);
                        Object obj5 = map.get("convs.0.bias");
                        if (obj5 != null) {
                            this.convs0Bias = (MTensor) obj5;
                            Object obj6 = map.get("convs.1.bias");
                            if (obj6 != null) {
                                this.convs1Bias = (MTensor) obj6;
                                Object obj7 = map.get("convs.2.bias");
                                if (obj7 != null) {
                                    this.convs2Bias = (MTensor) obj7;
                                    Object obj8 = map.get("fc1.weight");
                                    if (obj8 != null) {
                                        this.fc1Weight = Operator.transpose2D((MTensor) obj8);
                                        Object obj9 = map.get("fc2.weight");
                                        if (obj9 != null) {
                                            this.fc2Weight = Operator.transpose2D((MTensor) obj9);
                                            Object obj10 = map.get("fc1.bias");
                                            if (obj10 != null) {
                                                this.fc1Bias = (MTensor) obj10;
                                                Object obj11 = map.get("fc2.bias");
                                                if (obj11 != null) {
                                                    this.fc2Bias = (MTensor) obj11;
                                                    this.finalWeights = new HashMap();
                                                    for (String str : C8179OooO0oO.o00000O0(new String[]{ModelManager.Task.MTML_INTEGRITY_DETECT.toKey(), ModelManager.Task.MTML_APP_EVENT_PREDICTION.toKey()})) {
                                                        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, ".weight");
                                                        String OyIbF7L6XB2 = C2371HISPj7KHQ7.OyIbF7L6XB(str, ".bias");
                                                        MTensor mTensor = (MTensor) map.get(OyIbF7L6XB);
                                                        MTensor mTensor2 = (MTensor) map.get(OyIbF7L6XB2);
                                                        if (mTensor != null) {
                                                            this.finalWeights.put(OyIbF7L6XB, Operator.transpose2D(mTensor));
                                                        }
                                                        if (mTensor2 != null) {
                                                            this.finalWeights.put(OyIbF7L6XB2, mTensor2);
                                                        }
                                                    }
                                                    return;
                                                }
                                                throw new IllegalStateException("Required value was null.".toString());
                                            }
                                            throw new IllegalStateException("Required value was null.".toString());
                                        }
                                        throw new IllegalStateException("Required value was null.".toString());
                                    }
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final /* synthetic */ Map access$getMapping$cp() {
        Class<Model> cls = Model.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return mapping;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public final MTensor predictOnMTML(@NotNull MTensor mTensor, @NotNull String[] strArr, @NotNull String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(mTensor, "dense");
            C8255OooO0o0.OooOOO0(strArr, "texts");
            C8255OooO0o0.OooOOO0(str, "task");
            MTensor conv1D = Operator.conv1D(Operator.embedding(strArr, 128, this.embedding), this.convs0Weight);
            Operator.addmv(conv1D, this.convs0Bias);
            Operator.relu(conv1D);
            MTensor conv1D2 = Operator.conv1D(conv1D, this.convs1Weight);
            Operator.addmv(conv1D2, this.convs1Bias);
            Operator.relu(conv1D2);
            MTensor maxPool1D = Operator.maxPool1D(conv1D2, 2);
            MTensor conv1D3 = Operator.conv1D(maxPool1D, this.convs2Weight);
            Operator.addmv(conv1D3, this.convs2Bias);
            Operator.relu(conv1D3);
            MTensor maxPool1D2 = Operator.maxPool1D(conv1D, conv1D.getShape(1));
            MTensor maxPool1D3 = Operator.maxPool1D(maxPool1D, maxPool1D.getShape(1));
            MTensor maxPool1D4 = Operator.maxPool1D(conv1D3, conv1D3.getShape(1));
            Operator.flatten(maxPool1D2, 1);
            Operator.flatten(maxPool1D3, 1);
            Operator.flatten(maxPool1D4, 1);
            MTensor dense = Operator.dense(Operator.concatenate(new MTensor[]{maxPool1D2, maxPool1D3, maxPool1D4, mTensor}), this.fc1Weight, this.fc1Bias);
            Operator.relu(dense);
            MTensor dense2 = Operator.dense(dense, this.fc2Weight, this.fc2Bias);
            Operator.relu(dense2);
            MTensor mTensor2 = this.finalWeights.get(str.concat(".weight"));
            MTensor mTensor3 = this.finalWeights.get(str.concat(".bias"));
            if (mTensor2 != null) {
                if (mTensor3 != null) {
                    MTensor dense3 = Operator.dense(dense2, mTensor2, mTensor3);
                    Operator.softmax(dense3);
                    return dense3;
                }
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
