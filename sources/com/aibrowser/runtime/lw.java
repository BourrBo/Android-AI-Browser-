package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lw implements zj1, go1 {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c() {
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(int i, String str, int i2) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void e(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void f(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void g(String str, int i, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + i + obj + obj2).toString());
    }

    public static /* synthetic */ void h(String str, long j, Object obj) {
        throw new IllegalArgumentException((str + j + obj).toString());
    }

    public static /* synthetic */ void i(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + '\'').toString());
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void m() {
        throw new lu0((char) 0);
    }

    public static /* synthetic */ void n(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void o(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void q() {
        throw new lu0((char) 0);
    }

    public static /* synthetic */ void r(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void s(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void t(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void u(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void v(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void w(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void x(String str, Object obj, Object obj2) {
        throw new AssertionError(str + obj + obj2);
    }

    @Override // com.aibrowser.runtime.zj1
    public double b(double d) {
        switch (this.a) {
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case lo8.a /* 9 */:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case lo8.b /* 10 */:
                float[] fArr = at0.a;
                return at0.b(at0.c, d);
            case 11:
                float[] fArr2 = at0.a;
                return at0.a(at0.c, d);
            case lo8.c /* 12 */:
                float[] fArr3 = at0.a;
                return at0.d(at0.d, d);
            default:
                float[] fArr4 = at0.a;
                return at0.c(at0.d, d);
        }
    }

    @Override // com.aibrowser.runtime.go1
    public float a(float f) {
        return f;
    }
}
