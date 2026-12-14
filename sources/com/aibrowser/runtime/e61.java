package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e61 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public final /* synthetic */ o61 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e61(o61 o61Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = o61Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        o61 o61Var = this.m;
        switch (b) {
            case 0:
                return new e61(o61Var, g11Var, (byte) 0);
            default:
                return new e61(o61Var, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((e61) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r10 == r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
    
        if (r10.f0(r0, r9) == r4) goto L42;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            byte r0 = r9.k
            r1 = -1
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            com.aibrowser.runtime.o61 r5 = r9.m
            r6 = 2
            r7 = 1
            switch(r0) {
                case 0: goto L55;
                default: goto Lf;
            }
        Lf:
            com.aibrowser.runtime.p61 r0 = r5.q
            byte r8 = r9.l
            if (r8 == 0) goto L27
            if (r8 == r7) goto L21
            if (r8 != r6) goto L1d
            com.aibrowser.runtime.et2.M(r10)
            goto L4b
        L1d:
            com.aibrowser.runtime.lw.r(r3)
            goto L54
        L21:
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.lang.Throwable -> L25
            goto L40
        L25:
            r9 = move-exception
            goto L4f
        L27:
            com.aibrowser.runtime.et2.M(r10)
            com.aibrowser.runtime.sy5 r10 = r0.b()
            boolean r10 = r10 instanceof com.aibrowser.runtime.gz1
            if (r10 == 0) goto L37
            com.aibrowser.runtime.sy5 r2 = r0.b()
            goto L54
        L37:
            r9.l = r7     // Catch: java.lang.Throwable -> L25
            java.lang.Object r10 = r5.f(r9)     // Catch: java.lang.Throwable -> L25
            if (r10 != r4) goto L40
            goto L49
        L40:
            r9.l = r6
            r10 = 0
            java.lang.Object r10 = r5.g(r10, r9)
            if (r10 != r4) goto L4b
        L49:
            r2 = r4
            goto L54
        L4b:
            r2 = r10
            com.aibrowser.runtime.sy5 r2 = (com.aibrowser.runtime.sy5) r2
            goto L54
        L4f:
            com.aibrowser.runtime.az4 r2 = new com.aibrowser.runtime.az4
            r2.<init>(r9, r1)
        L54:
            return r2
        L55:
            byte r0 = r9.l
            com.aibrowser.runtime.nm6 r8 = com.aibrowser.runtime.nm6.a
            if (r0 == 0) goto L6c
            if (r0 == r7) goto L68
            if (r0 != r6) goto L64
            com.aibrowser.runtime.et2.M(r10)
        L62:
            r2 = r8
            goto L9a
        L64:
            com.aibrowser.runtime.lw.r(r3)
            goto L9a
        L68:
            com.aibrowser.runtime.et2.M(r10)
            goto L82
        L6c:
            com.aibrowser.runtime.et2.M(r10)
            com.aibrowser.runtime.u51 r10 = r5.r
            r9.l = r7
            java.lang.Object r10 = r10.l
            com.aibrowser.runtime.du0 r10 = (com.aibrowser.runtime.du0) r10
            java.lang.Object r10 = r10.p(r9)
            if (r10 != r4) goto L7e
            goto L7f
        L7e:
            r10 = r8
        L7f:
            if (r10 != r4) goto L82
            goto L99
        L82:
            com.aibrowser.runtime.js5 r10 = r5.c()
            com.aibrowser.runtime.d45 r10 = r10.c
            com.aibrowser.runtime.e12 r10 = com.aibrowser.runtime.y75.p(r10, r1)
            com.aibrowser.runtime.mv r0 = new com.aibrowser.runtime.mv
            r0.<init>(r5, r7)
            r9.l = r6
            java.lang.Object r9 = r10.f0(r0, r9)
            if (r9 != r4) goto L62
        L99:
            r2 = r4
        L9a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.e61.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
