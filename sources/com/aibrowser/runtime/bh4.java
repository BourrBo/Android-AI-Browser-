package com.aibrowser.runtime;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bh4 {
    public final ld1 a = new ld1(new ov3(14));

    public Integer a(ch4 ch4Var) {
        ch4Var.getClass();
        Integer num = ch4Var.b;
        if (num != null) {
            return Integer.valueOf(Math.max(0, num.intValue() - (ch4Var.c.d / 2)));
        }
        return null;
    }

    public final void b() throws Exception {
        ld1 ld1Var = this.a;
        boolean z = false;
        if (!ld1Var.b) {
            synchronized (((ce5) ld1Var.e)) {
                if (!ld1Var.b) {
                    z = true;
                    ld1Var.b = true;
                    List listJ1 = is0.j1((ArrayList) ld1Var.c);
                    ((ArrayList) ld1Var.c).clear();
                    ov3 ov3Var = (ov3) ld1Var.d;
                    Iterator it = listJ1.iterator();
                    while (it.hasNext()) {
                        ov3Var.A(it.next());
                    }
                }
            }
        }
        if (z && Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Invalidated PagingSource " + this, null);
        }
    }

    public abstract Object c(wg4 wg4Var, h11 h11Var);

    public final void d(z72 z72Var) {
        boolean z;
        ld1 ld1Var = this.a;
        if (ld1Var.b) {
            ((ov3) ld1Var.d).A(z72Var);
            return;
        }
        synchronized (((ce5) ld1Var.e)) {
            if (ld1Var.b) {
                z = true;
            } else {
                ((ArrayList) ld1Var.c).add(z72Var);
                z = false;
            }
        }
        if (z) {
            ((ov3) ld1Var.d).A(z72Var);
        }
    }
}
