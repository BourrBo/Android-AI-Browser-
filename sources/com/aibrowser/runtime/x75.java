package com.aibrowser.runtime;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x75 {
    public e11 a;
    public u21 b;
    public Executor c;
    public sf6 d;
    public xl3 e;
    public gq2 f;
    public boolean h;
    public final kr g = new kr(new nd(0, this, x75.class, "onClosed", "onClosed()V", 0, 3));
    public final ThreadLocal i = new ThreadLocal();
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k = true;

    public final void a() {
        if (this.h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lw.r("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public List b(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(il3.T(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(hw2.m((gy2) entry.getKey()), entry.getValue());
        }
        return lq1.k;
    }

    public abstract gq2 c();

    public m85 d() {
        throw new n04(0);
    }

    public final d31 e() {
        e11 e11Var = this.a;
        if (e11Var != null) {
            return e11Var;
        }
        qp2.m0("coroutineScope");
        throw null;
    }

    public final gq2 f() {
        gq2 gq2Var = this.f;
        if (gq2Var != null) {
            return gq2Var;
        }
        qp2.m0("internalTracker");
        throw null;
    }

    public final g26 g() {
        xl3 xl3Var = this.e;
        if (xl3Var == null) {
            qp2.m0("connectionManager");
            throw null;
        }
        g26 g26Var = (g26) xl3Var.g;
        if (g26Var != null) {
            return g26Var;
        }
        lw.r("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set h() {
        return is0.n1(new ArrayList(js0.p0(sq1.k, 10)));
    }

    public LinkedHashMap i() {
        int iT = il3.T(js0.p0(sq1.k, 10));
        if (iT < 16) {
            iT = 16;
        }
        return new LinkedHashMap(iT);
    }

    public final boolean j() {
        xl3 xl3Var = this.e;
        if (xl3Var != null) {
            return ((g26) xl3Var.g) != null;
        }
        qp2.m0("connectionManager");
        throw null;
    }

    public final boolean k() {
        return l() && g().B().M();
    }

    public final boolean l() {
        xl3 xl3Var = this.e;
        if (xl3Var == null) {
            qp2.m0("connectionManager");
            throw null;
        }
        o72 o72Var = (o72) xl3Var.h;
        if (o72Var != null) {
            return o72Var.isOpen();
        }
        return false;
    }

    public final Object m(boolean z, o82 o82Var, h11 h11Var) {
        hw2.y(this);
        xl3 xl3Var = this.e;
        if (xl3Var != null) {
            return ((qy0) xl3Var.f).r(z, o82Var, h11Var);
        }
        qp2.m0("connectionManager");
        throw null;
    }
}
