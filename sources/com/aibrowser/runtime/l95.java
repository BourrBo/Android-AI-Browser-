package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l95 extends x26 implements q82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;
    public /* synthetic */ Object m;
    public /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l95(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                l95 l95Var = new l95(4, (g11) obj4, (byte) 0);
                l95Var.l = (List) obj;
                l95Var.m = (List) obj2;
                l95Var.n = (List) obj3;
                return l95Var.invokeSuspend(nm6Var);
            default:
                l95 l95Var2 = new l95(4, (g11) obj4, (byte) 1);
                l95Var2.l = (String) obj;
                l95Var2.m = (kg5) obj2;
                l95Var2.n = (String) obj3;
                return l95Var2.invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9 A[LOOP:3: B:31:0x00d3->B:33:0x00d9, LOOP_END] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v10 java.lang.Object, still in use, count: 2, list:
          (r5v10 java.lang.Object) from 0x00af: PHI (r5 I:??) = (r5v6 java.lang.Object), (r5v10 java.lang.Object) binds: [B:20:0x00ae, B:39:0x00af] A[DONT_GENERATE, DONT_INLINE]
          (r5v10 java.lang.Object) from 0x00a7: CHECK_CAST (com.aibrowser.runtime.f46) (r5v10 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.l95.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
