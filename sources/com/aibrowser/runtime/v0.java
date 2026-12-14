package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v0 implements ec1, n02, bs5, si6, a03 {
    public final a35 k;

    public v0(z72 z72Var) {
        a35 a35VarA = null;
        a35 a35Var = z72Var instanceof a35 ? (a35) z72Var : null;
        if (a35Var != null) {
            a35VarA = a35Var;
        } else if (z72Var != null) {
            a35VarA = en7.a(null, z72Var);
        }
        this.k = a35VarA;
    }

    public boolean A() {
        return false;
    }

    public boolean F() {
        return false;
    }

    public boolean K() {
        return false;
    }

    public v0 O() {
        return null;
    }

    public v0 P(boolean z) {
        if (!z) {
            return this;
        }
        bv1.y("Definitely not null captured type is not supported yet: ", this);
        return null;
    }

    public abstract v0 S(boolean z);

    public v0 T() {
        return null;
    }

    public a03 a() {
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v0) && z38.c(pm8.u, this, (w43) obj);
    }

    public gy2 f() {
        return null;
    }

    public int hashCode() {
        vy2 vy2VarJ = J();
        int iHashCode = vy2VarJ != null ? vy2VarJ.hashCode() : 0;
        return Boolean.hashCode(z()) + ((I().hashCode() + (iHashCode * 31)) * 31);
    }

    public String toString() {
        return sr8.u(this, false);
    }

    public boolean w() {
        return false;
    }
}
