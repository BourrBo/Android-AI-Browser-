package com.aibrowser.runtime;

import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zj2 implements ry6, o71, s11 {
    public final dk2 a;
    public Integer b;
    public Integer c;
    public Integer d;

    public zj2(dk2 dk2Var, Integer num, Integer num2, Integer num3) {
        this.a = dk2Var;
        this.b = num;
        this.c = num2;
        this.d = num3;
    }

    @Override // com.aibrowser.runtime.o71
    public final void A(Integer num) {
        this.c = num;
    }

    @Override // com.aibrowser.runtime.o71
    public final void G(Integer num) {
        this.d = num;
    }

    @Override // com.aibrowser.runtime.s11
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zj2 a() {
        dk2 dk2Var = this.a;
        return new zj2(new dk2(dk2Var.a, dk2Var.b), this.b, this.c, this.d);
    }

    public final vg3 c() throws Exception {
        vg3 vg3Var;
        dk2 dk2Var = this.a;
        Integer num = dk2Var.a;
        wy6.a("year", num);
        int iIntValue = num.intValue();
        Integer num2 = this.d;
        if (num2 == null) {
            Integer num3 = dk2Var.b;
            wy6.a("monthNumber", num3);
            int iIntValue2 = num3.intValue();
            Integer num4 = this.b;
            wy6.a("day", num4);
            vg3Var = new vg3(iIntValue, iIntValue2, num4.intValue());
        } else {
            vg3 vg3Var2 = new vg3(iIntValue, 1, 1);
            int iIntValue3 = num2.intValue() - 1;
            r81.Companion.getClass();
            m81 m81Var = r81.a;
            m81Var.getClass();
            long j = iIntValue3;
            int i = yg3.c;
            try {
                long jAddExact = Math.addExact(vg3Var2.k.toEpochDay(), Math.multiplyExact(j, m81Var.b));
                long j2 = yg3.a;
                if (jAddExact > yg3.b || j2 > jAddExact) {
                    throw new DateTimeException("The resulting day " + jAddExact + " is out of supported LocalDate range.");
                }
                LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(jAddExact);
                localDateOfEpochDay.getClass();
                vg3 vg3Var3 = new vg3(localDateOfEpochDay);
                if (localDateOfEpochDay.getYear() != iIntValue) {
                    throw new h81("Can not create a LocalDate from the given input: the day of year is " + num2 + ", which is not a valid day of year for the year " + iIntValue);
                }
                if (dk2Var.b != null) {
                    dr3 dr3VarA = vg3Var3.a();
                    dr3VarA.getClass();
                    int iOrdinal = dr3VarA.ordinal() + 1;
                    Integer num5 = dk2Var.b;
                    if (num5 == null || iOrdinal != num5.intValue()) {
                        StringBuilder sb = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                        sb.append(num2);
                        sb.append(", which is ");
                        sb.append(vg3Var3.a());
                        Integer num6 = dk2Var.b;
                        sb.append(", but ");
                        sb.append(num6);
                        sb.append(" was specified as the month number");
                        throw new h81(sb.toString());
                    }
                }
                if (this.b != null) {
                    int dayOfMonth = localDateOfEpochDay.getDayOfMonth();
                    Integer num7 = this.b;
                    if (num7 == null || dayOfMonth != num7.intValue()) {
                        StringBuilder sb2 = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                        sb2.append(num2);
                        sb2.append(", which is the day ");
                        sb2.append(localDateOfEpochDay.getDayOfMonth());
                        sb2.append(" of ");
                        sb2.append(vg3Var3.a());
                        Integer num8 = this.b;
                        sb2.append(", but ");
                        sb2.append(num8);
                        sb2.append(" was specified as the day of month");
                        throw new h81(sb2.toString());
                    }
                }
                vg3Var = vg3Var3;
            } catch (Exception e) {
                if (!(e instanceof DateTimeException) && !(e instanceof ArithmeticException)) {
                    throw e;
                }
                throw new lu0("The result of adding " + j + " of " + m81Var + " to " + vg3Var2 + " is out of LocalDate range.", e);
            }
        }
        Integer num9 = this.c;
        if (num9 != null) {
            int iIntValue4 = num9.intValue();
            LocalDate localDate = vg3Var.k;
            DayOfWeek dayOfWeek = localDate.getDayOfWeek();
            dayOfWeek.getClass();
            int value = dayOfWeek.getValue() - 1;
            wt1 wt1Var = v81.l;
            v81 v81Var = (v81) wt1Var.get(value);
            v81Var.getClass();
            if (iIntValue4 != v81Var.ordinal() + 1) {
                StringBuilder sb3 = new StringBuilder("Can not create a LocalDate from the given input: the day of week is ");
                if (1 > iIntValue4 || iIntValue4 >= 8) {
                    lw.e(ps4.h(iIntValue4, "Expected ISO day-of-week number in 1..7, got "));
                    return null;
                }
                sb3.append((v81) wt1Var.get(iIntValue4 - 1));
                sb3.append(" but the date is ");
                sb3.append(vg3Var);
                sb3.append(", which is a ");
                DayOfWeek dayOfWeek2 = localDate.getDayOfWeek();
                dayOfWeek2.getClass();
                sb3.append((v81) wt1Var.get(dayOfWeek2.getValue() - 1));
                throw new h81(sb3.toString());
            }
        }
        return vg3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zj2)) {
            return false;
        }
        zj2 zj2Var = (zj2) obj;
        return qp2.o(this.a, zj2Var.a) && qp2.o(this.b, zj2Var.b) && qp2.o(this.c, zj2Var.c) && qp2.o(this.d, zj2Var.d);
    }

    @Override // com.aibrowser.runtime.ry6
    public final void h(Integer num) {
        this.a.b = num;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 29791;
        Integer num = this.b;
        int iHashCode2 = ((num != null ? num.hashCode() : 0) * 961) + iHashCode;
        Integer num2 = this.c;
        int iHashCode3 = ((num2 != null ? num2.hashCode() : 0) * 31) + iHashCode2;
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.aibrowser.runtime.ry6
    public final Integer m() {
        return this.a.a;
    }

    @Override // com.aibrowser.runtime.o71
    public final Integer n() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.o71
    public final Integer t() {
        return this.b;
    }

    public final String toString() {
        Integer num = this.d;
        dk2 dk2Var = this.a;
        if (num == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(dk2Var);
            sb.append('-');
            Object obj = this.b;
            if (obj == null) {
                obj = "??";
            }
            sb.append(obj);
            sb.append(" (day of week is ");
            Integer num2 = this.c;
            sb.append(num2 != null ? num2 : "??");
            sb.append(')');
            return sb.toString();
        }
        if (this.b == null && dk2Var.b == null) {
            StringBuilder sb2 = new StringBuilder("(");
            Object obj2 = dk2Var.a;
            if (obj2 == null) {
                obj2 = "??";
            }
            sb2.append(obj2);
            sb2.append(")-");
            sb2.append(this.d);
            sb2.append(" (day of week is ");
            Integer num3 = this.c;
            sb2.append(num3 != null ? num3 : "??");
            sb2.append(')');
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(dk2Var);
        sb3.append('-');
        Object obj3 = this.b;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb3.append(obj3);
        sb3.append(" (day of week is ");
        Integer num4 = this.c;
        sb3.append(num4 != null ? num4 : "??");
        sb3.append(", day of year is ");
        sb3.append(this.d);
        sb3.append(')');
        return sb3.toString();
    }

    @Override // com.aibrowser.runtime.o71
    public final void u(Integer num) {
        this.b = num;
    }

    @Override // com.aibrowser.runtime.o71
    public final Integer v() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.ry6
    public final void w(Integer num) {
        this.a.a = num;
    }

    @Override // com.aibrowser.runtime.ry6
    public final Integer z() {
        return this.a.b;
    }

    public /* synthetic */ zj2() {
        this(new dk2(null, null), null, null, null);
    }
}
