package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hg3 {
    public final c24 k;
    public boolean l;
    public int m = -1;
    public final /* synthetic */ it3 n;

    public hg3(it3 it3Var, c24 c24Var) {
        this.n = it3Var;
        this.k = c24Var;
    }

    public final void a(boolean z) {
        if (z == this.l) {
            return;
        }
        this.l = z;
        int i = z ? 1 : -1;
        it3 it3Var = this.n;
        int i2 = it3Var.c;
        it3Var.c = i + i2;
        if (!it3Var.d) {
            it3Var.d = true;
            while (true) {
                try {
                    int i3 = it3Var.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } catch (Throwable th) {
                    it3Var.d = false;
                    throw th;
                }
            }
            it3Var.d = false;
        }
        if (this.l) {
            it3Var.c(this);
        }
    }

    public boolean d(l62 l62Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
