package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q7 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ int n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(r46 r46Var, int i, wc0 wc0Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 2;
        this.m = r46Var;
        this.n = i;
        this.o = wc0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        int i = this.n;
        switch (b) {
            case 0:
                q7 q7Var = new q7((s7) obj2, i, g11Var, (byte) 0);
                q7Var.m = obj;
                return q7Var;
            case 1:
                q7 q7Var2 = new q7((nb3) obj2, i, g11Var, (byte) 1);
                q7Var2.m = obj;
                return q7Var2;
            default:
                return new q7((r46) this.m, i, (wc0) obj2, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((q7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((q7) create((je5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((q7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object a65Var;
        Object objO0;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.n;
        Object obj2 = this.o;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                try {
                    if (!z) {
                        et2.M(obj);
                        s7 s7Var = (s7) obj2;
                        int i2 = this.n;
                        u95 u95Var = s7Var.b;
                        ux1 ux1Var = s7Var.d;
                        String str = ux1Var.a;
                        String str2 = ux1Var.b;
                        mf5 mf5Var = ux1Var.c;
                        ji5 ji5Var = ux1Var.d;
                        String str3 = ux1Var.e;
                        ob5 ob5Var = ux1Var.g;
                        this.m = null;
                        this.l = true;
                        u95Var.getClass();
                        za1 za1Var = ui1.a;
                        objO0 = qp2.o0(qa1.m, new i7(str, str2, i2, mf5Var, str3, ob5Var, u95Var, ji5Var, null), this);
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objO0 = obj;
                    }
                    a65Var = (n7) objO0;
                    break;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                return new b65(a65Var);
            case 1:
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                nb3 nb3Var = (nb3) obj2;
                ib3 ib3Var = new ib3((je5) this.m, nb3Var, (byte) 0);
                wc1 wc1Var = ((fb3) nb3Var.f.getValue()).i;
                this.l = true;
                return np8.a(ib3Var, i, 100, wc1Var, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                lc lcVar = (lc) ((r46) this.m).b.l;
                String strH = ps4.h(i, "Group ");
                String str4 = ((wc0) obj2).a;
                this.l = true;
                return y75.R(this, new h95(strH, lcVar, str4, null), (AiBrowserDatabase) lcVar.k) == e31Var ? e31Var : nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q7(Object obj, int i, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.o = obj;
        this.n = i;
    }
}
