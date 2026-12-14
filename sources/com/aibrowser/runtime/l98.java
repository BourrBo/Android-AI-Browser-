package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l98 {
    public static final v0 a(a03 a03Var, a03 a03Var2, boolean z) {
        s43 s43VarA;
        a03Var.getClass();
        a03Var2.getClass();
        if (!v36.a) {
            v0 v0Var = (v0) a03Var;
            v0 v0Var2 = (v0) a03Var2;
            return v0Var.equals(v0Var2) ? v0Var : new j02(v0Var, v0Var2, z, null);
        }
        s43 s43Var = ((cf1) a03Var).l;
        s43Var.getClass();
        zr5 zr5Var = (zr5) s43Var;
        s43 s43Var2 = ((cf1) a03Var2).l;
        s43Var2.getClass();
        zr5 zr5Var2 = (zr5) s43Var2;
        if (z) {
            s43VarA = new yy4(zr5Var, zr5Var2);
            u43.a.b(zr5Var, zr5Var2);
        } else {
            s43VarA = yo8.a(zr5Var, zr5Var2);
        }
        return new cf1(s43VarA, null, false);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }
}
