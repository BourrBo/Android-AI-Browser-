package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ny3 extends x26 implements o82 {
    public m15 k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ m15 n;
    public final /* synthetic */ qy3 o;
    public final /* synthetic */ m15 p;
    public final /* synthetic */ ty3 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny3(m15 m15Var, qy3 qy3Var, m15 m15Var2, ty3 ty3Var, g11 g11Var) {
        super(2, g11Var);
        this.n = m15Var;
        this.o = qy3Var;
        this.p = m15Var2;
        this.q = ty3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        ny3 ny3Var = new ny3(this.n, this.o, this.p, this.q, g11Var);
        ny3Var.m = obj;
        return ny3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ny3) create((uy3) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0096, code lost:
    
        if (r0 == r13) goto L27;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
        /*
            r14 = this;
            java.lang.Object r0 = r14.m
            r4 = r0
            com.aibrowser.runtime.uy3 r4 = (com.aibrowser.runtime.uy3) r4
            byte r0 = r14.l
            com.aibrowser.runtime.j51 r6 = com.aibrowser.runtime.j51.n
            java.lang.String r7 = "Content-Type"
            r8 = 2
            r1 = 1
            r9 = 0
            com.aibrowser.runtime.m15 r10 = r14.p
            com.aibrowser.runtime.m15 r11 = r14.n
            com.aibrowser.runtime.qy3 r12 = r14.o
            com.aibrowser.runtime.e31 r13 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L30
            if (r0 == r1) goto L28
            if (r0 != r8) goto L22
            com.aibrowser.runtime.et2.M(r15)
            r0 = r15
            goto L99
        L22:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r0)
            return r9
        L28:
            com.aibrowser.runtime.m15 r0 = r14.k
            com.aibrowser.runtime.et2.M(r15)
            r1 = r0
            r0 = r15
            goto L4f
        L30:
            com.aibrowser.runtime.et2.M(r15)
            java.lang.Object r0 = r11.k
            com.aibrowser.runtime.uz4 r0 = (com.aibrowser.runtime.uz4) r0
            java.lang.Object r2 = r10.k
            com.aibrowser.runtime.uy3 r2 = (com.aibrowser.runtime.uy3) r2
            r14.m = r4
            r14.k = r11
            r14.l = r1
            r1 = r0
            com.aibrowser.runtime.qy3 r0 = r14.o
            com.aibrowser.runtime.ty3 r3 = r14.q
            r5 = r14
            java.lang.Object r0 = r0.j(r1, r2, r3, r4, r5)
            if (r0 != r13) goto L4e
            goto L98
        L4e:
            r1 = r11
        L4f:
            r1.k = r0
            r12.getClass()
            com.aibrowser.runtime.qy3.f(r4)
            java.lang.Object r0 = r11.k
            if (r0 == 0) goto L88
            com.aibrowser.runtime.uz4 r0 = (com.aibrowser.runtime.uz4) r0
            com.aibrowser.runtime.uy3 r0 = r12.i(r0)
            r10.k = r0
            com.aibrowser.runtime.rw5 r0 = new com.aibrowser.runtime.rw5
            java.lang.Object r1 = r11.k
            r1.getClass()
            com.aibrowser.runtime.uz4 r1 = (com.aibrowser.runtime.uz4) r1
            com.aibrowser.runtime.jy1 r1 = r12.g(r1)
            java.lang.String r2 = r12.a
            java.lang.Object r3 = r10.k
            com.aibrowser.runtime.uy3 r3 = (com.aibrowser.runtime.uy3) r3
            if (r3 == 0) goto L80
            com.aibrowser.runtime.sy3 r3 = r3.d
            if (r3 == 0) goto L80
            java.lang.String r9 = r3.a(r7)
        L80:
            java.lang.String r2 = com.aibrowser.runtime.qy3.d(r2, r9)
            r0.<init>(r1, r2, r6)
            return r0
        L88:
            com.aibrowser.runtime.vw5 r0 = r4.e
            if (r0 == 0) goto Lbf
            r14.m = r4
            r14.k = r9
            r14.l = r8
            java.lang.Object r0 = com.aibrowser.runtime.ma8.a(r0, r14)
            if (r0 != r13) goto L99
        L98:
            return r13
        L99:
            com.aibrowser.runtime.id0 r0 = (com.aibrowser.runtime.id0) r0
            long r1 = r0.l
            r10 = 0
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 <= 0) goto Lbe
            com.aibrowser.runtime.rw5 r1 = new com.aibrowser.runtime.rw5
            com.aibrowser.runtime.ty1 r2 = r12.c()
            com.aibrowser.runtime.sw5 r3 = new com.aibrowser.runtime.sw5
            r3.<init>(r0, r2, r9)
            java.lang.String r0 = r12.a
            com.aibrowser.runtime.sy3 r2 = r4.d
            java.lang.String r2 = r2.a(r7)
            java.lang.String r0 = com.aibrowser.runtime.qy3.d(r0, r2)
            r1.<init>(r3, r0, r6)
            return r1
        Lbe:
            return r9
        Lbf:
            java.lang.String r0 = "body == null"
            com.aibrowser.runtime.lw.r(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ny3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
