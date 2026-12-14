package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uf3 implements do3, AdapterView.OnItemClickListener {
    public Context k;
    public LayoutInflater l;
    public gn3 m;
    public ExpandedMenuView n;
    public co3 o;
    public tf3 p;

    public uf3(ContextWrapper contextWrapper) {
        this.k = contextWrapper;
        this.l = LayoutInflater.from(contextWrapper);
    }

    @Override // com.aibrowser.runtime.do3
    public final void a(gn3 gn3Var, boolean z) {
        co3 co3Var = this.o;
        if (co3Var != null) {
            co3Var.a(gn3Var, z);
        }
    }

    @Override // com.aibrowser.runtime.do3
    public final void c(co3 co3Var) {
        throw null;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean d(mn3 mn3Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean e() {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean f(z06 z06Var) {
        boolean zHasVisibleItems = z06Var.hasVisibleItems();
        Context context = z06Var.a;
        if (!zHasVisibleItems) {
            return false;
        }
        in3 in3Var = new in3();
        in3Var.k = z06Var;
        oa oaVar = new oa(context);
        ka kaVar = (ka) oaVar.m;
        uf3 uf3Var = new uf3(kaVar.a);
        in3Var.m = uf3Var;
        uf3Var.o = in3Var;
        z06Var.b(uf3Var, context);
        uf3 uf3Var2 = in3Var.m;
        tf3 tf3Var = uf3Var2.p;
        if (tf3Var == null) {
            tf3Var = new tf3(uf3Var2);
            uf3Var2.p = tf3Var;
        }
        kaVar.i = tf3Var;
        kaVar.j = in3Var;
        View view = z06Var.o;
        if (view != null) {
            kaVar.e = view;
        } else {
            kaVar.c = z06Var.n;
            kaVar.d = z06Var.m;
        }
        kaVar.h = in3Var;
        pa paVarB = oaVar.b();
        in3Var.l = paVarB;
        paVarB.setOnDismissListener(in3Var);
        WindowManager.LayoutParams attributes = in3Var.l.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        in3Var.l.show();
        co3 co3Var = this.o;
        if (co3Var == null) {
            return true;
        }
        co3Var.M(z06Var);
        return true;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean g(mn3 mn3Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final void i() {
        tf3 tf3Var = this.p;
        if (tf3Var != null) {
            tf3Var.notifyDataSetChanged();
        }
    }

    @Override // com.aibrowser.runtime.do3
    public final void k(Context context, gn3 gn3Var) {
        if (this.k != null) {
            this.k = context;
            if (this.l == null) {
                this.l = LayoutInflater.from(context);
            }
        }
        this.m = gn3Var;
        tf3 tf3Var = this.p;
        if (tf3Var != null) {
            tf3Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.m.q(this.p.getItem(i), this, 0);
    }
}
