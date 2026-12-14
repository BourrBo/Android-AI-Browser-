package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ps extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ qs l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ xu o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps(qs qsVar, boolean z, boolean z2, xu xuVar, g11 g11Var) {
        super(1, g11Var);
        this.l = qsVar;
        this.m = z;
        this.n = z2;
        this.o = xuVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((ps) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new ps(this.l, this.m, this.n, this.o, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        boolean z2 = this.k;
        qs qsVar = this.l;
        if (!z2) {
            et2.M(obj);
            qr qrVarL = qsVar.l();
            if (qrVarL == null) {
                return qsVar.v();
            }
            if (!qsVar.z || qsVar.A || qrVarL.b != bt.m || ((z = this.m) && !this.n)) {
                return nr.p;
            }
            qr qrVarA = qr.a(qrVarL, null, z, this.o, 0, 0L, 103);
            this.k = true;
            Object objR = qsVar.r(qrVarA, this);
            e31 e31Var = e31.k;
            if (objR == e31Var) {
                return e31Var;
            }
        } else {
            if (!z2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        qsVar.q(null);
        return nr.k;
    }
}
