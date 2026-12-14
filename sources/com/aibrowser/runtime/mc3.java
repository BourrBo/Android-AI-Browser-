package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mc3 {
    public final ng a;
    public final gm2 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public bb6 j;
    public pb6 k;
    public k34 l;
    public c15 m;
    public c15 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = tl3.a();
    public final Matrix q = new Matrix();

    public mc3(ng ngVar, gm2 gm2Var) {
        this.a = ngVar;
        this.b = gm2Var;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    public final void a() {
        gm2 gm2Var = this.b;
        InputMethodManager inputMethodManagerA = gm2Var.A();
        View view = (View) gm2Var.k;
        if (!inputMethodManagerA.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        tl3.d(fArr);
        o53 o53Var = (o53) this.a.r.B.getValue();
        if (o53Var != null) {
            if (!o53Var.s()) {
                o53Var = null;
            }
            if (o53Var != null) {
                o53Var.l(fArr);
            }
        }
        c15 c15Var = this.n;
        c15Var.getClass();
        float f = -c15Var.a;
        c15 c15Var2 = this.n;
        c15Var2.getClass();
        tl3.f(fArr, f, -c15Var2.b);
        Matrix matrix = this.q;
        y75.M(matrix, fArr);
        bb6 bb6Var = this.j;
        bb6Var.getClass();
        long j = bb6Var.b;
        k34 k34Var = this.l;
        k34Var.getClass();
        pb6 pb6Var = this.k;
        pb6Var.getClass();
        c15 c15Var3 = this.m;
        c15Var3.getClass();
        c15 c15Var4 = this.n;
        c15Var4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        zb6 zb6Var = bb6Var.c;
        int iG = zb6.g(j);
        builder.setSelectionRange(iG, zb6.f(j));
        i55 i55Var = i55.l;
        if (z && iG >= 0) {
            int i = k34Var.i(iG);
            c15 c15VarC = pb6Var.c(i);
            float fN = et2.n(c15VarC.a, 0.0f, (int) (pb6Var.c >> 32));
            boolean zA = qp8.a(c15Var3, fN, c15VarC.b);
            boolean zA2 = qp8.a(c15Var3, fN, c15VarC.d);
            boolean z5 = pb6Var.a(i) == i55Var;
            int i2 = (zA || zA2) ? 1 : 0;
            if (!zA || !zA2) {
                i2 |= 2;
            }
            if (z5) {
                i2 |= 4;
            }
            float f2 = c15VarC.b;
            float f3 = c15VarC.d;
            builder.setInsertionMarkerLocation(fN, f2, f3, f3, i2);
        }
        if (z2) {
            int iG2 = zb6Var != null ? zb6.g(zb6Var.a) : -1;
            int iF = zb6Var != null ? zb6.f(zb6Var.a) : -1;
            if (iG2 >= 0 && iG2 < iF) {
                builder.setComposingText(iG2, bb6Var.a.l.subSequence(iG2, iF));
                int i3 = k34Var.i(iG2);
                int i4 = k34Var.i(iF);
                float[] fArr2 = new float[(i4 - i3) * 4];
                pb6Var.b.a(fo2.d(i3, i4), fArr2);
                while (iG2 < iF) {
                    int i5 = k34Var.i(iG2);
                    int i6 = (i5 - i3) * 4;
                    float f4 = fArr2[i6];
                    float f5 = fArr2[i6 + 1];
                    int i7 = iF;
                    float f6 = fArr2[i6 + 2];
                    float f7 = fArr2[i6 + 3];
                    int i8 = i3;
                    int i9 = (c15Var3.a < f6 ? 1 : 0) & (f4 < c15Var3.c ? 1 : 0) & (c15Var3.b < f7 ? 1 : 0) & (f5 < c15Var3.d ? 1 : 0);
                    if (!qp8.a(c15Var3, f4, f5) || !qp8.a(c15Var3, f6, f7)) {
                        i9 |= 2;
                    }
                    if (pb6Var.a(i5) == i55Var) {
                        i9 |= 4;
                    }
                    int i10 = iG2;
                    builder.addCharacterBounds(i10, f4, f5, f6, f7, i9);
                    iG2 = i10 + 1;
                    iF = i7;
                    i3 = i8;
                }
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33 && z3) {
            g3.j(builder, c15Var4);
        }
        if (i11 >= 34 && z4) {
            fe8.a(builder, pb6Var, c15Var3);
        }
        gm2Var.A().updateCursorAnchorInfo(view, builder.build());
        this.e = false;
    }
}
