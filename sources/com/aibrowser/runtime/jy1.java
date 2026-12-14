package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jy1 implements dj2 {
    public final pj4 k;
    public final ty1 l;
    public final String m;
    public final AutoCloseable n;
    public final Object o = new Object();
    public boolean p;
    public oz4 q;

    public jy1(pj4 pj4Var, ty1 ty1Var, String str, AutoCloseable autoCloseable) {
        this.k = pj4Var;
        this.l = ty1Var;
        this.m = str;
        this.n = autoCloseable;
    }

    @Override // com.aibrowser.runtime.dj2
    public final pj4 Q() {
        pj4 pj4Var;
        synchronized (this.o) {
            if (this.p) {
                throw new IllegalStateException("closed");
            }
            pj4Var = this.k;
        }
        return pj4Var;
    }

    @Override // com.aibrowser.runtime.dj2
    public final wd0 W() {
        synchronized (this.o) {
            if (this.p) {
                throw new IllegalStateException("closed");
            }
            oz4 oz4Var = this.q;
            if (oz4Var != null) {
                return oz4Var;
            }
            oz4 oz4VarB = ms8.b(this.l.L(this.k));
            this.q = oz4VarB;
            return oz4VarB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.AutoCloseable
    public final void close() {
        AutoCloseable autoCloseable;
        synchronized (this.o) {
            this.p = true;
            oz4 oz4Var = this.q;
            if (oz4Var != null) {
                try {
                    oz4Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                autoCloseable = this.n;
                if (autoCloseable != null) {
                    try {
                        gt2.r(autoCloseable);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
            } else {
                autoCloseable = this.n;
                if (autoCloseable != null) {
                    gt2.r(autoCloseable);
                }
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.dj2
    public final ty1 getFileSystem() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.dj2
    public final el8 s() {
        return null;
    }
}
