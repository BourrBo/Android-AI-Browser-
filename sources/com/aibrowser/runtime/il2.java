package com.aibrowser.runtime;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class il2 implements dj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ il2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((gl2) obj2).a.j((el2) obj);
                break;
            case 1:
                ((wb3) obj2).m.k(obj);
                break;
            case 2:
                ku3 ku3Var = (ku3) obj2;
                at4 at4Var = (at4) ku3Var.getValue();
                if (at4Var != null) {
                    zs4 zs4Var = new zs4(at4Var);
                    gt3 gt3Var = (gt3) obj;
                    if (gt3Var != null) {
                        gt3Var.b(zs4Var);
                    }
                    ku3Var.setValue(null);
                }
                break;
            case 3:
                ((pg6) obj2).k.remove((rg6) obj);
                break;
            case 4:
                pg6 pg6Var = (pg6) obj2;
                pg6Var.getClass();
                hg6 hg6Var = (hg6) ((ig6) obj).b.getValue();
                if (hg6Var != null) {
                    pg6Var.j.remove(hg6Var.k);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((pg6) obj2).j.remove((mg6) obj);
                break;
            default:
                qw6 qw6Var = (qw6) obj2;
                View view = (View) obj;
                int i = qw6Var.u - 1;
                qw6Var.u = i;
                if (i == 0) {
                    WeakHashMap weakHashMap = xr6.a;
                    rr6.c(view, null);
                    sv6.a(view, null);
                    view.removeOnAttachStateChangeListener(qw6Var.v);
                }
                break;
        }
    }
}
