package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e17 {
    public final r67 a;
    public final qd7 b;
    public final ac7 c;
    public final boolean d;

    public e17(r67 r67Var, qd7 qd7Var, ac7 ac7Var, boolean z) {
        this.a = r67Var;
        this.b = qd7Var;
        if (ac7Var == null) {
            zu3.f("Null lineBoxParcels");
            throw null;
        }
        this.c = ac7Var;
        this.d = z;
    }

    public static e17 a(r67 r67Var) {
        yb7 yb7Var = ac7.l;
        ec7 ec7Var = ec7.o;
        return new e17(r67Var, new qd7("", ec7Var), ec7Var, false);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e17) {
            e17 e17Var = (e17) obj;
            if (this.a.equals(e17Var.a) && this.b == e17Var.b && this.c.equals(e17Var.c) && this.d == e17Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.d ? 1237 : 1231) ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        String string2 = this.b.toString();
        String string3 = this.c.toString();
        StringBuilder sbR = ps4.r("VkpResults{status=", string, ", textParcel=", string2, ", lineBoxParcels=");
        sbR.append(string3);
        sbR.append(", fromColdCall=");
        sbR.append(this.d);
        sbR.append("}");
        return sbR.toString();
    }
}
