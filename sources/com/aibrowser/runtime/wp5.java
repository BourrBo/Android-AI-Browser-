package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wp5 extends ed0 {
    public nv5 a;
    public long b = 9205357640488583168L;

    @Override // com.aibrowser.runtime.ed0
    public final void a(float f, long j, zg zgVar) {
        Paint paint = (Paint) zgVar.c;
        nv5 nv5Var = this.a;
        if (nv5Var == null || !kt5.a(this.b, j)) {
            if (kt5.e(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                nv5Var = null;
            } else {
                nv5Var = this.a;
                if (nv5Var == null) {
                    nv5Var = new nv5();
                    this.a = nv5Var;
                }
                nv5Var.l = b(j);
                this.a = nv5Var;
                this.b = j;
            }
        }
        long jA = hy6.a.a(paint);
        long j2 = ps0.b;
        if (!pl6.a(jA, j2)) {
            zgVar.g(j2);
        }
        if (!qp2.o((Shader) zgVar.d, nv5Var != null ? (Shader) nv5Var.l : null)) {
            zgVar.j(nv5Var != null ? (Shader) nv5Var.l : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        zgVar.e(f);
    }

    public abstract Shader b(long j);
}
