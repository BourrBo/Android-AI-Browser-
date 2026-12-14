package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lz implements r14 {
    public static final lz a = new lz();
    public static final ay1 b = ay1.c("eventTimeMs");
    public static final ay1 c = ay1.c("eventCode");
    public static final ay1 d = ay1.c("eventUptimeMs");
    public static final ay1 e = ay1.c("sourceExtension");
    public static final ay1 f = ay1.c("sourceExtensionJsonProto3");
    public static final ay1 g = ay1.c("timezoneOffsetSeconds");
    public static final ay1 h = ay1.c("networkConnectionInfo");

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        ii3 ii3Var = (ii3) obj;
        s14 s14Var = (s14) obj2;
        s14Var.d(b, ((a00) ii3Var).a);
        a00 a00Var = (a00) ii3Var;
        s14Var.a(c, a00Var.b);
        s14Var.d(d, a00Var.c);
        s14Var.a(e, a00Var.d);
        s14Var.a(f, a00Var.e);
        s14Var.d(g, a00Var.f);
        s14Var.a(h, a00Var.g);
    }
}
