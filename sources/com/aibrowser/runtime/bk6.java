package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk6 implements a03 {
    public final vy2 k;
    public final List l;
    public final a03 m;
    public final int n;

    public bk6(vy2 vy2Var, List list, a03 a03Var, int i) {
        vy2Var.getClass();
        list.getClass();
        this.k = vy2Var;
        this.l = list;
        this.m = a03Var;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.a03
    public final List I() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.a03
    public final vy2 J() {
        return this.k;
    }

    public final String a(boolean z) {
        String name;
        vy2 vy2Var = this.k;
        gy2 gy2Var = vy2Var instanceof gy2 ? (gy2) vy2Var : null;
        Class clsM = gy2Var != null ? hw2.m(gy2Var) : null;
        if (clsM == null) {
            name = vy2Var.toString();
        } else if ((this.n & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsM.isArray()) {
            name = (z && clsM.isPrimitive()) ? hw2.n((gy2) vy2Var).getName() : clsM.getName();
        } else if (clsM.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsM.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsM.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsM.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsM.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsM.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsM.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsM.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        String str = name + (this.l.isEmpty() ? "" : is0.L0(this.l, ", ", "<", ">", new ak6(this), 24)) + (z() ? "?" : "");
        a03 a03Var = this.m;
        if (a03Var instanceof bk6) {
            String strA = ((bk6) a03Var).a(true);
            if (!strA.equals(str)) {
                if (strA.equals(str.concat("?"))) {
                    return str.concat("!");
                }
                return "(" + str + ".." + strA + ')';
            }
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bk6)) {
            return false;
        }
        bk6 bk6Var = (bk6) obj;
        return qp2.o(this.k, bk6Var.k) && qp2.o(this.l, bk6Var.l) && qp2.o(this.m, bk6Var.m) && this.n == bk6Var.n;
    }

    public final int f() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.n) + gt2.e(this.k.hashCode() * 31, 31, this.l);
    }

    public final String toString() {
        return a(false).concat(" (Kotlin reflection is not available)");
    }

    public final a03 w() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.a03
    public final boolean z() {
        return (this.n & 1) != 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bk6(vy2 vy2Var, List list, boolean z) {
        this(vy2Var, list, null, z ? 1 : 0);
        vy2Var.getClass();
        list.getClass();
    }
}
