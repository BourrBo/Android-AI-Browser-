package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.ai.edge.litertlm.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bx0 {
    public final View a;
    public boolean b;
    public ox0 c;
    public od3 d;
    public jc5 e;
    public ns6 f;
    public final kj2 g;
    public final k55 h;
    public final Configuration i;
    public final ku3 j;
    public final hc k;
    public final es3 l;
    public final ad m;
    public final fr0 n;
    public final d42 o;
    public final ku3 p;
    public final wd2 q;
    public final wj r;
    public final k63 s;
    public final hc3 t;
    public final sl0 u;
    public int v;
    public final ai w;
    public qi x;
    public final ax0 y;

    public bx0(bx0 bx0Var, View view, ox0 ox0Var, od3 od3Var, jc5 jc5Var, ns6 ns6Var) {
        kj2 kj2Var;
        Configuration configuration;
        ku3 ku3VarA;
        hc hcVar;
        es3 es3Var;
        ad adVar;
        fr0 zcVar;
        d42 lr0Var;
        ku3 hi4Var;
        wj wjVar;
        boolean zO = qp2.o(bx0Var != null ? bx0Var.a.getContext() : null, view.getContext());
        this.a = view;
        this.c = ox0Var;
        this.d = od3Var;
        this.e = jc5Var;
        this.f = ns6Var;
        if (zO) {
            bx0Var.getClass();
            kj2Var = bx0Var.g;
        } else {
            kj2Var = new kj2();
        }
        this.g = kj2Var;
        this.h = bx0Var != null ? bx0Var.h : new k55();
        if (zO) {
            bx0Var.getClass();
            configuration = bx0Var.i;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.i = configuration;
        if (zO) {
            bx0Var.getClass();
            ku3VarA = bx0Var.j;
        } else {
            ku3VarA = ip2.A(new Configuration(configuration));
        }
        this.j = ku3VarA;
        if (zO) {
            bx0Var.getClass();
            hcVar = bx0Var.k;
        } else {
            hcVar = new hc(view.getContext());
        }
        this.k = hcVar;
        byte b = 9;
        if (zO) {
            bx0Var.getClass();
            es3Var = bx0Var.l;
        } else {
            view.getContext();
            es3Var = new es3(b, false);
        }
        this.l = es3Var;
        if (zO) {
            bx0Var.getClass();
            adVar = bx0Var.m;
        } else {
            adVar = new ad(view.getContext());
        }
        this.m = adVar;
        if (zO) {
            bx0Var.getClass();
            zcVar = bx0Var.n;
        } else {
            zcVar = new zc(adVar);
        }
        this.n = zcVar;
        if (zO) {
            bx0Var.getClass();
            lr0Var = bx0Var.o;
        } else {
            view.getContext();
            lr0Var = new lr0(b);
        }
        this.o = lr0Var;
        if (zO) {
            bx0Var.getClass();
            hi4Var = bx0Var.p;
        } else {
            hi4Var = new hi4(y75.t(view.getContext()), es3.q);
        }
        this.p = hi4Var;
        this.q = view == (bx0Var != null ? bx0Var.a : null) ? bx0Var.q : new tn4(view);
        if (zO) {
            bx0Var.getClass();
            wjVar = bx0Var.r;
        } else {
            wjVar = new wj(ViewConfiguration.get(view.getContext()));
        }
        this.r = wjVar;
        this.s = bx0Var != null ? bx0Var.s : new k63();
        this.t = new hc3();
        this.u = bx0Var != null ? bx0Var.u : new sl0();
        this.w = new ai(this, (byte) 4);
        this.y = new ax0(this);
    }

    public final void a(sd sdVar, mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(123858079);
        int i2 = (z92Var.h(sdVar) ? 4 : 2) | i | (z92Var.h(mv0Var) ? 32 : 16) | (z92Var.h(this) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            Object tag = sdVar.getTag(R.id.inspection_slot_table_set);
            Set set = null;
            Set set2 = (!(tag instanceof Set) || ((tag instanceof az2) && !(tag instanceof kz2))) ? null : (Set) tag;
            if (set2 == null) {
                Object parent = sdVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                if ((tag2 instanceof Set) && (!(tag2 instanceof az2) || (tag2 instanceof kz2))) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(z92Var.v());
                z92Var.q = true;
                z92Var.C = true;
                z92Var.c.b();
                z92Var.H.b();
                eu5 eu5Var = z92Var.I;
                bu5 bu5Var = eu5Var.a;
                eu5Var.e = bu5Var.t;
                eu5Var.f = bu5Var.u;
            }
            boolean zF = z92Var.f(sdVar.getView());
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zF || objK == wz7Var) {
                objK = new bt6(sdVar.getView());
                z92Var.g0(objK);
            }
            bt6 bt6Var = (bt6) objK;
            rx4 rx4VarA = ch3.a.a(d());
            ox4 ox4Var = gh3.a;
            g();
            jc5 jc5Var = this.e;
            jc5Var.getClass();
            rx4 rx4VarA2 = ox4Var.a(jc5Var);
            rx4 rx4VarA3 = ie.d.a(this.g);
            rx4 rx4VarA4 = ie.e.a(this.h);
            zn1 zn1Var = ay0.v;
            boolean zH = z92Var.h(this);
            Object objK2 = z92Var.K();
            if (zH || objK2 == wz7Var) {
                objK2 = new b6(this, (byte) 6);
                z92Var.g0(objK2);
            }
            rx4 rx4VarC = zn1Var.c((k82) objK2);
            rx4 rx4VarA5 = ie.b.a(sdVar.getContext());
            rx4 rx4VarA6 = bn2.a.a(set);
            rx4 rx4VarA7 = ie.a.a(sdVar.getConfiguration());
            zn1 zn1Var2 = wb5.a;
            boolean zH2 = z92Var.h(sdVar);
            Object objK3 = z92Var.K();
            if (zH2 || objK3 == wz7Var) {
                objK3 = new hd(sdVar, (byte) 2);
                z92Var.g0(objK3);
            }
            rx4 rx4VarC2 = zn1Var2.c((k82) objK3);
            rx4 rx4VarA8 = ie.f.a(sdVar.getView());
            zn1 zn1Var3 = ay0.x;
            boolean zH3 = z92Var.h(sdVar);
            Object objK4 = z92Var.K();
            if (zH3 || objK4 == wz7Var) {
                objK4 = new hd(sdVar, (byte) 3);
                z92Var.g0(objK4);
            }
            b91.g(new rx4[]{rx4VarA, rx4VarA2, rx4VarA3, rx4VarA4, rx4VarC, rx4VarA5, rx4VarA6, rx4VarA7, rx4VarC2, rx4VarA8, zn1Var3.c((k82) objK4), ay0.t.a(sdVar.getViewConfiguration()), ng2.a.a(bt6Var)}, ds3.e0(1317454175, new zw0(sdVar, this, mv0Var), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new zw0(this, sdVar, mv0Var, i);
        }
    }

    public final void b() {
        int i = this.v - 1;
        this.v = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.v = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            ax0 ax0Var = this.y;
            context.unregisterComponentCallbacks(ax0Var);
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(ax0Var);
        }
    }

    public final ox0 c() {
        g();
        ox0 ox0Var = this.c;
        ox0Var.getClass();
        return ox0Var;
    }

    public final od3 d() {
        g();
        od3 od3Var = this.d;
        od3Var.getClass();
        return od3Var;
    }

    public final void e() {
        int i = this.v + 1;
        this.v = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            ax0 ax0Var = this.y;
            context.registerComponentCallbacks(ax0Var);
            f(view.getResources().getConfiguration());
            this.t.a.setValue(Boolean.valueOf(view.hasWindowFocus()));
            view.getViewTreeObserver().addOnWindowFocusChangeListener(ax0Var);
        }
    }

    public final void f(Configuration configuration) {
        int iUpdateFrom = this.i.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.g.a.entrySet().iterator();
            while (it.hasNext()) {
                ij2 ij2Var = (ij2) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (ij2Var == null || Configuration.needNewResources(iUpdateFrom, ij2Var.a())) {
                    it.remove();
                }
            }
            this.j.setValue(new Configuration(configuration));
            k55 k55Var = this.h;
            synchronized (k55Var) {
                k55Var.a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.p.setValue(y75.t(this.a.getContext()));
            }
        }
    }

    public final void g() {
        if (this.b) {
            return;
        }
        this.b = true;
        ox0 ox0Var = this.c;
        View view = this.a;
        if (ox0Var == null) {
            ox0 ox0VarA = hx6.a(view);
            if (ox0VarA == null) {
                Object parent = view.getParent();
                while (ox0VarA == null && (parent instanceof View)) {
                    View view2 = (View) parent;
                    ox0VarA = hx6.a(view2);
                    parent = et2.x(view2);
                }
            }
            if (ox0VarA == null) {
                ox0VarA = hx6.b(view);
            }
            this.c = ox0VarA;
        }
        if (this.d == null) {
            od3 od3VarQ = qu2.q(view);
            if (od3VarQ == null) {
                lw.r("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            this.d = od3VarQ;
        }
        if (this.e == null) {
            jc5 jc5VarI = hw2.i(view);
            if (jc5VarI == null) {
                lw.r("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return;
            }
            this.e = jc5VarI;
        }
        if (this.f == null) {
            this.f = ao2.s(view);
        }
    }
}
