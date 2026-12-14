package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cp4 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public cp4(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp4)) {
            return false;
        }
        cp4 cp4Var = (cp4) obj;
        return ao2.r(this.a, cp4Var.a) && this.b == cp4Var.b && c34.b(this.c, cp4Var.c) && c34.b(this.d, cp4Var.d) && this.e == cp4Var.e && Float.compare(this.f, cp4Var.f) == 0 && this.g == cp4Var.g && this.h == cp4Var.h && this.i.equals(cp4Var.i) && c34.b(this.j, cp4Var.j) && Float.compare(this.k, cp4Var.k) == 0 && c34.b(this.l, cp4Var.l) && c34.b(this.m, cp4Var.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + gt2.g(this.l, l8.b(this.k, gt2.g(this.j, (this.i.hashCode() + gt2.f(ps4.b(this.g, l8.b(this.f, gt2.f(gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.h)) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strE = ao2.E(this.a);
        String strH = c34.h(this.c);
        String strH2 = c34.h(this.d);
        String strA = jp4.a(this.g);
        String strH3 = c34.h(this.j);
        String strH4 = c34.h(this.l);
        String strH5 = c34.h(this.m);
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append(strE);
        sb.append(", uptime=");
        sb.append(this.b);
        l8.o(sb, ", positionOnScreen=", strH, ", position=", strH2);
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(strA);
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append(strH3);
        sb.append(", scaleGestureFactor=");
        sb.append(this.k);
        sb.append(", panGestureOffset=");
        sb.append(strH4);
        sb.append(", originalEventPosition=");
        sb.append(strH5);
        sb.append(")");
        return sb.toString();
    }
}
