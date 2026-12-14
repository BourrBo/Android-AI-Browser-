package com.aibrowser.runtime;

import android.content.res.Resources;
import android.os.Handler;
import java.util.Arrays;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ya1 implements Runnable {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public Object n;

    public /* synthetic */ ya1(yl8 yl8Var, wx6 wx6Var, String str) {
        this.k = (byte) 5;
        cc8 cc8Var = cc8.UNKNOWN_EVENT;
        this.l = yl8Var;
        this.m = wx6Var;
        this.n = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        String str;
        qs8 qs8Var;
        String str2;
        yr8 yr8Var;
        boolean z = true;
        int i = 0;
        switch (this.k) {
            case 0:
                ab1 ab1Var = (ab1) this.l;
                h00 h00Var = (h00) this.m;
                String str3 = h00Var.a;
                xz xzVar = (xz) this.n;
                Logger logger = ab1.f;
                try {
                    zg6 zg6VarA = ab1Var.c.a(str3);
                    if (zg6VarA == null) {
                        String str4 = "Transport backend '" + str3 + "' is not registered";
                        logger.warning(str4);
                        new IllegalArgumentException(str4);
                    } else {
                        ab1Var.e.j(new oz5(ab1Var, h00Var, ((tm0) zg6VarA).a(xzVar), (byte) 12));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 1:
                Runnable runnableB = ((ao4) this.l).b((f8) this.m);
                synchronized (((o35) this.n)) {
                    o35 o35Var = (o35) this.n;
                    if (!o35Var.c) {
                        o35Var.b = runnableB;
                        z = false;
                    }
                }
                if (z) {
                    runnableB.run();
                    return;
                }
                return;
            case 2:
                try {
                    objCall = ((x42) this.l).call();
                    break;
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.n).post(new j4((byte) 7, (y42) this.m, objCall, false));
                return;
            case 3:
                jl0 jl0Var = (jl0) this.l;
                try {
                    ka8.c(jl0Var.o.J(hq3.m), new j7((x75) this.m, jl0Var, (l41) this.n, null, (byte) 9));
                    return;
                } catch (Throwable th) {
                    jl0Var.q(th);
                    return;
                }
            case 4:
                si8 si8Var = (si8) this.l;
                wx6 wx6Var = (wx6) this.m;
                g88 g88Var = g88.INPUT_IMAGE_CONSTRUCTION;
                String str5 = (String) this.n;
                os5 os5Var = (os5) wx6Var.k;
                os5Var.b = g88Var;
                we8 we8Var = (we8) os5Var.a;
                if (we8Var != null) {
                    str = we8Var.d;
                    int i2 = tt7.a;
                    if (str == null || str.isEmpty()) {
                        str = "NA";
                    }
                } else {
                    str = "NA";
                }
                oe8 oe8Var = new oe8();
                oe8Var.a = si8Var.a;
                oe8Var.b = si8Var.b;
                synchronized (si8.class) {
                    try {
                        qs8Var = si8.j;
                        if (qs8Var == null) {
                            rh3 rh3Var = new rh3(new sh3(Resources.getSystem().getConfiguration().getLocales()));
                            Object[] objArrCopyOf = new Object[4];
                            int i3 = 0;
                            while (i < rh3Var.c()) {
                                Locale localeB = rh3Var.b(i);
                                hc2 hc2Var = zt0.a;
                                String languageTag = localeB.toLanguageTag();
                                languageTag.getClass();
                                int i4 = i3 + 1;
                                int length = objArrCopyOf.length;
                                if (length < i4) {
                                    int i5 = length + (length >> 1) + 1;
                                    if (i5 < i4) {
                                        int iHighestOneBit = Integer.highestOneBit(i3);
                                        i5 = iHighestOneBit + iHighestOneBit;
                                    }
                                    if (i5 < 0) {
                                        i5 = Integer.MAX_VALUE;
                                    }
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i5);
                                }
                                objArrCopyOf[i3] = languageTag;
                                i++;
                                i3 = i4;
                            }
                            gk8 gk8Var = rn8.l;
                            qs8Var = i3 == 0 ? qs8.o : new qs8(i3, objArrCopyOf);
                            si8.j = qs8Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                oe8Var.k = qs8Var;
                oe8Var.g = Boolean.TRUE;
                oe8Var.d = str;
                oe8Var.c = str5;
                oe8Var.e = si8Var.f.e() ? (String) si8Var.f.c() : si8Var.d.a();
                oe8Var.i = 10;
                oe8Var.j = Integer.valueOf(si8Var.h);
                wx6Var.l = oe8Var;
                si8Var.c.a(wx6Var);
                return;
            default:
                yl8 yl8Var = (yl8) this.l;
                wx6 wx6Var2 = (wx6) this.m;
                cc8 cc8Var = cc8.CODE_SCANNER_SCAN_API;
                String str6 = (String) this.n;
                yl8Var.getClass();
                os5 os5Var2 = (os5) wx6Var2.k;
                os5Var2.b = cc8Var;
                nj8 nj8Var = (nj8) os5Var2.a;
                if (nj8Var != null) {
                    str2 = nj8Var.d;
                    int i6 = st7.a;
                    if (str2 == null || str2.isEmpty()) {
                        str2 = "NA";
                    }
                } else {
                    str2 = "NA";
                }
                oe8 oe8Var2 = new oe8();
                oe8Var2.a = yl8Var.a;
                oe8Var2.b = yl8Var.b;
                synchronized (yl8.class) {
                    try {
                        yr8Var = yl8.i;
                        if (yr8Var == null) {
                            rh3 rh3Var2 = new rh3(new sh3(Resources.getSystem().getConfiguration().getLocales()));
                            Object[] objArrCopyOf2 = new Object[4];
                            int i7 = 0;
                            while (i < rh3Var2.c()) {
                                Locale localeB2 = rh3Var2.b(i);
                                hc2 hc2Var2 = zt0.a;
                                String languageTag2 = localeB2.toLanguageTag();
                                languageTag2.getClass();
                                int i8 = i7 + 1;
                                int length2 = objArrCopyOf2.length;
                                if (length2 < i8) {
                                    int i9 = length2 + (length2 >> 1) + 1;
                                    if (i9 < i8) {
                                        int iHighestOneBit2 = Integer.highestOneBit(i7);
                                        i9 = iHighestOneBit2 + iHighestOneBit2;
                                    }
                                    if (i9 < 0) {
                                        i9 = Integer.MAX_VALUE;
                                    }
                                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, i9);
                                }
                                objArrCopyOf2[i7] = languageTag2;
                                i++;
                                i7 = i8;
                            }
                            fk8 fk8Var = qn8.l;
                            yr8Var = i7 == 0 ? yr8.o : new yr8(i7, objArrCopyOf2);
                            yl8.i = yr8Var;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                oe8Var2.k = yr8Var;
                oe8Var2.g = Boolean.TRUE;
                oe8Var2.d = str2;
                oe8Var2.c = str6;
                oe8Var2.e = yl8Var.f.e() ? (String) yl8Var.f.c() : yl8Var.d.a();
                oe8Var2.i = 10;
                oe8Var2.j = Integer.valueOf(yl8Var.h);
                wx6Var2.l = oe8Var2;
                yl8Var.c.a(wx6Var2);
                return;
        }
    }

    public /* synthetic */ ya1(si8 si8Var, wx6 wx6Var, String str) {
        this.k = (byte) 4;
        this.l = si8Var;
        this.m = wx6Var;
        this.n = str;
    }

    public /* synthetic */ ya1() {
        this.k = (byte) 2;
    }

    public /* synthetic */ ya1(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
