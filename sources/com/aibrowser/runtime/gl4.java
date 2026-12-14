package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gl4 extends x26 implements o82 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl4(o82 o82Var, int i, int i2, g11 g11Var) {
        super(2, g11Var);
        this.k = o82Var;
        this.l = i;
        this.m = i2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new gl4(this.k, this.l, this.m, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        gl4 gl4Var = (gl4) create((d31) obj, (g11) obj2);
        nm6 nm6Var = nm6.a;
        gl4Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        this.k.invoke(new Integer(this.l), new Integer(this.m));
        return nm6.a;
    }
}
