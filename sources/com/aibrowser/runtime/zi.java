package com.aibrowser.runtime;

import android.view.ActionMode;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zi implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ zi(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Object obj = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                bj bjVar = (bj) obj3;
                yi yiVar = (yi) obj;
                ActionMode actionModeStartActionMode = bjVar.a.startActionMode(new c12((xi) obj2), 1);
                bjVar.h = actionModeStartActionMode;
                if (actionModeStartActionMode == null) {
                    yiVar.close();
                }
                break;
            case 1:
                fk0 fk0Var = (fk0) obj2;
                s55 s55Var = (s55) obj;
                ca1 ca1Var = (ca1) ((ba1) obj3).m;
                if (!ca1Var.l.b()) {
                    fk0Var.l(ca1Var, s55Var);
                } else {
                    fk0Var.g(ca1Var, new IOException("Canceled"));
                }
                break;
            default:
                ((fk0) obj2).g((ca1) ((ba1) obj3).m, (Throwable) obj);
                break;
        }
    }
}
