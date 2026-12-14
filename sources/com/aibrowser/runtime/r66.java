package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r66 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public final /* synthetic */ long m;
    public Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r66(s66 s66Var, long j, w66 w66Var, q66 q66Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.n = s66Var;
        this.m = j;
        this.o = w66Var;
        this.p = q66Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                return new r66((s66) this.n, this.m, (w66) obj3, (q66) obj2, g11Var);
            case 1:
                return new r66(obj3, this.m, (gt3) obj2, g11Var, (byte) 1);
            default:
                return new r66(obj3, this.m, (gt3) obj2, g11Var, (byte) 2);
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
            case 1:
                break;
        }
        return ((r66) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009f, code lost:
    
        if (r9.a(r0, r11) == r5) goto L44;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.r66.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r66(Object obj, long j, gt3 gt3Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.o = obj;
        this.m = j;
        this.p = gt3Var;
    }
}
