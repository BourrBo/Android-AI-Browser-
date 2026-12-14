package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yo2 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public byte n;
    public Object o;
    public final /* synthetic */ Object p;
    public Object q;
    public Object r;
    public Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo2(uk ukVar, nu6 nu6Var, pb0 pb0Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 3;
        this.r = ukVar;
        this.s = nu6Var;
        this.p = pb0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        switch (b) {
            case 0:
                yo2 yo2Var = new yo2((qu3) obj2, (zo2) this.s, (k82) this.q, g11Var, (byte) 0);
                yo2Var.o = obj;
                return yo2Var;
            case 1:
                yo2 yo2Var2 = new yo2((qu3) obj2, (wu3) this.s, (k82) this.q, g11Var, (byte) 1);
                yo2Var2.o = obj;
                return yo2Var2;
            case 2:
                yo2 yo2Var3 = new yo2((df3) obj2, (m44) this.q, g11Var);
                yo2Var3.o = obj;
                return yo2Var3;
            default:
                yo2 yo2Var4 = new yo2((uk) this.r, (nu6) this.s, (pb0) obj2, g11Var);
                yo2Var4.m = obj;
                return yo2Var4;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((yo2) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((yo2) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((yo2) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((yo2) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0221 A[Catch: all -> 0x012c, TryCatch #3 {all -> 0x012c, blocks: (B:57:0x0128, B:76:0x018a, B:78:0x018e, B:79:0x0196, B:81:0x019c, B:83:0x01a7, B:108:0x0219, B:109:0x0220, B:110:0x0221, B:111:0x0228, B:73:0x0179), top: B:211:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:76:0x018a A[Catch: all -> 0x012c, PHI: r4 r5 r7
  0x018a: PHI (r4v29 ??) = (r4v60 ??), (r4v61 ??) binds: [B:74:0x0187, B:57:0x0128] A[DONT_GENERATE, DONT_INLINE]
  0x018a: PHI (r5v15 com.aibrowser.runtime.m44) = (r5v14 com.aibrowser.runtime.m44), (r5v20 com.aibrowser.runtime.m44) binds: [B:74:0x0187, B:57:0x0128] A[DONT_GENERATE, DONT_INLINE]
  0x018a: PHI (r7v6 com.aibrowser.runtime.yu3) = (r7v5 com.aibrowser.runtime.yu3), (r7v10 com.aibrowser.runtime.yu3) binds: [B:74:0x0187, B:57:0x0128] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x012c, blocks: (B:57:0x0128, B:76:0x018a, B:78:0x018e, B:79:0x0196, B:81:0x019c, B:83:0x01a7, B:108:0x0219, B:109:0x0220, B:110:0x0221, B:111:0x0228, B:73:0x0179), top: B:211:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x018e A[Catch: all -> 0x012c, TryCatch #3 {all -> 0x012c, blocks: (B:57:0x0128, B:76:0x018a, B:78:0x018e, B:79:0x0196, B:81:0x019c, B:83:0x01a7, B:108:0x0219, B:109:0x0220, B:110:0x0221, B:111:0x0228, B:73:0x0179), top: B:211:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x019c A[Catch: all -> 0x012c, TryCatch #3 {all -> 0x012c, blocks: (B:57:0x0128, B:76:0x018a, B:78:0x018e, B:79:0x0196, B:81:0x019c, B:83:0x01a7, B:108:0x0219, B:109:0x0220, B:110:0x0221, B:111:0x0228, B:73:0x0179), top: B:211:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (r0 == r6) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01f5, code lost:
    
        if (r1.d(r5, r26) == r6) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte, com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r2v19, types: [byte, com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r4v25, types: [com.aibrowser.runtime.df3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yo2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo2(df3 df3Var, m44 m44Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 2;
        this.p = df3Var;
        this.q = m44Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo2(qu3 qu3Var, Object obj, k82 k82Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.p = qu3Var;
        this.s = obj;
        this.q = k82Var;
    }
}
