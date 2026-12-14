package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ lq(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                tq tqVar = (tq) obj;
                if (!tqVar.getInternalPopup().b()) {
                    tqVar.p.n(tqVar.getTextDirection(), tqVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = tqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                qq qqVar = (qq) obj;
                tq tqVar2 = qqVar.N;
                if (tqVar2.isAttachedToWindow() && tqVar2.getGlobalVisibleRect(qqVar.L)) {
                    qqVar.r();
                    qqVar.h();
                } else {
                    qqVar.dismiss();
                }
                break;
            case 2:
                rm0 rm0Var = (rm0) obj;
                ArrayList arrayList = rm0Var.r;
                if (rm0Var.b() && arrayList.size() > 0 && !((qm0) arrayList.get(0)).a.H) {
                    View view = rm0Var.y;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((qm0) it.next()).a.h();
                        }
                    } else {
                        rm0Var.dismiss();
                    }
                    break;
                }
                break;
            default:
                cy5 cy5Var = (cy5) obj;
                zn3 zn3Var = cy5Var.r;
                if (cy5Var.b() && !zn3Var.H) {
                    View view2 = cy5Var.w;
                    if (view2 != null && view2.isShown()) {
                        zn3Var.h();
                    } else {
                        cy5Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
