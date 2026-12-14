package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class om implements uy5 {
    public final ji6 k;
    public final hi4 l;
    public tm m;
    public long n;
    public long o;
    public boolean p;

    public om(ji6 ji6Var, Object obj, tm tmVar, long j, long j2, boolean z) {
        tm tmVarZ;
        this.k = ji6Var;
        this.l = ip2.A(obj);
        if (tmVar != null) {
            tmVarZ = rl3.z(tmVar);
        } else {
            tmVarZ = (tm) ji6Var.a.A(obj);
            tmVarZ.d();
        }
        this.m = tmVarZ;
        this.n = j;
        this.o = j2;
        this.p = z;
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return this.l.getValue();
    }

    public final String toString() {
        Object value = this.l.getValue();
        Object objA = this.k.b.A(this.m);
        boolean z = this.p;
        long j = this.n;
        long j2 = this.o;
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(value);
        sb.append(", velocity=");
        sb.append(objA);
        sb.append(", isRunning=");
        sb.append(z);
        sb.append(", lastFrameTimeNanos=");
        sb.append(j);
        return l8.k(sb, ", finishedTimeNanos=", j2, ")");
    }

    public /* synthetic */ om(ji6 ji6Var, Object obj, tm tmVar, int i) {
        this(ji6Var, obj, (i & 4) != 0 ? null : tmVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
