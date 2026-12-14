package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uu extends x26 implements o82 {
    public byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ hi3 m;
    public final /* synthetic */ char[] n;
    public final /* synthetic */ char[] o;
    public final /* synthetic */ xu p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ char[] r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu(hi3 hi3Var, char[] cArr, char[] cArr2, xu xuVar, boolean z, char[] cArr3, g11 g11Var) {
        super(2, g11Var);
        this.m = hi3Var;
        this.n = cArr;
        this.o = cArr2;
        this.p = xuVar;
        this.q = z;
        this.r = cArr3;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        uu uuVar = new uu(this.m, this.n, this.o, this.p, this.q, this.r, g11Var);
        uuVar.l = obj;
        return uuVar;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((uu) create((up5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
    
        if (r12 == r0) goto L44;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.uu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
