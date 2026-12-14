package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sd3 implements z45, va1 {
    public final rd3 k;
    public final bt2 l;

    public sd3(rd3 rd3Var, bt2 bt2Var) {
        this.k = rd3Var;
        this.l = bt2Var;
    }

    @Override // com.aibrowser.runtime.z45
    public final Object c(yz4 yz4Var) {
        return tp8.a(this.k, yz4Var);
    }

    @Override // com.aibrowser.runtime.z45
    public final void d() {
        this.k.f(this);
    }

    @Override // com.aibrowser.runtime.va1
    public final void onDestroy(od3 od3Var) {
        this.l.a(null);
    }

    @Override // com.aibrowser.runtime.z45
    public final void start() {
        this.k.a(this);
    }
}
