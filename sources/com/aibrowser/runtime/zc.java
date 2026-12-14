package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zc implements yc {
    public final ad a;

    public zc(ad adVar) {
        this.a = adVar;
    }

    public final void a(dr0 dr0Var) {
        ad adVar = this.a;
        if (dr0Var == null) {
            adVar.a().clearPrimaryClip();
        } else {
            adVar.a().setPrimaryClip(dr0Var.a);
        }
    }
}
