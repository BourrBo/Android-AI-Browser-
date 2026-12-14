package com.aibrowser.runtime;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oe6 implements do3 {
    public gn3 k;
    public mn3 l;
    public final /* synthetic */ Toolbar m;

    public oe6(Toolbar toolbar) {
        this.m = toolbar;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean d(mn3 mn3Var) {
        Toolbar toolbar = this.m;
        KeyEvent.Callback callback = toolbar.s;
        if (callback instanceof es0) {
            ((on3) ((es0) callback)).k.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.s);
        toolbar.removeView(toolbar.r);
        toolbar.s = null;
        ArrayList arrayList = toolbar.O;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.l = null;
        toolbar.requestLayout();
        mn3Var.C = false;
        mn3Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean e() {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean f(z06 z06Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean g(mn3 mn3Var) {
        Toolbar toolbar = this.m;
        toolbar.c();
        ViewParent parent = toolbar.r.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.r);
            }
            toolbar.addView(toolbar.r);
        }
        View actionView = mn3Var.getActionView();
        toolbar.s = actionView;
        this.l = mn3Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.s);
            }
            pe6 pe6VarH = Toolbar.h();
            pe6VarH.a = (toolbar.x & 112) | 8388611;
            pe6VarH.b = (byte) 2;
            toolbar.s.setLayoutParams(pe6VarH);
            toolbar.addView(toolbar.s);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((pe6) childAt.getLayoutParams()).b != 2 && childAt != toolbar.k) {
                toolbar.removeViewAt(childCount);
                toolbar.O.add(childAt);
            }
        }
        toolbar.requestLayout();
        mn3Var.C = true;
        mn3Var.n.p(false);
        KeyEvent.Callback callback = toolbar.s;
        if (callback instanceof es0) {
            ((on3) ((es0) callback)).k.onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // com.aibrowser.runtime.do3
    public final void i() {
        if (this.l != null) {
            gn3 gn3Var = this.k;
            if (gn3Var != null) {
                int size = gn3Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.k.getItem(i) == this.l) {
                        return;
                    }
                }
            }
            d(this.l);
        }
    }

    @Override // com.aibrowser.runtime.do3
    public final void k(Context context, gn3 gn3Var) {
        mn3 mn3Var;
        gn3 gn3Var2 = this.k;
        if (gn3Var2 != null && (mn3Var = this.l) != null) {
            gn3Var2.d(mn3Var);
        }
        this.k = gn3Var;
    }

    @Override // com.aibrowser.runtime.do3
    public final void a(gn3 gn3Var, boolean z) {
    }
}
