package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl1 extends z55 implements o82 {
    public final /* synthetic */ byte l;
    public byte m;
    public /* synthetic */ Object n;
    public Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ w82 q;
    public final /* synthetic */ w82 r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl1(xx0 xx0Var, z50 z50Var, o82 o82Var, z72 z72Var, i8 i8Var, g11 g11Var) {
        super(2, g11Var);
        this.l = (byte) 0;
        this.o = xx0Var;
        this.p = z50Var;
        this.q = o82Var;
        this.r = z72Var;
        this.s = i8Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.l;
        Object obj2 = this.s;
        w82 w82Var = this.r;
        w82 w82Var2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case 0:
                yl1 yl1Var = new yl1((xx0) this.o, (z50) obj3, (o82) w82Var2, (z72) w82Var, (i8) obj2, g11Var);
                yl1Var.n = obj;
                return yl1Var;
            case 1:
                yl1 yl1Var2 = new yl1((f0) obj3, (sc0) w82Var2, (f8) w82Var, (t6) obj2, g11Var, (byte) 1);
                yl1Var2.n = obj;
                return yl1Var2;
            default:
                yl1 yl1Var3 = new yl1((d31) obj3, (p82) w82Var2, (k82) w82Var, (ys4) obj2, g11Var, (byte) 2);
                yl1Var3.n = obj;
                return yl1Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        d36 d36Var = (d36) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((yl1) create(d36Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0092, code lost:
    
        if (r4 == r9) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014e, code lost:
    
        if (r0 == r9) goto L46;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl1(Object obj, w82 w82Var, w82 w82Var2, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.l = b;
        this.p = obj;
        this.q = w82Var;
        this.r = w82Var2;
        this.s = obj2;
    }
}
