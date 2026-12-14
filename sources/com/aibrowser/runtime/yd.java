package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yd implements um5 {
    public boolean k;
    public final /* synthetic */ bq5 l;

    public yd(bq5 bq5Var) {
        this.l = bq5Var;
    }

    @Override // com.aibrowser.runtime.um5
    public final void a(tm5 tm5Var, Object obj) {
        if (obj == this.l) {
            this.k = true;
        }
    }

    public final boolean b() {
        return this.k;
    }
}
