package com.aibrowser.runtime;

import android.content.BroadcastReceiver;
import com.aibrowser.core.download.DownloadCompletionReceiver;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hs extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public long m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hs(Object obj, long j, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.m = j;
        this.o = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new hs((qs) obj2, g11Var);
            case 1:
                return new hs((DownloadCompletionReceiver) this.n, this.m, (BroadcastReceiver.PendingResult) obj2, g11Var, (byte) 1);
            case 2:
                hs hsVar = new hs((tm1) obj2, this.m, g11Var);
                hsVar.n = obj;
                return hsVar;
            default:
                return new hs((mt5) this.n, this.m, (ot5) obj2, g11Var, (byte) 3);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((hs) create((List) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((hs) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((hs) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((hs) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        long jD;
        qr qrVar;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                qs qsVar = (qs) obj2;
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    qr qrVarL = qsVar.l();
                    if (qrVarL == null) {
                        return qsVar.v();
                    }
                    if (!qrVarL.d || qrVarL.b == bt.l || qsVar.A) {
                        return nr.p;
                    }
                    if (qsVar.p() > 0) {
                        return nr.o;
                    }
                    jD = qsVar.d();
                    this.n = qrVarL;
                    this.m = jD;
                    this.l = true;
                    Object objB = qsVar.b(ot.k, this);
                    if (objB == e31Var) {
                        return e31Var;
                    }
                    obj = objB;
                    qrVar = qrVarL;
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jD = this.m;
                    qrVar = (qr) this.n;
                    et2.M(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return nr.q;
                }
                if (qrVar.b == bt.n) {
                    qsVar.C = true;
                } else {
                    qsVar.z = true;
                }
                qsVar.q(new Long(jD));
                return nr.k;
            case 1:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) obj2;
                boolean z2 = this.l;
                try {
                    if (!z2) {
                        et2.M(obj);
                        ff ffVar = ((DownloadCompletionReceiver) this.n).c;
                        if (ffVar == null) {
                            qp2.m0("controller");
                            throw null;
                        }
                        long j = this.m;
                        this.l = true;
                        za1 za1Var = ui1.a;
                        Object objO0 = qp2.o0(qa1.m, new df(ffVar, j, null), this);
                        if (objO0 != e31Var) {
                            objO0 = nm6Var;
                        }
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    pendingResult.finish();
                    return nm6Var;
                } catch (Throwable th) {
                    pendingResult.finish();
                    throw th;
                }
            case 2:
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
                d31 d31Var = (d31) this.n;
                p82 p82Var = ((tm1) obj2).V;
                c34 c34Var = new c34(this.m);
                this.l = true;
                return p82Var.f(d31Var, c34Var, this) == e31Var ? e31Var : nm6Var;
            default:
                ot5 ot5Var = (ot5) obj2;
                mt5 mt5Var = (mt5) this.n;
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    al alVar = mt5Var.a;
                    eo2 eo2Var = new eo2(this.m);
                    qx5 qx5Var = ot5Var.y;
                    this.l = true;
                    obj = al.a(alVar, eo2Var, qx5Var, this, 12);
                    if (obj == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z4) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                km kmVar = ((lm) obj).b;
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs(tm1 tm1Var, long j, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 2;
        this.o = tm1Var;
        this.m = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs(qs qsVar, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.o = qsVar;
    }
}
