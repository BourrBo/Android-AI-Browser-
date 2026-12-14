package com.aibrowser.runtime;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x88 {
    public static final void a(z72 z72Var, wg6 wg6Var, z92 z92Var, int i) {
        wg6 wg6Var2;
        wg6 wg6Var3;
        z72Var.getClass();
        z92Var.X(2043592686);
        int i2 = i | (z92Var.h(z72Var) ? 4 : 2) | 16;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                wg6Var3 = (wg6) vp2.B(f35.a.b(wg6.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
            } else {
                z92Var.Q();
                wg6Var3 = wg6Var;
            }
            z92Var.q();
            hw2.b(null, null, null, null, null, 0, 0L, 0L, null, ds3.e0(1433837695, new d8(wg6Var3, z72Var, qp2.y(wg6Var3.e, z92Var), (byte) 8), z92Var), z92Var, 805306368, 511);
            wg6Var2 = wg6Var3;
        } else {
            z92Var.Q();
            wg6Var2 = wg6Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 19, i, z72Var, wg6Var2);
        }
    }

    public static iy b() throws InterruptedException {
        oa oaVar = iy.h;
        iy iyVar = ((iy[]) oaVar.m)[1];
        if (iyVar == null) {
            long jNanoTime = System.nanoTime();
            iy.k.await(iy.l, TimeUnit.MILLISECONDS);
            if (((iy[]) oaVar.m)[1] != null || System.nanoTime() - jNanoTime < iy.m) {
                return null;
            }
            return iy.i;
        }
        long jNanoTime2 = iyVar.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            iy.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        oaVar.q(iyVar);
        iyVar.e = (byte) 2;
        return iyVar;
    }

    public static void c(iy iyVar) {
        if (iy.i == null) {
            iy.i = new iy();
            hy hyVar = new hy("Okio Watchdog");
            hyVar.setDaemon(true);
            hyVar.start();
        }
        long jNanoTime = System.nanoTime();
        long j = iyVar.c;
        boolean z = iyVar.a;
        if (j != 0 && z) {
            iyVar.g = Math.min(j, iyVar.c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            iyVar.g = jNanoTime + j;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            iyVar.g = iyVar.c();
        }
        oa oaVar = iy.h;
        int i = oaVar.l + 1;
        oaVar.l = i;
        iy[] iyVarArr = (iy[]) oaVar.m;
        if (i == iyVarArr.length) {
            iy[] iyVarArr2 = new iy[i * 2];
            ix.A0(iyVarArr, iyVarArr2, 0, 0, 14);
            oaVar.m = iyVarArr2;
        }
        oaVar.d(i, iyVar);
        if (iyVar.f == 1) {
            iy.k.signal();
        }
    }
}
