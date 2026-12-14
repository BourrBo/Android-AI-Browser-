package com.aibrowser.runtime;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xj implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bs6 l;
    public final /* synthetic */ i63 m;

    public /* synthetic */ xj(bs6 bs6Var, i63 i63Var, byte b) {
        this.k = b;
        this.l = bs6Var;
        this.m = i63Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        WindowInsets windowInsetsB;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        i63 i63Var = this.m;
        bs6 bs6Var = this.l;
        switch (b) {
            case 0:
                f41.a(bs6Var, i63Var);
                ((sd) bs6Var.m).N = true;
                int[] iArr = bs6Var.x;
                int i = iArr[0];
                int i2 = iArr[1];
                View view = bs6Var.l;
                view.getLocationOnScreen(iArr);
                long j = bs6Var.y;
                long jP = ((o53) obj).p();
                bs6Var.y = jP;
                mw6 mw6Var = bs6Var.z;
                if (mw6Var != null && ((i != iArr[0] || i2 != iArr[1] || !eo2.a(j, jP)) && (windowInsetsB = bs6Var.k(mw6Var).b()) != null)) {
                    view.dispatchApplyWindowInsets(windowInsetsB);
                }
                break;
            case 1:
                View view2 = bs6Var.l;
                q84 q84Var = (q84) obj;
                sd sdVar = q84Var instanceof sd ? (sd) q84Var : null;
                if (sdVar != null) {
                    sdVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().put(bs6Var, i63Var);
                    sdVar.getAndroidViewsHandler$ui().addView(bs6Var);
                    sdVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(i63Var, bs6Var);
                    bs6Var.setImportantForAccessibility(1);
                    xr6.e(bs6Var, new md(sdVar, i63Var, sdVar));
                }
                if (view2.getParent() != bs6Var) {
                    bs6Var.addView(view2);
                }
                break;
            default:
                f41.a(bs6Var, i63Var);
                break;
        }
        return nm6Var;
    }
}
