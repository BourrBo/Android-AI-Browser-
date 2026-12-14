package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vx6 {
    public final Object a;
    public final boolean b;

    public vx6(Object obj, boolean z) {
        this.a = obj;
        this.b = z;
    }

    public static vx6 a(vx6 vx6Var, Object obj, boolean z, int i) {
        if ((i & 1) != 0) {
            obj = vx6Var.a;
        }
        if ((i & 2) != 0) {
            z = vx6Var.b;
        }
        vx6Var.getClass();
        return new vx6(obj, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vx6)) {
            return false;
        }
        vx6 vx6Var = (vx6) obj;
        return qp2.o(this.a, vx6Var.a) && this.b == vx6Var.b;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.b) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "WithMigrationStatus(qualifier=" + this.a + ", isForWarningOnly=" + this.b + ')';
    }
}
