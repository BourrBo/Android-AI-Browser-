package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q76 extends x26 implements o82 {
    public float k;
    public byte l;
    public final /* synthetic */ float m;
    public final /* synthetic */ r76 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ long p;
    public final /* synthetic */ c15 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q76(float f, r76 r76Var, boolean z, long j, c15 c15Var, g11 g11Var) {
        super(2, g11Var);
        this.m = f;
        this.n = r76Var;
        this.o = z;
        this.p = j;
        this.q = c15Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new q76(this.m, this.n, this.o, this.p, this.q, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((q76) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
    
        if (r9.a(r6, r8) == r5) goto L36;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.l
            com.aibrowser.runtime.r76 r1 = r8.n
            r2 = 0
            r3 = 2
            r4 = 1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L21
            if (r0 == r4) goto L1b
            if (r0 != r3) goto L14
            com.aibrowser.runtime.et2.M(r9)
            goto L91
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            r8 = 0
            return r8
        L1b:
            float r0 = r8.k
            com.aibrowser.runtime.et2.M(r9)
            goto L52
        L21:
            com.aibrowser.runtime.et2.M(r9)
            float r9 = r8.m
            boolean r0 = java.lang.Float.isNaN(r9)
            if (r0 != 0) goto L3d
            boolean r0 = java.lang.Float.isInfinite(r9)
            if (r0 == 0) goto L33
            goto L3d
        L33:
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r0 <= 0) goto L3f
            double r6 = (double) r9
            double r6 = java.lang.Math.ceil(r6)
        L3c:
            float r9 = (float) r6
        L3d:
            r0 = r9
            goto L45
        L3f:
            double r6 = (double) r9
            double r6 = java.lang.Math.floor(r6)
            goto L3c
        L45:
            com.aibrowser.runtime.le5 r9 = r1.H
            r8.k = r0
            r8.l = r4
            java.lang.Object r9 = com.aibrowser.runtime.ys7.c(r9, r0, r8)
            if (r9 != r5) goto L52
            goto L90
        L52:
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            boolean r4 = r8.o
            if (r4 == 0) goto L91
            long r6 = r8.p
            boolean r4 = com.aibrowser.runtime.zb6.d(r6)
            com.aibrowser.runtime.c15 r6 = r8.q
            if (r4 == 0) goto L84
            float r4 = r6.c
            float r7 = r6.a
            float r4 = r4 - r7
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L84
            float r0 = r0 - r9
            float r9 = java.lang.Math.abs(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 >= 0) goto L7b
            goto L84
        L7b:
            float r9 = r6.c
            float r9 = r9 + r0
            r0 = 11
            com.aibrowser.runtime.c15 r6 = com.aibrowser.runtime.c15.b(r6, r2, r9, r2, r0)
        L84:
            com.aibrowser.runtime.rb6 r9 = r1.C
            com.aibrowser.runtime.t70 r9 = r9.g
            r8.l = r3
            java.lang.Object r8 = r9.a(r6, r8)
            if (r8 != r5) goto L91
        L90:
            return r5
        L91:
            com.aibrowser.runtime.nm6 r8 = com.aibrowser.runtime.nm6.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.q76.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
