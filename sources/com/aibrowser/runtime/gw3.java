package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gw3 extends cw3 {
    public final qx3 g;
    public final Object h;
    public final ArrayList i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw3(qx3 qx3Var, Object obj, Map map) {
        super(qx3Var.b(qu2.u(kw3.class)), null, map);
        qx3Var.getClass();
        obj.getClass();
        map.getClass();
        this.i = new ArrayList();
        this.g = qx3Var;
        this.h = obj;
    }

    public final fw3 c() {
        int iHashCode;
        fw3 fw3Var = (fw3) super.a();
        iw3 iw3Var = fw3Var.p;
        iw3Var.getClass();
        for (bw3 bw3Var : this.i) {
            if (bw3Var != null) {
                ax5 ax5Var = iw3Var.b;
                fw3 fw3Var2 = iw3Var.a;
                ew3 ew3Var = fw3Var2.l;
                ew3 ew3Var2 = bw3Var.l;
                int i = ew3Var2.a;
                String str = (String) ew3Var2.e;
                if (i == 0 && str == null) {
                    lw.n("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                    return null;
                }
                String str2 = (String) ew3Var.e;
                if (str2 != null && qp2.o(str, str2)) {
                    zu3.t("Destination ", bw3Var, " cannot have the same route as graph ", fw3Var2);
                    return null;
                }
                if (i == ew3Var.a) {
                    zu3.t("Destination ", bw3Var, " cannot have the same id as graph ", fw3Var2);
                    return null;
                }
                bw3 bw3Var2 = (bw3) qp2.z(ax5Var, i);
                if (bw3Var2 == bw3Var) {
                    continue;
                } else {
                    if (bw3Var.m != null) {
                        lw.r("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                        return null;
                    }
                    if (bw3Var2 != null) {
                        bw3Var2.m = null;
                    }
                    bw3Var.m = fw3Var2;
                    ax5Var.d(ew3Var2.a, bw3Var);
                }
            }
        }
        Object obj = this.h;
        if (obj == null) {
            if (this.c != null) {
                lw.r("You must set a start destination route");
                return null;
            }
            lw.r("You must set a start destination id");
            return null;
        }
        zz2 zz2VarH = qu2.H(f35.a.b(obj.getClass()));
        rm1 rm1Var = new rm1(obj, (byte) 15);
        int iP = fo2.p(zz2VarH);
        bw3 bw3VarA = iw3Var.a(iP);
        if (bw3VarA == null) {
            zu3.e(ps4.l("Cannot find startDestination ", zz2VarH.d().a(), " from NavGraph. Ensure the starting NavDestination was added with route from KClass."));
            return null;
        }
        String str3 = (String) rm1Var.A(bw3VarA);
        fw3 fw3Var3 = iw3Var.a;
        if (str3 != null) {
            if (str3.equals((String) fw3Var3.l.e)) {
                zu3.t("Start destination ", str3, " cannot use the same route as the graph ", fw3Var3);
            } else if (j06.o0(str3)) {
                lw.n("Cannot have an empty start destination route");
            } else {
                int i2 = bw3.o;
                iHashCode = "android-app://androidx.navigation/".concat(str3).hashCode();
            }
            iw3Var.c = iP;
            return fw3Var;
        }
        iHashCode = 0;
        iw3Var.c = iHashCode;
        iw3Var.e = str3;
        iw3Var.c = iP;
        return fw3Var;
    }
}
