package com.aibrowser.runtime;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tn6 implements Runnable {
    public final zz k;
    public final h00 l;
    public final int m;
    public final Runnable n;

    public tn6(zz zzVar, h00 h00Var, int i, Runnable runnable) {
        this.k = zzVar;
        this.l = h00Var;
        this.m = i;
        this.n = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zz zzVar = this.k;
        za5 za5Var = (za5) zzVar.q;
        h00 h00Var = this.l;
        int i = this.m;
        Runnable runnable = this.n;
        try {
            za5 za5Var2 = (za5) zzVar.n;
            za5Var2.getClass();
            za5Var.j(new fr2(za5Var2, (byte) 27));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) zzVar.l).getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                za5Var.j(new yf((byte) 8, i, zzVar, h00Var));
            } else {
                zzVar.e(h00Var, i);
            }
        } catch (m36 unused) {
            ((oz5) zzVar.o).G(h00Var, i + 1, false);
        } finally {
            runnable.run();
        }
    }
}
