package com.aibrowser.runtime;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qw6 {
    public static final WeakHashMap w = new WeakHashMap();
    public final wk a;
    public final wk b;
    public final wk c;
    public final wk d;
    public final wk e;
    public final wk f;
    public final wk g;
    public final wk h;
    public final wk i;
    public final qp6 j;
    public final hi4 k;
    public final km6 l;
    public final qp6 m;
    public final qp6 n;
    public final qp6 o;
    public final qp6 p;
    public final qp6 q;
    public final qp6 r;
    public final qp6 s;
    public final boolean t;
    public int u;
    public final um2 v;

    public qw6(View view) {
        wk wkVar = new wk(4, "captionBar");
        this.a = wkVar;
        wk wkVar2 = new wk(128, "displayCutout");
        this.b = wkVar2;
        wk wkVar3 = new wk(8, "ime");
        this.c = wkVar3;
        wk wkVar4 = new wk(32, "mandatorySystemGestures");
        this.d = wkVar4;
        wk wkVar5 = new wk(2, "navigationBars");
        this.e = wkVar5;
        wk wkVar6 = new wk(1, "statusBars");
        this.f = wkVar6;
        wk wkVar7 = new wk(519, "systemBars");
        this.g = wkVar7;
        wk wkVar8 = new wk(16, "systemGestures");
        this.h = wkVar8;
        wk wkVar9 = new wk(64, "tappableElement");
        this.i = wkVar9;
        qp6 qp6Var = new qp6(new zm2(0, 0, 0, 0), "waterfall");
        this.j = qp6Var;
        this.k = ip2.A(null);
        km6 km6Var = new km6(new km6(wkVar7, wkVar3), wkVar2);
        this.l = km6Var;
        new km6(km6Var, new km6(new km6(new km6(wkVar9, wkVar4), wkVar8), qp6Var));
        this.m = hq2.O(4, "captionBarIgnoringVisibility");
        this.n = hq2.O(2, "navigationBarsIgnoringVisibility");
        this.o = hq2.O(1, "statusBarsIgnoringVisibility");
        this.p = hq2.O(519, "systemBarsIgnoringVisibility");
        this.q = hq2.O(64, "tappableElementIgnoringVisibility");
        this.r = new qp6(new zm2(0, 0, 0, 0), "imeAnimationTarget");
        this.s = new qp6(new zm2(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.t = bool != null ? bool.booleanValue() : false;
        this.v = new um2(this);
        WeakHashMap weakHashMap = xr6.a;
        mw6 mw6VarA = sr6.a(view);
        if (mw6VarA != null) {
            iw6 iw6Var = mw6VarA.a;
            wkVar.f(iw6Var.u(4));
            wkVar2.f(iw6Var.u(128));
            wkVar3.f(iw6Var.u(8));
            wkVar4.f(iw6Var.u(32));
            wkVar5.f(iw6Var.u(2));
            wkVar6.f(iw6Var.u(1));
            wkVar7.f(iw6Var.u(519));
            wkVar8.f(iw6Var.u(16));
            wkVar9.f(iw6Var.u(64));
        }
    }

    public static void b(qw6 qw6Var, mw6 mw6Var) {
        boolean z = false;
        qw6Var.a.g(mw6Var, 0);
        qw6Var.c.g(mw6Var, 0);
        qw6Var.b.g(mw6Var, 0);
        qw6Var.e.g(mw6Var, 0);
        qw6Var.f.g(mw6Var, 0);
        qw6Var.g.g(mw6Var, 0);
        qw6Var.h.g(mw6Var, 0);
        qw6Var.i.g(mw6Var, 0);
        qw6Var.d.g(mw6Var, 0);
        qw6Var.m.f(et2.N(mw6Var.a.j(4)));
        qw6Var.n.f(et2.N(mw6Var.a.j(2)));
        qw6Var.o.f(et2.N(mw6Var.a.j(1)));
        qw6Var.p.f(et2.N(mw6Var.a.j(519)));
        qw6Var.q.f(et2.N(mw6Var.a.j(64)));
        wi1 wi1VarH = mw6Var.a.h();
        qw6Var.j.f(et2.N(wi1VarH != null ? wi1VarH.a() : qm2.e));
        gh ghVarB = null;
        if (wi1VarH != null) {
            Path pathC = Build.VERSION.SDK_INT >= 31 ? le.c(wi1VarH.a) : null;
            if (pathC != null) {
                ghVarB = ih.b(pathC);
            }
        }
        qw6Var.k.setValue(ghVarB);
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

    public final void a(View view) {
        if (this.u == 0) {
            um2 um2Var = this.v;
            um2Var.n = false;
            um2Var.o = false;
            um2Var.p = null;
            WeakHashMap weakHashMap = xr6.a;
            rr6.c(view, um2Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(um2Var);
            sv6.a(view, um2Var);
        }
        this.u++;
    }
}
