package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pd4 extends va4 {
    public void e() {
        i94 i94Var = (i94) f().get(0);
        if (i94Var != null) {
            vh0 vh0Var = i94Var.k;
            if (i94Var.k() != null) {
                if (i94Var.k().d() == 0.0f && i94Var.k().i() == 0.0f) {
                    return;
                }
                ci0 ci0Var = ci0.C1;
                if (vh0Var.p0(ci0Var, 32) || vh0Var.p0(ci0Var, 2)) {
                    return;
                }
                Log.w("PdfBox-Android", "Appearance generation for signature fields not implemented here. You need to generate/update that manually, see the CreateVisibleSignature*.java files in the examples subproject of the source code download");
            }
        }
    }

    public final ArrayList f() {
        ArrayList arrayList = new ArrayList();
        ci0 ci0Var = ci0.F2;
        vh0 vh0Var = this.m;
        rh0 rh0Var = (rh0) vh0Var.l0(ci0Var);
        if (rh0Var == null) {
            arrayList.add(new i94(vh0Var));
            return arrayList;
        }
        ArrayList arrayList2 = rh0Var.k;
        if (arrayList2.size() > 0) {
            for (int i = 0; i < arrayList2.size(); i++) {
                th0 th0VarJ0 = rh0Var.j0(i);
                if (th0VarJ0 instanceof vh0) {
                    arrayList.add(new i94((vh0) th0VarJ0));
                }
            }
        }
        return arrayList;
    }
}
