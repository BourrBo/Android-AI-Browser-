package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w8 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ List l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ w8(List list, k82 k82Var, gs6 gs6Var, byte b) {
        this.k = b;
        this.l = list;
        this.n = k82Var;
        this.m = gs6Var;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:140:0x02da  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v9 java.lang.Object, still in use, count: 2, list:
          (r2v9 java.lang.Object) from 0x02cb: PHI (r2 I:??) = (r2v5 java.lang.Object), (r2v9 java.lang.Object) binds: [B:133:0x02ca, B:176:0x02cb] A[DONT_GENERATE, DONT_INLINE]
          (r2v9 java.lang.Object) from 0x02bd: CHECK_CAST (com.aibrowser.runtime.xc0) (r2v9 java.lang.Object)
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
    @Override // com.aibrowser.runtime.q82
    public final java.lang.Object F(java.lang.Object r27, java.lang.Object r28, java.lang.Object r29, java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.w8.F(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ w8(List list, Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = list;
        this.m = obj;
        this.n = obj2;
    }
}
