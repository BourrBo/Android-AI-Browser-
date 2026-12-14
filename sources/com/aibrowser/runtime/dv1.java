package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv1 extends w21 {
    public static final /* synthetic */ int p = 0;
    public long m;
    public boolean n;
    public uw o;

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        ip2.k(i);
        return this;
    }

    public final void i0(boolean z) {
        long j = this.m - (z ? 4294967296L : 1L);
        this.m = j;
        if (j <= 0 && this.n) {
            shutdown();
        }
    }

    public final void j0(qi1 qi1Var) {
        uw uwVar = this.o;
        if (uwVar == null) {
            uwVar = new uw();
            this.o = uwVar;
        }
        uwVar.addLast(qi1Var);
    }

    public final void k0(boolean z) {
        this.m = (z ? 4294967296L : 1L) + this.m;
        if (z) {
            return;
        }
        this.n = true;
    }

    public abstract long l0();

    public final boolean m0() {
        uw uwVar = this.o;
        if (uwVar == null) {
            return false;
        }
        qi1 qi1Var = (qi1) (uwVar.isEmpty() ? null : uwVar.removeFirst());
        if (qi1Var == null) {
            return false;
        }
        qi1Var.run();
        return true;
    }

    public abstract void shutdown();
}
