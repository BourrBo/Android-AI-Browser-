package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b36 extends x26 implements o82 {
    public byte k;
    public final /* synthetic */ long l;
    public final /* synthetic */ d36 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b36(long j, d36 d36Var, g11 g11Var) {
        super(2, g11Var);
        this.l = j;
        this.m = d36Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new b36(this.l, this.m, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((b36) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (com.aibrowser.runtime.he.x(8, r10) == r7) goto L15;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws com.aibrowser.runtime.ni1 {
        /*
            r10 = this;
            byte r0 = r10.k
            r1 = 8
            long r3 = r10.l
            r5 = 2
            r6 = 1
            com.aibrowser.runtime.e31 r7 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L1f
            if (r0 == r6) goto L1b
            if (r0 != r5) goto L14
            com.aibrowser.runtime.et2.M(r11)
            goto L36
        L14:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r10)
            r10 = 0
            return r10
        L1b:
            com.aibrowser.runtime.et2.M(r11)
            goto L2d
        L1f:
            com.aibrowser.runtime.et2.M(r11)
            long r8 = r3 - r1
            r10.k = r6
            java.lang.Object r11 = com.aibrowser.runtime.he.x(r8, r10)
            if (r11 != r7) goto L2d
            goto L35
        L2d:
            r10.k = r5
            java.lang.Object r11 = com.aibrowser.runtime.he.x(r1, r10)
            if (r11 != r7) goto L36
        L35:
            return r7
        L36:
            com.aibrowser.runtime.d36 r10 = r10.m
            com.aibrowser.runtime.jl0 r10 = r10.m
            if (r10 == 0) goto L49
            com.aibrowser.runtime.vo4 r11 = new com.aibrowser.runtime.vo4
            r11.<init>(r3)
            com.aibrowser.runtime.a65 r0 = new com.aibrowser.runtime.a65
            r0.<init>(r11)
            r10.resumeWith(r0)
        L49:
            com.aibrowser.runtime.nm6 r10 = com.aibrowser.runtime.nm6.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.b36.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
