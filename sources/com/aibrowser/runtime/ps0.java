package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ps0 {
    public static final long b = rl3.d(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final /* synthetic */ int h = 0;
    public final long a;

    static {
        rl3.d(4282664004L);
        rl3.d(4287137928L);
        rl3.d(4291611852L);
        c = rl3.d(4294967295L);
        d = rl3.d(4294901760L);
        rl3.d(4278255360L);
        e = rl3.d(4278190335L);
        rl3.d(4294967040L);
        rl3.d(4278255615L);
        rl3.d(4294902015L);
        f = rl3.c(0);
        float[] fArr = at0.a;
        g = rl3.b(0.0f, 0.0f, 0.0f, 0.0f, at0.u);
    }

    public /* synthetic */ ps0(long j) {
        this.a = j;
    }

    public static final long a(long j, xs0 xs0Var) {
        gz0 gz0VarW;
        xs0 xs0VarE = e(j);
        int i = xs0VarE.c;
        int i2 = xs0Var.c;
        if ((i | i2) < 0) {
            gz0VarW = pj6.W(xs0VarE, xs0Var);
        } else {
            et3 et3Var = iz0.a;
            int i3 = i | (i2 << 6);
            Object objB = et3Var.b(i3);
            if (objB == null) {
                objB = pj6.W(xs0VarE, xs0Var);
                et3Var.h(i3, objB);
            }
            gz0VarW = (gz0) objB;
        }
        return gz0VarW.a(j);
    }

    public static long b(float f2, long j) {
        return rl3.b(g(j), f(j), d(j), f2, e(j));
    }

    public static final float c(long j) {
        float fQ;
        float f2;
        if ((63 & j) == 0) {
            fQ = (float) et2.Q((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fQ = (float) et2.Q((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fQ / f2;
    }

    public static final float d(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) et2.Q((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - t02.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final xs0 e(long j) {
        float[] fArr = at0.a;
        return at0.y[(int) (j & 63)];
    }

    public static final float f(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) et2.Q((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - t02.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) et2.Q((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - t02.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static String h(long j) {
        float fG = g(j);
        float f2 = f(j);
        float fD = d(j);
        float fC = c(j);
        String str = e(j).a;
        StringBuilder sbO = ps4.o("Color(", fG, ", ", f2, ", ");
        sbO.append(fD);
        sbO.append(", ");
        sbO.append(fC);
        sbO.append(", ");
        return ps4.n(sbO, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ps0) {
            return this.a == ((ps0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return h(this.a);
    }
}
