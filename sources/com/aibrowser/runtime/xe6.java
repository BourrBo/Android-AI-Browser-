package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xe6 extends ib8 {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ ye6 c;

    /* JADX WARN: Multi-variable type inference failed */
    public xe6(ye6 ye6Var, int i) {
        this.c = ye6Var;
        this.b = i;
    }

    @Override // com.aibrowser.runtime.ib8, com.aibrowser.runtime.us6
    public final void a() {
        this.a = true;
    }

    @Override // com.aibrowser.runtime.ib8, com.aibrowser.runtime.us6
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // com.aibrowser.runtime.us6
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
