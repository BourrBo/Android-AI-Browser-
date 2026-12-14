package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ob2 extends ic1 implements ym1 {
    public final mf A;
    public final mo1 B;
    public final ue4 C;

    public ob2(f36 f36Var, mf mfVar, mo1 mo1Var, ue4 ue4Var) {
        this.A = mfVar;
        this.B = mo1Var;
        this.C = ue4Var;
        e1(f36Var);
    }

    public static boolean h1(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        boolean zH1;
        char c;
        long j;
        rl0 rl0Var = k63Var.k;
        long jH = rl0Var.h();
        mf mfVar = this.A;
        mfVar.j(jH);
        if (kt5.e(rl0Var.h())) {
            k63Var.b();
            return;
        }
        k63Var.b();
        mfVar.d.getValue();
        Canvas canvasA = vc.a(rl0Var.l.v());
        mo1 mo1Var = this.B;
        boolean zF = mo1.f(mo1Var.f);
        ue4 ue4Var = this.C;
        if (zF) {
            zH1 = h1(270.0f, (((long) Float.floatToRawIntBits(k63Var.m0(ue4Var.d(k63Var.getLayoutDirection())))) & 4294967295L) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)))) << 32), mo1Var.c(), canvasA);
        } else {
            zH1 = false;
        }
        if (mo1.f(mo1Var.d)) {
            c = ' ';
            j = 4294967295L;
            zH1 = h1(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(k63Var.m0(ue4Var.b))) & 4294967295L), mo1Var.e(), canvasA) || zH1;
        } else {
            c = ' ';
            j = 4294967295L;
        }
        if (mo1.f(mo1Var.g)) {
            zH1 = h1(90.0f, (((long) Float.floatToRawIntBits(k63Var.m0(ue4Var.b(k63Var.getLayoutDirection())) + (-((float) rl3.U(Float.intBitsToFloat((int) (rl0Var.h() >> c))))))) & j) | (((long) Float.floatToRawIntBits(0.0f)) << c), mo1Var.d(), canvasA) || zH1;
        }
        if (mo1.f(mo1Var.e)) {
            EdgeEffect edgeEffectB = mo1Var.b();
            zH1 = h1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (rl0Var.h() >> c)))) << c) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (rl0Var.h() & j))) + k63Var.m0(ue4Var.d))) & j), edgeEffectB, canvasA) || zH1;
        }
        if (zH1) {
            mfVar.d();
        }
    }
}
