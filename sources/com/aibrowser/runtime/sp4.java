package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp4 implements ab5 {
    public final ab5 k;
    public final long l;
    public final /* synthetic */ yp4 m;

    public sp4(yp4 yp4Var, ab5 ab5Var) {
        ab5Var.getClass();
        this.m = yp4Var;
        this.k = ab5Var;
        this.l = u78.c();
    }

    @Override // com.aibrowser.runtime.ab5
    public final String F(int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.F(i);
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean Y() {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.Y();
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final void c(long j, int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.c(j, i);
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.close();
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void f(int i, byte[] bArr) {
        bArr.getClass();
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.f(i, bArr);
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void g(int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.g(i);
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final byte[] getBlob(int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.getBlob(i);
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final int getColumnCount() {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.getColumnCount();
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final String getColumnName(int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.getColumnName(i);
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final long getLong(int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.getLong(i);
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean isNull(int i) {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            return this.k.isNull(i);
        }
        ir7.i(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final void k() {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.k();
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void reset() {
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.reset();
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void u(int i, String str) {
        str.getClass();
        if (this.m.e) {
            ir7.i(21, "Statement is recycled");
            throw null;
        }
        if (this.l == u78.c()) {
            this.k.u(i, str);
        } else {
            ir7.i(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
