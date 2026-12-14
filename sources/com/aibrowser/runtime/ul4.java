package com.aibrowser.runtime;

import android.app.Application;
import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ul4 {
    public static final ul4 c = new ul4(vq1.m, new vm0((byte) 13));
    public final vm0 a;
    public final zt4 b;

    public ul4(vq1 vq1Var, vm0 vm0Var) {
        zt4 zt4Var;
        this.a = vm0Var;
        if (vq1Var.l) {
            zt4Var = vq1.n;
        } else {
            int iMyPid = Process.myPid();
            String processName = Application.getProcessName();
            synchronized (vq1Var.k) {
                if (!vq1Var.l) {
                    vq1.n = new zt4(vq1Var, iMyPid, processName);
                    vq1Var.l = true;
                }
            }
            zt4Var = vq1.n;
        }
        this.b = zt4Var;
    }
}
