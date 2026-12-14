package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y98 {
    public static final void a(h80 h80Var, mv0 mv0Var, z92 z92Var, int i) {
        h80Var.getClass();
        z92Var.X(1627747021);
        int i2 = (z92Var.f(h80Var) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            ox4 ox4Var = ch3.a;
            od3 od3Var = (od3) z92Var.j(ox4Var);
            g44 g44VarA = eh3.a(z92Var);
            if (g44VarA == null) {
                lw.r("Required value was null.");
                return;
            }
            ox4 ox4Var2 = dh3.a;
            hx3 hx3Var = (hx3) z92Var.j(ox4Var2);
            if (hx3Var == null) {
                lw.r("Required value was null.");
                return;
            }
            boolean zF = z92Var.f(od3Var) | ((i2 & 14) == 4);
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (zF || objK == obj) {
                objK = new j80(od3Var, h80Var);
                z92Var.g0(objK);
            }
            j80 j80Var = (j80) objK;
            boolean zH = z92Var.h(j80Var);
            Object objK2 = z92Var.K();
            if (zH || objK2 == obj) {
                objK2 = new f0(j80Var, (byte) 15);
                z92Var.g0(objK2);
            }
            rl3.f(j80Var, (k82) objK2, z92Var);
            boolean zF2 = z92Var.f(j80Var) | z92Var.f(g44VarA) | z92Var.f(hx3Var);
            Object objK3 = z92Var.K();
            if (zF2 || objK3 == obj) {
                objK3 = new i80(j80Var, g44VarA, hx3Var);
                z92Var.g0(objK3);
            }
            Object obj2 = (i80) objK3;
            b91.g(new rx4[]{ox4Var.a(j80Var), eh3.a.a(obj2), ox4Var2.a(obj2)}, mv0Var, z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 10, i, h80Var, mv0Var);
        }
    }

    public static boolean b(short[] sArr, short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    public static boolean c(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    public static boolean d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    public static boolean e(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }
}
