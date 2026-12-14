package com.aibrowser.runtime;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q07 extends b07 {
    public final l56 b;

    public q07(dg3 dg3Var, l56 l56Var) {
        super(4);
        this.b = l56Var;
    }

    @Override // com.aibrowser.runtime.b07
    public final void c(Status status) {
        this.b.a(new po(status));
    }

    @Override // com.aibrowser.runtime.b07
    public final void d(Exception exc) {
        this.b.a(exc);
    }

    @Override // com.aibrowser.runtime.b07
    public final void e(uz6 uz6Var) throws DeadObjectException {
        try {
            h(uz6Var);
        } catch (DeadObjectException e) {
            c(b07.g(e));
            throw e;
        } catch (RemoteException e2) {
            c(b07.g(e2));
        } catch (RuntimeException e3) {
            this.b.a(e3);
        }
    }

    public final void h(uz6 uz6Var) {
        this.b.a.i(Boolean.FALSE);
    }
}
