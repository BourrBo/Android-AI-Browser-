package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h61 extends x26 implements k82 {
    public final /* synthetic */ byte k = 1;
    public byte l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h61(ln3 ln3Var, qq4 qq4Var, g11 g11Var) {
        super(1, g11Var);
        this.m = ln3Var;
        this.n = qq4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((h61) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Object obj = this.n;
        switch (b) {
            case 0:
                return new h61((o61) obj, g11Var);
            default:
                return new h61((ln3) this.m, (qq4) obj, g11Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a8 A[PHI: r6
  0x02a8: PHI (r6v8 com.aibrowser.runtime.qq4) = (r6v7 com.aibrowser.runtime.qq4), (r6v2 com.aibrowser.runtime.qq4) binds: [B:102:0x02a4, B:11:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x02c3 A[LOOP:2: B:105:0x02bd->B:107:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f4 A[PHI: r6
  0x02f4: PHI (r6v9 com.aibrowser.runtime.qq4) = (r6v8 com.aibrowser.runtime.qq4), (r6v2 com.aibrowser.runtime.qq4) binds: [B:112:0x02f0, B:10:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x030f A[LOOP:1: B:115:0x0309->B:117:0x030f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x0359  */
    /* JADX WARN: Code duplicated, block: B:124:0x035f A[PHI: r6
  0x035f: PHI (r6v10 com.aibrowser.runtime.qq4) = (r6v9 com.aibrowser.runtime.qq4), (r6v2 com.aibrowser.runtime.qq4) binds: [B:122:0x035b, B:9:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x037a A[LOOP:0: B:125:0x0374->B:127:0x037a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151 A[LOOP:6: B:65:0x014b->B:67:0x0151, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199 A[PHI: r25
  0x0199: PHI (r25v2 com.aibrowser.runtime.qq4) = (r25v0 com.aibrowser.runtime.qq4), (r25v4 com.aibrowser.runtime.qq4) binds: [B:72:0x0195, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6 A[LOOP:5: B:75:0x01b0->B:77:0x01b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0205  */
    /* JADX WARN: Code duplicated, block: B:84:0x020b A[PHI: r6
  0x020b: PHI (r6v6 com.aibrowser.runtime.qq4) = (r6v5 com.aibrowser.runtime.qq4), (r6v2 com.aibrowser.runtime.qq4) binds: [B:82:0x0207, B:13:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0226 A[LOOP:4: B:85:0x0220->B:87:0x0226, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0253  */
    /* JADX WARN: Code duplicated, block: B:94:0x0259 A[PHI: r6
  0x0259: PHI (r6v7 com.aibrowser.runtime.qq4) = (r6v6 com.aibrowser.runtime.qq4), (r6v2 com.aibrowser.runtime.qq4) binds: [B:92:0x0255, B:12:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0274 A[LOOP:3: B:95:0x026e->B:97:0x0274, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x03cb, code lost:
    
        if (r0 == r4) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x040c, code lost:
    
        if (r1 == r4) goto L154;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.h61.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h61(o61 o61Var, g11 g11Var) {
        super(1, g11Var);
        this.n = o61Var;
    }
}
