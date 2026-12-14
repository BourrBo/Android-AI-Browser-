package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xb5 implements ub5, jc5 {
    public final /* synthetic */ vb5 k;
    public rd3 l;
    public gm2 m;

    public xb5(vb5 vb5Var) {
        this.k = vb5Var;
        Object objE = vb5Var.e("com.aibrowser.runtime.gm2");
        Bundle bundle = objE instanceof Bundle ? (Bundle) objE : null;
        if (bundle != null && this.m == null) {
            gm2 gm2Var = new gm2(new ic5(this, new ai(this, (byte) 29)));
            this.m = gm2Var;
            gm2Var.G(bundle);
        }
        vb5Var.b(new ai(this, (byte) 27), "com.aibrowser.runtime.gm2");
    }

    @Override // com.aibrowser.runtime.ub5
    public final tb5 b(z72 z72Var, String str) {
        return this.k.b(z72Var, str);
    }

    @Override // com.aibrowser.runtime.ub5
    public final boolean c(Object obj) {
        return this.k.c(obj);
    }

    @Override // com.aibrowser.runtime.ub5
    public final Map d() {
        return this.k.d();
    }

    @Override // com.aibrowser.runtime.ub5
    public final Object e(String str) {
        return this.k.e(str);
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        gm2 gm2Var = this.m;
        if (gm2Var == null) {
            gm2 gm2Var2 = new gm2(new ic5(this, new ai(this, (byte) 29)));
            this.m = gm2Var2;
            gm2Var2.G(null);
            gm2Var = gm2Var2;
        }
        return (gm2) gm2Var.l;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        rd3 rd3Var = this.l;
        if (rd3Var != null) {
            return rd3Var;
        }
        rd3 rd3Var2 = new rd3(this, false);
        this.l = rd3Var2;
        return rd3Var2;
    }
}
