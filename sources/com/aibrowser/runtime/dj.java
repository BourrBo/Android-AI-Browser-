package com.aibrowser.runtime;

import android.view.ActionMode;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dj implements dj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dj(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bj bjVar = (bj) obj;
                ew5 ew5Var = bjVar.e;
                c44 c44Var = ew5Var.h;
                if (c44Var != null) {
                    c44Var.a();
                }
                ew5Var.a();
                ActionMode actionMode = bjVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                bjVar.h = null;
                break;
            case 1:
                k20 k20Var = (k20) ((l20) obj).c.getValue();
                if (k20Var != null) {
                    k20Var.close();
                }
                break;
            case 2:
                ((y96) obj).m();
                break;
            case 3:
                ((w93) obj).d = null;
                break;
            case 4:
                ka3 ka3Var = (ka3) obj;
                i53 i53Var = ka3Var.c;
                if (i53Var != null) {
                    i53Var.a = false;
                }
                ka3Var.c = null;
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                fa3 fa3Var = (fa3) obj;
                fa3Var.f = true;
                fa3Var.d = 0;
                fa3Var.b.k.remove(fa3Var);
                fa3 fa3Var2 = fa3Var.e;
                if (fa3Var2 != null) {
                    fa3Var2.b();
                }
                fa3Var.e = null;
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((o45) obj).d();
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((wj5) ((g83) obj)).E(null);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                pg6 pg6Var = (pg6) obj;
                pg6Var.i();
                pg6Var.a.v();
                break;
            default:
                rg6 rg6Var = (rg6) obj;
                rg6Var.i();
                rg6Var.a.v();
                break;
        }
    }
}
