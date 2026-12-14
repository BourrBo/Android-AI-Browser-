package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xr extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ qs l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xr(qs qsVar, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.l = qsVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nr nrVar = nr.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                ((xr) create(g11Var)).invokeSuspend(nm6Var);
                break;
            case 1:
                ((xr) create(g11Var)).invokeSuspend(nm6Var);
                break;
            case 2:
                ((xr) create(g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((xr) create(g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nrVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        switch (this.k) {
            case 0:
                return new xr(this.l, g11Var, (byte) 0);
            case 1:
                return new xr(this.l, g11Var, (byte) 1);
            case 2:
                return new xr(this.l, g11Var, (byte) 2);
            default:
                return new xr(this.l, g11Var, (byte) 3);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nr nrVar = nr.k;
        Long l = null;
        qs qsVar = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                qsVar.A = false;
                qsVar.k();
                qr qrVar = qsVar.w;
                if ((qrVar != null ? qrVar.b : null) == bt.l && !qsVar.y) {
                    l = new Long(qsVar.B);
                }
                qsVar.q(l);
                break;
            case 1:
                et2.M(obj);
                qsVar.z = false;
                qsVar.C = false;
                qsVar.k();
                qsVar.q(null);
                break;
            case 2:
                et2.M(obj);
                qsVar.k();
                qsVar.q(null);
                break;
            default:
                et2.M(obj);
                qsVar.z = false;
                qsVar.C = false;
                qsVar.A = true;
                qsVar.B = qsVar.d();
                qsVar.q(null);
                break;
        }
        return nrVar;
    }
}
