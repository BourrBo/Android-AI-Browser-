package com.aibrowser.runtime;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nk8 {
    public static final long a(long j, CharSequence charSequence) {
        int i = zb6.c;
        int iCharCount = (int) (j >> 32);
        int iCharCount2 = (int) (4294967295L & j);
        int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(charSequence, iCharCount) : 10;
        int iCodePointAt = iCharCount2 < charSequence.length() ? Character.codePointAt(charSequence, iCharCount2) : 10;
        if (l(iCodePointBefore) && (k(iCodePointAt) || j(iCodePointAt))) {
            do {
                iCharCount -= Character.charCount(iCodePointBefore);
                if (iCharCount == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            } while (l(iCodePointBefore));
            return fo2.d(iCharCount, iCharCount2);
        }
        if (!l(iCodePointAt)) {
            return j;
        }
        if (!k(iCodePointBefore) && !j(iCodePointBefore)) {
            return j;
        }
        do {
            iCharCount2 += Character.charCount(iCodePointAt);
            if (iCharCount2 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        } while (l(iCodePointAt));
        return fo2.d(iCharCount, iCharCount2);
    }

    public static final int b(hs3 hs3Var, long j, as6 as6Var) {
        float fG = as6Var != null ? as6Var.g() : 0.0f;
        int i = (int) (4294967295L & j);
        int iE = hs3Var.e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < hs3Var.f(iE) - fG || Float.intBitsToFloat(i) > hs3Var.b(iE) + fG) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-fG) || Float.intBitsToFloat(i2) > hs3Var.d + fG) {
            return -1;
        }
        return iE;
    }

    public static final int c(hs3 hs3Var, long j, o53 o53Var, as6 as6Var) {
        long jP;
        int iB;
        if (o53Var == null || (iB = b(hs3Var, (jP = o53Var.P(j)), as6Var)) == -1) {
            return -1;
        }
        return hs3Var.g(c34.a(jP, (hs3Var.b(iB) + hs3Var.f(iB)) / 2.0f, 1));
    }

    public static final long d(pb6 pb6Var, long j, long j2, o53 o53Var, as6 as6Var) {
        if (pb6Var != null) {
            hs3 hs3Var = pb6Var.b;
            if (o53Var != null) {
                long jP = o53Var.P(j);
                long jP2 = o53Var.P(j2);
                int iB = b(hs3Var, jP, as6Var);
                int iB2 = b(hs3Var, jP2, as6Var);
                if (iB != -1) {
                    if (iB2 != -1) {
                        iB = Math.min(iB, iB2);
                    }
                    iB2 = iB;
                } else if (iB2 == -1) {
                    return zb6.b;
                }
                float fB = (hs3Var.b(iB2) + hs3Var.f(iB2)) / 2.0f;
                int i = (int) (jP >> 32);
                int i2 = (int) (jP2 >> 32);
                return hs3Var.h(new c15(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), fB - 0.1f, Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), fB + 0.1f), 0, pc2.v);
            }
        }
        return zb6.b;
    }

    public static final long e(uc3 uc3Var, c15 c15Var, int i) {
        qb6 qb6VarD = uc3Var.d();
        hs3 hs3Var = qb6VarD != null ? qb6VarD.a.b : null;
        o53 o53VarC = uc3Var.c();
        return (hs3Var == null || o53VarC == null) ? zb6.b : hs3Var.h(c15Var.k(o53VarC.P(0L)), i, pc2.w);
    }

    public static final long f(rb6 rb6Var, c15 c15Var, int i) {
        pb6 pb6VarC = rb6Var.c();
        hs3 hs3Var = pb6VarC != null ? pb6VarC.b : null;
        o53 o53VarE = rb6Var.e();
        return (hs3Var == null || o53VarE == null) ? zb6.b : hs3Var.h(c15Var.k(o53VarE.P(0L)), i, pc2.w);
    }

    public static final long g(uc3 uc3Var, c15 c15Var, c15 c15Var2, int i) {
        long jE = e(uc3Var, c15Var, i);
        if (zb6.d(jE)) {
            return zb6.b;
        }
        long jE2 = e(uc3Var, c15Var2, i);
        if (zb6.d(jE2)) {
            return zb6.b;
        }
        int i2 = (int) (jE >> 32);
        int i3 = (int) (jE2 & 4294967295L);
        return fo2.d(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final long h(rb6 rb6Var, c15 c15Var, c15 c15Var2, int i) {
        long jF = f(rb6Var, c15Var, i);
        if (zb6.d(jF)) {
            return zb6.b;
        }
        long jF2 = f(rb6Var, c15Var2, i);
        if (zb6.d(jF2)) {
            return zb6.b;
        }
        int i2 = (int) (jF >> 32);
        int i3 = (int) (jF2 & 4294967295L);
        return fo2.d(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final boolean i(pb6 pb6Var, int i) {
        hs3 hs3Var = pb6Var.b;
        int iD = hs3Var.d(i);
        return i == pb6Var.h(iD) || i == hs3Var.c(iD, false) ? pb6Var.i(i) != pb6Var.a(i) : pb6Var.a(i) != pb6Var.a(i - 1);
    }

    public static final boolean j(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean k(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean l(int i) {
        int type;
        return (!k(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    public static final long m(int i, CharSequence charSequence) {
        int iCharCount = i;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            if (!k(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, i);
            if (!k(iCodePointAt)) {
                break;
            }
            i += Character.charCount(iCodePointAt);
        }
        return fo2.d(iCharCount, i);
    }

    public static final long n(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }
}
