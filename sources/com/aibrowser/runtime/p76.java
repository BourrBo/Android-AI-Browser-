package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p76 extends x26 implements k82 {
    public byte k;
    public final /* synthetic */ r76 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p76(r76 r76Var, g11 g11Var) {
        super(1, g11Var);
        this.l = r76Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((p76) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new p76(this.l, g11Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r8 == r5) goto L20;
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
            com.aibrowser.runtime.r76 r4 = r8.l
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L1f
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L14
            com.aibrowser.runtime.et2.M(r9)
            goto L51
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            r8 = 0
            return r8
        L1b:
            com.aibrowser.runtime.et2.M(r9)
            goto L2c
        L1f:
            com.aibrowser.runtime.et2.M(r9)
            com.aibrowser.runtime.ra6 r9 = r4.E
            r8.k = r3
            r9.B()
            if (r1 != r5) goto L2c
            goto L50
        L2c:
            com.aibrowser.runtime.fo4 r9 = r4.K
            if (r9 == 0) goto L51
            com.aibrowser.runtime.ra6 r0 = r4.E
            com.aibrowser.runtime.bg6 r0 = r0.a
            com.aibrowser.runtime.l76 r0 = r0.d()
            java.lang.CharSequence r0 = r0.m
            com.aibrowser.runtime.ra6 r3 = r4.E
            com.aibrowser.runtime.bg6 r3 = r3.a
            com.aibrowser.runtime.l76 r3 = r3.d()
            long r6 = r3.n
            r8.k = r2
            java.lang.Object r8 = r9.d(r0, r6, r8)
            if (r8 != r5) goto L4d
            goto L4e
        L4d:
            r8 = r1
        L4e:
            if (r8 != r5) goto L51
        L50:
            return r5
        L51:
            com.aibrowser.runtime.ra6 r8 = r4.E
            com.aibrowser.runtime.hi4 r8 = r8.u
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            r8.setValue(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.p76.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
