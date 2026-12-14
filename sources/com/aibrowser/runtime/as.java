package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class as extends x26 implements o82 {
    public long k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ qs n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ xu q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as(qs qsVar, boolean z, boolean z2, xu xuVar, g11 g11Var) {
        super(2, g11Var);
        this.n = qsVar;
        this.o = z;
        this.p = z2;
        this.q = xuVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        as asVar = new as(this.n, this.o, this.p, this.q, g11Var);
        asVar.m = obj;
        return asVar;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((as) create((List) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
    
        if (r5.r(r7, r13) == r6) goto L38;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.Object r0 = r13.m
            java.util.List r0 = (java.util.List) r0
            byte r1 = r13.l
            r2 = 2
            r3 = 1
            r4 = 0
            com.aibrowser.runtime.qs r5 = r13.n
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L27
            if (r1 == r3) goto L20
            if (r1 != r2) goto L1a
            long r0 = r13.k
            com.aibrowser.runtime.et2.M(r14)
            goto La6
        L1a:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r13)
            return r4
        L20:
            long r0 = r13.k
            com.aibrowser.runtime.et2.M(r14)
            goto L89
        L27:
            com.aibrowser.runtime.et2.M(r14)
            com.aibrowser.runtime.qr r14 = r5.l()
            if (r14 != 0) goto L35
            com.aibrowser.runtime.nr r13 = r5.v()
            return r13
        L35:
            com.aibrowser.runtime.bt r14 = r14.b
            com.aibrowser.runtime.bt r1 = com.aibrowser.runtime.bt.l
            r7 = 0
            if (r14 != r1) goto L42
            boolean r14 = r5.A
            if (r14 != 0) goto L42
            r14 = r3
            goto L43
        L42:
            r14 = r7
        L43:
            boolean r1 = r13.o
            if (r1 == 0) goto L4e
            boolean r1 = r13.p
            if (r1 == 0) goto L4c
            goto L4e
        L4c:
            r1 = r7
            goto L4f
        L4e:
            r1 = r3
        L4f:
            if (r14 == 0) goto Lb3
            if (r1 == 0) goto Lb3
            java.lang.Object r14 = r0.get(r7)
            char[] r14 = (char[]) r14
            java.lang.Object r1 = r0.get(r3)
            char[] r1 = (char[]) r1
            com.aibrowser.runtime.nr r14 = com.aibrowser.runtime.qs.w(r14, r1)
            if (r14 == 0) goto L66
            return r14
        L66:
            long r7 = r5.d()
            com.aibrowser.runtime.xy5 r14 = r5.h
            com.aibrowser.runtime.gv r1 = com.aibrowser.runtime.gv.a
            r14.j(r4, r1)
            r5.f()
            com.aibrowser.runtime.za1 r14 = r5.d
            com.aibrowser.runtime.yr r1 = new com.aibrowser.runtime.yr
            r1.<init>(r5, r0, r4, r3)
            r13.m = r4
            r13.k = r7
            r13.l = r3
            java.lang.Object r14 = com.aibrowser.runtime.qp2.o0(r14, r1, r13)
            if (r14 != r6) goto L88
            goto La5
        L88:
            r0 = r7
        L89:
            r9 = r14
            com.aibrowser.runtime.ts r9 = (com.aibrowser.runtime.ts) r9
            com.aibrowser.runtime.qr r7 = new com.aibrowser.runtime.qr
            com.aibrowser.runtime.bt r8 = com.aibrowser.runtime.bt.m
            com.aibrowser.runtime.xu r11 = r13.q
            r12 = 97
            boolean r10 = r13.o
            r7.<init>(r8, r9, r10, r11, r12)
            r13.m = r4
            r13.k = r0
            r13.l = r2
            java.lang.Object r13 = r5.r(r7, r13)
            if (r13 != r6) goto La6
        La5:
            return r6
        La6:
            r5.z = r3
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r0)
            r5.q(r13)
            com.aibrowser.runtime.nr r13 = com.aibrowser.runtime.nr.k
            return r13
        Lb3:
            com.aibrowser.runtime.nr r13 = com.aibrowser.runtime.nr.p
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.as.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
