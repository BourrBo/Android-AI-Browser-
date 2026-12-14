package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new c0((gt3) this.m, (at4) this.n, (zq0) obj2, g11Var, (byte) 0);
            case 1:
                c0 c0Var = new c0((o61) obj2, g11Var);
                c0Var.n = obj;
                return c0Var;
            case 2:
                return new c0((u21) this.m, (e12) this.n, (bu4) obj2, g11Var, (byte) 2);
            default:
                c0 c0Var2 = new c0((u21) this.n, (e12) obj2, g11Var);
                c0Var2.m = obj;
                return c0Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((c0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((c0) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((c0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((c0) create((bu4) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0139  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a3, code lost:
    
        if (r13.a(r0, r12) == r5) goto L92;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(o61 o61Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 1;
        this.o = o61Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(u21 u21Var, e12 e12Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 3;
        this.n = u21Var;
        this.o = e12Var;
    }
}
