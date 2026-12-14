package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yc0 {
    public final z72 a;
    public final z72 b;
    public final z72 c;
    public final z72 d;
    public final z72 e;

    public yc0(z72 z72Var, z72 z72Var2, z72 z72Var3, z72 z72Var4, z72 z72Var5) {
        z72Var.getClass();
        z72Var2.getClass();
        z72Var3.getClass();
        z72Var4.getClass();
        z72Var5.getClass();
        this.a = z72Var;
        this.b = z72Var2;
        this.c = z72Var3;
        this.d = z72Var4;
        this.e = z72Var5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc0)) {
            return false;
        }
        yc0 yc0Var = (yc0) obj;
        return qp2.o(this.a, yc0Var.a) && qp2.o(this.b, yc0Var.b) && qp2.o(this.c, yc0Var.c) && qp2.o(this.d, yc0Var.d) && qp2.o(this.e, yc0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + l8.d(this.d, l8.d(this.c, l8.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "BrowserToolActions(onVoiceSearch=" + this.a + ", onScanQr=" + this.b + ", onShowQr=" + this.c + ", onReadAloud=" + this.d + ", onStopReading=" + this.e + ")";
    }
}
