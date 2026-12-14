package com.aibrowser.runtime;

import java.time.Clock;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z85 {
    public static final Duration c;
    public final og5 a;
    public final Clock b;

    static {
        Duration durationOfDays = Duration.ofDays(7L);
        durationOfDays.getClass();
        c = durationOfDays;
    }

    public z85(og5 og5Var, Clock clock) {
        clock.getClass();
        this.a = og5Var;
        this.b = clock;
    }

    public final Object a(rg5 rg5Var, ch5 ch5Var) throws Throwable {
        long jMillis = this.b.millis();
        sg5 sg5Var = new sg5(0L, rg5Var.a.name(), rg5Var.b, et2.p(rg5Var.c, 0L, 300000L), et2.o(rg5Var.d, 0, 1000), et2.o(rg5Var.e, 0, 1000), jMillis);
        long millis = jMillis - c.toMillis();
        og5 og5Var = this.a;
        Object objB = le8.b(og5Var.a, new ng5(og5Var, sg5Var, millis, null), ch5Var);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objB != e31Var) {
            objB = nm6Var;
        }
        return objB == e31Var ? objB : nm6Var;
    }
}
