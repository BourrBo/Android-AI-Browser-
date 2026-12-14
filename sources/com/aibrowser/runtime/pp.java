package com.aibrowser.runtime;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pp implements f01, co3 {
    public final /* synthetic */ wp k;

    public /* synthetic */ pp(wp wpVar) {
        this.k = wpVar;
    }

    @Override // com.aibrowser.runtime.co3
    public boolean M(gn3 gn3Var) {
        Window.Callback callback;
        if (gn3Var != gn3Var.k()) {
            return true;
        }
        wp wpVar = this.k;
        if (!wpVar.N || (callback = wpVar.v.getCallback()) == null || wpVar.Y) {
            return true;
        }
        callback.onMenuOpened(108, gn3Var);
        return true;
    }

    @Override // com.aibrowser.runtime.co3
    public void a(gn3 gn3Var, boolean z) {
        vp vpVar;
        gn3 gn3VarK = gn3Var.k();
        int i = 0;
        boolean z2 = gn3VarK != gn3Var;
        if (z2) {
            gn3Var = gn3VarK;
        }
        wp wpVar = this.k;
        vp[] vpVarArr = wpVar.T;
        int length = vpVarArr != null ? vpVarArr.length : 0;
        while (true) {
            if (i < length) {
                vpVar = vpVarArr[i];
                if (vpVar != null && vpVar.h == gn3Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                vpVar = null;
                break;
            }
        }
        if (vpVar != null) {
            if (!z2) {
                wpVar.t(vpVar, z);
            } else {
                wpVar.r(vpVar.a, vpVar, gn3VarK);
                wpVar.t(vpVar, true);
            }
        }
    }
}
