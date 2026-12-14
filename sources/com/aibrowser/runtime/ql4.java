package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ql4 implements ow5 {
    public final wd0 k;
    public final id0 l;
    public xj5 m;
    public int n;
    public boolean o;
    public long p;

    public ql4(wd0 wd0Var) {
        this.k = wd0Var;
        id0 id0VarQ = wd0Var.q();
        this.l = id0VarQ;
        xj5 xj5Var = id0VarQ.k;
        this.m = xj5Var;
        this.n = xj5Var != null ? xj5Var.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.o = true;
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.k.e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // com.aibrowser.runtime.ow5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long l(com.aibrowser.runtime.id0 r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L65
            boolean r3 = r8.o
            if (r3 != 0) goto L5f
            com.aibrowser.runtime.xj5 r3 = r8.m
            com.aibrowser.runtime.id0 r4 = r8.l
            if (r3 == 0) goto L27
            com.aibrowser.runtime.xj5 r5 = r4.k
            if (r3 != r5) goto L21
            int r3 = r8.n
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L21
            goto L27
        L21:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            com.aibrowser.runtime.lw.r(r8)
            return r0
        L27:
            if (r2 != 0) goto L2a
            return r0
        L2a:
            long r0 = r8.p
            r2 = 1
            long r0 = r0 + r2
            com.aibrowser.runtime.wd0 r2 = r8.k
            boolean r0 = r2.I(r0)
            if (r0 != 0) goto L3a
            r8 = -1
            return r8
        L3a:
            com.aibrowser.runtime.xj5 r0 = r8.m
            if (r0 != 0) goto L48
            com.aibrowser.runtime.xj5 r0 = r4.k
            if (r0 == 0) goto L48
            r8.m = r0
            int r0 = r0.b
            r8.n = r0
        L48:
            long r0 = r4.l
            long r2 = r8.p
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            com.aibrowser.runtime.id0 r2 = r8.l
            long r4 = r8.p
            r3 = r9
            r2.t(r3, r4, r6)
            long r9 = r8.p
            long r9 = r9 + r6
            r8.p = r9
            return r6
        L5f:
            java.lang.String r8 = "closed"
            com.aibrowser.runtime.lw.r(r8)
            return r0
        L65:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = com.aibrowser.runtime.gt2.j(r8, r10)
            com.aibrowser.runtime.lw.e(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ql4.l(com.aibrowser.runtime.id0, long):long");
    }
}
