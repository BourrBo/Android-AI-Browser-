package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fy2 {
    public static final fy2 j = new fy2(null, null, null, null, lq1.k, false, false, false, false);
    public final h03 a;
    public final eq3 b;
    public final Boolean c;
    public final yy2 d;
    public final List e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public fy2(h03 h03Var, eq3 eq3Var, Boolean bool, yy2 yy2Var, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = h03Var;
        this.b = eq3Var;
        this.c = bool;
        this.d = yy2Var;
        this.e = list;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public static fy2 a(fy2 fy2Var, h03 h03Var, eq3 eq3Var, Boolean bool, yy2 yy2Var, List list, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            h03Var = fy2Var.a;
        }
        h03 h03Var2 = h03Var;
        if ((i & 2) != 0) {
            eq3Var = fy2Var.b;
        }
        eq3 eq3Var2 = eq3Var;
        if ((i & 4) != 0) {
            bool = fy2Var.c;
        }
        Boolean bool2 = bool;
        if ((i & 8) != 0) {
            yy2Var = fy2Var.d;
        }
        yy2 yy2Var2 = yy2Var;
        if ((i & 16) != 0) {
            list = fy2Var.e;
        }
        List list2 = list;
        boolean z5 = (i & 32) != 0 ? fy2Var.f : z;
        boolean z6 = (i & 64) != 0 ? fy2Var.g : z2;
        boolean z7 = (i & 128) != 0 ? fy2Var.h : z3;
        boolean z8 = (i & 256) != 0 ? fy2Var.i : z4;
        fy2Var.getClass();
        list2.getClass();
        return new fy2(h03Var2, eq3Var2, bool2, yy2Var2, list2, z5, z6, z7, z8);
    }

    public final h03 b(String str, List list) {
        h03 h03Var;
        str.getClass();
        h03 h03VarG = jx1.g(this.e, list);
        h03 h03Var2 = this.a;
        if (h03VarG != null) {
            h03 h03Var3 = h03Var2 == null ? h03.c : h03Var2;
            Map map = h03VarG.a;
            h03Var3.getClass();
            Map map2 = h03Var3.a;
            boolean z = h03VarG.b || h03Var3.b;
            if (map.isEmpty()) {
                h03Var = h03Var3.a(z);
            } else if (map2.isEmpty()) {
                h03Var = h03VarG.a(z);
            } else {
                LinkedHashSet linkedHashSetI0 = is0.I0(map.keySet(), map2.keySet());
                if (!linkedHashSetI0.isEmpty()) {
                    zu3.p("Substitutors must not have intersecting keys: ", is0.L0(linkedHashSetI0, null, null, null, null, 63), ". Member: ", str);
                    return null;
                }
                h03Var = new h03(il3.V(map, map2), z);
            }
            if (h03Var != null) {
                return h03Var;
            }
        }
        return h03Var2 == null ? h03.c : h03Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fy2)) {
            return false;
        }
        fy2 fy2Var = (fy2) obj;
        return qp2.o(this.a, fy2Var.a) && this.b == fy2Var.b && qp2.o(this.c, fy2Var.c) && qp2.o(this.d, fy2Var.d) && this.e.equals(fy2Var.e) && this.f == fy2Var.f && this.g == fy2Var.g && this.h == fy2Var.h && this.i == fy2Var.i;
    }

    public final int hashCode() {
        h03 h03Var = this.a;
        int iHashCode = (h03Var == null ? 0 : h03Var.hashCode()) * 31;
        eq3 eq3Var = this.b;
        int iHashCode2 = (iHashCode + (eq3Var == null ? 0 : eq3Var.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        yy2 yy2Var = this.d;
        return Boolean.hashCode(this.i) + gt2.f(gt2.f(gt2.f(gt2.e((iHashCode3 + (yy2Var != null ? yy2Var.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        return "KCallableOverriddenStorage(classTypeParametersSubstitutor=" + this.a + ", modality=" + this.b + ", isStatic=" + this.c + ", originalContainerIfFakeOverride=" + this.d + ", originalCallableTypeParameters=" + this.e + ", forceIsExternal=" + this.f + ", forceIsOperator=" + this.g + ", forceIsInfix=" + this.h + ", forceIsInline=" + this.i + ')';
    }
}
