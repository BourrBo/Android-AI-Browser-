package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b41 {
    public final bg6 a;
    public final rb6 b;
    public final eh0 c;
    public final d31 d;
    public vx5 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final CursorAnchorInfo.Builder j = new CursorAnchorInfo.Builder();
    public final float[] k = tl3.a();
    public final Matrix l = new Matrix();

    public b41(bg6 bg6Var, rb6 rb6Var, eh0 eh0Var, d31 d31Var) {
        this.a = bg6Var;
        this.b = rb6Var;
        this.c = eh0Var;
        this.d = d31Var;
    }

    public final CursorAnchorInfo a() {
        o53 o53Var;
        o53 o53VarB;
        pb6 pb6VarC;
        rb6 rb6Var = this.b;
        o53 o53VarE = rb6Var.e();
        if (o53VarE != null) {
            if (!o53VarE.s()) {
                o53VarE = null;
            }
            if (o53VarE != null && (o53Var = (o53) rb6Var.d.getValue()) != null) {
                if (!o53Var.s()) {
                    o53Var = null;
                }
                if (o53Var != null && (o53VarB = rb6Var.b()) != null) {
                    if (!o53VarB.s()) {
                        o53VarB = null;
                    }
                    if (o53VarB != null && (pb6VarC = rb6Var.c()) != null) {
                        l76 l76VarD = this.a.d();
                        float[] fArr = this.k;
                        tl3.d(fArr);
                        o53VarE.l(fArr);
                        Matrix matrix = this.l;
                        y75.M(matrix, fArr);
                        c15 c15VarK = ht7.d(o53Var).k(o53VarE.T(o53Var, 0L));
                        c15 c15VarK2 = ht7.d(o53VarB).k(o53VarE.T(o53VarB, 0L));
                        long j = l76VarD.n;
                        zb6 zb6Var = l76VarD.o;
                        boolean z = this.f;
                        boolean z2 = this.g;
                        boolean z3 = this.h;
                        boolean z4 = this.i;
                        CursorAnchorInfo.Builder builder = this.j;
                        builder.reset();
                        builder.setMatrix(matrix);
                        int iG = zb6.g(j);
                        builder.setSelectionRange(iG, zb6.f(j));
                        i55 i55Var = i55.l;
                        if (z && iG >= 0) {
                            c15 c15VarC = pb6VarC.c(iG);
                            float fN = et2.n(c15VarC.a, 0.0f, (int) (pb6VarC.c >> 32));
                            boolean zA = qp8.a(c15VarK, fN, c15VarC.b);
                            boolean zA2 = qp8.a(c15VarK, fN, c15VarC.d);
                            boolean z5 = pb6VarC.a(iG) == i55Var;
                            int i = (zA || zA2) ? 1 : 0;
                            if (!zA || !zA2) {
                                i |= 2;
                            }
                            if (z5) {
                                i |= 4;
                            }
                            int i2 = i;
                            float f = c15VarC.b;
                            float f2 = c15VarC.d;
                            builder.setInsertionMarkerLocation(fN, f, f2, f2, i2);
                        }
                        if (z2) {
                            int iG2 = zb6Var != null ? zb6.g(zb6Var.a) : -1;
                            int iF = zb6Var != null ? zb6.f(zb6Var.a) : -1;
                            if (iG2 >= 0 && iG2 < iF) {
                                builder.setComposingText(iG2, l76VarD.m.subSequence(iG2, iF));
                                float[] fArr2 = new float[(iF - iG2) * 4];
                                pb6VarC.b.a(fo2.d(iG2, iF), fArr2);
                                int i3 = iG2;
                                while (i3 < iF) {
                                    int i4 = (i3 - iG2) * 4;
                                    float f3 = fArr2[i4];
                                    float f4 = fArr2[i4 + 1];
                                    float f5 = fArr2[i4 + 2];
                                    float f6 = fArr2[i4 + 3];
                                    int i5 = iF;
                                    int i6 = (f3 < c15VarK.c ? 1 : 0) & (c15VarK.a < f5 ? 1 : 0) & (c15VarK.b < f6 ? 1 : 0) & (f4 < c15VarK.d ? 1 : 0);
                                    if (!qp8.a(c15VarK, f3, f4) || !qp8.a(c15VarK, f5, f6)) {
                                        i6 |= 2;
                                    }
                                    if (pb6VarC.a(i3) == i55Var) {
                                        i6 |= 4;
                                    }
                                    builder.addCharacterBounds(i3, f3, f4, f5, f6, i6);
                                    i3++;
                                    iF = i5;
                                }
                            }
                        }
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 33 && z3) {
                            g3.j(builder, c15VarK2);
                        }
                        if (i7 >= 34 && z4) {
                            fe8.a(builder, pb6VarC, c15VarK);
                        }
                        return builder.build();
                    }
                }
            }
        }
        return null;
    }
}
