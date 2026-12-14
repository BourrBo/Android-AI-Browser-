package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w70 extends x26 implements o82 {
    public /* synthetic */ Object k;
    public final /* synthetic */ x70 l;
    public final /* synthetic */ qz3 m;
    public final /* synthetic */ f8 n;
    public final /* synthetic */ f30 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w70(x70 x70Var, qz3 qz3Var, f8 f8Var, f30 f30Var, g11 g11Var) {
        super(2, g11Var);
        this.l = x70Var;
        this.m = qz3Var;
        this.n = f8Var;
        this.o = f30Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        w70 w70Var = new w70(this.l, this.m, this.n, this.o, g11Var);
        w70Var.k = obj;
        return w70Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((w70) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        d31 d31Var = (d31) this.k;
        f8 f8Var = this.n;
        x70 x70Var = this.l;
        qp2.U(d31Var, null, null, new y(x70Var, this.m, f8Var, (g11) null, (byte) 9), 3);
        return qp2.U(d31Var, null, null, new w(x70Var, this.o, null, (byte) 18), 3);
    }
}
