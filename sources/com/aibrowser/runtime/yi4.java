package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yi4 extends x26 implements k82 {
    public final /* synthetic */ zi4 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ k82 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi4(zi4 zi4Var, String str, k82 k82Var, g11 g11Var) {
        super(1, g11Var);
        this.k = zi4Var;
        this.l = str;
        this.m = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((yi4) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new yi4(this.k, this.l, this.m, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        ab5 ab5VarD0 = this.k.b.d0(this.l);
        try {
            Object objA = this.m.A(ab5VarD0);
            a98.a(ab5VarD0, null);
            return objA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }
}
