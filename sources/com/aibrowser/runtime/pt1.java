package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pt1 {
    public static final pt1 b = new pt1(new qg6((dx1) null, (zt5) null, (bn0) null, (ed5) null, (LinkedHashMap) null, 127));
    public final qg6 a;

    public pt1(qg6 qg6Var) {
        this.a = qg6Var;
    }

    public final pt1 a(pt1 pt1Var) {
        dx1 dx1Var = pt1Var.a.a;
        if (dx1Var == null) {
            dx1Var = this.a.a;
        }
        qg6 qg6Var = pt1Var.a;
        zt5 zt5Var = qg6Var.b;
        if (zt5Var == null) {
            zt5Var = this.a.b;
        }
        bn0 bn0Var = qg6Var.c;
        if (bn0Var == null) {
            bn0Var = this.a.c;
        }
        ed5 ed5Var = qg6Var.d;
        if (ed5Var == null) {
            ed5Var = this.a.d;
        }
        return new pt1(new qg6(dx1Var, zt5Var, bn0Var, ed5Var, il3.V(this.a.f, qg6Var.f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pt1) && ((pt1) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        qg6 qg6Var = this.a;
        dx1 dx1Var = qg6Var.a;
        String string = dx1Var != null ? dx1Var.toString() : null;
        zt5 zt5Var = qg6Var.b;
        String string2 = zt5Var != null ? zt5Var.toString() : null;
        bn0 bn0Var = qg6Var.c;
        String string3 = bn0Var != null ? bn0Var.toString() : null;
        ed5 ed5Var = qg6Var.d;
        String string4 = ed5Var != null ? ed5Var.toString() : null;
        StringBuilder sbR = ps4.r("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - ");
        sbR.append(string3);
        sbR.append(", Scale - ");
        sbR.append(string4);
        sbR.append(", Veil - null");
        return sbR.toString();
    }
}
