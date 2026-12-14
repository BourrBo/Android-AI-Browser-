package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eh3 {
    public static final zn1 a = new zn1(new si2((byte) 12), (byte) 0);

    public static g44 a(z92 z92Var) {
        g44 g44Var = (g44) z92Var.j(a);
        Object obj = null;
        if (g44Var == null) {
            z92Var.W(1208426157);
            View view = (View) z92Var.j(ie.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    g44Var = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                g44 g44Var2 = tag instanceof g44 ? (g44) tag : null;
                if (g44Var2 != null) {
                    g44Var = g44Var2;
                    break;
                }
                Object objX = et2.x(view);
                view = objX instanceof View ? (View) objX : null;
            }
        } else {
            z92Var.W(1208423708);
        }
        z92Var.p(false);
        if (g44Var != null) {
            z92Var.W(1208423789);
            z92Var.p(false);
            return g44Var;
        }
        z92Var.W(1208428160);
        for (Context baseContext = (Context) z92Var.j(ie.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof g44) {
                obj = baseContext;
                break;
            }
        }
        g44 g44Var3 = (g44) obj;
        z92Var.p(false);
        return g44Var3;
    }
}
