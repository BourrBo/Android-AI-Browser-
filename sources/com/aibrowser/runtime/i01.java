package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i01 extends x26 implements o82 {
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ j01 m;
    public final /* synthetic */ rn6 n;
    public final /* synthetic */ a80 o;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i01(j01 j01Var, rn6 rn6Var, a80 a80Var, long j, g11 g11Var) {
        super(2, g11Var);
        this.m = j01Var;
        this.n = rn6Var;
        this.o = a80Var;
        this.p = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        i01 i01Var = new i01(this.m, this.n, this.o, this.p, g11Var);
        i01Var.l = obj;
        return i01Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((i01) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        j01 j01Var = this.m;
        q70 q70Var = j01Var.D;
        boolean z = this.k;
        try {
            try {
                if (!z) {
                    et2.M(obj);
                    bt2 bt2VarV = et2.v(((d31) this.l).w());
                    j01Var.G = true;
                    hf5 hf5Var = j01Var.z;
                    qu3 qu3Var = qu3.k;
                    h01 h01Var = new h01(this.n, j01Var, this.o, this.p, bt2VarV, null);
                    this.k = true;
                    Object objG = hf5Var.g(qu3Var, h01Var, this);
                    e31 e31Var = e31.k;
                    if (objG == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                q70Var.b();
                j01Var.G = false;
                q70Var.a(null);
                j01Var.E = false;
                return nm6.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            j01Var.G = false;
            q70Var.a(null);
            j01Var.E = false;
            throw th;
        }
    }
}
