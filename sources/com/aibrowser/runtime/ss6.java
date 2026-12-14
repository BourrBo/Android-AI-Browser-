package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ss6 extends ib8 {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ ts6 c;

    public ss6(ts6 ts6Var) {
        this.c = ts6Var;
    }

    @Override // com.aibrowser.runtime.ib8, com.aibrowser.runtime.us6
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        us6 us6Var = this.c.d;
        if (us6Var != null) {
            us6Var.b();
        }
    }

    @Override // com.aibrowser.runtime.us6
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ts6 ts6Var = this.c;
        if (i == ts6Var.a.size()) {
            us6 us6Var = ts6Var.d;
            if (us6Var != null) {
                us6Var.c();
            }
            this.b = 0;
            this.a = false;
            ts6Var.e = false;
        }
    }
}
