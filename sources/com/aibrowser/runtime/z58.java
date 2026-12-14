package com.aibrowser.runtime;

import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z58 {
    public static final void a(final z72 z72Var, final mv0 mv0Var, final o82 o82Var, final o82 o82Var2, final o82 o82Var3, bq5 bq5Var, long j, long j2, long j3, long j4, final nh1 nh1Var, z92 z92Var, final int i) {
        z72 z72Var2;
        int i2;
        mv0 mv0Var2;
        o82 o82Var4;
        final bq5 bq5Var2;
        final long j5;
        final long j6;
        final long j7;
        final long j8;
        bq5 bq5VarA;
        long jE;
        long jE2;
        int i3;
        long jE3;
        long jE4;
        z92Var.X(94478519);
        if ((i & 6) == 0) {
            z72Var2 = z72Var;
            i2 = (z92Var.h(z72Var2) ? 4 : 2) | i;
        } else {
            z72Var2 = z72Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            mv0Var2 = mv0Var;
            i2 |= z92Var.h(mv0Var2) ? 32 : 16;
        } else {
            mv0Var2 = mv0Var;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(iq3.k) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            o82Var4 = o82Var;
            i2 |= z92Var.h(o82Var4) ? 2048 : 1024;
        } else {
            o82Var4 = o82Var;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 |= z92Var.h(o82Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= z92Var.h(o82Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= 268435456;
        }
        if (z92Var.N(i4 & 1, (306783379 & i4) != 306783378)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                bq5VarA = hq5.a(gm7.d, z92Var);
                jE = ws0.e(gm7.c, z92Var);
                jE2 = ws0.e(gm7.i, z92Var);
                i3 = i4 & (-2143289345);
                jE3 = ws0.e(gm7.e, z92Var);
                jE4 = ws0.e(gm7.g, z92Var);
            } else {
                z92Var.Q();
                i3 = i4 & (-2143289345);
                bq5VarA = bq5Var;
                jE = j;
                jE2 = j2;
                jE3 = j3;
                jE4 = j4;
            }
            z92Var.q();
            bq5 bq5Var3 = bq5VarA;
            long j9 = jE;
            long j10 = jE2;
            long j11 = jE3;
            long j12 = jE4;
            ya.c(z72Var2, mv0Var2, o82Var4, o82Var2, o82Var3, bq5Var3, j9, j10, j11, j12, nh1Var, z92Var, i3 & 2147483646, 3456);
            j8 = j12;
            j7 = j11;
            j6 = j10;
            j5 = j9;
            bq5Var2 = bq5Var3;
        } else {
            z92Var.Q();
            bq5Var2 = bq5Var;
            j5 = j;
            j6 = j2;
            j7 = j3;
            j8 = j4;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ic
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    z58.a(z72Var, mv0Var, o82Var, o82Var2, o82Var3, bq5Var2, j5, j6, j7, j8, nh1Var, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(k66 k66Var, Object obj, String str, int i, k82 k82Var) {
        k66Var.a.a(new u66(obj, str, i, k82Var));
    }

    public static final void c(k66 k66Var, Object obj, TextClassification textClassification, int i, Drawable drawable) {
        k66Var.a.a(new a76(obj, textClassification, i, drawable));
    }
}
