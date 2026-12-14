package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n61 extends x26 implements o82 {
    public k15 k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ k15 n;
    public final /* synthetic */ o61 o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n61(k15 k15Var, o61 o61Var, Object obj, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.n = k15Var;
        this.o = o61Var;
        this.p = obj;
        this.q = z;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        n61 n61Var = new n61(this.n, this.o, this.p, this.q, g11Var);
        n61Var.m = obj;
        return n61Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((n61) create((xy1) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r10 == r8) goto L21;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.io.IOException {
        /*
            r9 = this;
            byte r0 = r9.l
            com.aibrowser.runtime.nm6 r1 = com.aibrowser.runtime.nm6.a
            java.lang.Object r2 = r9.p
            com.aibrowser.runtime.o61 r3 = r9.o
            com.aibrowser.runtime.k15 r4 = r9.n
            r5 = 2
            r6 = 1
            r7 = 0
            com.aibrowser.runtime.e31 r8 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L29
            if (r0 == r6) goto L1f
            if (r0 != r5) goto L19
            com.aibrowser.runtime.et2.M(r10)
            goto L78
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            return r7
        L1f:
            com.aibrowser.runtime.k15 r0 = r9.k
            java.lang.Object r6 = r9.m
            com.aibrowser.runtime.xy1 r6 = (com.aibrowser.runtime.xy1) r6
            com.aibrowser.runtime.et2.M(r10)
            goto L50
        L29:
            com.aibrowser.runtime.et2.M(r10)
            java.lang.Object r10 = r9.m
            com.aibrowser.runtime.xy1 r10 = (com.aibrowser.runtime.xy1) r10
            com.aibrowser.runtime.js5 r0 = r3.c()
            r9.m = r10
            r9.k = r4
            r9.l = r6
            com.aibrowser.runtime.d45 r0 = r0.b
            java.lang.Object r0 = r0.l
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r0 = r0.incrementAndGet()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r0)
            if (r6 != r8) goto L4c
            goto L77
        L4c:
            r0 = r6
            r6 = r10
            r10 = r0
            r0 = r4
        L50:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r0.k = r10
            r9.m = r7
            r9.k = r7
            r9.l = r5
            java.util.concurrent.atomic.AtomicBoolean r10 = r6.b
            boolean r10 = r10.get()
            if (r10 != 0) goto L91
            java.io.File r10 = r6.a
            com.aibrowser.runtime.wy1 r0 = new com.aibrowser.runtime.wy1
            r0.<init>(r6, r2, r7)
            java.lang.Object r10 = com.aibrowser.runtime.b91.M(r10, r0, r9)
            if (r10 != r8) goto L74
            goto L75
        L74:
            r10 = r1
        L75:
            if (r10 != r8) goto L78
        L77:
            return r8
        L78:
            boolean r9 = r9.q
            if (r9 == 0) goto L90
            com.aibrowser.runtime.p61 r9 = r3.q
            com.aibrowser.runtime.e51 r10 = new com.aibrowser.runtime.e51
            if (r2 == 0) goto L87
            int r0 = r2.hashCode()
            goto L88
        L87:
            r0 = 0
        L88:
            int r3 = r4.k
            r10.<init>(r0, r3, r2)
            r9.c(r10)
        L90:
            return r1
        L91:
            java.lang.String r9 = "This scope has already been closed."
            com.aibrowser.runtime.lw.r(r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.n61.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
