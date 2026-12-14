package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jm0 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public byte l;
    public final /* synthetic */ al m;
    public final /* synthetic */ float n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ mo2 p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm0(al alVar, float f, boolean z, km0 km0Var, mo2 mo2Var, g11 g11Var) {
        super(2, g11Var);
        this.m = alVar;
        this.n = f;
        this.o = z;
        this.q = km0Var;
        this.p = mo2Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.q;
        switch (b) {
            case 0:
                mo2 mo2Var = this.p;
                return new jm0(this.m, this.n, this.o, (km0) obj2, mo2Var, g11Var);
            default:
                return new jm0(this.m, this.n, this.o, this.p, (ku3) obj2, g11Var);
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
        }
        return ((jm0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (r5.e(r12, r13) == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (com.aibrowser.runtime.zo1.a(r5, r6, r13, r10, r12) == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return r4;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.jm0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm0(al alVar, float f, boolean z, mo2 mo2Var, ku3 ku3Var, g11 g11Var) {
        super(2, g11Var);
        this.m = alVar;
        this.n = f;
        this.o = z;
        this.p = mo2Var;
        this.q = ku3Var;
    }
}
