package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w71 {
    public static final vj8 b;
    public final x71 a;

    static {
        f35.a(new au3(w71.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "day", "getDay()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "dayOfYear", "getDayOfYear()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "hour", "getHour()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "hourOfAmPm", "getHourOfAmPm()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "minute", "getMinute()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "second", "getSecond()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "offsetHours", "getOffsetHours()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "offsetMinutesOfHour", "getOffsetMinutesOfHour()Ljava/lang/Integer;", 0));
        f35.a(new au3(w71.class, "offsetSecondsOfMinute", "getOffsetSecondsOfMinute()Ljava/lang/Integer;", 0));
        b = new vj8((byte) 20);
    }

    public w71(x71 x71Var) {
        this.a = x71Var;
    }

    public static en2 a(w71 w71Var) {
        w71Var.getClass();
        x71 x71Var = w71Var.a;
        ck2 ck2Var = x71Var.c;
        zj2 zj2Var = x71Var.a;
        ak2 ak2Var = x71Var.b;
        eo6 eo6VarB = ck2Var.b();
        jh3 jh3VarD = ak2Var.d();
        zj2 zj2VarA = zj2Var.a();
        dk2 dk2Var = zj2VarA.a;
        Integer num = dk2Var.a;
        wy6.a("year", num);
        dk2Var.a = Integer.valueOf(num.intValue() % 10000);
        try {
            Integer num2 = zj2Var.a.a;
            num2.getClass();
            long jAddExact = Math.addExact(Math.multiplyExact(num2.intValue() / 10000, 315569520000L), ((zj2VarA.c().k.toEpochDay() * 86400) + ((long) jh3VarD.k.toSecondOfDay())) - ((long) eo6VarB.k.getTotalSeconds()));
            en2 en2Var = en2.m;
            Integer num3 = ak2Var.f;
            en2 en2VarP = vj8.p(jAddExact, num3 != null ? num3.intValue() : 0);
            if (en2VarP.k == jAddExact) {
                return en2VarP;
            }
            throw new h81("The parsed date is outside the range representable by Instant");
        } catch (ArithmeticException e) {
            throw new h81("The parsed date is outside the range representable by Instant", e);
        }
    }
}
