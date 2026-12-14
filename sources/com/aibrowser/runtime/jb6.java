package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jb6 implements oo4 {
    public final View a;
    public final kr b;
    public final dd c;
    public boolean d;
    public k82 e;
    public k82 f;
    public bb6 g;
    public rj2 h;
    public final ArrayList i;
    public final b73 j;
    public Rect k;
    public final a41 l;
    public final nu3 m;
    public aj n;

    public jb6(View view, sd sdVar, dd ddVar) {
        kr krVar = new kr(view);
        this.a = view;
        this.b = krVar;
        this.c = ddVar;
        this.e = new so5((byte) 8);
        this.f = new so5((byte) 9);
        this.g = new bb6(4, zb6.b, "");
        this.h = rj2.g;
        this.i = new ArrayList();
        this.j = hw2.t(fc3.l, new ne5(this, (byte) 7));
        this.l = new a41(sdVar, krVar);
        this.m = new nu3(0, new ib6[16]);
    }

    @Override // com.aibrowser.runtime.oo4
    public final void a(bb6 bb6Var, bb6 bb6Var2) {
        boolean z = (zb6.c(this.g.b, bb6Var2.b) && qp2.o(this.g.c, bb6Var2.c)) ? false : true;
        this.g = bb6Var2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            z05 z05Var = (z05) ((WeakReference) this.i.get(i)).get();
            if (z05Var != null) {
                z05Var.d(bb6Var2);
            }
        }
        a41 a41Var = this.l;
        synchronized (a41Var.c) {
            a41Var.j = null;
            a41Var.l = null;
            a41Var.k = null;
            a41Var.m = th.N;
            a41Var.n = null;
            a41Var.o = null;
        }
        if (qp2.o(bb6Var, bb6Var2)) {
            if (z) {
                kr krVar = this.b;
                int iG = zb6.g(bb6Var2.b);
                int iF = zb6.f(bb6Var2.b);
                zb6 zb6Var = this.g.c;
                int iG2 = zb6Var != null ? zb6.g(zb6Var.a) : -1;
                zb6 zb6Var2 = this.g.c;
                ((InputMethodManager) ((b73) krVar.m).getValue()).updateSelection((View) krVar.l, iG, iF, iG2, zb6Var2 != null ? zb6.f(zb6Var2.a) : -1);
                return;
            }
            return;
        }
        if (bb6Var != null && (!qp2.o(bb6Var.a.l, bb6Var2.a.l) || (zb6.c(bb6Var.b, bb6Var2.b) && !qp2.o(bb6Var.c, bb6Var2.c)))) {
            kr krVar2 = this.b;
            ((InputMethodManager) ((b73) krVar2.m).getValue()).restartInput((View) krVar2.l);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            z05 z05Var2 = (z05) ((WeakReference) this.i.get(i2)).get();
            if (z05Var2 != null) {
                z05Var2.e(this.g, this.b);
            }
        }
    }

    @Override // com.aibrowser.runtime.oo4
    public final void b() {
        i(ib6.k);
    }

    @Override // com.aibrowser.runtime.oo4
    public final void c(bb6 bb6Var, k34 k34Var, pb6 pb6Var, f86 f86Var, c15 c15Var, c15 c15Var2) {
        a41 a41Var = this.l;
        synchronized (a41Var.c) {
            try {
                a41Var.j = bb6Var;
                a41Var.l = k34Var;
                a41Var.k = pb6Var;
                a41Var.m = f86Var;
                a41Var.n = c15Var;
                a41Var.o = c15Var2;
                if (a41Var.e || a41Var.d) {
                    a41Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.oo4
    public final void d(c15 c15Var) {
        Rect rect;
        this.k = new Rect(rl3.U(c15Var.a), rl3.U(c15Var.b), rl3.U(c15Var.c), rl3.U(c15Var.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // com.aibrowser.runtime.oo4
    public final void e() {
        i(ib6.m);
    }

    @Override // com.aibrowser.runtime.oo4
    public final void f() {
        this.d = false;
        this.e = new xn5((byte) 24);
        this.f = new xn5((byte) 25);
        this.k = null;
        i(ib6.l);
    }

    @Override // com.aibrowser.runtime.oo4
    public final void g(bb6 bb6Var, rj2 rj2Var, vq5 vq5Var, x11 x11Var) {
        this.d = true;
        this.g = bb6Var;
        this.h = rj2Var;
        this.e = vq5Var;
        this.f = x11Var;
        i(ib6.k);
    }

    @Override // com.aibrowser.runtime.oo4
    public final void h() {
        i(ib6.n);
    }

    public final void i(ib6 ib6Var) {
        this.m.b(ib6Var);
        if (this.n == null) {
            aj ajVar = new aj(this, (byte) 5);
            this.c.execute(ajVar);
            this.n = ajVar;
        }
    }
}
