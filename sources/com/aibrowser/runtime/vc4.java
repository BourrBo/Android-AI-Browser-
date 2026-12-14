package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vc4 implements hi0 {
    public static final vc4 l = new vc4(612.0f, 792.0f);
    public final rh0 k;

    static {
        new vc4(612.0f, 1008.0f);
        new vc4(2383.937f, 3370.3938f);
        new vc4(1683.7795f, 2383.937f);
        new vc4(1190.5513f, 1683.7795f);
        new vc4(841.8898f, 1190.5513f);
        new vc4(595.27563f, 841.8898f);
        new vc4(419.52756f, 595.27563f);
        new vc4(297.63782f, 419.52756f);
    }

    public vc4(rh0 rh0Var) {
        float[] fArrCopyOf = Arrays.copyOf(rh0Var.n0(), 4);
        rh0 rh0Var2 = new rh0();
        this.k = rh0Var2;
        rh0Var2.f0(new yh0(Math.min(fArrCopyOf[0], fArrCopyOf[2])));
        rh0Var2.f0(new yh0(Math.min(fArrCopyOf[1], fArrCopyOf[3])));
        rh0Var2.f0(new yh0(Math.max(fArrCopyOf[0], fArrCopyOf[2])));
        rh0Var2.f0(new yh0(Math.max(fArrCopyOf[1], fArrCopyOf[3])));
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final boolean c(float f, float f2) {
        return f >= e() && f <= g() && f2 >= f() && f2 <= h();
    }

    public final float d() {
        return h() - f();
    }

    public final float e() {
        return ((ei0) this.k.g0(0)).f0();
    }

    public final float f() {
        return ((ei0) this.k.g0(1)).f0();
    }

    public final float g() {
        return ((ei0) this.k.g0(2)).f0();
    }

    public final float h() {
        return ((ei0) this.k.g0(3)).f0();
    }

    public final float i() {
        return g() - e();
    }

    public final void k(float f) {
        this.k.m0(0, new yh0(f));
    }

    public final void l(float f) {
        this.k.m0(1, new yh0(f));
    }

    public final void n(float f) {
        this.k.m0(2, new yh0(f));
    }

    public final void o(float f) {
        this.k.m0(3, new yh0(f));
    }

    public final Path p() {
        float fE = e();
        float f = f();
        float fG = g();
        float fH = h();
        Path path = new Path();
        path.moveTo(fE, f);
        path.lineTo(fG, f);
        path.lineTo(fG, fH);
        path.lineTo(fE, fH);
        path.close();
        return path;
    }

    public final Path q(sl3 sl3Var) {
        float fE = e();
        float f = f();
        float fG = g();
        float fH = h();
        PointF pointFQ = sl3Var.q(fE, f);
        PointF pointFQ2 = sl3Var.q(fG, f);
        PointF pointFQ3 = sl3Var.q(fG, fH);
        PointF pointFQ4 = sl3Var.q(fE, fH);
        Path path = new Path();
        path.moveTo(pointFQ.x, pointFQ.y);
        path.lineTo(pointFQ2.x, pointFQ2.y);
        path.lineTo(pointFQ3.x, pointFQ3.y);
        path.lineTo(pointFQ4.x, pointFQ4.y);
        path.close();
        return path;
    }

    public final String toString() {
        return "[" + e() + "," + f() + "," + g() + "," + h() + "]";
    }

    public vc4(float f, float f2) {
        this(0.0f, 0.0f, f, f2);
    }

    public vc4(float f, float f2, float f3, float f4) {
        rh0 rh0Var = new rh0();
        this.k = rh0Var;
        rh0Var.f0(new yh0(f));
        rh0Var.f0(new yh0(f2));
        rh0Var.f0(new yh0(f + f3));
        rh0Var.f0(new yh0(f2 + f4));
    }

    public vc4(y60 y60Var) {
        rh0 rh0Var = new rh0();
        this.k = rh0Var;
        rh0Var.f0(new yh0(y60Var.a));
        rh0Var.f0(new yh0(y60Var.b));
        rh0Var.f0(new yh0(y60Var.c));
        rh0Var.f0(new yh0(y60Var.d));
    }

    public vc4() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
