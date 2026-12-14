package com.aibrowser.runtime;

import java.time.DateTimeException;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck2 implements fo6, s11 {
    public Boolean a;
    public Integer b;
    public Integer c;
    public Integer d;

    public ck2(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.a = bool;
        this.b = num;
        this.c = num2;
        this.d = num3;
    }

    @Override // com.aibrowser.runtime.fo6
    public final Boolean E() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.s11
    public final Object a() {
        return new ck2(this.a, this.b, this.c, this.d);
    }

    public final eo6 b() {
        int i = qp2.o(this.a, Boolean.TRUE) ? -1 : 1;
        Integer num = this.b;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * i) : null;
        Integer num2 = this.c;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * i) : null;
        Integer num3 = this.d;
        Integer numValueOf3 = num3 != null ? Integer.valueOf(num3.intValue() * i) : null;
        o36 o36Var = lo6.a;
        try {
            if (numValueOf != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds = ZoneOffset.ofHoursMinutesSeconds(numValueOf.intValue(), numValueOf2 != null ? numValueOf2.intValue() : 0, numValueOf3 != null ? numValueOf3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds.getClass();
                return new eo6(zoneOffsetOfHoursMinutesSeconds);
            }
            if (numValueOf2 != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds2 = ZoneOffset.ofHoursMinutesSeconds(numValueOf2.intValue() / 60, numValueOf2.intValue() % 60, numValueOf3 != null ? numValueOf3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds2.getClass();
                return new eo6(zoneOffsetOfHoursMinutesSeconds2);
            }
            ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(numValueOf3 != null ? numValueOf3.intValue() : 0);
            zoneOffsetOfTotalSeconds.getClass();
            return new eo6(zoneOffsetOfTotalSeconds);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.aibrowser.runtime.fo6
    public final Integer d() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void e(Integer num) {
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ck2)) {
            return false;
        }
        ck2 ck2Var = (ck2) obj;
        return qp2.o(this.a, ck2Var.a) && qp2.o(this.b, ck2Var.b) && qp2.o(this.c, ck2Var.c) && qp2.o(this.d, ck2Var.d);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = bool != null ? bool.hashCode() : 0;
        Integer num = this.b;
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        Integer num2 = this.c;
        int iHashCode3 = iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.aibrowser.runtime.fo6
    public final void j(Integer num) {
        this.c = num;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void k(Integer num) {
        this.b = num;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void q(Boolean bool) {
        this.a = bool;
    }

    public final String toString() {
        String str;
        Boolean bool = this.a;
        if (bool != null) {
            str = bool.booleanValue() ? "-" : "+";
        } else {
            str = " ";
        }
        StringBuilder sb = new StringBuilder(str);
        Object obj = this.b;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.c;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.d;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.fo6
    public final Integer x() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.fo6
    public final Integer y() {
        return this.c;
    }
}
