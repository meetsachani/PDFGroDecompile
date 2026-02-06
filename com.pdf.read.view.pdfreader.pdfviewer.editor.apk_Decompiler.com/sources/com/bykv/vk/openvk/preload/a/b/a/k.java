package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.h;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;

public final class k<T> extends r<T> {
    private final o<T> a;

    /* renamed from: b  reason: collision with root package name */
    private final h<T> f3995b;
    private d c;
    private final com.bykv.vk.openvk.preload.a.c.a<T> d;
    private final s e;
    private r<T> f;

    public final class a {
        private a(byte b2) {
        }

        public /* synthetic */ a() {
            this((byte) 0);
        }
    }

    public k(o<T> oVar, h<T> hVar, d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar, s sVar) {
        new a
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0005: CONSTRUCTOR  (r0v0 ? I:com.bykv.vk.openvk.preload.a.b.a.k$a) =  call: com.bykv.vk.openvk.preload.a.b.a.k.a.<init>():void type: CONSTRUCTOR in method: com.bykv.vk.openvk.preload.a.b.a.k.<init>(com.bykv.vk.openvk.preload.a.o, com.bykv.vk.openvk.preload.a.h, com.bykv.vk.openvk.preload.a.d, com.bykv.vk.openvk.preload.a.c.a, com.bykv.vk.openvk.preload.a.s):void, dex: classes2.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
            	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
            	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.util.ArrayList.forEach(ArrayList.java:1259)
            	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
            	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
            	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
            	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
            	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
            	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v0 ?
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
            	... 29 more
            */
        /*
            this = this;
            r1.<init>()
            com.bykv.vk.openvk.preload.a.b.a.k$a r0 = new com.bykv.vk.openvk.preload.a.b.a.k$a
            r0.<init>()
            r1.a = r2
            r1.f3995b = r3
            r1.c = r4
            r1.d = r5
            r1.e = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.k.<init>(com.bykv.vk.openvk.preload.a.o, com.bykv.vk.openvk.preload.a.h, com.bykv.vk.openvk.preload.a.d, com.bykv.vk.openvk.preload.a.c.a, com.bykv.vk.openvk.preload.a.s):void");
    }

    private r<T> b() {
        r<T> rVar = this.f;
        if (rVar != null) {
            return rVar;
        }
        r<T> a2 = this.c.a(this.e, this.d);
        this.f = a2;
        return a2;
    }

    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        if (this.f3995b == null) {
            return b().a(aVar);
        }
        if (com.bykv.vk.openvk.preload.geckox.h.a.a(aVar) instanceof com.bykv.vk.openvk.preload.a.k) {
            return null;
        }
        h<T> hVar = this.f3995b;
        this.d.b();
        return hVar.a();
    }

    public final void a(c cVar, T t) throws IOException {
        o<T> oVar = this.a;
        if (oVar == null) {
            b().a(cVar, t);
        } else if (t == null) {
            cVar.h();
        } else {
            this.d.b();
            com.bykv.vk.openvk.preload.geckox.h.a.a(oVar.a(), cVar);
        }
    }
}
