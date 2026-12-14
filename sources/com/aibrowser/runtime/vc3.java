package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vc3 implements jo4 {
    public final View a;
    public final gm2 b;
    public uc3 e;
    public y96 f;
    public as6 g;
    public Rect l;
    public final mc3 m;
    public k82 c = new hn2((byte) 12);
    public k82 d = new hn2((byte) 13);
    public bb6 h = new bb6(4, zb6.b, "");
    public rj2 i = rj2.g;
    public final ArrayList j = new ArrayList();
    public final b73 k = hw2.t(fc3.l, new p73(this, (byte) 1));

    public vc3(View view, ng ngVar, gm2 gm2Var) {
        this.a = view;
        this.b = gm2Var;
        this.m = new mc3(ngVar, gm2Var);
    }

    @Override // com.aibrowser.runtime.jo4
    public final InputConnection a(EditorInfo editorInfo) {
        bb6 bb6Var = this.h;
        vg8.a(editorInfo, bb6Var.a.l, bb6Var.b, this.i);
        pc3 pc3Var = qc3.a;
        if (fp1.d()) {
            fp1.a().i(editorInfo);
        }
        a15 a15Var = new a15(this.h, new sj3(this, (byte) 29), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(a15Var));
        return a15Var;
    }

    public final void b(c15 c15Var) {
        Rect rect;
        this.l = new Rect(rl3.U(c15Var.a), rl3.U(c15Var.b), rl3.U(c15Var.c), rl3.U(c15Var.d));
        if (!this.j.isEmpty() || (rect = this.l) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void c(bb6 bb6Var, bb6 bb6Var2) {
        boolean z = (zb6.c(this.h.b, bb6Var2.b) && qp2.o(this.h.c, bb6Var2.c)) ? false : true;
        this.h = bb6Var2;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            a15 a15Var = (a15) ((WeakReference) this.j.get(i)).get();
            if (a15Var != null) {
                a15Var.g = bb6Var2;
            }
        }
        mc3 mc3Var = this.m;
        synchronized (mc3Var.c) {
            mc3Var.j = null;
            mc3Var.l = null;
            mc3Var.k = null;
            mc3Var.m = null;
            mc3Var.n = null;
        }
        if (qp2.o(bb6Var, bb6Var2)) {
            if (z) {
                gm2 gm2Var = this.b;
                int iG = zb6.g(bb6Var2.b);
                int iF = zb6.f(bb6Var2.b);
                zb6 zb6Var = this.h.c;
                int iG2 = zb6Var != null ? zb6.g(zb6Var.a) : -1;
                zb6 zb6Var2 = this.h.c;
                gm2Var.A().updateSelection((View) gm2Var.k, iG, iF, iG2, zb6Var2 != null ? zb6.f(zb6Var2.a) : -1);
                return;
            }
            return;
        }
        if (bb6Var != null && (!qp2.o(bb6Var.a.l, bb6Var2.a.l) || (zb6.c(bb6Var.b, bb6Var2.b) && !qp2.o(bb6Var.c, bb6Var2.c)))) {
            gm2 gm2Var2 = this.b;
            gm2Var2.A().restartInput((View) gm2Var2.k);
            return;
        }
        int size2 = this.j.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a15 a15Var2 = (a15) ((WeakReference) this.j.get(i2)).get();
            if (a15Var2 != null) {
                bb6 bb6Var3 = this.h;
                gm2 gm2Var3 = this.b;
                if (a15Var2.k) {
                    a15Var2.g = bb6Var3;
                    if (a15Var2.i) {
                        gm2Var3.A().updateExtractedText((View) gm2Var3.k, a15Var2.h, um7.f(bb6Var3));
                    }
                    zb6 zb6Var3 = bb6Var3.c;
                    long j = bb6Var3.b;
                    int iG3 = zb6Var3 != null ? zb6.g(zb6Var3.a) : -1;
                    zb6 zb6Var4 = bb6Var3.c;
                    gm2Var3.A().updateSelection((View) gm2Var3.k, zb6.g(j), zb6.f(j), iG3, zb6Var4 != null ? zb6.f(zb6Var4.a) : -1);
                }
            }
        }
    }

    public final void d(bb6 bb6Var, k34 k34Var, pb6 pb6Var, c15 c15Var, c15 c15Var2) {
        mc3 mc3Var = this.m;
        synchronized (mc3Var.c) {
            try {
                mc3Var.j = bb6Var;
                mc3Var.l = k34Var;
                mc3Var.k = pb6Var;
                mc3Var.m = c15Var;
                mc3Var.n = c15Var2;
                if (mc3Var.e || mc3Var.d) {
                    mc3Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
