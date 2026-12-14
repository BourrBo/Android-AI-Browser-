package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pv3 implements od3, ns6, yd2, jc5 {
    public final cw k;
    public bw3 l;
    public final Bundle m;
    public cd3 n;
    public final ex3 o;
    public final String p;
    public final Bundle q;
    public boolean s;
    public cd3 w;
    public final gm2 r = new gm2(new ic5(this, new ai(this, 29)));
    public final o36 t = new o36(new ol3((byte) 1));
    public final rd3 u = new rd3(this, true);
    public final o36 v = new o36(new ol3((byte) 2));

    public pv3(cw cwVar, bw3 bw3Var, Bundle bundle, cd3 cd3Var, ex3 ex3Var, String str, Bundle bundle2) {
        this.k = cwVar;
        this.l = bw3Var;
        this.m = bundle;
        this.n = cd3Var;
        this.o = ex3Var;
        this.p = str;
        this.q = bundle2;
        new o36(new ai(this, (byte) 16));
        this.w = cd3.l;
    }

    public final Bundle b() {
        Bundle bundle = this.m;
        if (bundle == null) {
            return null;
        }
        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        bundleB.putAll(bundle);
        return bundleB;
    }

    public final void c() {
        if (!this.s) {
            gm2 gm2Var = this.r;
            ((ic5) gm2Var.k).a();
            this.s = true;
            if (this.o != null) {
                y75.w(this);
            }
            gm2Var.G(this.q);
        }
        int iOrdinal = this.n.ordinal();
        int iOrdinal2 = this.w.ordinal();
        rd3 rd3Var = this.u;
        if (iOrdinal < iOrdinal2) {
            rd3Var.g(this.n);
        } else {
            rd3Var.g(this.w);
        }
    }

    @Override // com.aibrowser.runtime.yd2
    public final ks6 d() {
        return (lc5) this.t.getValue();
    }

    @Override // com.aibrowser.runtime.yd2
    public final bt3 e() {
        bt3 bt3Var = new bt3(0);
        lr0 lr0Var = y75.J;
        LinkedHashMap linkedHashMap = bt3Var.a;
        linkedHashMap.put(lr0Var, this);
        linkedHashMap.put(y75.K, this);
        Bundle bundleB = b();
        if (bundleB != null) {
            linkedHashMap.put(y75.L, bundleB);
        }
        rr8.b(bt3Var, this.k);
        return bt3Var;
    }

    public final boolean equals(Object obj) {
        boolean zC;
        if (obj != null && (obj instanceof pv3)) {
            pv3 pv3Var = (pv3) obj;
            Bundle bundle = pv3Var.m;
            Bundle bundle2 = this.m;
            if (qp2.o(bundle2, bundle)) {
                zC = true;
            } else {
                zC = (bundle2 == null || bundle == null) ? false : js7.c(bundle2, bundle);
            }
            if (this.p.equals(pv3Var.p) && qp2.o(this.l, pv3Var.l) && qp2.o(this.u, pv3Var.u) && ((gm2) this.r.l) == ((gm2) pv3Var.r.l) && zC) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ns6
    public final ms6 f() {
        if (!this.s) {
            lw.r("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (this.u.i == cd3.k) {
            lw.r("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        ex3 ex3Var = this.o;
        if (ex3Var != null) {
            return ((ln3) ex3Var).m(this.p);
        }
        lw.r("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.l.hashCode() + (this.p.hashCode() * 31);
        Bundle bundle = this.m;
        if (bundle != null) {
            iHashCode = (iHashCode * 31) + js7.d(bundle);
        }
        int iHashCode2 = this.u.hashCode();
        return ((gm2) this.r.l).hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        return (gm2) this.r.l;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return this.u;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f35.a.b(sb.getClass()).C());
        sb.append("(" + this.p + ")");
        sb.append(" destination=");
        sb.append(this.l);
        return sb.toString();
    }
}
