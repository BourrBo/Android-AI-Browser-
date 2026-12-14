package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jn6 implements cy1 {
    public final hn6 a;
    public final int b;
    public final Integer c;
    public final int d;

    public jn6(hn6 hn6Var, int i, Integer num) {
        hn6Var.getClass();
        this.a = hn6Var;
        this.b = i;
        this.c = num;
        int i2 = hn6Var.g;
        this.d = i2;
        if (i < 0) {
            lw.e(ps4.i("The minimum number of digits (", i, ") is negative"));
            throw null;
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("The maximum number of digits (" + i2 + ") is less than the minimum number of digits (" + i + ')').toString());
        }
        if (num == null || num.intValue() > i) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i + ')').toString());
    }

    @Override // com.aibrowser.runtime.cy1
    public final ey0 a() {
        pu4 pu4Var = this.a.a;
        ey0 ey0Var = new ey0();
        int i = this.b;
        if (i < 0) {
            lw.e(ps4.i("The minimum number of digits (", i, ") is negative"));
            return null;
        }
        if (i <= 9) {
            return this.c != null ? new ey0() : ey0Var;
        }
        lw.e(ps4.i("The minimum number of digits (", i, ") exceeds the length of an Int"));
        return null;
    }

    @Override // com.aibrowser.runtime.cy1
    public final qi4 b() {
        Integer numValueOf = Integer.valueOf(this.b);
        Integer numValueOf2 = Integer.valueOf(this.d);
        hn6 hn6Var = this.a;
        return yk7.a(numValueOf, numValueOf2, this.c, hn6Var.a, hn6Var.d, false);
    }

    @Override // com.aibrowser.runtime.cy1
    public final /* bridge */ /* synthetic */ q0 c() {
        return this.a;
    }
}
