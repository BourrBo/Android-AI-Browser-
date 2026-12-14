package com.aibrowser.runtime;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tm2 extends vn0 implements Runnable, u34, View.OnAttachStateChangeListener {
    public boolean m;
    public int n;
    public mw6 o;
    public final du3 p;
    public final ei4 q;
    public final tt3 r;
    public final cw5 s;

    public tm2() {
        super(1);
        du3 du3Var = new du3(9);
        sw6.a.getClass();
        du3Var.n(rw6.b, new ix6("caption bar"));
        du3Var.n(rw6.c, new ix6("display cutout"));
        du3Var.n(rw6.d, new ix6("ime"));
        du3Var.n(rw6.e, new ix6("mandatory system gestures"));
        du3Var.n(rw6.f, new ix6("navigation bars"));
        du3Var.n(rw6.g, new ix6("status bars"));
        du3Var.n(rw6.h, new ix6("system gestures"));
        du3Var.n(rw6.i, new ix6("tappable element"));
        du3Var.n(rw6.j, new ix6("waterfall"));
        this.p = du3Var;
        this.q = new ei4(0);
        this.r = new tt3(4);
        this.s = new cw5();
    }

    public final void G(mw6 mw6Var) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i;
        et3 et3Var = uw6.a;
        int[] iArr2 = et3Var.b;
        Object[] objArr3 = et3Var.c;
        long[] jArr2 = et3Var.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i2];
                z = true;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            sw6 sw6Var = (sw6) objArr3[i6];
                            qm2 qm2VarI = mw6Var.a.i(i7);
                            long j3 = (((long) qm2VarI.a) << 48) | (((long) qm2VarI.b) << 32) | (((long) qm2VarI.c) << 16) | ((long) qm2VarI.d);
                            Object objG = this.p.g(sw6Var);
                            objG.getClass();
                            ix6 ix6Var = (ix6) objG;
                            if (!ip2.n(j3, ix6Var.h)) {
                                ix6Var.h = j3;
                                z2 = true;
                                if (!ip2.n(j3, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                qm2 qm2VarJ = mw6Var.a.j(i7);
                                objArr2 = objArr3;
                                long j4 = (((long) qm2VarJ.b) << 32) | (((long) qm2VarJ.a) << 48) | (((long) qm2VarJ.c) << 16) | ((long) qm2VarJ.d);
                                if (!ip2.n(ix6Var.i, j4)) {
                                    ix6Var.i = j4;
                                    z2 = true;
                                    if (!ip2.n(j4, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            ix6Var.a.setValue(Boolean.valueOf(mw6Var.a.u(i7)));
                            i = 8;
                        } else {
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j2 >>= i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        wi1 wi1VarH = mw6Var.a.h();
        if (wi1VarH == null) {
            j = 0;
        } else {
            qm2 qm2VarA = wi1VarH.a();
            j = (((long) qm2VarA.a) << c3) | (((long) qm2VarA.b) << c2) | (((long) qm2VarA.c) << c) | ((long) qm2VarA.d);
        }
        du3 du3Var = this.p;
        sw6.a.getClass();
        Object objG2 = du3Var.g(rw6.j);
        objG2.getClass();
        ix6 ix6Var2 = (ix6) objG2;
        ix6Var2.a.setValue(Boolean.valueOf(!ip2.n(j, 0L)));
        if (!ip2.n(ix6Var2.h, j)) {
            ix6Var2.h = j;
            ix6Var2.i = j;
            z2 = z;
            if (!ip2.n(j, 0L)) {
                z3 = z2;
            }
        }
        if (wi1VarH == null) {
            tt3 tt3Var = this.r;
            if (tt3Var.b > 0) {
                tt3Var.d();
                this.s.clear();
                z2 = z;
            }
        } else {
            List listA = cg8.a(wi1VarH.a);
            int size = listA.size();
            tt3 tt3Var2 = this.r;
            if (size < tt3Var2.b) {
                tt3Var2.m(listA.size(), this.r.b);
                this.s.c(listA.size(), this.s.size());
                z2 = z;
            } else {
                int size2 = listA.size() - this.r.b;
                int i8 = 0;
                while (i8 < size2) {
                    tt3 tt3Var3 = this.r;
                    tt3Var3.a(ip2.A(listA.get(tt3Var3.b)));
                    this.s.add(new bm2(ps4.h(this.r.b, "display cutout rect ")));
                    i8++;
                    z2 = z;
                }
            }
            int size3 = listA.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = (Rect) listA.get(i9);
                ku3 ku3Var = (ku3) this.r.g(i9);
                if (!qp2.o(ku3Var.getValue(), rect)) {
                    ku3Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!listA.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.q.g() != 0) && z2) {
            ei4 ei4Var = this.q;
            ei4Var.h(ei4Var.g() + 1);
            synchronized (sv5.c) {
                eu3 eu3Var = sv5.j.h;
                z4 = (eu3Var == null || eu3Var.h() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                sv5.c();
            }
        }
    }

    @Override // com.aibrowser.runtime.u34
    public final mw6 b(View view, mw6 mw6Var) {
        if (this.m) {
            this.o = mw6Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return mw6Var;
            }
        } else if (this.n == 0) {
            G(mw6Var);
        }
        return mw6Var;
    }

    @Override // com.aibrowser.runtime.vn0
    public final void e(sv6 sv6Var) {
        boolean z = false;
        this.m = false;
        int iD = sv6Var.a.d();
        this.n &= ~iD;
        this.o = null;
        sw6 sw6Var = (sw6) uw6.a.b(iD);
        if (sw6Var != null) {
            Object objG = this.p.g(sw6Var);
            objG.getClass();
            ix6 ix6Var = (ix6) objG;
            ix6Var.c.h(0.0f);
            ix6Var.e.h(1.0f);
            ix6Var.d.h(0L);
            ix6Var.c.h(0.0f);
            ix6Var.b.setValue(Boolean.FALSE);
            ix6Var.j = -1L;
            ix6Var.k = -1L;
            ei4 ei4Var = this.q;
            ei4Var.h(ei4Var.g() + 1);
            synchronized (sv5.c) {
                eu3 eu3Var = sv5.j.h;
                if (eu3Var != null && eu3Var.h()) {
                    z = true;
                }
            }
            if (z) {
                sv5.c();
            }
        }
    }

    @Override // com.aibrowser.runtime.vn0
    public final void f(sv6 sv6Var) {
        this.m = true;
    }

    @Override // com.aibrowser.runtime.vn0
    public final mw6 g(mw6 mw6Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sv6 sv6Var = (sv6) list.get(i);
            sw6 sw6Var = (sw6) uw6.a.b(sv6Var.a.d());
            if (sw6Var != null) {
                Object objG = this.p.g(sw6Var);
                objG.getClass();
                ix6 ix6Var = (ix6) objG;
                if (((Boolean) ix6Var.b.getValue()).booleanValue()) {
                    rv6 rv6Var = sv6Var.a;
                    ix6Var.c.h(rv6Var.c());
                    ix6Var.e.h(rv6Var.a());
                    ix6Var.d.h(rv6Var.b());
                }
            }
        }
        G(mw6Var);
        return mw6Var;
    }

    @Override // com.aibrowser.runtime.vn0
    public final d14 h(sv6 sv6Var, d14 d14Var) {
        mw6 mw6Var = this.o;
        boolean z = false;
        this.m = false;
        this.o = null;
        if (sv6Var.a.b() > 0 && mw6Var != null) {
            int iD = sv6Var.a.d();
            this.n |= iD;
            sw6 sw6Var = (sw6) uw6.a.b(iD);
            if (sw6Var != null) {
                Object objG = this.p.g(sw6Var);
                objG.getClass();
                ix6 ix6Var = (ix6) objG;
                qm2 qm2VarI = mw6Var.a.i(iD);
                long j = (((long) qm2VarI.a) << 48) | (((long) qm2VarI.b) << 32) | (((long) qm2VarI.c) << 16) | ((long) qm2VarI.d);
                long j2 = ix6Var.h;
                if (!ip2.n(j, j2)) {
                    ix6Var.j = j2;
                    ix6Var.k = j;
                    ix6Var.b.setValue(Boolean.TRUE);
                    rv6 rv6Var = sv6Var.a;
                    ix6Var.c.h(rv6Var.c());
                    ix6Var.e.h(rv6Var.a());
                    ix6Var.d.h(rv6Var.b());
                    ei4 ei4Var = this.q;
                    ei4Var.h(ei4Var.g() + 1);
                    synchronized (sv5.c) {
                        eu3 eu3Var = sv5.j.h;
                        if (eu3Var != null && eu3Var.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        sv5.c();
                        return d14Var;
                    }
                }
            }
        }
        return d14Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = xr6.a;
        rr6.c(view, this);
        sv6.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = xr6.a;
        rr6.c(view, null);
        sv6.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.m) {
            this.n = 0;
            this.m = false;
            mw6 mw6Var = this.o;
            if (mw6Var != null) {
                G(mw6Var);
                this.o = null;
            }
        }
    }
}
