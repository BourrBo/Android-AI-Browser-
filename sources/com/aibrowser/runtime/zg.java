package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zg {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;

    public zg(Bundle bundle) {
        this.a = (byte) 2;
        bundle.getClass();
        this.c = et2.A("nav-entry-state:id", bundle);
        this.b = et2.u("nav-entry-state:destination-id", bundle);
        this.d = et2.y("nav-entry-state:args", bundle);
        this.e = et2.y("nav-entry-state:saved-state", bundle);
    }

    public String a() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.d)[i2];
            if (obj instanceof nn5) {
                nn5 nn5Var = (nn5) obj;
                boolean zO = qp2.o(nn5Var.h(), s06.c);
                int[] iArr = (int[]) this.e;
                if (!zO) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(nn5Var.f(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.e)[i2]);
                    sb.append("]");
                }
            } else if (obj == vj8.s) {
                sb.append("[<debug info disabled>]");
            } else if (obj != pm8.q) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public int b() {
        Paint.Cap strokeCap = ((Paint) this.c).getStrokeCap();
        int i = strokeCap == null ? -1 : ah.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int c() {
        Paint.Join strokeJoin = ((Paint) this.c).getStrokeJoin();
        int i = strokeJoin == null ? -1 : ah.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public void d() {
        int i = this.b * 2;
        this.d = Arrays.copyOf((Object[]) this.d, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        ix.z0(0, 0, 14, (int[]) this.e, iArr);
        this.e = iArr;
    }

    public void e(float f) {
        ((Paint) this.c).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void f(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        hy6.a.b((Paint) this.c, i);
    }

    public void g(long j) {
        hy6.a.c((Paint) this.c, j);
    }

    public void h(g50 g50Var) {
        this.e = g50Var;
        ((Paint) this.c).setColorFilter(g50Var != null ? o68.a(g50Var) : null);
    }

    public void i(int i) {
        ((Paint) this.c).setFilterBitmap(!(i == 0));
    }

    public void j(Shader shader) {
        this.d = shader;
        ((Paint) this.c).setShader(shader);
    }

    public void k(int i) {
        Paint.Cap cap;
        Paint paint = (Paint) this.c;
        if (i == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public void l(int i) {
        Paint.Join join;
        Paint paint = (Paint) this.c;
        if (i == 0) {
            join = Paint.Join.MITER;
        } else if (i == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public void m(float f) {
        ((Paint) this.c).setStrokeWidth(f);
    }

    public void n(int i) {
        ((Paint) this.c).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return a();
            default:
                return super.toString();
        }
    }

    public zg(pv3 pv3Var, int i) {
        this.a = (byte) 2;
        this.c = pv3Var.p;
        this.b = i;
        this.d = pv3Var.b();
        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        this.e = bundleB;
        pv3Var.r.H(bundleB);
    }

    public zg(vt2 vt2Var) {
        this.a = (byte) 1;
        this.c = vt2Var;
        this.d = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.e = iArr;
        this.b = -1;
    }

    public zg(Paint paint) {
        this.a = (byte) 0;
        this.c = paint;
        this.b = 3;
    }

    public zg(int i, kd0 kd0Var, u21 u21Var, e12 e12Var) {
        this.a = (byte) 3;
        this.c = e12Var;
        this.b = i;
        this.d = kd0Var;
        this.e = u21Var;
    }
}
