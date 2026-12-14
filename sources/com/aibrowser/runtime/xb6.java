package com.aibrowser.runtime;

import android.util.Log;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xb6 {
    public static final HashMap r;
    public final sl3 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final int[] k;
    public final ya4 l;
    public final float m;
    public final int n;
    public float[] o;
    public String p;
    public float q = -1.0f;

    static {
        HashMap map = new HashMap(31);
        map.put(96, "̀");
        map.put(715, "̀");
        map.put(39, "́");
        map.put(697, "́");
        map.put(714, "́");
        map.put(94, "̂");
        map.put(710, "̂");
        map.put(126, "̃");
        map.put(713, "̄");
        map.put(176, "̊");
        map.put(698, "̋");
        map.put(711, "̌");
        map.put(712, "̍");
        map.put(34, "̎");
        map.put(699, "̒");
        map.put(700, "̓");
        map.put(1158, "̓");
        map.put(1370, "̓");
        map.put(701, "̔");
        map.put(1157, "̔");
        map.put(1369, "̔");
        map.put(724, "̝");
        map.put(725, "̞");
        map.put(726, "̟");
        map.put(727, "̠");
        map.put(690, "̡");
        map.put(716, "̩");
        map.put(695, "̫");
        map.put(717, "̱");
        map.put(95, "̲");
        map.put(8270, "͙");
        r = map;
    }

    public xb6(int i, float f, float f2, sl3 sl3Var, float f3, float f4, float f5, float f6, float f7, String str, int[] iArr, ya4 ya4Var, float f8, int i2) {
        this.a = sl3Var;
        this.b = f3;
        this.c = f4;
        this.e = i;
        this.d = f5;
        this.h = f2;
        this.i = f;
        this.o = new float[]{f6};
        this.j = f7;
        this.p = str;
        this.k = iArr;
        this.l = ya4Var;
        this.m = f8;
        this.n = i2;
        float f9 = i;
        this.f = e(f9);
        if (i == 0 || i == 180) {
            this.g = f2 - g(f9);
        } else {
            this.g = f - g(f9);
        }
    }

    public final boolean a(xb6 xb6Var) {
        double d = d();
        double dC = c(b());
        double d2 = d + dC;
        double d3 = xb6Var.d();
        double dC2 = ((double) xb6Var.c(xb6Var.b())) + d3;
        if (dC2 <= d || d3 >= d2) {
            return false;
        }
        double dF = f();
        double dF2 = xb6Var.f();
        if (((double) xb6Var.d) + dF2 < dF || dF2 > dF + ((double) this.d)) {
            return false;
        }
        if (d3 <= d || dC2 <= d2) {
            return d3 >= d || dC2 >= d2 || (dC2 - d) / dC > 0.15d;
        }
        return (d2 - d3) / dC > 0.15d;
    }

    public final float b() {
        float f = this.q;
        if (f >= 0.0f) {
            return f;
        }
        float[] fArr = this.a.k;
        float f2 = fArr[4];
        float f3 = fArr[1];
        float f4 = fArr[3];
        float f5 = fArr[0];
        if (f2 > 0.0f && Math.abs(f3) < f5 && Math.abs(f4) < f2 && f5 > 0.0f) {
            this.q = 0.0f;
            return 0.0f;
        }
        if (f2 < 0.0f && Math.abs(f3) < Math.abs(f5) && Math.abs(f4) < Math.abs(f2) && f5 < 0.0f) {
            this.q = 180.0f;
            return 180.0f;
        }
        if (Math.abs(f2) < Math.abs(f4) && f3 > 0.0f && f4 < 0.0f && Math.abs(f5) < f3) {
            this.q = 90.0f;
            return 90.0f;
        }
        if (Math.abs(f2) >= f4 || f3 >= 0.0f || f4 <= 0.0f || Math.abs(f5) >= Math.abs(f3)) {
            this.q = 0.0f;
            return 0.0f;
        }
        this.q = 270.0f;
        return 270.0f;
    }

    public final float c(float f) {
        sl3 sl3Var = this.a;
        return (f == 90.0f || f == 270.0f) ? Math.abs(this.c - sl3Var.l()) : Math.abs(this.b - sl3Var.k());
    }

    public final float d() {
        return e(b());
    }

    public final float e(float f) {
        float f2;
        float fL;
        sl3 sl3Var = this.a;
        if (f == 0.0f) {
            return sl3Var.k();
        }
        if (f == 90.0f) {
            return sl3Var.l();
        }
        if (f == 180.0f) {
            f2 = this.i;
            fL = sl3Var.k();
        } else {
            if (f != 270.0f) {
                return 0.0f;
            }
            f2 = this.h;
            fL = sl3Var.l();
        }
        return f2 - fL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb6)) {
            return false;
        }
        xb6 xb6Var = (xb6) obj;
        if (Float.compare(xb6Var.b, this.b) == 0 && Float.compare(xb6Var.c, this.c) == 0 && Float.compare(xb6Var.d, this.d) == 0 && this.e == xb6Var.e && Float.compare(xb6Var.f, this.f) == 0 && Float.compare(xb6Var.g, this.g) == 0 && Float.compare(xb6Var.h, this.h) == 0 && Float.compare(xb6Var.i, this.i) == 0 && Float.compare(xb6Var.j, this.j) == 0 && Float.compare(xb6Var.m, this.m) == 0 && this.n == xb6Var.n && this.a.equals(xb6Var.a) && Arrays.equals(this.k, xb6Var.k)) {
            return this.l.equals(xb6Var.l);
        }
        return false;
    }

    public final float f() {
        float f;
        float fG;
        float fB = b();
        if (fB == 0.0f || fB == 180.0f) {
            f = this.h;
            fG = g(fB);
        } else {
            f = this.i;
            fG = g(fB);
        }
        return f - fG;
    }

    public final float g(float f) {
        float f2;
        float fL;
        sl3 sl3Var = this.a;
        if (f == 0.0f) {
            return sl3Var.l();
        }
        if (f == 90.0f) {
            f2 = this.i;
            fL = sl3Var.k();
        } else {
            if (f != 180.0f) {
                if (f == 270.0f) {
                    return sl3Var.k();
                }
                return 0.0f;
            }
            f2 = this.h;
            fL = sl3Var.l();
        }
        return f2 - fL;
    }

    public final void h(int i, xb6 xb6Var) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) this.p, 0, i);
        float[] fArr = this.o;
        float[] fArr2 = new float[fArr.length + 1];
        System.arraycopy(fArr, 0, fArr2, 0, i);
        sb.append(this.p.charAt(i));
        fArr2[i] = this.o[i];
        String str = xb6Var.p;
        int iCodePointAt = str.codePointAt(0);
        Integer numValueOf = Integer.valueOf(iCodePointAt);
        HashMap map = r;
        sb.append(map.containsKey(numValueOf) ? (String) map.get(Integer.valueOf(iCodePointAt)) : Normalizer.normalize(str, Normalizer.Form.NFKC).trim());
        int i2 = i + 1;
        fArr2[i2] = 0.0f;
        sb.append(this.p.substring(i2));
        float[] fArr3 = this.o;
        System.arraycopy(fArr3, i2, fArr2, i + 2, (fArr3.length - i) - 1);
        this.p = sb.toString();
        this.o = fArr2;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.m) + ((this.l.k.hashCode() + ((Arrays.hashCode(this.k) + ((Float.floatToIntBits(this.j) + ((Float.floatToIntBits(this.i) + ((Float.floatToIntBits(this.h) + ((Float.floatToIntBits(this.g) + ((Float.floatToIntBits(this.f) + ((((Float.floatToIntBits(this.d) + ((Float.floatToIntBits(this.c) + ((Float.floatToIntBits(this.b) + (Arrays.hashCode(this.a.k) * 31)) * 31)) * 31)) * 31) + this.e) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + this.n;
    }

    public final boolean i() {
        int type;
        String str = this.p;
        return str.length() == 1 && !"ー".equals(str) && ((type = Character.getType(str.charAt(0))) == 6 || type == 27 || type == 4);
    }

    public final void j(xb6 xb6Var) {
        if (xb6Var.p.length() > 1) {
            return;
        }
        float fD = xb6Var.d();
        int i = 0;
        float f = xb6Var.o[0] + fD;
        float fD2 = d();
        int length = this.p.length();
        float f2 = fD2;
        boolean z = false;
        while (i < length && !z) {
            float[] fArr = this.o;
            if (i >= fArr.length) {
                Log.i("PdfBox-Android", "diacritic " + xb6Var.p + " on ligature " + this.p + " is not supported yet and is ignored (PDFBOX-2831)");
                return;
            }
            float f3 = fArr[i];
            float f4 = f2 + f3;
            if (fD >= f2 || f > f4) {
                if (fD < f2 || f <= f4 || i == length - 1) {
                    h(i, xb6Var);
                }
                f2 += this.o[i];
                i++;
            } else if (i == 0) {
                h(i, xb6Var);
            } else {
                int i2 = i - 1;
                if ((f - f2) / f3 >= (f2 - fD) / fArr[i2]) {
                    h(i, xb6Var);
                } else {
                    h(i2, xb6Var);
                }
            }
            z = true;
            f2 += this.o[i];
            i++;
        }
    }

    public final String toString() {
        return this.p;
    }
}
