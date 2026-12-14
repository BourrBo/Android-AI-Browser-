package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fn0 extends hn0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(fn0.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final en0 n;
    public final boolean o;

    public /* synthetic */ fn0(en0 en0Var, boolean z) {
        this(en0Var, z, iq1.k, -3, kd0.k);
    }

    @Override // com.aibrowser.runtime.hn0
    public final String a() {
        return "channel=" + this.n;
    }

    @Override // com.aibrowser.runtime.hn0
    public final Object b(du4 du4Var, g11 g11Var) throws Throwable {
        Object objC = rl3.C(new en5(du4Var), this.n, this.o, g11Var);
        return objC == e31.k ? objC : nm6.a;
    }

    @Override // com.aibrowser.runtime.hn0
    public final hn0 c(u21 u21Var, int i, kd0 kd0Var) {
        return new fn0(this.n, this.o, u21Var, i, kd0Var);
    }

    @Override // com.aibrowser.runtime.hn0
    public final e12 d() {
        return new fn0(this.n, this.o);
    }

    @Override // com.aibrowser.runtime.hn0
    public final en0 f(d31 d31Var) {
        if (!this.o || p.getAndSet(this, 1) != 1) {
            return this.l == -3 ? this.n : super.f(d31Var);
        }
        lw.r("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    @Override // com.aibrowser.runtime.hn0, com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) throws Throwable {
        int i = this.l;
        e31 e31Var = e31.k;
        if (i == -3) {
            boolean z = this.o;
            if (z && p.getAndSet(this, 1) == 1) {
                lw.r("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objC = rl3.C(f12Var, this.n, z, g11Var);
            if (objC == e31Var) {
                return objC;
            }
        } else {
            Object objF0 = super.f0(f12Var, g11Var);
            if (objF0 == e31Var) {
                return objF0;
            }
        }
        return nm6.a;
    }

    public fn0(en0 en0Var, boolean z, u21 u21Var, int i, kd0 kd0Var) {
        super(u21Var, i, kd0Var);
        this.n = en0Var;
        this.o = z;
    }
}
