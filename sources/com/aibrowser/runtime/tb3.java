package com.aibrowser.runtime;

import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tb3 {
    public final e12 a;
    public final sb3 b;
    public final hi4 c;
    public final hi4 d;

    public tb3(e12 e12Var) {
        this.a = e12Var;
        sb3 sb3Var = new sb3(this, am6.a, e12Var instanceof iq5 ? (lg4) is0.F0(((iq5) e12Var).e()) : null);
        this.b = sb3Var;
        this.c = ip2.A(sb3Var.b());
        nt0 nt0Var = (nt0) sb3Var.k.k.getValue();
        if (nt0Var == null) {
            mg3 mg3Var = vb3.a;
            nt0Var = new nt0(mg3Var.a, mg3Var.b, mg3Var.c, mg3Var, null);
        }
        this.d = ip2.A(nt0Var);
    }

    public final Object a(int i) {
        Object value;
        Object value2;
        sb3 sb3Var = this.b;
        xy5 xy5Var = sb3Var.j;
        do {
            value = xy5Var.getValue();
            ((Boolean) value).getClass();
        } while (!xy5Var.h(value, Boolean.TRUE));
        sb3Var.h = true;
        sb3Var.i = i;
        if (Build.ID != null && Log.isLoggable("Paging", 2)) {
            Log.v("Paging", "Accessing item index[" + i + ']', null);
        }
        ue2 ue2Var = sb3Var.b;
        if (ue2Var != null) {
            ue2Var.d(sb3Var.d.a(i));
        }
        ig4 ig4Var = sb3Var.d;
        if (i < 0) {
            ig4Var.getClass();
        } else if (i < ig4Var.e()) {
            int i2 = i - ig4Var.c;
            if (i2 >= 0 && i2 < ig4Var.b) {
                ig4Var.b(i2);
            }
            xy5 xy5Var2 = sb3Var.j;
            do {
                value2 = xy5Var2.getValue();
                ((Boolean) value2).getClass();
            } while (!xy5Var2.h(value2, Boolean.FALSE));
            return ((nq2) this.c.getValue()).get(i);
        }
        bv1.g(ig4Var.e(), ps4.p("Index: ", i, ", Size: "));
        return null;
    }

    public final int b() {
        return ((nq2) this.c.getValue()).a();
    }

    public final nt0 c() {
        return (nt0) this.d.getValue();
    }

    public final void d() {
        sb3 sb3Var = this.b;
        sb3Var.getClass();
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Retry signal received", null);
        }
        sb3Var.c.a();
    }
}
