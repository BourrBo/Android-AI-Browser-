package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ej7 {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ com.google.android.gms.common.internal.a c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ com.google.android.gms.common.internal.a f;

    public ej7(com.google.android.gms.common.internal.a aVar, int i, Bundle bundle) {
        this.f = aVar;
        Boolean bool = Boolean.TRUE;
        this.c = aVar;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract void a(uy0 uy0Var);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.a = null;
        }
        synchronized (this.c.k) {
            this.c.k.remove(this);
        }
    }
}
