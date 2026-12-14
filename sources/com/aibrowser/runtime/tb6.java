package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tb6 {
    public final ww5 a;
    public final ww5 b;
    public final ww5 c;
    public final ww5 d;

    public tb6(ww5 ww5Var, ww5 ww5Var2, ww5 ww5Var3, ww5 ww5Var4) {
        this.a = ww5Var;
        this.b = ww5Var2;
        this.c = ww5Var3;
        this.d = ww5Var4;
    }

    public final ww5 a() {
        return this.b;
    }

    public final ww5 b() {
        return this.c;
    }

    public final ww5 c() {
        return this.d;
    }

    public final ww5 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof tb6)) {
            return false;
        }
        tb6 tb6Var = (tb6) obj;
        return qp2.o(this.a, tb6Var.a) && qp2.o(this.b, tb6Var.b) && qp2.o(this.c, tb6Var.c) && qp2.o(this.d, tb6Var.d);
    }

    public final int hashCode() {
        ww5 ww5Var = this.a;
        int iHashCode = (ww5Var != null ? ww5Var.hashCode() : 0) * 31;
        ww5 ww5Var2 = this.b;
        int iHashCode2 = (iHashCode + (ww5Var2 != null ? ww5Var2.hashCode() : 0)) * 31;
        ww5 ww5Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (ww5Var3 != null ? ww5Var3.hashCode() : 0)) * 31;
        ww5 ww5Var4 = this.d;
        return iHashCode3 + (ww5Var4 != null ? ww5Var4.hashCode() : 0);
    }
}
