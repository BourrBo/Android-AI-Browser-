package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wf3 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ag3 l;

    public /* synthetic */ wf3(ag3 ag3Var, byte b) {
        this.k = b;
        this.l = ag3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        ag3 ag3Var = this.l;
        switch (b) {
            case 0:
                nn1 nn1Var = ag3Var.m;
                if (nn1Var != null) {
                    nn1Var.setListSelectionHidden(true);
                    nn1Var.requestLayout();
                }
                break;
            default:
                nn1 nn1Var2 = ag3Var.m;
                if (nn1Var2 != null && nn1Var2.isAttachedToWindow() && ag3Var.m.getCount() > ag3Var.m.getChildCount() && ag3Var.m.getChildCount() <= ag3Var.w) {
                    ag3Var.I.setInputMethodMode(2);
                    ag3Var.h();
                    break;
                }
                break;
        }
    }
}
