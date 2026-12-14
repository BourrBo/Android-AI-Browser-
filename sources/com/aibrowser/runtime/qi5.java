package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qi5 extends x26 implements o82 {
    public Object k;
    public long l;
    public byte m;
    public /* synthetic */ Object n;
    public final /* synthetic */ bj5 o;
    public final /* synthetic */ long p;
    public final /* synthetic */ lv3 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi5(bj5 bj5Var, long j, lv3 lv3Var, g11 g11Var) {
        super(2, g11Var);
        this.o = bj5Var;
        this.p = j;
        this.q = lv3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        qi5 qi5Var = new qi5(this.o, this.p, this.q, g11Var);
        qi5Var.n = obj;
        return qi5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((qi5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0118, code lost:
    
        if (r1 == r13) goto L56;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qi5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
