package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mv2 extends z55 implements p82 {
    public boolean l;
    public /* synthetic */ w91 m;
    public final /* synthetic */ oa n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv2(oa oaVar, g11 g11Var) {
        super(3, g11Var);
        this.n = oaVar;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        mv2 mv2Var = new mv2(this.n, (g11) obj3);
        mv2Var.m = (w91) obj;
        return mv2Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        oa oaVar = this.n;
        t0 t0Var = (t0) oaVar.m;
        w91 w91Var = this.m;
        boolean z = this.l;
        if (!z) {
            et2.M(obj);
            byte bU = t0Var.u();
            if (bU == 1) {
                return oaVar.p(true);
            }
            if (bU == 0) {
                return oaVar.p(false);
            }
            if (bU != 6) {
                if (bU == 8) {
                    return oaVar.i();
                }
                t0.p(t0Var, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.m = null;
            this.l = true;
            obj = oaVar.m(w91Var, this);
            e31 e31Var = e31.k;
            if (obj == e31Var) {
                return e31Var;
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return (eu2) obj;
    }
}
