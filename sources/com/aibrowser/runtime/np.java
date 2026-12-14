package com.aibrowser.runtime;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class np implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ wp l;

    public /* synthetic */ np(wp wpVar, byte b) {
        this.k = b;
        this.l = wpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.k;
        wp wpVar = this.l;
        switch (b) {
            case 0:
                if ((wpVar.h0 & 1) != 0) {
                    wpVar.w(0);
                }
                if ((wpVar.h0 & 4096) != 0) {
                    wpVar.w(108);
                }
                wpVar.g0 = false;
                wpVar.h0 = 0;
                break;
            default:
                wpVar.F.showAtLocation(wpVar.E, 55, 0, 0);
                rs6 rs6Var = wpVar.H;
                if (rs6Var != null) {
                    rs6Var.b();
                }
                if (wpVar.I && (viewGroup = wpVar.J) != null && viewGroup.isLaidOut()) {
                    wpVar.E.setAlpha(0.0f);
                    rs6 rs6VarA = xr6.a(wpVar.E);
                    rs6VarA.a(1.0f);
                    wpVar.H = rs6VarA;
                    rs6VarA.d(new qp(this, (byte) 0));
                } else {
                    wpVar.E.setAlpha(1.0f);
                    wpVar.E.setVisibility(0);
                }
                break;
        }
    }
}
