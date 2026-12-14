package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ha4 implements hi0 {
    public final vh0 k;
    public final ga4 l;
    public u95 m;
    public v84 n;

    public ha4(ga4 ga4Var) {
        this.l = ga4Var;
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.z0(ci0.Z4, ci0.p0);
        ga4Var.k.o.z0(ci0.o4, vh0Var);
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final v84 c(u95 u95Var) {
        v84 v84VarC;
        if (u95Var != null && u95Var != this.m) {
            ga4 ga4Var = (ga4) u95Var.l;
            v84 v84VarC2 = ga4Var.a().c(null);
            if (v84VarC2 != null) {
                vh0 vh0Var = v84VarC2.l;
                ci0 ci0Var = ci0.T0;
                String strV0 = vh0Var.v0(ci0Var);
                if (strV0 == null) {
                    strV0 = "";
                }
                if (strV0.length() == 0) {
                    vh0Var.D0(ci0Var, "/Helv 0 Tf 0 g ");
                    vh0Var.C0();
                }
                wc4 wc4VarH = v84VarC2.h();
                if (wc4VarH == null) {
                    wc4VarH = new wc4();
                    vh0Var.A0(ci0.p1, wc4VarH);
                    vh0Var.C0();
                }
                vh0 vh0Var2 = wc4VarH.k;
                ci0 ci0Var2 = ci0.M1;
                vh0 vh0VarI0 = vh0Var2.i0(ci0Var2);
                if (vh0VarI0 == null) {
                    vh0VarI0 = new vh0();
                    vh0Var2.z0(ci0Var2, vh0VarI0);
                }
                ci0 ci0Var3 = ci0.h2;
                if (!vh0VarI0.k.containsKey(ci0Var3)) {
                    yd4 yd4Var = yd4.E;
                    vh0 vh0VarI1 = vh0Var2.i0(ci0Var2);
                    if (vh0VarI1 == null) {
                        vh0VarI1 = new vh0();
                        vh0Var2.z0(ci0Var2, vh0VarI1);
                    }
                    vh0VarI1.A0(ci0Var3, yd4Var);
                    vh0Var2.C0();
                    vh0VarI0.C0();
                }
                ci0 ci0Var4 = ci0.v5;
                if (!vh0VarI0.k.containsKey(ci0Var4)) {
                    yd4 yd4Var2 = yd4.H;
                    vh0 vh0VarI2 = vh0Var2.i0(ci0Var2);
                    if (vh0VarI2 == null) {
                        vh0VarI2 = new vh0();
                        vh0Var2.z0(ci0Var2, vh0VarI2);
                    }
                    vh0VarI2.A0(ci0Var4, yd4Var2);
                    vh0Var2.C0();
                    vh0VarI0.C0();
                }
            }
            v84 v84VarC3 = ga4Var.a().c(null);
            if (v84VarC3 != null && v84VarC3.l.g0(ci0.p3, null, false)) {
                if (v84VarC3.i().isEmpty() && (v84VarC = ga4Var.a().c(null)) != null) {
                    Log.d("PdfBox-Android", "rebuilding fields from widgets");
                    wc4 wc4VarH2 = v84VarC.h();
                    if (wc4VarH2 == null) {
                        Log.d("PdfBox-Android", "AcroForm default resources is null");
                    } else {
                        ArrayList arrayList = new ArrayList();
                        HashMap map = new HashMap();
                        Iterator it = ga4Var.a().d().iterator();
                        while (true) {
                            mc4 mc4Var = (mc4) it;
                            if (!mc4Var.hasNext()) {
                                break;
                            }
                            try {
                                d58.a(v84VarC, wc4VarH2, arrayList, ((kc4) mc4Var.next()).g(), map);
                            } catch (IOException e) {
                                Log.d("PdfBox-Android", "couldn't read annotations for page " + e.getMessage());
                            }
                        }
                        v84VarC.l.z0(ci0.E1, sh0.b(arrayList));
                        wa4 wa4Var = new wa4(v84VarC);
                        while (wa4Var.hasNext()) {
                            va4 va4Var = (va4) wa4Var.next();
                            if (va4Var instanceof de4) {
                                de4 de4Var = (de4) va4Var;
                                th0 th0VarD = de4Var.d(ci0.T0);
                                String strF0 = !(th0VarD instanceof li0) ? null : ((li0) th0VarD).f0();
                                if (strF0.startsWith("/") && strF0.length() > 1) {
                                    ci0 ci0VarF0 = ci0.f0(strF0.substring(1, strF0.indexOf(" ")));
                                    try {
                                        if (wc4VarH2.g(ci0VarF0) == null) {
                                            Log.d("PdfBox-Android", "trying to add missing font resource for field " + de4Var.c());
                                            e42 e42Var = (e42) pj8.a().i(ci0VarF0.k, null).c;
                                            wd4 wd4Var = new wd4(ga4Var, (ci6) e42Var);
                                            Log.d("PdfBox-Android", "looked up font for " + ci0VarF0.k + " - found " + ((ci6) e42Var).getName());
                                            ci0 ci0Var5 = ci0.M1;
                                            vh0 vh0Var3 = wc4VarH2.k;
                                            vh0 vh0VarI3 = vh0Var3.i0(ci0Var5);
                                            if (vh0VarI3 == null) {
                                                vh0VarI3 = new vh0();
                                                vh0Var3.z0(ci0Var5, vh0VarI3);
                                            }
                                            vh0VarI3.A0(ci0VarF0, wd4Var);
                                        }
                                    } catch (IOException e2) {
                                        Log.d("PdfBox-Android", "Unable to handle font resources for field " + de4Var.c() + ": " + e2.getMessage());
                                    }
                                }
                            }
                        }
                    }
                }
                v84 v84VarC4 = ga4Var.a().c(null);
                if (v84VarC4 != null) {
                    vh0 vh0Var4 = v84VarC4.l;
                    ci0 ci0Var6 = ci0.p3;
                    if (vh0Var4.g0(ci0Var6, null, false)) {
                        try {
                            Log.d("PdfBox-Android", "trying to generate appearance streams for fields as NeedAppearances is true()");
                            v84VarC4.q();
                            vh0Var4.z0(ci0Var6, uh0.o);
                        } catch (IOException e3) {
                            Log.d("PdfBox-Android", "couldn't generate appearance stream for some fields - check output");
                            Log.d("PdfBox-Android", e3.getMessage());
                        } catch (IllegalArgumentException e4) {
                            Log.d("PdfBox-Android", "couldn't generate appearance stream for some fields - check output");
                            Log.d("PdfBox-Android", e4.getMessage());
                        }
                    }
                }
            }
            this.n = null;
            this.m = u95Var;
        } else if (this.m != null) {
            Log.d("PdfBox-Android", "AcroForm content has already been retrieved with fixes applied - original content changed because of that");
        }
        v84 v84Var = this.n;
        if (v84Var != null) {
            return v84Var;
        }
        vh0 vh0VarI4 = this.k.i0(ci0.q);
        v84 v84Var2 = vh0VarI4 != null ? new v84(this.l, vh0VarI4, (byte) 0) : null;
        this.n = v84Var2;
        return v84Var2;
    }

    public final nc4 d() {
        return new nc4((vh0) this.k.l0(ci0.M3), this.l);
    }

    public ha4(vh0 vh0Var, ga4 ga4Var) {
        this.l = ga4Var;
        this.k = vh0Var;
    }
}
