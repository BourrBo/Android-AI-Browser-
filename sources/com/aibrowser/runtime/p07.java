package com.aibrowser.runtime;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p07 extends b07 {
    public final k56 b;
    public final l56 c;
    public final pc2 d;

    public p07(int i, k56 k56Var, l56 l56Var, pc2 pc2Var) {
        super(i);
        this.c = l56Var;
        this.b = k56Var;
        this.d = pc2Var;
        if (i == 2 && k56Var.b) {
            lw.n("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.b07
    public final boolean a(uz6 uz6Var) {
        return this.b.b;
    }

    @Override // com.aibrowser.runtime.b07
    public final tx1[] b(uz6 uz6Var) {
        return this.b.a;
    }

    @Override // com.aibrowser.runtime.b07
    public final void c(Status status) {
        this.d.getClass();
        this.c.a(status.m != null ? new f55(status) : new po(status));
    }

    @Override // com.aibrowser.runtime.b07
    public final void d(Exception exc) {
        this.c.a(exc);
    }

    @Override // com.aibrowser.runtime.b07
    public final void e(uz6 uz6Var) throws DeadObjectException {
        l56 l56Var = this.c;
        try {
            k56 k56Var = this.b;
            ((a45) ((k56) k56Var.d).d).accept(uz6Var.d, l56Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            c(b07.g(e2));
        } catch (RuntimeException e3) {
            l56Var.a(e3);
        }
    }

    @Override // com.aibrowser.runtime.b07
    public final void f(wx6 wx6Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) wx6Var.l;
        l56 l56Var = this.c;
        map.put(l56Var, boolValueOf);
        l56Var.a.a(new wx6(wx6Var, l56Var));
    }
}
