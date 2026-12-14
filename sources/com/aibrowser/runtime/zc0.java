package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zc0 {
    public final yc0 a;
    public final ku3 b;

    public zc0(yc0 yc0Var, ku3 ku3Var) {
        ku3Var.getClass();
        this.a = yc0Var;
        this.b = ku3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc0)) {
            return false;
        }
        zc0 zc0Var = (zc0) obj;
        return this.a.equals(zc0Var.a) && qp2.o(this.b, zc0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BrowserToolEnvironment(actions=" + this.a + ", qrValue=" + this.b + ")";
    }
}
