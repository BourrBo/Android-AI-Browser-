package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q96 extends x26 implements k82 {
    public byte k;
    public final /* synthetic */ y96 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q96(y96 y96Var, g11 g11Var) {
        super(1, g11Var);
        this.l = y96Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((q96) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new q96(this.l, g11Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r8 == r5) goto L22;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.k
            com.aibrowser.runtime.nm6 r1 = com.aibrowser.runtime.nm6.a
            r2 = 2
            r3 = 1
            com.aibrowser.runtime.y96 r4 = r8.l
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L1f
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L14
            com.aibrowser.runtime.et2.M(r9)
            goto L4c
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            r8 = 0
            return r8
        L1b:
            com.aibrowser.runtime.et2.M(r9)
            goto L2b
        L1f:
            com.aibrowser.runtime.et2.M(r9)
            r8.k = r3
            java.lang.Object r9 = r4.t(r8)
            if (r9 != r5) goto L2b
            goto L4b
        L2b:
            com.aibrowser.runtime.gh4 r9 = r4.f()
            if (r9 == 0) goto L4c
            java.lang.Object r0 = r9.k
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r9 = r9.l
            com.aibrowser.runtime.zb6 r9 = (com.aibrowser.runtime.zb6) r9
            long r6 = r9.a
            com.aibrowser.runtime.fo4 r9 = r4.j
            if (r9 == 0) goto L4c
            r8.k = r2
            java.lang.Object r8 = r9.d(r0, r6, r8)
            if (r8 != r5) goto L48
            goto L49
        L48:
            r8 = r1
        L49:
            if (r8 != r5) goto L4c
        L4b:
            return r5
        L4c:
            r4.B = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.q96.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
