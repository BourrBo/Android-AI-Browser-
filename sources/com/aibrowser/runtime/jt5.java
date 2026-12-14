package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jt5 {
    public static final jt5 c;
    public final wh1 a;
    public final wh1 b;

    static {
        vh1 vh1Var = vh1.a;
        c = new jt5(vh1Var, vh1Var);
    }

    public jt5(wh1 wh1Var, wh1 wh1Var2) {
        this.a = wh1Var;
        this.b = wh1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt5)) {
            return false;
        }
        jt5 jt5Var = (jt5) obj;
        return this.a.equals(jt5Var.a) && this.b.equals(jt5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }
}
