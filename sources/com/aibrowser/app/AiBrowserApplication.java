package com.aibrowser.app;

import android.app.Application;
import android.content.Context;
import com.aibrowser.runtime.aj2;
import com.aibrowser.runtime.bw;
import com.aibrowser.runtime.d45;
import com.aibrowser.runtime.e11;
import com.aibrowser.runtime.f35;
import com.aibrowser.runtime.g11;
import com.aibrowser.runtime.g71;
import com.aibrowser.runtime.h7;
import com.aibrowser.runtime.ha2;
import com.aibrowser.runtime.hn7;
import com.aibrowser.runtime.hs1;
import com.aibrowser.runtime.kj5;
import com.aibrowser.runtime.ks8;
import com.aibrowser.runtime.o;
import com.aibrowser.runtime.od3;
import com.aibrowser.runtime.oz5;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.r34;
import com.aibrowser.runtime.rr;
import com.aibrowser.runtime.s6;
import com.aibrowser.runtime.sx4;
import com.aibrowser.runtime.t6;
import com.aibrowser.runtime.t60;
import com.aibrowser.runtime.ts5;
import com.aibrowser.runtime.u6;
import com.aibrowser.runtime.ui1;
import com.aibrowser.runtime.ut4;
import com.aibrowser.runtime.va1;
import com.aibrowser.runtime.vn6;
import com.aibrowser.runtime.vp2;
import com.aibrowser.runtime.w;
import com.aibrowser.runtime.wr1;
import com.aibrowser.runtime.xj1;
import com.aibrowser.runtime.z41;
import com.aibrowser.runtime.zz4;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class AiBrowserApplication extends Application implements va1, ts5, ha2 {
    public static final /* synthetic */ int q = 0;
    public xj1 m;
    public xj1 n;
    public h7 o;
    public boolean k = false;
    public final bw l = new bw(new d45((Object) this, (byte) 20));
    public final e11 p = qp2.j(t60.L(vp2.b(), ui1.a));

    @Override // com.aibrowser.runtime.ts5
    public final zz4 a(Context context) {
        context.getClass();
        o oVar = new o(context);
        rr rrVar = new rr((byte) 4);
        byte b = 0;
        rrVar.c(ks8.a(new s6(this, b), new t6(b)), f35.a.b(vn6.class));
        oVar.q(rrVar.d());
        aj2.a(oVar);
        return oVar.p();
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        return this.l.c();
    }

    public final void d() {
        xj1 xj1Var;
        xj1 xj1Var2;
        if (!this.k) {
            this.k = true;
            z41 z41Var = (z41) ((u6) this.l.c());
            sx4 sx4Var = z41Var.e;
            if (sx4Var instanceof xj1) {
                xj1Var = (xj1) sx4Var;
            } else {
                sx4Var.getClass();
                xj1Var = new xj1(sx4Var);
            }
            this.m = xj1Var;
            sx4 sx4Var2 = z41Var.f;
            if (sx4Var2 instanceof xj1) {
                xj1Var2 = (xj1) sx4Var2;
            } else {
                sx4Var2.getClass();
                xj1Var2 = new xj1(sx4Var2);
            }
            this.n = xj1Var2;
            this.o = new h7(new oz5((r34) z41Var.h.get(), (g71) z41Var.k.get(), (wr1) z41Var.j.get()));
        }
        super.onCreate();
    }

    @Override // android.app.Application
    public final void onCreate() {
        d();
        hn7.a(this);
        ut4.r.p.a(this);
    }

    @Override // com.aibrowser.runtime.va1
    public final void onStart(od3 od3Var) {
        hn7.a(this);
    }

    @Override // com.aibrowser.runtime.va1
    public final void onStop(od3 od3Var) {
        xj1 xj1Var = this.m;
        g11 g11Var = null;
        if (xj1Var == null) {
            qp2.m0("settings");
            throw null;
        }
        kj5 kj5Var = (kj5) ((hs1) xj1Var.get()).e.k.getValue();
        if (kj5Var.c && kj5Var.a.r) {
            qp2.U(this.p, null, null, new w((byte) 2, g11Var, (Object) this), 3);
        }
    }

    @Override // android.app.Application
    public final void onTerminate() {
        ut4.r.p.f(this);
        qp2.u(this.p, null);
        super.onTerminate();
    }
}
