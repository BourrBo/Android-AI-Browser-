package com.aibrowser.runtime;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jh1 extends x26 implements o82 {
    public final /* synthetic */ ku3 k;
    public final /* synthetic */ mh1 l;
    public final /* synthetic */ cw5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh1(ku3 ku3Var, mh1 mh1Var, cw5 cw5Var, g11 g11Var) {
        super(2, g11Var);
        this.k = ku3Var;
        this.l = mh1Var;
        this.m = cw5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new jh1(this.k, this.l, this.m, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        jh1 jh1Var = (jh1) create((d31) obj, (g11) obj2);
        nm6 nm6Var = nm6.a;
        jh1Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        for (pv3 pv3Var : (Set) this.k.getValue()) {
            mh1 mh1Var = this.l;
            if (!((List) mh1Var.b().e.k.getValue()).contains(pv3Var) && !this.m.contains(pv3Var)) {
                mh1Var.b().c(pv3Var);
            }
        }
        return nm6.a;
    }
}
