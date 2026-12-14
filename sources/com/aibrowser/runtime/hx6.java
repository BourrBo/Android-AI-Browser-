package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hx6 {
    public static final du3 a;

    static {
        long[] jArr = gd5.a;
        a = new du3();
    }

    public static final ox0 a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof ox0) {
            return (ox0) tag;
        }
        return null;
    }

    public static final y05 b(View view) {
        u21 u21Var;
        tj tjVar;
        if (!view.isAttachedToWindow()) {
            rl2.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        Object objX = et2.x(view);
        while (objX instanceof View) {
            View view2 = (View) objX;
            if (view2.getId() == 16908290) {
                break;
            }
            objX = view2.getParent();
            view = view2;
        }
        ox0 ox0VarA = a(view);
        if (ox0VarA != null) {
            if (ox0VarA instanceof y05) {
                return (y05) ox0VarA;
            }
            lw.r("root viewTreeParentCompositionContext is not a Recomposer");
            return null;
        }
        ((ax6) bx6.a.get()).getClass();
        u21 u21Var2 = iq1.k;
        o36 o36Var = qj.w;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            u21Var = (u21) qj.w.getValue();
        } else {
            u21Var = (u21) qj.x.get();
            if (u21Var == null) {
                lw.r("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        u21 u21VarT = u21Var.T(u21Var2);
        tj tjVar2 = (tj) u21VarT.b0(hq3.o);
        if (tjVar2 != null) {
            tjVar = new tj(tjVar2);
            i53 i53Var = (i53) tjVar.m;
            synchronized (i53Var.b) {
                i53Var.a = false;
            }
        } else {
            tjVar = null;
        }
        m15 m15Var = new m15();
        u21 kr3Var = (jr3) u21VarT.b0(es3.o);
        if (kr3Var == null) {
            kr3Var = new kr3(view.getContext().getApplicationContext());
            m15Var.k = kr3Var;
        }
        if (tjVar != null) {
            u21Var2 = tjVar;
        }
        u21 u21VarT2 = u21VarT.T(u21Var2).T(kr3Var);
        y05 y05Var = new y05(u21VarT2);
        synchronized (y05Var.c) {
            y05Var.t = true;
        }
        e11 e11VarJ = qp2.j(u21VarT2);
        od3 od3VarQ = qu2.q(view);
        rd3 rd3VarM = od3VarQ != null ? od3VarQ.m() : null;
        if (rd3VarM == null) {
            rl2.c("ViewTreeLifecycleOwner not found from " + view);
            lw.m();
            return null;
        }
        view.addOnAttachStateChangeListener(new cx6(view, y05Var));
        rd3VarM.a(new ex6(e11VarJ, tjVar, y05Var, m15Var));
        view.setTag(R.id.androidx_compose_ui_view_composition_context, y05Var);
        kb2 kb2Var = kb2.k;
        Handler handler = view.getHandler();
        int i = pd2.a;
        view.addOnAttachStateChangeListener(new vf(qp2.U(kb2Var, new od2(handler, "windowRecomposer cleanup", false).p, null, new gn0(y05Var, view, null, (byte) 9), 2), (byte) 2));
        return y05Var;
    }
}
