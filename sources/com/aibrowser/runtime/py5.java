package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class py5 extends x26 implements p82 {
    public byte k;
    public /* synthetic */ f12 l;
    public /* synthetic */ int m;
    public final /* synthetic */ qy5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py5(qy5 qy5Var, g11 g11Var) {
        super(3, g11Var);
        this.n = qy5Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        py5 py5Var = new py5(this.n, (g11) obj3);
        py5Var.l = (f12) obj;
        py5Var.m = iIntValue;
        return py5Var.invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r4.d(com.aibrowser.runtime.pq5.k, r16) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r4.d(com.aibrowser.runtime.pq5.m, r16) == r13) goto L34;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            com.aibrowser.runtime.qy5 r1 = r0.n
            long r2 = r1.l
            com.aibrowser.runtime.f12 r4 = r0.l
            int r5 = r0.m
            byte r6 = r0.k
            r7 = 0
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            com.aibrowser.runtime.e31 r13 = com.aibrowser.runtime.e31.k
            if (r6 == 0) goto L37
            if (r6 == r12) goto L33
            if (r6 == r11) goto L2f
            if (r6 == r10) goto L2b
            if (r6 == r9) goto L27
            if (r6 != r8) goto L21
            goto L33
        L21:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r0)
            return r7
        L27:
            com.aibrowser.runtime.et2.M(r17)
            goto L7c
        L2b:
            com.aibrowser.runtime.et2.M(r17)
            goto L6f
        L2f:
            com.aibrowser.runtime.et2.M(r17)
            goto L5a
        L33:
            com.aibrowser.runtime.et2.M(r17)
            goto L8b
        L37:
            com.aibrowser.runtime.et2.M(r17)
            if (r5 <= 0) goto L4b
            r0.l = r7
            r0.m = r5
            r0.k = r12
            com.aibrowser.runtime.pq5 r1 = com.aibrowser.runtime.pq5.k
            java.lang.Object r0 = r4.d(r1, r0)
            if (r0 != r13) goto L8b
            goto L8a
        L4b:
            long r14 = r1.k
            r0.l = r4
            r0.m = r5
            r0.k = r11
            java.lang.Object r1 = com.aibrowser.runtime.he.x(r14, r0)
            if (r1 != r13) goto L5a
            goto L8a
        L5a:
            r11 = 0
            int r1 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r1 <= 0) goto L7c
            r0.l = r4
            r0.m = r5
            r0.k = r10
            com.aibrowser.runtime.pq5 r1 = com.aibrowser.runtime.pq5.l
            java.lang.Object r1 = r4.d(r1, r0)
            if (r1 != r13) goto L6f
            goto L8a
        L6f:
            r0.l = r4
            r0.m = r5
            r0.k = r9
            java.lang.Object r1 = com.aibrowser.runtime.he.x(r2, r0)
            if (r1 != r13) goto L7c
            goto L8a
        L7c:
            r0.l = r7
            r0.m = r5
            r0.k = r8
            com.aibrowser.runtime.pq5 r1 = com.aibrowser.runtime.pq5.m
            java.lang.Object r0 = r4.d(r1, r0)
            if (r0 != r13) goto L8b
        L8a:
            return r13
        L8b:
            com.aibrowser.runtime.nm6 r0 = com.aibrowser.runtime.nm6.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.py5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
