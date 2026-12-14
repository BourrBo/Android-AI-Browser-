package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lj extends TextPaint {
    public zg a;
    public d76 b;
    public byte c;
    public yp5 d;
    public ps0 e;
    public ed0 f;
    public pd1 g;
    public kt5 h;
    public an1 i;

    public final zg a() {
        zg zgVar = this.a;
        if (zgVar != null) {
            return zgVar;
        }
        zg zgVar2 = new zg(this);
        this.a = zgVar2;
        return zgVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().f(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    public final void c(final ed0 ed0Var, final long j, float f) {
        if (ed0Var == null) {
            this.g = null;
            this.f = null;
            this.h = null;
            setShader(null);
            return;
        }
        if (ed0Var instanceof lw5) {
            d(ip2.z(f, ((lw5) ed0Var).a));
            return;
        }
        if (!(ed0Var instanceof wp5)) {
            lw.q();
            return;
        }
        if (qp2.o(this.f, ed0Var)) {
            kt5 kt5Var = this.h;
            if (!(kt5Var == null ? false : kt5.a(kt5Var.a, j))) {
                if (j != 9205357640488583168L) {
                    this.f = ed0Var;
                    this.h = new kt5(j);
                    this.g = zv5.b(new z72() { // from class: com.aibrowser.runtime.kj
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            return ((wp5) ed0Var).b(j);
                        }
                    });
                }
            }
        } else if (j != 9205357640488583168L) {
            this.f = ed0Var;
            this.h = new kt5(j);
            this.g = zv5.b(new z72() { // from class: com.aibrowser.runtime.kj
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    return ((wp5) ed0Var).b(j);
                }
            });
        }
        zg zgVarA = a();
        pd1 pd1Var = this.g;
        zgVarA.j(pd1Var != null ? (Shader) pd1Var.getValue() : null);
        this.e = null;
        i78.b(this, f);
    }

    public final void d(long j) {
        ps0 ps0Var = this.e;
        if ((ps0Var == null ? false : pl6.a(ps0Var.a, j)) || j == 16) {
            return;
        }
        this.e = new ps0(j);
        setColor(rl3.X(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(an1 an1Var) {
        if (an1Var == null || qp2.o(this.i, an1Var)) {
            return;
        }
        this.i = an1Var;
        if (an1Var.equals(yy1.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(an1Var instanceof r06)) {
            lw.q();
            return;
        }
        a().n(1);
        r06 r06Var = (r06) an1Var;
        a().m(r06Var.a);
        zg zgVarA = a();
        ((Paint) zgVarA.c).setStrokeMiter(r06Var.b);
        a().l(r06Var.d);
        a().k(r06Var.c);
        ((Paint) a().c).setPathEffect(null);
    }

    public final void f(yp5 yp5Var) {
        if (yp5Var == null || qp2.o(this.d, yp5Var)) {
            return;
        }
        this.d = yp5Var;
        if (yp5Var.equals(yp5.d)) {
            clearShadowLayer();
            return;
        }
        yp5 yp5Var2 = this.d;
        float f = yp5Var2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (yp5Var2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), rl3.X(this.d.a));
    }

    public final void g(d76 d76Var) {
        if (d76Var == null || qp2.o(this.b, d76Var)) {
            return;
        }
        this.b = d76Var;
        int i = d76Var.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
