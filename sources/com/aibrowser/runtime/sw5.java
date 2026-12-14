package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sw5 implements dj2 {
    public final ty1 k;
    public final el8 l;
    public final Object m = new Object();
    public boolean n;
    public final wd0 o;

    public sw5(wd0 wd0Var, ty1 ty1Var, el8 el8Var) {
        this.k = ty1Var;
        this.l = el8Var;
        this.o = wd0Var;
    }

    @Override // com.aibrowser.runtime.dj2
    public final pj4 Q() {
        synchronized (this.m) {
            if (this.n) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.dj2
    public final wd0 W() {
        wd0 wd0Var;
        synchronized (this.m) {
            try {
                if (this.n) {
                    throw new IllegalStateException("closed");
                }
                wd0Var = this.o;
                if (wd0Var == null) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return wd0Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.m) {
            this.n = true;
            wd0 wd0Var = this.o;
            if (wd0Var != null) {
                try {
                    wd0Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.dj2
    public final ty1 getFileSystem() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.dj2
    public final el8 s() {
        return this.l;
    }
}
