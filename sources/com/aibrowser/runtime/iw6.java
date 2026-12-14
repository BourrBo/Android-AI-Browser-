package com.aibrowser.runtime;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class iw6 {
    public static final mw6 b;
    public final mw6 a;

    static {
        zv6 uv6Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            uv6Var = new yv6();
        } else if (i >= 35) {
            uv6Var = new xv6();
        } else if (i >= 34) {
            uv6Var = new wv6();
        } else if (i >= 31) {
            uv6Var = new vv6();
        } else {
            uv6Var = i >= 30 ? new uv6() : new tv6();
        }
        b = uv6Var.b().a.a().a.b().a.c();
    }

    public iw6(mw6 mw6Var) {
        this.a = mw6Var;
    }

    public mw6 a() {
        return this.a;
    }

    public mw6 b() {
        return this.a;
    }

    public mw6 c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw6)) {
            return false;
        }
        iw6 iw6Var = (iw6) obj;
        return t() == iw6Var.t() && s() == iw6Var.s() && fs8.a(n(), iw6Var.n()) && fs8.a(l(), iw6Var.l()) && fs8.a(h(), iw6Var.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public wi1 h() {
        return null;
    }

    public int hashCode() {
        return fs8.b(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public qm2 i(int i) {
        return qm2.e;
    }

    public qm2 j(int i) {
        if ((i & 8) == 0) {
            return qm2.e;
        }
        lw.n("Unable to query the maximum insets for IME");
        return null;
    }

    public qm2 k() {
        return n();
    }

    public qm2 l() {
        return qm2.e;
    }

    public qm2 m() {
        return n();
    }

    public qm2 n() {
        return qm2.e;
    }

    public qm2 o() {
        return n();
    }

    public mw6 r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(Rect[][] rectArr) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(mw6 mw6Var) {
    }

    public void p(View view) {
    }

    public void v(yi1 yi1Var) {
    }

    public void w(qm2[] qm2VarArr) {
    }

    public void x(qm2 qm2Var) {
    }

    public void y(mw6 mw6Var) {
    }

    public void z(int i) {
    }
}
