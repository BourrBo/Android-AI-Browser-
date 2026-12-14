package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends x26 implements o82 {
    public bt4 k;
    public byte l;
    public final /* synthetic */ bt2 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ gt3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(bt2 bt2Var, long j, gt3 gt3Var, g11 g11Var) {
        super(2, g11Var);
        this.m = bt2Var;
        this.n = j;
        this.o = gt3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new z(this.m, this.n, this.o, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r2.a(r0, r9) == r6) goto L20;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.l
            r1 = 0
            com.aibrowser.runtime.gt3 r2 = r9.o
            r3 = 3
            r4 = 2
            r5 = 1
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L26
            if (r0 == r5) goto L22
            if (r0 == r4) goto L1c
            if (r0 != r3) goto L16
            com.aibrowser.runtime.et2.M(r10)
            goto L56
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            return r1
        L1c:
            com.aibrowser.runtime.bt4 r0 = r9.k
            com.aibrowser.runtime.et2.M(r10)
            goto L4b
        L22:
            com.aibrowser.runtime.et2.M(r10)
            goto L34
        L26:
            com.aibrowser.runtime.et2.M(r10)
            r9.l = r5
            com.aibrowser.runtime.bt2 r10 = r9.m
            java.lang.Object r10 = r10.m(r9)
            if (r10 != r6) goto L34
            goto L55
        L34:
            com.aibrowser.runtime.at4 r10 = new com.aibrowser.runtime.at4
            long r7 = r9.n
            r10.<init>(r7)
            com.aibrowser.runtime.bt4 r0 = new com.aibrowser.runtime.bt4
            r0.<init>(r10)
            r9.k = r0
            r9.l = r4
            java.lang.Object r10 = r2.a(r10, r9)
            if (r10 != r6) goto L4b
            goto L55
        L4b:
            r9.k = r1
            r9.l = r3
            java.lang.Object r9 = r2.a(r0, r9)
            if (r9 != r6) goto L56
        L55:
            return r6
        L56:
            com.aibrowser.runtime.nm6 r9 = com.aibrowser.runtime.nm6.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
