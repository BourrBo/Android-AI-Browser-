package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fi5 extends j92 implements k82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi5(Object obj) {
        super(1, obj, s66.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0);
        this.r = (byte) 20;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0350  */
    /* JADX WARN: Code duplicated, block: B:105:0x037b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0394  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:121:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:125:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:161:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x03df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0324  */
    /* JADX WARN: Code duplicated, block: B:97:0x0333  */
    /* JADX WARN: Code duplicated, block: B:98:0x033f  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v5 java.lang.Object, still in use, count: 2, list:
          (r5v5 java.lang.Object) from 0x031e: PHI (r5 I:??) = (r5v2 java.lang.Object), (r5v5 java.lang.Object) binds: [B:91:0x031d, B:159:0x031e] A[DONT_GENERATE, DONT_INLINE]
          (r5v5 java.lang.Object) from 0x0312: CHECK_CAST (com.aibrowser.runtime.zb5) (r5v5 java.lang.Object)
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
    @Override // com.aibrowser.runtime.k82
    public final java.lang.Object A(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 1226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fi5.A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fi5(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }
}
