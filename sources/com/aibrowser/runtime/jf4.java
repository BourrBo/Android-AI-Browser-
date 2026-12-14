package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jf4 extends x26 implements p82 {
    public Object k;
    public Object l;
    public m15 m;
    public byte n;
    public /* synthetic */ ff4 o;
    public /* synthetic */ Object p;
    public final /* synthetic */ mf4 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf4(mf4 mf4Var, g11 g11Var) {
        super(3, g11Var);
        this.q = mf4Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        jf4 jf4Var = new jf4(this.q, (g11) obj3);
        jf4Var.o = (ff4) obj;
        jf4Var.p = (gf4) obj2;
        return jf4Var.invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    /* JADX WARN: Code duplicated, block: B:39:0x011d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0121  */
    /* JADX WARN: Code duplicated, block: B:42:0x0124  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0193 A[LOOP:2: B:64:0x018d->B:66:0x0193, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0265 A[LOOP:0: B:91:0x025f->B:93:0x0265, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0293  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v21 java.lang.Object, still in use, count: 2, list:
          (r12v21 java.lang.Object) from 0x0170: PHI (r12 I:??) = (r12v18 java.lang.Object), (r12v21 java.lang.Object) binds: [B:60:0x016f, B:114:0x0170] A[DONT_GENERATE, DONT_INLINE]
          (r12v21 java.lang.Object) from 0x0164: CHECK_CAST (com.aibrowser.runtime.zg4) (r12v21 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.jf4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
