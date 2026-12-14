package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jy6 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    public static final fy6 a(k0 k0Var, bx0 bx0Var, mv0 mv0Var) {
        sd sdVar;
        fy6 fy6Var;
        if (mb2.a.compareAndSet(false, true)) {
            rd0 rd0VarH = qp2.h(1, 6, null);
            qp2.U(qp2.j((u21) qj.w.getValue()), null, null, new dm((byte) 3, null, rd0VarH), 3);
            b6 b6Var = new b6(rd0VarH, (byte) 10);
            synchronized (sv5.c) {
                sv5.i = is0.U0(sv5.i, b6Var);
            }
            sv5.c();
        }
        if (k0Var.getChildCount() > 0) {
            View childAt = k0Var.getChildAt(0);
            sdVar = childAt instanceof sd ? (sd) childAt : null;
            if (sdVar != null) {
                sdVar.setComposeViewContext(bx0Var);
            }
            if (sdVar == null) {
                sdVar = new sd(k0Var.getContext(), bx0Var);
                k0Var.addView(sdVar.getView(), a);
            }
            sdVar.setComposeViewContext(bx0Var);
            if (k0Var.getComposeViewContext$ui() != null) {
                bx0Var.e();
                sdVar.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = sdVar.getTag(R.id.wrapped_composition_tag);
            fy6Var = tag instanceof fy6 ? (fy6) tag : null;
            if (fy6Var == null) {
                fy6Var = new fy6(sdVar, new tx0(new kr(sdVar.getRoot()), bx0Var.c()));
                sdVar.setTag(R.id.wrapped_composition_tag, fy6Var);
            }
            fy6Var.c(mv0Var);
            sdVar.setFrameEndScheduler$ui(new iy6(bx0Var.c()));
            return fy6Var;
        }
        k0Var.removeAllViews();
        sdVar = null;
        if (sdVar == null) {
            sdVar = new sd(k0Var.getContext(), bx0Var);
            k0Var.addView(sdVar.getView(), a);
        }
        sdVar.setComposeViewContext(bx0Var);
        if (k0Var.getComposeViewContext$ui() != null) {
            bx0Var.e();
            sdVar.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Object tag2 = sdVar.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof fy6) {
        }
        if (fy6Var == null) {
            fy6Var = new fy6(sdVar, new tx0(new kr(sdVar.getRoot()), bx0Var.c()));
            sdVar.setTag(R.id.wrapped_composition_tag, fy6Var);
        }
        fy6Var.c(mv0Var);
        sdVar.setFrameEndScheduler$ui(new iy6(bx0Var.c()));
        return fy6Var;
    }
}
