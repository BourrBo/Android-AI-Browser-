package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c75 extends z55 implements o82 {
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ k82 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c75(g11 g11Var, k82 k82Var) {
        super(2, g11Var);
        this.n = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        c75 c75Var = new c75(g11Var, this.n);
        c75Var.m = obj;
        return c75Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((c75) create((d36) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (r8 == r4) goto L15;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.l
            r1 = 2
            r2 = 0
            r3 = 1
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L1f
            if (r0 == r3) goto L17
            if (r0 != r1) goto L11
            com.aibrowser.runtime.et2.M(r8)
            goto L50
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            return r2
        L17:
            java.lang.Object r0 = r7.m
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r8)
            goto L32
        L1f:
            com.aibrowser.runtime.et2.M(r8)
            java.lang.Object r8 = r7.m
            r0 = r8
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            r7.m = r0
            r7.l = r3
            java.lang.Object r8 = com.aibrowser.runtime.nn7.c(r0, r7)
            if (r8 != r4) goto L32
            goto L4f
        L32:
            com.aibrowser.runtime.ap4 r8 = (com.aibrowser.runtime.ap4) r8
            r8.a()
            long r5 = r8.c
            com.aibrowser.runtime.c34 r8 = new com.aibrowser.runtime.c34
            r8.<init>(r5)
            com.aibrowser.runtime.k82 r3 = r7.n
            r3.A(r8)
            r7.m = r2
            r7.l = r1
            com.aibrowser.runtime.uo4 r8 = com.aibrowser.runtime.uo4.l
            java.lang.Object r8 = com.aibrowser.runtime.f56.j(r0, r8, r7)
            if (r8 != r4) goto L50
        L4f:
            return r4
        L50:
            com.aibrowser.runtime.ap4 r8 = (com.aibrowser.runtime.ap4) r8
            if (r8 == 0) goto L57
            r8.a()
        L57:
            com.aibrowser.runtime.nm6 r7 = com.aibrowser.runtime.nm6.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.c75.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
