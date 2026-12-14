package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qo5 {
    public final g84 a;
    public final g84 b;
    public final g84 c;
    public final g84 d;

    public qo5(g84 g84Var, g84 g84Var2, g84 g84Var3, g84 g84Var4) {
        g84Var.getClass();
        g84Var2.getClass();
        g84Var3.getClass();
        g84Var4.getClass();
        this.a = g84Var;
        this.b = g84Var2;
        this.c = g84Var3;
        this.d = g84Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo5)) {
            return false;
        }
        qo5 qo5Var = (qo5) obj;
        return qp2.o(this.a, qo5Var.a) && qp2.o(this.b, qo5Var.b) && qp2.o(this.c, qo5Var.c) && qp2.o(this.d, qo5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SettingsResultLaunchers(create=" + this.a + ", open=" + this.b + ", notifications=" + this.c + ", settings=" + this.d + ")";
    }
}
