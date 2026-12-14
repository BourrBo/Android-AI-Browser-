package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p94 implements hi0, ab4, ee4 {
    public final wd4 k;
    public float m;
    public float n;
    public final vh0 r;
    public za4 s;
    public final HashMap o = new HashMap();
    public final HashMap p = new HashMap();
    public final float[] q = {880.0f, -1000.0f};
    public final HashMap l = new HashMap();

    public p94(vh0 vh0Var, wd4 wd4Var) {
        this.r = vh0Var;
        this.k = wd4Var;
        th0 th0VarL0 = vh0Var.l0(ci0.k5);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            int size = rh0Var.k.size();
            int i = 0;
            while (i < size - 1) {
                int i2 = i + 1;
                th0 th0VarJ0 = rh0Var.j0(i);
                if (th0VarJ0 instanceof ei0) {
                    ei0 ei0Var = (ei0) th0VarJ0;
                    int i3 = i + 2;
                    th0 th0VarJ1 = rh0Var.j0(i2);
                    if (th0VarJ1 instanceof rh0) {
                        rh0 rh0Var2 = (rh0) th0VarJ1;
                        int iH0 = ei0Var.h0();
                        int size2 = rh0Var2.k.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            th0 th0VarJ2 = rh0Var2.j0(i4);
                            if (th0VarJ2 instanceof ei0) {
                                this.l.put(Integer.valueOf(iH0 + i4), Float.valueOf(((ei0) th0VarJ2).f0()));
                            } else {
                                Log.w("PdfBox-Android", "Expected a number array member, got " + th0VarJ2);
                            }
                        }
                        i = i3;
                    } else {
                        if (i3 >= size) {
                            Log.w("PdfBox-Android", "premature end of widths array");
                            break;
                        }
                        i += 3;
                        th0 th0VarJ3 = rh0Var.j0(i3);
                        if ((th0VarJ1 instanceof ei0) && (th0VarJ3 instanceof ei0)) {
                            int iH1 = ((ei0) th0VarJ1).h0();
                            float fF0 = ((ei0) th0VarJ3).f0();
                            for (int iH2 = ei0Var.h0(); iH2 <= iH1; iH2++) {
                                this.l.put(Integer.valueOf(iH2), Float.valueOf(fF0));
                            }
                        } else {
                            Log.w("PdfBox-Android", "Expected two numbers, got " + th0VarJ1 + " and " + th0VarJ3);
                        }
                    }
                } else {
                    Log.w("PdfBox-Android", "Expected a number array member, got " + th0VarJ0);
                    i = i2;
                }
            }
        }
        HashMap map = this.p;
        HashMap map2 = this.o;
        float[] fArr = this.q;
        vh0 vh0Var2 = this.r;
        th0 th0VarL1 = vh0Var2.l0(ci0.s1);
        if (th0VarL1 instanceof rh0) {
            rh0 rh0Var3 = (rh0) th0VarL1;
            th0 th0VarJ4 = rh0Var3.j0(0);
            th0 th0VarJ5 = rh0Var3.j0(1);
            if ((th0VarJ4 instanceof ei0) && (th0VarJ5 instanceof ei0)) {
                fArr[0] = ((ei0) th0VarJ4).f0();
                fArr[1] = ((ei0) th0VarJ5).f0();
            }
        }
        th0 th0VarL2 = vh0Var2.l0(ci0.l5);
        if (th0VarL2 instanceof rh0) {
            rh0 rh0Var4 = (rh0) th0VarL2;
            int i5 = 0;
            while (i5 < rh0Var4.k.size()) {
                ei0 ei0Var2 = (ei0) rh0Var4.j0(i5);
                int i6 = i5 + 1;
                th0 th0VarJ6 = rh0Var4.j0(i6);
                if (th0VarJ6 instanceof rh0) {
                    rh0 rh0Var5 = (rh0) th0VarJ6;
                    for (int i7 = 0; i7 < rh0Var5.k.size(); i7 += 3) {
                        int iH3 = (i7 / 3) + ei0Var2.h0();
                        ei0 ei0Var3 = (ei0) rh0Var5.j0(i7);
                        ei0 ei0Var4 = (ei0) rh0Var5.j0(i7 + 1);
                        ei0 ei0Var5 = (ei0) rh0Var5.j0(i7 + 2);
                        map2.put(Integer.valueOf(iH3), Float.valueOf(ei0Var3.f0()));
                        map.put(Integer.valueOf(iH3), new zp6(ei0Var4.f0(), ei0Var5.f0()));
                    }
                } else {
                    int iH4 = ((ei0) th0VarJ6).h0();
                    ei0 ei0Var6 = (ei0) rh0Var4.j0(i5 + 2);
                    ei0 ei0Var7 = (ei0) rh0Var4.j0(i5 + 3);
                    int i8 = i5 + 4;
                    ei0 ei0Var8 = (ei0) rh0Var4.j0(i8);
                    for (int iH5 = ei0Var2.h0(); iH5 <= iH4; iH5++) {
                        map2.put(Integer.valueOf(iH5), Float.valueOf(ei0Var6.f0()));
                        map.put(Integer.valueOf(iH5), new zp6(ei0Var7.f0(), ei0Var8.f0()));
                    }
                    i6 = i8;
                }
                i5 = i6 + 1;
            }
        }
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean c(int i) {
        return this.l.get(Integer.valueOf(i(i))) != null;
    }

    public int i(int i) {
        return this.k.u.b(i);
    }

    public abstract int k(int i);

    public byte[] l(int i) {
        throw new UnsupportedOperationException();
    }

    public float n() {
        float fFloatValue;
        if (this.n == 0.0f) {
            int i = 0;
            HashMap map = this.l;
            if (map != null) {
                fFloatValue = 0.0f;
                for (Float f : map.values()) {
                    if (f.floatValue() > 0.0f) {
                        fFloatValue += f.floatValue();
                        i++;
                    }
                }
            } else {
                fFloatValue = 0.0f;
            }
            if (i != 0) {
                this.n = fFloatValue / i;
            }
            float f2 = this.n;
            if (f2 <= 0.0f || Float.isNaN(f2)) {
                this.n = q();
            }
        }
        return this.n;
    }

    public final String o() {
        return this.r.u0(ci0.P);
    }

    public final j94 p() {
        th0 th0VarL0 = this.r.l0(ci0.z0);
        if (th0VarL0 instanceof vh0) {
            return new j94((vh0) th0VarL0, (byte) 5);
        }
        return null;
    }

    public final float q() {
        float f = this.m;
        if (f != 0.0f) {
            return f;
        }
        th0 th0VarL0 = this.r.l0(ci0.r1);
        if (!(th0VarL0 instanceof ei0)) {
            this.m = 1000.0f;
            return 1000.0f;
        }
        float fF0 = ((ei0) th0VarL0).f0();
        this.m = fF0;
        return fF0;
    }

    public final za4 r() {
        vh0 vh0Var;
        if (this.s == null && (vh0Var = (vh0) this.r.l0(ci0.O1)) != null) {
            this.s = new za4(vh0Var);
        }
        return this.s;
    }

    public final int[] s() throws IOException {
        th0 th0VarL0 = this.r.l0(ci0.y0);
        if (!(th0VarL0 instanceof ki0)) {
            return null;
        }
        ai0 ai0VarF0 = ((ki0) th0VarL0).F0(o91.b);
        byte[] bArrE = wk8.e(ai0VarF0);
        wk8.b(ai0VarF0);
        int length = bArrE.length / 2;
        int[] iArr = new int[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = ((bArrE[i] & 255) << 8) | (bArrE[i + 1] & 255);
            i += 2;
        }
        return iArr;
    }
}
