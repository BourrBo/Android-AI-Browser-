package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n41 extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ x75 m;
    public final /* synthetic */ k82 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n41(byte b, g11 g11Var, k82 k82Var, x75 x75Var) {
        super(1, g11Var);
        this.k = b;
        this.m = x75Var;
        this.n = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((n41) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        k82 k82Var = this.n;
        x75 x75Var = this.m;
        switch (b) {
            case 0:
                return new n41((byte) 0, g11Var, k82Var, x75Var);
            default:
                return new n41((byte) 1, g11Var, k82Var, x75Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.k;
        k82 k82Var = this.n;
        e31 e31Var = e31.k;
        x75 x75Var = this.m;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                m41 m41Var = new m41((byte) 0, null, k82Var, x75Var);
                this.l = true;
                Object objM = x75Var.m(false, m41Var, this);
                return objM == e31Var ? e31Var : objM;
            default:
                boolean z2 = this.l;
                try {
                    if (!z2) {
                        et2.M(obj);
                        x75Var.a();
                        x75Var.a();
                        o72 o72VarB = x75Var.g().B();
                        if (!o72VarB.M()) {
                            sc scVar = new sc((byte) 7, null, x75Var.f());
                            Thread.interrupted();
                            ka8.c(iq1.k, new tu((byte) 14, null, scVar));
                        }
                        if (o72VarB.k.isWriteAheadLoggingEnabled()) {
                            o72VarB.b();
                        } else {
                            o72VarB.a();
                        }
                        this.l = true;
                        obj = k82Var.A(this);
                        if (obj == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    x75Var.g().B().j();
                    x75Var.g().B().d();
                    if (!x75Var.k()) {
                        gq2 gq2VarF = x75Var.f();
                        gq2VarF.b.d(gq2VarF.f, gq2VarF.g);
                    }
                    return obj;
                } catch (Throwable th) {
                    x75Var.g().B().d();
                    if (!x75Var.k()) {
                        gq2 gq2VarF2 = x75Var.f();
                        gq2VarF2.b.d(gq2VarF2.f, gq2VarF2.g);
                    }
                    throw th;
                }
        }
    }
}
