package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qx3 {
    public static final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(px3 px3Var) {
        px3Var.getClass();
        String strU = qu2.u(px3Var.getClass());
        if (strU.length() <= 0) {
            lw.n("navigator name cannot be an empty string");
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        px3 px3Var2 = (px3) linkedHashMap.get(strU);
        if (qp2.o(px3Var2, px3Var)) {
            return;
        }
        if (px3Var2 != null && px3Var2.b) {
            zu3.p("Navigator ", px3Var, " is replacing an already attached ", px3Var2);
        } else if (px3Var.b) {
            lw.p("Navigator ", px3Var, " is already attached to another NavController");
        }
    }

    public final px3 b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            lw.n("navigator name cannot be an empty string");
            return null;
        }
        px3 px3Var = (px3) this.a.get(str);
        if (px3Var != null) {
            return px3Var;
        }
        lw.r(ps4.l("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        return null;
    }
}
