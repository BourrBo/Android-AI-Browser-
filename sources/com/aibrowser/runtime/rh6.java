package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh6 extends x26 implements o82 {
    public byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ yh6 m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ String[] p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh6(yh6 yh6Var, int[] iArr, boolean z, String[] strArr, g11 g11Var) {
        super(2, g11Var);
        this.m = yh6Var;
        this.n = iArr;
        this.o = z;
        this.p = strArr;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        rh6 rh6Var = new rh6(this.m, this.n, this.o, this.p, g11Var);
        rh6Var.l = obj;
        return rh6Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((rh6) create((f12) obj, (g11) obj2)).invokeSuspend(nm6.a);
        return e31.k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        if (com.aibrowser.runtime.qp2.o0((com.aibrowser.runtime.u21) r3, r4, r24) == r8) goto L40;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.rh6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
