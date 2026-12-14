package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qi1 extends j56 {
    public int m;

    public qi1(int i) {
        super(0L, false);
        this.m = i;
    }

    public abstract g11 c();

    public Throwable d(Object obj) {
        ku0 ku0Var = obj instanceof ku0 ? (ku0) obj : null;
        if (ku0Var != null) {
            return ku0Var.a;
        }
        return null;
    }

    public final void f(Throwable th) {
        be8.a(c().getContext(), new h31("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            g11 g11VarC = c();
            g11VarC.getClass();
            oi1 oi1Var = (oi1) g11VarC;
            h11 h11Var = oi1Var.o;
            Object obj = oi1Var.q;
            u21 context = h11Var.getContext();
            Object objQ = y75.Q(context, obj);
            bt2 bt2Var = null;
            hm6 hm6VarU = objQ != y75.P ? b91.U(h11Var, context, objQ) : null;
            try {
                u21 context2 = h11Var.getContext();
                Object objH = h();
                Throwable thD = d(objH);
                if (thD == null) {
                    int i = this.m;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        bt2Var = (bt2) context2.b0(lr0.G);
                    }
                }
                if (bt2Var != null && !bt2Var.b()) {
                    CancellationException cancellationExceptionT = bt2Var.t();
                    b(cancellationExceptionT);
                    h11Var.resumeWith(et2.r(cancellationExceptionT));
                } else if (thD != null) {
                    h11Var.resumeWith(new a65(thD));
                } else {
                    h11Var.resumeWith(e(objH));
                }
            } finally {
                if (hm6VarU == null || hm6VarU.n0()) {
                    y75.K(context, objQ);
                }
            }
        } catch (ni1 e) {
            be8.a(c().getContext(), e.k);
        } catch (Throwable th) {
            f(th);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object e(Object obj) {
        return obj;
    }
}
