package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class aw5 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ o82 n;
    public final /* synthetic */ ku3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw5(o82 o82Var, ku3 ku3Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = o82Var;
        this.o = ku3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                aw5 aw5Var = new aw5(this.n, this.o, g11Var, (byte) 0);
                aw5Var.m = obj;
                return aw5Var;
            case 1:
                aw5 aw5Var2 = new aw5(this.n, this.o, g11Var, (byte) 1);
                aw5Var2.m = obj;
                return aw5Var2;
            default:
                aw5 aw5Var3 = new aw5(this.n, this.o, g11Var, (byte) 2);
                aw5Var3.m = obj;
                return aw5Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((aw5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.o;
        o82 o82Var = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    bu4 bu4Var = new bu4(ku3Var, ((d31) this.m).w());
                    this.l = true;
                    return o82Var.invoke(bu4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    bu4 bu4Var2 = new bu4(ku3Var, ((d31) this.m).w());
                    this.l = true;
                    return o82Var.invoke(bu4Var2, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    bu4 bu4Var3 = new bu4(ku3Var, ((d31) this.m).w());
                    this.l = true;
                    return o82Var.invoke(bu4Var3, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
