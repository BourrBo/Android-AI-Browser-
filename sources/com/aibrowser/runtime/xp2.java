package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xp2 implements cm3, jp2 {
    public final /* synthetic */ jp2 k;
    public final p53 l;

    public xp2(jp2 jp2Var, p53 p53Var) {
        this.k = jp2Var;
        this.l = p53Var;
    }

    @Override // com.aibrowser.runtime.cm3
    public final bm3 A(int i, int i2, Map map, k82 k82Var, k82 k82Var2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            rl2.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new wp2(i, i2, map, k82Var);
    }

    @Override // com.aibrowser.runtime.wc1
    public final int B0(float f) {
        return this.k.B0(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float E(long j) {
        return this.k.E(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long G0(long j) {
        return this.k.G0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float J0(long j) {
        return this.k.J0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long M(float f) {
        return this.k.M(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float S(int i) {
        return this.k.S(i);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float X(float f) {
        return this.k.X(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k.a();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.k.e0();
    }

    @Override // com.aibrowser.runtime.jp2
    public final p53 getLayoutDirection() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.jp2
    public final boolean i0() {
        return this.k.i0();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float m0(float f) {
        return this.k.m0(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long u(float f) {
        return this.k.u(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long v(long j) {
        return this.k.v(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final int w0(long j) {
        return this.k.w0(j);
    }
}
