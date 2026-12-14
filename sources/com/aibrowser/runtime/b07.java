package com.aibrowser.runtime;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b07 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public b07(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public boolean a(uz6 uz6Var) {
        return false;
    }

    public tx1[] b(uz6 uz6Var) {
        return null;
    }

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(uz6 uz6Var);

    public /* bridge */ /* synthetic */ void f(wx6 wx6Var, boolean z) {
    }
}
