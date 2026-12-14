package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yk extends x26 implements k82 {
    public om k;
    public i15 l;
    public boolean m;
    public final /* synthetic */ al n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ h56 p;
    public final /* synthetic */ long q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(al alVar, Object obj, h56 h56Var, long j, g11 g11Var) {
        super(1, g11Var);
        this.n = alVar;
        this.o = obj;
        this.p = h56Var;
        this.q = j;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((yk) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new yk(this.n, this.o, this.p, this.q, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        om omVar;
        i15 i15Var;
        h56 h56Var = this.p;
        boolean z = this.m;
        al alVar = this.n;
        try {
            if (!z) {
                et2.M(obj);
                alVar.c.m = (tm) alVar.a.a.A(this.o);
                alVar.e.setValue(h56Var.c);
                alVar.d.setValue(Boolean.TRUE);
                om omVar2 = alVar.c;
                om omVar3 = new om(omVar2.k, omVar2.l.getValue(), rl3.z(omVar2.m), omVar2.n, Long.MIN_VALUE, omVar2.p);
                i15 i15Var2 = new i15();
                long j = this.q;
                p6 p6Var = new p6(alVar, omVar3, i15Var2, (byte) 3);
                this.k = omVar3;
                this.l = i15Var2;
                this.m = true;
                Object objH = hq2.h(omVar3, h56Var, j, p6Var, this);
                e31 e31Var = e31.k;
                if (objH == e31Var) {
                    return e31Var;
                }
                omVar = omVar3;
                i15Var = i15Var2;
            } else {
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i15Var = this.l;
                omVar = this.k;
                et2.M(obj);
            }
            km kmVar = i15Var.k ? km.k : km.l;
            alVar.c();
            return new lm(omVar, kmVar);
        } catch (CancellationException e) {
            alVar.c();
            throw e;
        }
    }
}
