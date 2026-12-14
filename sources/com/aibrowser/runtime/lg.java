package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lg implements f12 {
    public final /* synthetic */ byte k;
    public final Object l;

    public lg(dn5 dn5Var) {
        this.k = (byte) 6;
        dn5Var.getClass();
        this.l = dn5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r6.o(r7, r1) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(com.aibrowser.runtime.jk2 r7, com.aibrowser.runtime.g11 r8) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.l
            com.aibrowser.runtime.rr r0 = (com.aibrowser.runtime.rr) r0
            boolean r1 = r8 instanceof com.aibrowser.runtime.kj0
            if (r1 == 0) goto L17
            r1 = r8
            com.aibrowser.runtime.kj0 r1 = (com.aibrowser.runtime.kj0) r1
            int r2 = r1.n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.n = r2
            goto L1c
        L17:
            com.aibrowser.runtime.kj0 r1 = new com.aibrowser.runtime.kj0
            r1.<init>(r6, r8)
        L1c:
            java.lang.Object r6 = r1.l
            int r8 = r1.n
            r2 = 0
            r3 = 2
            r4 = 1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r8 == 0) goto L3b
            if (r8 == r4) goto L35
            if (r8 != r3) goto L2f
            com.aibrowser.runtime.et2.M(r6)
            goto L5c
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r2
        L35:
            com.aibrowser.runtime.jk2 r7 = r1.k
            com.aibrowser.runtime.et2.M(r6)
            goto L4d
        L3b:
            com.aibrowser.runtime.et2.M(r6)
            java.lang.Object r6 = r0.m
            com.aibrowser.runtime.lq5 r6 = (com.aibrowser.runtime.lq5) r6
            r1.k = r7
            r1.n = r4
            java.lang.Object r6 = r6.d(r7, r1)
            if (r6 != r5) goto L4d
            goto L5b
        L4d:
            java.lang.Object r6 = r0.l
            com.aibrowser.runtime.yf r6 = (com.aibrowser.runtime.yf) r6
            r1.k = r2
            r1.n = r3
            java.lang.Object r6 = r6.o(r7, r1)
            if (r6 != r5) goto L5c
        L5b:
            return r5
        L5c:
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.lg.a(com.aibrowser.runtime.jk2, com.aibrowser.runtime.g11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(ef4 ef4Var, g11 g11Var) {
        xf4 xf4Var;
        if (g11Var instanceof xf4) {
            xf4Var = (xf4) g11Var;
            int i = xf4Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                xf4Var.m = i - Integer.MIN_VALUE;
            } else {
                xf4Var = new xf4(this, g11Var);
            }
        } else {
            xf4Var = new xf4(this, g11Var);
        }
        Object obj = xf4Var.k;
        int i2 = xf4Var.m;
        try {
            if (i2 == 0) {
                et2.M(obj);
                yr5 yr5Var = (yr5) this.l;
                xf4Var.m = 1;
                Object objI = yr5Var.l.i(xf4Var, ef4Var);
                e31 e31Var = e31.k;
                if (objI == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
        } catch (qr0 unused) {
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0208  */
    /* JADX WARN: Code duplicated, block: B:105:0x022b  */
    /* JADX WARN: Code duplicated, block: B:106:0x022e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0235  */
    /* JADX WARN: Code duplicated, block: B:111:0x0239  */
    /* JADX WARN: Code duplicated, block: B:112:0x023b  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0198  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f2  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v11 java.lang.Object, still in use, count: 2, list:
          (r4v11 java.lang.Object) from 0x0194: PHI (r4 I:??) = (r4v3 java.lang.Object), (r4v11 java.lang.Object) binds: [B:86:0x0193, B:164:0x0194] A[DONT_GENERATE, DONT_INLINE]
          (r4v11 java.lang.Object) from 0x0188: CHECK_CAST (com.aibrowser.runtime.wc0) (r4v11 java.lang.Object)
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
    @Override // com.aibrowser.runtime.f12
    public final java.lang.Object d(java.lang.Object r26, com.aibrowser.runtime.g11 r27) {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.lg.d(java.lang.Object, com.aibrowser.runtime.g11):java.lang.Object");
    }

    public /* synthetic */ lg(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
