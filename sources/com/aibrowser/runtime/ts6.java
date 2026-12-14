package com.aibrowser.runtime;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ts6 {
    public Interpolator c;
    public us6 d;
    public boolean e;
    public long b = -1;
    public final ss6 f = new ss6(this);
    public final ArrayList a = new ArrayList();

    public final void a() {
        if (this.e) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((rs6) it.next()).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        for (rs6 rs6Var : this.a) {
            long j = this.b;
            if (j >= 0) {
                rs6Var.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) rs6Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                rs6Var.d(this.f);
            }
            View view2 = (View) rs6Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
