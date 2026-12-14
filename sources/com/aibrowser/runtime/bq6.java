package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bq6 extends gp6 {
    public final ed2 b;
    public String c;
    public boolean d;
    public final wm1 e;
    public z72 f;
    public final hi4 g;
    public g50 h;
    public final hi4 i;
    public long j;
    public float k;
    public float l;
    public final aq6 m;

    public bq6(ed2 ed2Var) {
        this.b = ed2Var;
        ed2Var.i = new aq6(this, (byte) 0);
        this.c = "";
        this.d = true;
        this.e = new wm1();
        this.f = new jo6((byte) 3);
        this.g = ip2.A(null);
        this.i = ip2.A(new kt5(0L));
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new aq6(this, (byte) 1);
    }

    @Override // com.aibrowser.runtime.gp6
    public final void a(zm1 zm1Var) {
        e(zm1Var, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    public final void e(zm1 zm1Var, float f, g50 g50Var) {
        int i;
        g50 g50Var2;
        xf xfVarA;
        char c;
        long j;
        long jB;
        g50 g50Var3;
        int i2;
        int i3;
        ed2 ed2Var = this.b;
        boolean z = ed2Var.d;
        hi4 hi4Var = this.g;
        if (!z || ed2Var.e == 16) {
            i = 0;
        } else {
            g50 g50Var4 = (g50) hi4Var.getValue();
            int i4 = dq6.a;
            if (!(g50Var4 instanceof g50) ? g50Var4 == null : (i3 = g50Var4.c) == 5 || i3 == 3) {
                i = 0;
            } else if (!(g50Var instanceof g50) ? g50Var == null : (i2 = g50Var.c) == 5 || i2 == 3) {
                i = 0;
            } else {
                i = 1;
            }
        }
        boolean z2 = this.d;
        wm1 wm1Var = this.e;
        if (z2 || !kt5.a(this.j, zm1Var.h())) {
            if (i == 1) {
                jB = ed2Var.e;
                int i5 = dq6.a;
                if (ps0.c(jB) != 1.0f) {
                    jB = ps0.b(1.0f, jB);
                }
                g50Var2 = new g50(jB, 5);
            } else {
                g50Var2 = null;
            }
            this.h = g50Var2;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
            hi4 hi4Var2 = this.i;
            this.k = fIntBitsToFloat / Float.intBitsToFloat((int) (((kt5) hi4Var2.getValue()).a >> 32));
            this.l = Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) / Float.intBitsToFloat((int) (((kt5) hi4Var2.getValue()).a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (zm1Var.h() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L))))) & 4294967295L);
            p53 layoutDirection = zm1Var.getLayoutDirection();
            xfVarA = wm1Var.a;
            uc ucVar = wm1Var.b;
            if (xfVarA != null || ucVar == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i6 = (int) (jCeil >> 32);
                Bitmap bitmap = xfVarA.a;
                c = ' ';
                j = 4294967295L;
                if (i6 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || wm1Var.d != i) {
                }
                wm1Var.c = jCeil;
                rl0 rl0Var = wm1Var.e;
                ql0 ql0Var = rl0Var.k;
                long jD = fo2.D(jCeil);
                wc1 wc1Var = ql0Var.a;
                p53 p53Var = ql0Var.b;
                pl0 pl0Var = ql0Var.c;
                uc ucVar2 = ucVar;
                long j2 = ql0Var.d;
                ql0Var.a = zm1Var;
                ql0Var.b = layoutDirection;
                ql0Var.c = ucVar2;
                ql0Var.d = jD;
                ucVar2.e();
                zm1.j(rl0Var, ps0.b, 0L, 0L, 0.0f, 62);
                this.m.A(rl0Var);
                ucVar2.p();
                ql0Var.a = wc1Var;
                ql0Var.b = p53Var;
                ql0Var.c = pl0Var;
                ql0Var.d = j2;
                xfVarA.d();
                this.d = false;
                this.j = zm1Var.h();
            }
            xfVarA = zk8.a((int) (jCeil >> c), (int) (jCeil & j), i);
            Canvas canvas = vc.a;
            ucVar = new uc();
            ucVar.a = new Canvas(y68.a(xfVarA));
            wm1Var.a = xfVarA;
            wm1Var.b = ucVar;
            wm1Var.d = i;
            wm1Var.c = jCeil;
            rl0 rl0Var2 = wm1Var.e;
            ql0 ql0Var2 = rl0Var2.k;
            long jD2 = fo2.D(jCeil);
            wc1 wc1Var2 = ql0Var2.a;
            p53 p53Var2 = ql0Var2.b;
            pl0 pl0Var2 = ql0Var2.c;
            uc ucVar3 = ucVar;
            long j3 = ql0Var2.d;
            ql0Var2.a = zm1Var;
            ql0Var2.b = layoutDirection;
            ql0Var2.c = ucVar3;
            ql0Var2.d = jD2;
            ucVar3.e();
            zm1.j(rl0Var2, ps0.b, 0L, 0L, 0.0f, 62);
            this.m.A(rl0Var2);
            ucVar3.p();
            ql0Var2.a = wc1Var2;
            ql0Var2.b = p53Var2;
            ql0Var2.c = pl0Var2;
            ql0Var2.d = j3;
            xfVarA.d();
            this.d = false;
            this.j = zm1Var.h();
        } else {
            xf xfVar = wm1Var.a;
            if (i != (xfVar != null ? xfVar.a() : 0)) {
                if (i == 1) {
                    jB = ed2Var.e;
                    int i7 = dq6.a;
                    if (ps0.c(jB) != 1.0f) {
                        jB = ps0.b(1.0f, jB);
                    }
                    g50Var2 = new g50(jB, 5);
                } else {
                    g50Var2 = null;
                }
                this.h = g50Var2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                hi4 hi4Var3 = this.i;
                this.k = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((kt5) hi4Var3.getValue()).a >> 32));
                this.l = Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) / Float.intBitsToFloat((int) (((kt5) hi4Var3.getValue()).a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (zm1Var.h() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L))))) & 4294967295L);
                p53 layoutDirection2 = zm1Var.getLayoutDirection();
                xfVarA = wm1Var.a;
                uc ucVar4 = wm1Var.b;
                if (xfVarA != null) {
                    c = ' ';
                    j = 4294967295L;
                    xfVarA = zk8.a((int) (jCeil2 >> c), (int) (jCeil2 & j), i);
                    Canvas canvas2 = vc.a;
                    ucVar4 = new uc();
                    ucVar4.a = new Canvas(y68.a(xfVarA));
                    wm1Var.a = xfVarA;
                    wm1Var.b = ucVar4;
                    wm1Var.d = i;
                } else {
                    c = ' ';
                    j = 4294967295L;
                    xfVarA = zk8.a((int) (jCeil2 >> c), (int) (jCeil2 & j), i);
                    Canvas canvas3 = vc.a;
                    ucVar4 = new uc();
                    ucVar4.a = new Canvas(y68.a(xfVarA));
                    wm1Var.a = xfVarA;
                    wm1Var.b = ucVar4;
                    wm1Var.d = i;
                }
                wm1Var.c = jCeil2;
                rl0 rl0Var3 = wm1Var.e;
                ql0 ql0Var3 = rl0Var3.k;
                long jD3 = fo2.D(jCeil2);
                wc1 wc1Var3 = ql0Var3.a;
                p53 p53Var3 = ql0Var3.b;
                pl0 pl0Var3 = ql0Var3.c;
                uc ucVar5 = ucVar4;
                long j4 = ql0Var3.d;
                ql0Var3.a = zm1Var;
                ql0Var3.b = layoutDirection2;
                ql0Var3.c = ucVar5;
                ql0Var3.d = jD3;
                ucVar5.e();
                zm1.j(rl0Var3, ps0.b, 0L, 0L, 0.0f, 62);
                this.m.A(rl0Var3);
                ucVar5.p();
                ql0Var3.a = wc1Var3;
                ql0Var3.b = p53Var3;
                ql0Var3.c = pl0Var3;
                ql0Var3.d = j4;
                xfVarA.d();
                this.d = false;
                this.j = zm1Var.h();
            }
        }
        if (g50Var != null) {
            g50Var3 = g50Var;
        } else {
            g50Var3 = ((g50) hi4Var.getValue()) != null ? (g50) hi4Var.getValue() : this.h;
        }
        xf xfVar2 = wm1Var.a;
        if (xfVar2 == null) {
            rl2.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        zm1.c0(zm1Var, xfVar2, wm1Var.c, 0L, f, g50Var3, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        hi4 hi4Var = this.i;
        sb.append(Float.intBitsToFloat((int) (((kt5) hi4Var.getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((kt5) hi4Var.getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
