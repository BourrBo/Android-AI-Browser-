package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qp extends ib8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.ib8, com.aibrowser.runtime.us6
    public void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((np) obj).l.E.setVisibility(0);
                break;
            case 1:
                wp wpVar = (wp) obj;
                wpVar.E.setVisibility(0);
                if (wpVar.E.getParent() instanceof View) {
                    View view = (View) wpVar.E.getParent();
                    WeakHashMap weakHashMap = xr6.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.us6
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wp wpVar = ((np) obj).l;
                wpVar.E.setAlpha(1.0f);
                wpVar.H.d(null);
                wpVar.H = null;
                break;
            case 1:
                wp wpVar2 = (wp) obj;
                wpVar2.E.setAlpha(1.0f);
                wpVar2.H.d(null);
                wpVar2.H = null;
                break;
            default:
                wp wpVar3 = (wp) ((eh0) obj).m;
                wpVar3.E.setVisibility(8);
                PopupWindow popupWindow = wpVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (wpVar3.E.getParent() instanceof View) {
                    View view = (View) wpVar3.E.getParent();
                    WeakHashMap weakHashMap = xr6.a;
                    view.requestApplyInsets();
                }
                wpVar3.E.e();
                wpVar3.H.d(null);
                wpVar3.H = null;
                ViewGroup viewGroup = wpVar3.J;
                WeakHashMap weakHashMap2 = xr6.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }
}
