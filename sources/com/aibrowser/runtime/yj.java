package com.aibrowser.runtime;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yj implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bs6 l;

    public /* synthetic */ yj(bs6 bs6Var, byte b) {
        this.k = b;
        this.l = bs6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean zDispatchTouchEvent;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bs6 bs6Var = this.l;
        switch (b) {
            case 0:
                bs6Var.A = (k82) obj;
                return nm6Var;
            case 1:
                q84 q84Var = (q84) obj;
                sd sdVar = q84Var instanceof sd ? (sd) q84Var : null;
                if (sdVar != null) {
                    sdVar.getAndroidViewsHandler$ui().removeViewInLayout(bs6Var);
                    pj6.Q(sdVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(sdVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(bs6Var));
                    bs6Var.setImportantForAccessibility(0);
                }
                bs6Var.removeAllViewsInLayout();
                return nm6Var;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        zDispatchTouchEvent = bs6Var.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = bs6Var.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
