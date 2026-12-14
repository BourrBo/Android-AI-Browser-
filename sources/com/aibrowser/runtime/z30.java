package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z30 implements ab5 {
    public final /* synthetic */ byte k;
    public final ab5 l;

    public /* synthetic */ z30(ab5 ab5Var, byte b) {
        this.k = b;
        this.l = ab5Var;
    }

    @Override // com.aibrowser.runtime.ab5
    public final String F(int i) {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.F(i);
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final int U() {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                break;
        }
        return ab5Var.U();
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean Y() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.Y();
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void c(long j, int i) {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                ab5Var.c(j, i);
                break;
            default:
                ab5Var.c(j, i);
                break;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                ab5 ab5Var = this.l;
                ab5Var.reset();
                ab5Var.k();
                return;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void f(int i, byte[] bArr) {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                bArr.getClass();
                ab5Var.f(i, bArr);
                break;
            default:
                bArr.getClass();
                ab5Var.f(i, bArr);
                break;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void g(int i) {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                ab5Var.g(i);
                break;
            default:
                ab5Var.g(i);
                break;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final byte[] getBlob(int i) {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.getBlob(i);
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final int getColumnCount() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.getColumnCount();
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final String getColumnName(int i) {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.getColumnName(i);
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final long getLong(int i) {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.getLong(i);
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean isNull(int i) {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.l.isNull(i);
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void k() {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                ab5Var.k();
                break;
            default:
                ab5Var.k();
                break;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void reset() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                this.l.reset();
                return;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void u(int i, String str) {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                str.getClass();
                ab5Var.u(i, str);
                break;
            default:
                str.getClass();
                ab5Var.u(i, str);
                break;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean v() {
        byte b = this.k;
        ab5 ab5Var = this.l;
        switch (b) {
            case 0:
                break;
        }
        return ab5Var.v();
    }
}
