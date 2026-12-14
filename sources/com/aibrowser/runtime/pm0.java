package com.aibrowser.runtime;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pm0 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public pm0(u95 u95Var, qm0 qm0Var, mn3 mn3Var, gn3 gn3Var) {
        this.k = (byte) 0;
        this.o = u95Var;
        this.l = qm0Var;
        this.m = mn3Var;
        this.n = gn3Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        qo7 qo7VarG;
        int i = 0;
        switch (this.k) {
            case 0:
                rm0 rm0Var = (rm0) ((u95) this.o).l;
                mn3 mn3Var = (mn3) this.m;
                qm0 qm0Var = (qm0) this.l;
                if (qm0Var != null) {
                    rm0Var.J = true;
                    qm0Var.b.c(false);
                    rm0Var.J = false;
                }
                if (mn3Var.isEnabled() && mn3Var.hasSubMenu()) {
                    ((gn3) this.n).q(mn3Var, null, 4);
                    return;
                }
                return;
            case 1:
                nv6.i((View) this.l, (sv6) this.m, (d14) this.n);
                ((ValueAnimator) this.o).start();
                return;
            default:
                ws8 ws8Var = (ws8) this.l;
                xk xkVar = (xk) this.m;
                in8 in8Var = (in8) this.n;
                String str2 = (String) this.o;
                lc lcVar = (lc) xkVar.m;
                lcVar.l = in8Var;
                pr8 pr8Var = (pr8) lcVar.k;
                if (pr8Var != null) {
                    str = pr8Var.d;
                    if (be8.c(str)) {
                        str = "NA";
                    } else {
                        ip2.i(str);
                    }
                } else {
                    str = "NA";
                }
                oe8 oe8Var = new oe8();
                oe8Var.a = ws8Var.a;
                oe8Var.b = ws8Var.b;
                synchronized (ws8.class) {
                    try {
                        qo7VarG = ws8.k;
                        if (qo7VarG == null) {
                            rh3 rh3Var = new rh3(new sh3(Resources.getSystem().getConfiguration().getLocales()));
                            Object[] objArrCopyOf = new Object[4];
                            int i2 = 0;
                            while (i < rh3Var.c()) {
                                Locale localeB = rh3Var.b(i);
                                hc2 hc2Var = zt0.a;
                                String languageTag = localeB.toLanguageTag();
                                languageTag.getClass();
                                int i3 = i2 + 1;
                                int length = objArrCopyOf.length;
                                if (length < i3) {
                                    int i4 = length + (length >> 1) + 1;
                                    if (i4 < i3) {
                                        int iHighestOneBit = Integer.highestOneBit(i2);
                                        i4 = iHighestOneBit + iHighestOneBit;
                                    }
                                    if (i4 < 0) {
                                        i4 = Integer.MAX_VALUE;
                                    }
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                                }
                                objArrCopyOf[i2] = languageTag;
                                i++;
                                i2 = i3;
                            }
                            qo7VarG = vm7.g(i2, objArrCopyOf);
                            ws8.k = qo7VarG;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                oe8Var.k = qo7VarG;
                oe8Var.g = Boolean.TRUE;
                oe8Var.d = str;
                oe8Var.c = str2;
                oe8Var.e = ws8Var.f.e() ? (String) ws8Var.f.c() : ws8Var.d.a();
                oe8Var.i = 10;
                oe8Var.j = Integer.valueOf(ws8Var.h);
                xkVar.n = oe8Var;
                ws8Var.c.a(xkVar);
                return;
        }
    }

    public /* synthetic */ pm0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }
}
