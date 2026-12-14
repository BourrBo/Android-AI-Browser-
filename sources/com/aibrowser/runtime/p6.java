package com.aibrowser.runtime;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.view.textclassifier.TextClassification;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p6 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ p6(j01 j01Var, rn6 rn6Var, bt2 bt2Var, ff5 ff5Var) {
        this.k = (byte) 11;
        this.l = j01Var;
        this.m = bt2Var;
        this.n = ff5Var;
    }

    /* JADX WARN: Code duplicated, block: B:229:0x069c  */
    /* JADX WARN: Code duplicated, block: B:289:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x028e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0290 A[LOOP:0: B:55:0x024f->B:68:0x0290, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r11v23 */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        sd sdVar;
        Uri uriC;
        boolean zO;
        String str;
        Object objG;
        Object obj2;
        Object obj3;
        pt8 pt8VarC;
        pt8 pt8Var;
        final byte b = 4;
        final byte b2 = 2;
        final byte b3 = 3;
        sd sdVar2 = 0;
        string = null;
        String string = null;
        final byte b4 = 0;
        boolean zBooleanValue = false;
        boolean z = false;
        final byte b5 = 1;
        switch (this.k) {
            case 0:
                final lw3 lw3Var = (lw3) this.l;
                final xk4 xk4Var = (xk4) this.m;
                k82 k82Var = (k82) this.n;
                gw3 gw3Var = (gw3) obj;
                gw3Var.getClass();
                mv0 mv0Var = new mv0(667149320, true, new j6(k82Var, lw3Var));
                g35 g35Var = f35.a;
                ao2.l(gw3Var, g35Var.b(if2.class), mv0Var);
                ao2.l(gw3Var, g35Var.b(v80.class), new mv0(167617919, true, new q82() { // from class: com.aibrowser.runtime.k6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b4;
                        lw3 lw3Var2 = lw3Var;
                        nm6 nm6Var = nm6.a;
                        xk4 xk4Var2 = xk4Var;
                        switch (b6) {
                            case 0:
                                pv3 pv3Var = (pv3) obj5;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                uc0.k(((v80) rr8.c(pv3Var, f35.a.b(v80.class))).a, rl3.t(lw3Var2, xk4Var2), false, null, null, (z92) obj6, 0, 28);
                                break;
                            case 1:
                                pv3 pv3Var2 = (pv3) obj5;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var2.getClass();
                                uc0.k(((eu6) rr8.c(pv3Var2, f35.a.b(eu6.class))).a, rl3.t(lw3Var2, xk4Var2), true, null, null, (z92) obj6, 384, 24);
                                break;
                            default:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH = z92Var.h(lw3Var3);
                                Object objK = z92Var.K();
                                wz7 wz7Var = dx0.a;
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 6);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var3) | z92Var.h(xk4Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new wa0(lw3Var3, xk4Var2, (byte) 2);
                                    z92Var.g0(objK2);
                                }
                                jm7.c(z72Var, (o82) objK2, null, z92Var, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(eu6.class), new mv0(-1766588480, true, new q82() { // from class: com.aibrowser.runtime.k6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b5;
                        lw3 lw3Var2 = lw3Var;
                        nm6 nm6Var = nm6.a;
                        xk4 xk4Var2 = xk4Var;
                        switch (b6) {
                            case 0:
                                pv3 pv3Var = (pv3) obj5;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                uc0.k(((v80) rr8.c(pv3Var, f35.a.b(v80.class))).a, rl3.t(lw3Var2, xk4Var2), false, null, null, (z92) obj6, 0, 28);
                                break;
                            case 1:
                                pv3 pv3Var2 = (pv3) obj5;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var2.getClass();
                                uc0.k(((eu6) rr8.c(pv3Var2, f35.a.b(eu6.class))).a, rl3.t(lw3Var2, xk4Var2), true, null, null, (z92) obj6, 384, 24);
                                break;
                            default:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH = z92Var.h(lw3Var3);
                                Object objK = z92Var.K();
                                wz7 wz7Var = dx0.a;
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 6);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var3) | z92Var.h(xk4Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new wa0(lw3Var3, xk4Var2, (byte) 2);
                                    z92Var.g0(objK2);
                                }
                                jm7.c(z72Var, (o82) objK2, null, z92Var, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(ye2.class), new mv0(-7219691, true, new j6(lw3Var, k82Var, b5)));
                ao2.l(gw3Var, g35Var.b(t50.class), new mv0(-506751092, true, new j6(lw3Var, k82Var, b2)));
                ao2.l(gw3Var, g35Var.b(mk1.class), new mv0(1854009805, true, new q82() { // from class: com.aibrowser.runtime.k6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b2;
                        lw3 lw3Var2 = lw3Var;
                        nm6 nm6Var = nm6.a;
                        xk4 xk4Var2 = xk4Var;
                        switch (b6) {
                            case 0:
                                pv3 pv3Var = (pv3) obj5;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                uc0.k(((v80) rr8.c(pv3Var, f35.a.b(v80.class))).a, rl3.t(lw3Var2, xk4Var2), false, null, null, (z92) obj6, 0, 28);
                                break;
                            case 1:
                                pv3 pv3Var2 = (pv3) obj5;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var2.getClass();
                                uc0.k(((eu6) rr8.c(pv3Var2, f35.a.b(eu6.class))).a, rl3.t(lw3Var2, xk4Var2), true, null, null, (z92) obj6, 384, 24);
                                break;
                            default:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH = z92Var.h(lw3Var3);
                                Object objK = z92Var.K();
                                wz7 wz7Var = dx0.a;
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 6);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var3) | z92Var.h(xk4Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new wa0(lw3Var3, xk4Var2, (byte) 2);
                                    z92Var.g0(objK2);
                                }
                                jm7.c(z72Var, (o82) objK2, null, z92Var, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(v24.class), new mv0(-80196594, true, new q82() { // from class: com.aibrowser.runtime.l6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b4;
                        nm6 nm6Var = nm6.a;
                        wz7 wz7Var = dx0.a;
                        switch (b6) {
                            case 0:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var2 = lw3Var;
                                boolean zH = z92Var.h(lw3Var2);
                                Object objK = z92Var.K();
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 7);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new m6(lw3Var2, (byte) 0);
                                    z92Var.g0(objK2);
                                }
                                y24.d(z72Var, (k82) objK2, null, z92Var, 0);
                                break;
                            case 1:
                                z92 z92Var2 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH3 = z92Var2.h(lw3Var3);
                                Object objK3 = z92Var2.K();
                                if (zH3 || objK3 == wz7Var) {
                                    r6 r6Var2 = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 10);
                                    z92Var2.g0(r6Var2);
                                    objK3 = r6Var2;
                                }
                                ir7.f((z72) objK3, null, z92Var2, 0);
                                break;
                            case 2:
                                z92 z92Var3 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var4 = lw3Var;
                                boolean zH4 = z92Var3.h(lw3Var4);
                                Object objK4 = z92Var3.K();
                                if (zH4 || objK4 == wz7Var) {
                                    r6 r6Var3 = new r6(0, lw3Var4, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 12);
                                    z92Var3.g0(r6Var3);
                                    objK4 = r6Var3;
                                }
                                z72 z72Var2 = (z72) objK4;
                                boolean zH5 = z92Var3.h(lw3Var4);
                                Object objK5 = z92Var3.K();
                                if (zH5 || objK5 == wz7Var) {
                                    objK5 = new n6(lw3Var4, (byte) 15);
                                    z92Var3.g0(objK5);
                                }
                                ds3.v(z72Var2, (z72) objK5, null, z92Var3, 0);
                                break;
                            case 3:
                                z92 z92Var4 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var5 = lw3Var;
                                boolean zH6 = z92Var4.h(lw3Var5);
                                Object objK6 = z92Var4.K();
                                if (zH6 || objK6 == wz7Var) {
                                    r6 r6Var4 = new r6(0, lw3Var5, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 13);
                                    z92Var4.g0(r6Var4);
                                    objK6 = r6Var4;
                                }
                                om7.b((z72) objK6, null, z92Var4, 0);
                                break;
                            default:
                                pv3 pv3Var = (pv3) obj5;
                                z92 z92Var5 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                String str2 = ((sk4) rr8.c(pv3Var, f35.a.b(sk4.class))).a;
                                lw3 lw3Var6 = lw3Var;
                                boolean zH7 = z92Var5.h(lw3Var6);
                                Object objK7 = z92Var5.K();
                                if (zH7 || objK7 == wz7Var) {
                                    r6 r6Var5 = new r6(0, lw3Var6, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 14);
                                    z92Var5.g0(r6Var5);
                                    objK7 = r6Var5;
                                }
                                z72 z72Var3 = (z72) objK7;
                                boolean zH8 = z92Var5.h(lw3Var6);
                                Object objK8 = z92Var5.K();
                                if (zH8 || objK8 == wz7Var) {
                                    objK8 = new n6(lw3Var6, (byte) 14);
                                    z92Var5.g0(objK8);
                                }
                                lr7.c(str2, z72Var3, (z72) objK8, null, z92Var5, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(p24.class), new mv0(-2014402993, true, new j6(lw3Var, k82Var, b3)));
                ao2.l(gw3Var, g35Var.b(ju6.class), new mv0(346357904, true, new i6(lw3Var, (byte) 1)));
                ao2.l(gw3Var, g35Var.b(oj4.class), new mv0(-1587848495, true, new q82() { // from class: com.aibrowser.runtime.l6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b5;
                        nm6 nm6Var = nm6.a;
                        wz7 wz7Var = dx0.a;
                        switch (b6) {
                            case 0:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var2 = lw3Var;
                                boolean zH = z92Var.h(lw3Var2);
                                Object objK = z92Var.K();
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 7);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new m6(lw3Var2, (byte) 0);
                                    z92Var.g0(objK2);
                                }
                                y24.d(z72Var, (k82) objK2, null, z92Var, 0);
                                break;
                            case 1:
                                z92 z92Var2 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH3 = z92Var2.h(lw3Var3);
                                Object objK3 = z92Var2.K();
                                if (zH3 || objK3 == wz7Var) {
                                    r6 r6Var2 = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 10);
                                    z92Var2.g0(r6Var2);
                                    objK3 = r6Var2;
                                }
                                ir7.f((z72) objK3, null, z92Var2, 0);
                                break;
                            case 2:
                                z92 z92Var3 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var4 = lw3Var;
                                boolean zH4 = z92Var3.h(lw3Var4);
                                Object objK4 = z92Var3.K();
                                if (zH4 || objK4 == wz7Var) {
                                    r6 r6Var3 = new r6(0, lw3Var4, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 12);
                                    z92Var3.g0(r6Var3);
                                    objK4 = r6Var3;
                                }
                                z72 z72Var2 = (z72) objK4;
                                boolean zH5 = z92Var3.h(lw3Var4);
                                Object objK5 = z92Var3.K();
                                if (zH5 || objK5 == wz7Var) {
                                    objK5 = new n6(lw3Var4, (byte) 15);
                                    z92Var3.g0(objK5);
                                }
                                ds3.v(z72Var2, (z72) objK5, null, z92Var3, 0);
                                break;
                            case 3:
                                z92 z92Var4 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var5 = lw3Var;
                                boolean zH6 = z92Var4.h(lw3Var5);
                                Object objK6 = z92Var4.K();
                                if (zH6 || objK6 == wz7Var) {
                                    r6 r6Var4 = new r6(0, lw3Var5, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 13);
                                    z92Var4.g0(r6Var4);
                                    objK6 = r6Var4;
                                }
                                om7.b((z72) objK6, null, z92Var4, 0);
                                break;
                            default:
                                pv3 pv3Var = (pv3) obj5;
                                z92 z92Var5 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                String str2 = ((sk4) rr8.c(pv3Var, f35.a.b(sk4.class))).a;
                                lw3 lw3Var6 = lw3Var;
                                boolean zH7 = z92Var5.h(lw3Var6);
                                Object objK7 = z92Var5.K();
                                if (zH7 || objK7 == wz7Var) {
                                    r6 r6Var5 = new r6(0, lw3Var6, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 14);
                                    z92Var5.g0(r6Var5);
                                    objK7 = r6Var5;
                                }
                                z72 z72Var3 = (z72) objK7;
                                boolean zH8 = z92Var5.h(lw3Var6);
                                Object objK8 = z92Var5.K();
                                if (zH8 || objK8 == wz7Var) {
                                    objK8 = new n6(lw3Var6, (byte) 14);
                                    z92Var5.g0(objK8);
                                }
                                lr7.c(str2, z72Var3, (z72) objK8, null, z92Var5, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(ig5.class), new mv0(772912402, true, new j6(lw3Var, k82Var, b)));
                ao2.l(gw3Var, g35Var.b(oo5.class), new mv0(578746869, true, new q82() { // from class: com.aibrowser.runtime.l6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b2;
                        nm6 nm6Var = nm6.a;
                        wz7 wz7Var = dx0.a;
                        switch (b6) {
                            case 0:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var2 = lw3Var;
                                boolean zH = z92Var.h(lw3Var2);
                                Object objK = z92Var.K();
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 7);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new m6(lw3Var2, (byte) 0);
                                    z92Var.g0(objK2);
                                }
                                y24.d(z72Var, (k82) objK2, null, z92Var, 0);
                                break;
                            case 1:
                                z92 z92Var2 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH3 = z92Var2.h(lw3Var3);
                                Object objK3 = z92Var2.K();
                                if (zH3 || objK3 == wz7Var) {
                                    r6 r6Var2 = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 10);
                                    z92Var2.g0(r6Var2);
                                    objK3 = r6Var2;
                                }
                                ir7.f((z72) objK3, null, z92Var2, 0);
                                break;
                            case 2:
                                z92 z92Var3 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var4 = lw3Var;
                                boolean zH4 = z92Var3.h(lw3Var4);
                                Object objK4 = z92Var3.K();
                                if (zH4 || objK4 == wz7Var) {
                                    r6 r6Var3 = new r6(0, lw3Var4, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 12);
                                    z92Var3.g0(r6Var3);
                                    objK4 = r6Var3;
                                }
                                z72 z72Var2 = (z72) objK4;
                                boolean zH5 = z92Var3.h(lw3Var4);
                                Object objK5 = z92Var3.K();
                                if (zH5 || objK5 == wz7Var) {
                                    objK5 = new n6(lw3Var4, (byte) 15);
                                    z92Var3.g0(objK5);
                                }
                                ds3.v(z72Var2, (z72) objK5, null, z92Var3, 0);
                                break;
                            case 3:
                                z92 z92Var4 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var5 = lw3Var;
                                boolean zH6 = z92Var4.h(lw3Var5);
                                Object objK6 = z92Var4.K();
                                if (zH6 || objK6 == wz7Var) {
                                    r6 r6Var4 = new r6(0, lw3Var5, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 13);
                                    z92Var4.g0(r6Var4);
                                    objK6 = r6Var4;
                                }
                                om7.b((z72) objK6, null, z92Var4, 0);
                                break;
                            default:
                                pv3 pv3Var = (pv3) obj5;
                                z92 z92Var5 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                String str2 = ((sk4) rr8.c(pv3Var, f35.a.b(sk4.class))).a;
                                lw3 lw3Var6 = lw3Var;
                                boolean zH7 = z92Var5.h(lw3Var6);
                                Object objK7 = z92Var5.K();
                                if (zH7 || objK7 == wz7Var) {
                                    r6 r6Var5 = new r6(0, lw3Var6, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 14);
                                    z92Var5.g0(r6Var5);
                                    objK7 = r6Var5;
                                }
                                z72 z72Var3 = (z72) objK7;
                                boolean zH8 = z92Var5.h(lw3Var6);
                                Object objK8 = z92Var5.K();
                                if (zH8 || objK8 == wz7Var) {
                                    objK8 = new n6(lw3Var6, (byte) 14);
                                    z92Var5.g0(objK8);
                                }
                                lr7.c(str2, z72Var3, (z72) objK8, null, z92Var5, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(rw1.class), new mv0(-1936944738, true, new q82() { // from class: com.aibrowser.runtime.l6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b3;
                        nm6 nm6Var = nm6.a;
                        wz7 wz7Var = dx0.a;
                        switch (b6) {
                            case 0:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var2 = lw3Var;
                                boolean zH = z92Var.h(lw3Var2);
                                Object objK = z92Var.K();
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 7);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new m6(lw3Var2, (byte) 0);
                                    z92Var.g0(objK2);
                                }
                                y24.d(z72Var, (k82) objK2, null, z92Var, 0);
                                break;
                            case 1:
                                z92 z92Var2 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH3 = z92Var2.h(lw3Var3);
                                Object objK3 = z92Var2.K();
                                if (zH3 || objK3 == wz7Var) {
                                    r6 r6Var2 = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 10);
                                    z92Var2.g0(r6Var2);
                                    objK3 = r6Var2;
                                }
                                ir7.f((z72) objK3, null, z92Var2, 0);
                                break;
                            case 2:
                                z92 z92Var3 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var4 = lw3Var;
                                boolean zH4 = z92Var3.h(lw3Var4);
                                Object objK4 = z92Var3.K();
                                if (zH4 || objK4 == wz7Var) {
                                    r6 r6Var3 = new r6(0, lw3Var4, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 12);
                                    z92Var3.g0(r6Var3);
                                    objK4 = r6Var3;
                                }
                                z72 z72Var2 = (z72) objK4;
                                boolean zH5 = z92Var3.h(lw3Var4);
                                Object objK5 = z92Var3.K();
                                if (zH5 || objK5 == wz7Var) {
                                    objK5 = new n6(lw3Var4, (byte) 15);
                                    z92Var3.g0(objK5);
                                }
                                ds3.v(z72Var2, (z72) objK5, null, z92Var3, 0);
                                break;
                            case 3:
                                z92 z92Var4 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var5 = lw3Var;
                                boolean zH6 = z92Var4.h(lw3Var5);
                                Object objK6 = z92Var4.K();
                                if (zH6 || objK6 == wz7Var) {
                                    r6 r6Var4 = new r6(0, lw3Var5, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 13);
                                    z92Var4.g0(r6Var4);
                                    objK6 = r6Var4;
                                }
                                om7.b((z72) objK6, null, z92Var4, 0);
                                break;
                            default:
                                pv3 pv3Var = (pv3) obj5;
                                z92 z92Var5 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                String str2 = ((sk4) rr8.c(pv3Var, f35.a.b(sk4.class))).a;
                                lw3 lw3Var6 = lw3Var;
                                boolean zH7 = z92Var5.h(lw3Var6);
                                Object objK7 = z92Var5.K();
                                if (zH7 || objK7 == wz7Var) {
                                    r6 r6Var5 = new r6(0, lw3Var6, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 14);
                                    z92Var5.g0(r6Var5);
                                    objK7 = r6Var5;
                                }
                                z72 z72Var3 = (z72) objK7;
                                boolean zH8 = z92Var5.h(lw3Var6);
                                Object objK8 = z92Var5.K();
                                if (zH8 || objK8 == wz7Var) {
                                    objK8 = new n6(lw3Var6, (byte) 14);
                                    z92Var5.g0(objK8);
                                }
                                lr7.c(str2, z72Var3, (z72) objK8, null, z92Var5, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(sk4.class), new mv0(-855136451, true, new q82() { // from class: com.aibrowser.runtime.l6
                    @Override // com.aibrowser.runtime.q82
                    public final Object F(Object obj4, Object obj5, Object obj6, Object obj7) {
                        byte b6 = b;
                        nm6 nm6Var = nm6.a;
                        wz7 wz7Var = dx0.a;
                        switch (b6) {
                            case 0:
                                z92 z92Var = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var2 = lw3Var;
                                boolean zH = z92Var.h(lw3Var2);
                                Object objK = z92Var.K();
                                if (zH || objK == wz7Var) {
                                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 7);
                                    z92Var.g0(r6Var);
                                    objK = r6Var;
                                }
                                z72 z72Var = (z72) objK;
                                boolean zH2 = z92Var.h(lw3Var2);
                                Object objK2 = z92Var.K();
                                if (zH2 || objK2 == wz7Var) {
                                    objK2 = new m6(lw3Var2, (byte) 0);
                                    z92Var.g0(objK2);
                                }
                                y24.d(z72Var, (k82) objK2, null, z92Var, 0);
                                break;
                            case 1:
                                z92 z92Var2 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var3 = lw3Var;
                                boolean zH3 = z92Var2.h(lw3Var3);
                                Object objK3 = z92Var2.K();
                                if (zH3 || objK3 == wz7Var) {
                                    r6 r6Var2 = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 10);
                                    z92Var2.g0(r6Var2);
                                    objK3 = r6Var2;
                                }
                                ir7.f((z72) objK3, null, z92Var2, 0);
                                break;
                            case 2:
                                z92 z92Var3 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var4 = lw3Var;
                                boolean zH4 = z92Var3.h(lw3Var4);
                                Object objK4 = z92Var3.K();
                                if (zH4 || objK4 == wz7Var) {
                                    r6 r6Var3 = new r6(0, lw3Var4, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 12);
                                    z92Var3.g0(r6Var3);
                                    objK4 = r6Var3;
                                }
                                z72 z72Var2 = (z72) objK4;
                                boolean zH5 = z92Var3.h(lw3Var4);
                                Object objK5 = z92Var3.K();
                                if (zH5 || objK5 == wz7Var) {
                                    objK5 = new n6(lw3Var4, (byte) 15);
                                    z92Var3.g0(objK5);
                                }
                                ds3.v(z72Var2, (z72) objK5, null, z92Var3, 0);
                                break;
                            case 3:
                                z92 z92Var4 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                ((pv3) obj5).getClass();
                                lw3 lw3Var5 = lw3Var;
                                boolean zH6 = z92Var4.h(lw3Var5);
                                Object objK6 = z92Var4.K();
                                if (zH6 || objK6 == wz7Var) {
                                    r6 r6Var4 = new r6(0, lw3Var5, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 13);
                                    z92Var4.g0(r6Var4);
                                    objK6 = r6Var4;
                                }
                                om7.b((z72) objK6, null, z92Var4, 0);
                                break;
                            default:
                                pv3 pv3Var = (pv3) obj5;
                                z92 z92Var5 = (z92) obj6;
                                ((Integer) obj7).getClass();
                                ((ql) obj4).getClass();
                                pv3Var.getClass();
                                String str2 = ((sk4) rr8.c(pv3Var, f35.a.b(sk4.class))).a;
                                lw3 lw3Var6 = lw3Var;
                                boolean zH7 = z92Var5.h(lw3Var6);
                                Object objK7 = z92Var5.K();
                                if (zH7 || objK7 == wz7Var) {
                                    r6 r6Var5 = new r6(0, lw3Var6, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 14);
                                    z92Var5.g0(r6Var5);
                                    objK7 = r6Var5;
                                }
                                z72 z72Var3 = (z72) objK7;
                                boolean zH8 = z92Var5.h(lw3Var6);
                                Object objK8 = z92Var5.K();
                                if (zH8 || objK8 == wz7Var) {
                                    objK8 = new n6(lw3Var6, (byte) 14);
                                    z92Var5.g0(objK8);
                                }
                                lr7.c(str2, z72Var3, (z72) objK8, null, z92Var5, 0);
                                break;
                        }
                        return nm6Var;
                    }
                }));
                ao2.l(gw3Var, g35Var.b(w7.class), new mv0(-805259703, true, new i6(lw3Var, (byte) 2)));
                ao2.l(gw3Var, g35Var.b(ca.class), new mv0(-1334101760, true, new i6(lw3Var, (byte) 3)));
                ao2.l(gw3Var, g35Var.b(ug6.class), new mv0(-1274881023, true, new i6(lw3Var, (byte) 4)));
                ao2.l(gw3Var, g35Var.b(g24.class), new mv0(-1215660286, true, new i6(lw3Var, (byte) 0)));
                return nm6.a;
            case 1:
                String str2 = (String) this.l;
                String str3 = (String) this.m;
                ku3 ku3Var = (ku3) this.n;
                gg4 gg4Var = (gg4) obj;
                gg4Var.getClass();
                if (t8.a[gg4Var.ordinal()] != 1) {
                    str2 = str3;
                }
                ku3Var.setValue(str2);
                return nm6.a;
            case 2:
                bs6 bs6Var = (bs6) this.l;
                i63 i63Var = (i63) this.m;
                bs6 bs6Var2 = (bs6) this.n;
                pl0 pl0VarV = ((zm1) obj).r0().v();
                if (bs6Var.l.getVisibility() != 8) {
                    bs6Var.I = true;
                    q84 q84Var = i63Var.x;
                    if (q84Var instanceof sd) {
                        sdVar = (sd) q84Var;
                    }
                    if (sdVar2 != 0) {
                        sdVar2 = sdVar;
                        Canvas canvasA = vc.a(pl0VarV);
                        sdVar2.getAndroidViewsHandler$ui().getClass();
                        bs6Var2.draw(canvasA);
                    }
                    sdVar2 = sdVar;
                    bs6Var.I = false;
                }
                return nm6.a;
            case 3:
                al alVar = (al) this.l;
                om omVar = (om) this.m;
                i15 i15Var = (i15) this.n;
                mm mmVar = (mm) obj;
                hq2.N(mmVar, alVar.c);
                hi4 hi4Var = mmVar.e;
                Object objB = alVar.b(hi4Var.getValue());
                if (!qp2.o(objB, hi4Var.getValue())) {
                    alVar.c.l.setValue(objB);
                    omVar.l.setValue(objB);
                    mmVar.a();
                    i15Var.k = true;
                }
                return nm6.a;
            case 4:
                b20 b20Var = (b20) this.l;
                ld1 ld1Var = (ld1) this.m;
                Object obj4 = this.n;
                ((vd0) obj).getClass();
                b20Var.d.k(ld1Var, obj4);
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                o35 o35Var = (o35) this.l;
                ao4 ao4Var = (ao4) this.m;
                f8 f8Var = new f8(ao4Var, (ku3) this.n, (byte) 8);
                Executor executor = o35Var.a;
                if (executor != null) {
                    try {
                        executor.execute(new ya1(ao4Var, f8Var, o35Var, (byte) 1));
                    } catch (RejectedExecutionException unused) {
                        Runnable runnableB = ao4Var.b(f8Var);
                        synchronized (o35Var) {
                            if (!o35Var.c) {
                                o35Var.b = runnableB;
                            } else {
                                b4 = 1;
                            }
                            if (b4 != 0) {
                                runnableB.run();
                            }
                        }
                    }
                    break;
                } else {
                    o35Var.b = ao4Var.b(f8Var);
                }
                return new ze(o35Var, (byte) 3);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                String str4 = (String) this.l;
                f8 f8Var2 = new f8((d31) this.m, (ff6) this.n, (byte) 10);
                yz2[] yz2VarArr = sm5.a;
                ((um5) obj).a(gm5.c, new q2(str4, f8Var2));
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                r46 r46Var = (r46) this.l;
                uk ukVar = (uk) this.m;
                k82 k82Var2 = (k82) this.n;
                String str5 = (String) obj;
                str5.getClass();
                qp2.U(b91.D(r46Var), null, null, new im1(r46Var, str5, new v(ukVar, k82Var2, (byte) 24), (g11) null), 3);
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ku3 ku3Var2 = (ku3) this.l;
                ku3 ku3Var3 = (ku3) this.m;
                Context context = (Context) this.n;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                gh4 gh4Var = (gh4) ku3Var2.getValue();
                File file = (File) ku3Var3.getValue();
                ku3Var2.setValue(null);
                ku3Var3.setValue(null);
                if (!zBooleanValue2 && file != null) {
                    file.delete();
                }
                if (gh4Var != null) {
                    uk ukVar2 = (uk) gh4Var.k;
                    v90 v90Var = (v90) gh4Var.l;
                    if (file == null) {
                        uriC = null;
                    } else {
                        if (!zBooleanValue2) {
                            file = null;
                        }
                        if (file != null) {
                            uriC = FileProvider.c(context, context.getPackageName() + ".fileprovider", file);
                        } else {
                            uriC = null;
                        }
                    }
                    ukVar2.l(v90Var.a, uriC != null ? qp2.V(uriC.toString()) : null);
                }
                return nm6.a;
            case lo8.a /* 9 */:
                zs5 zs5Var = (zs5) this.l;
                uk ukVar3 = (uk) this.m;
                r46 r46Var2 = (r46) this.n;
                Map map = (Map) obj;
                map.getClass();
                Set set = zs5Var.c;
                if ((set instanceof Collection) && set.isEmpty()) {
                    z = true;
                } else {
                    Iterator it = set.iterator();
                    do {
                        if (it.hasNext()) {
                            int iOrdinal = ((ys5) it.next()).ordinal();
                            if (iOrdinal == 0) {
                                zO = qp2.o(map.get("android.permission.CAMERA"), Boolean.TRUE);
                            } else if (iOrdinal == 1) {
                                zO = qp2.o(map.get("android.permission.RECORD_AUDIO"), Boolean.TRUE);
                            } else {
                                if (iOrdinal != 2) {
                                    bv1.p();
                                    return null;
                                }
                                Object obj5 = map.get("android.permission.ACCESS_COARSE_LOCATION");
                                Boolean bool = Boolean.TRUE;
                                zO = qp2.o(obj5, bool) || qp2.o(map.get("android.permission.ACCESS_FINE_LOCATION"), bool);
                            }
                        } else {
                            z = true;
                        }
                    } while (zO);
                }
                if (ukVar3 != null) {
                    ukVar3.m(zs5Var.a, z);
                }
                r46.k(r46Var2, null, null, 5);
                return nm6.a;
            case lo8.b /* 10 */:
                ku3 ku3Var4 = (ku3) this.l;
                String str6 = (String) this.m;
                ku3 ku3Var5 = (ku3) this.n;
                n10 n10Var = (n10) obj;
                if (n10Var != null && (str = ((pn8) n10Var.a.l).m) != null) {
                    string = j06.K0(str).toString();
                }
                if (string == null || string.length() == 0) {
                    ((k82) ku3Var4.getValue()).A(str6);
                } else {
                    ((k82) ku3Var5.getValue()).A(string);
                }
                return nm6.a;
            case 11:
                j01 j01Var = (j01) this.l;
                bt2 bt2Var = (bt2) this.m;
                ff5 ff5Var = (ff5) this.n;
                float fFloatValue = ((Float) obj).floatValue();
                float f = j01Var.A ? 1.0f : -1.0f;
                hf5 hf5Var = j01Var.z;
                long jF = hf5Var.f(hf5Var.i(f * fFloatValue));
                hf5 hf5Var2 = ff5Var.a;
                float fH = hf5Var.h(hf5Var.f(hf5Var2.d(hf5Var2.k, jF, 1))) * f;
                if (Math.abs(fH) < Math.abs(fFloatValue)) {
                    bt2Var.a(lh8.a("Scroll animation cancelled because scroll was not consumed (" + fH + " < " + fFloatValue + ")", null));
                }
                return nm6.a;
            case lo8.c /* 12 */:
                m66 m66Var = (m66) this.l;
                Context context2 = (Context) this.m;
                z66 z66Var = (z66) this.n;
                b11 b11Var = (b11) obj;
                List list = m66Var.a;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    l66 l66Var = (l66) list.get(i);
                    if (l66Var instanceof u66) {
                        u66 u66Var = (u66) l66Var;
                        b11.b(b11Var, new ik3(u66Var, (byte) 18), u66Var.c == 0 ? null : new mv0(-1930700965, true, new o8(u66Var, b5)), new f8(u66Var, z66Var, (byte) 22), 6);
                    } else if (l66Var instanceof a76) {
                        a76 a76Var = (a76) l66Var;
                        if (context2 != null) {
                            int i2 = a76Var.c;
                            TextClassification textClassification = a76Var.b;
                            Drawable drawable = a76Var.d;
                            if (i2 < 0) {
                                b11.b(b11Var, new aq4(textClassification, (byte) 18), drawable != null ? new mv0(-1123224187, true, new t66(drawable, b4)) : null, new m73(context2, textClassification, (byte) 21), 6);
                            } else {
                                RemoteAction remoteAction = textClassification.getActions().get(i2);
                                b11.b(b11Var, new aq4(remoteAction, (byte) 19), drawable != null ? new mv0(1106162332, true, new t66(drawable, b5)) : null, new p73(remoteAction, (byte) 22), 6);
                            }
                        }
                    } else if (l66Var instanceof y66) {
                        b11Var.a.add(hl7.b);
                    }
                }
                return nm6.a;
            case 13:
                cw5 cw5Var = (cw5) this.l;
                pv3 pv3Var = (pv3) this.m;
                mh1 mh1Var = (mh1) this.n;
                cw5Var.add(pv3Var);
                return new jl(mh1Var, pv3Var, cw5Var);
            case 14:
                ga0 ga0Var = (ga0) this.l;
                ku3 ku3Var6 = (ku3) this.m;
                ku3 ku3Var7 = (ku3) this.n;
                ((ej1) obj).getClass();
                return new jl(ga0Var.b(new nk1(ku3Var6, ku3Var7, (byte) 0)), ku3Var6, ku3Var7, (byte) 6);
            case xb8.e /* 15 */:
                al1 al1Var = (al1) this.l;
                fl1 fl1Var = (fl1) this.m;
                i15 i15Var2 = (i15) this.n;
                fl1 fl1Var2 = (fl1) obj;
                if (!fl1Var2.x) {
                    return ch6.l;
                }
                if (fl1Var2.A != null) {
                    rl2.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                k82 k82Var3 = fl1Var2.y;
                hl1 hl1Var = k82Var3 != null ? (hl1) k82Var3.A(al1Var) : null;
                fl1Var2.A = hl1Var;
                boolean z2 = hl1Var != null;
                if (z2) {
                    ((hf) ((sd) t60.R(fl1Var)).getDragAndDropManager()).b.add(fl1Var2);
                }
                i15Var2.k = i15Var2.k || z2;
                return ch6.k;
            case 16:
                nm6 nm6Var = nm6.a;
                cm3 cm3Var = (cm3) this.l;
                om1 om1Var = (om1) this.m;
                um4 um4Var = (um4) this.n;
                tm4 tm4Var = (tm4) obj;
                boolean zI0 = cm3Var.i0();
                ac acVar = om1Var.y;
                float fD = zI0 ? acVar.d().d(om1Var.y.h.getValue()) : acVar.f();
                c74 c74Var = om1Var.A;
                float f2 = c74Var == c74.l ? fD : 0.0f;
                if (c74Var != c74.k) {
                    fD = 0.0f;
                }
                tm4Var.k = true;
                tm4.f(tm4Var, um4Var, rl3.U(f2), rl3.U(fD));
                tm4Var.k = false;
                return nm6Var;
            case 17:
                ww1 ww1Var = (ww1) this.l;
                z72 z72Var = (z72) this.m;
                o82 o82Var = (o82) this.n;
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                ya3.M(ya3Var, new mv0(887088631, true, new xq0(z72Var, b5)));
                ya3.M(ya3Var, kl7.c);
                List list2 = ww1Var.a;
                vw1 vw1Var = vw1.r;
                ya3Var.N(list2.size(), new p8(list2, (byte) 6), new p8(list2, (byte) 7, false), new mv0(802480018, true, new w8(list2, ww1Var, o82Var, b2)));
                return nm6.a;
            case 18:
                w32 w32Var = (w32) this.l;
                k32 k32Var = (k32) this.m;
                k82 k82Var4 = (k82) this.n;
                w32 w32Var2 = (w32) obj;
                if (!qp2.o(w32Var2, w32Var)) {
                    if (qp2.o(w32Var2, k32Var.c)) {
                        lw.r("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) k82Var4.A(w32Var2)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 19:
                nm6 nm6Var2 = nm6.a;
                ku3 ku3Var8 = (ku3) this.l;
                ArrayList arrayList = (ArrayList) this.m;
                List list3 = (List) this.n;
                tm4 tm4Var2 = (tm4) obj;
                tm4Var2.k = true;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ((v73) arrayList.get(i3)).l(tm4Var2);
                }
                int size3 = list3.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ((v73) list3.get(i4)).l(tm4Var2);
                }
                tm4Var2.k = false;
                ku3Var8.getValue();
                return nm6Var2;
            case 20:
                d31 d31Var = (d31) this.l;
                xq5 xq5Var = (xq5) this.m;
                qp2.U(d31Var, null, null, new rw0(xq5Var, ((Float) obj).floatValue(), null), 3).j(new vp3(xq5Var, (z72) this.n, (byte) 1));
                return nm6.a;
            case 21:
                Set set2 = (Set) this.l;
                os3 os3Var = (os3) this.m;
                m15 m15Var = (m15) this.n;
                if (set2.contains(obj) && (objG = os3Var.b.g(obj)) != null) {
                    if (objG instanceof eu3) {
                        eu3 eu3Var = (eu3) objG;
                        Object[] objArr = eu3Var.b;
                        long[] jArr = eu3Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        if ((255 & j) < 128) {
                                            dn5 dn5Var = (dn5) objArr[(i5 << 3) + i7];
                                            Object obj6 = m15Var.k;
                                            if (obj6 == null) {
                                                obj3 = obj6;
                                                ArrayList arrayList2 = new ArrayList();
                                                m15Var.k = arrayList2;
                                                obj3 = arrayList2;
                                            }
                                            obj3 = obj6;
                                            ((List) obj3).add(dn5Var);
                                        }
                                        j >>= 8;
                                    }
                                    if (i6 == 8) {
                                        if (i5 != length) {
                                            i5++;
                                        }
                                    }
                                } else if (i5 != length) {
                                    i5++;
                                }
                            }
                        }
                    } else {
                        dn5 dn5Var2 = (dn5) objG;
                        Object obj7 = m15Var.k;
                        if (obj7 == null) {
                            obj2 = obj7;
                            ArrayList arrayList3 = new ArrayList();
                            m15Var.k = arrayList3;
                            obj2 = arrayList3;
                        }
                        obj2 = obj7;
                        ((List) obj2).add(dn5Var2);
                    }
                }
                return nm6.a;
            case 22:
                uy5 uy5Var = (uy5) this.l;
                k82 k82Var5 = (k82) this.n;
                z24 z24Var = (z24) this.m;
                ya3 ya3Var2 = (ya3) obj;
                ya3Var2.getClass();
                List list4 = (List) uy5Var.getValue();
                x24 x24Var = x24.r;
                ya3Var2.N(list4.size(), new p8(list4, (byte) 10), new p8(list4, (byte) 11, false), new mv0(802480018, true, new w8(list4, k82Var5, (gs6) z24Var, b3)));
                return nm6.a;
            case 23:
                PrintManager printManager = (PrintManager) this.l;
                String str7 = (String) this.m;
                PrintDocumentAdapter printDocumentAdapter = (PrintDocumentAdapter) this.n;
                k82 k82Var6 = (k82) obj;
                k82Var6.getClass();
                if (printManager.print(str7, new m84(printDocumentAdapter, k82Var6), null) != null) {
                    return new zf();
                }
                lw.r("The system did not create a print job.");
                return null;
            case 24:
                ut7 ut7Var = (ut7) this.l;
                final p6 p6Var = (p6) this.m;
                final f8 f8Var3 = (f8) this.n;
                final k82 k82Var7 = (k82) obj;
                k82Var7.getClass();
                kc2 kc2Var = kc2.b;
                Context context3 = ut7Var.k;
                kc2Var.getClass();
                if (oc2.a(context3) < 221500000) {
                    ut7Var.b(207, SystemClock.elapsedRealtime(), System.currentTimeMillis());
                    jp3 jp3Var = new jp3(207, "Code scanner module is not supported on current Google Play Services version, please upgrade.");
                    pt8Var = new pt8();
                    pt8Var.f(jp3Var);
                } else {
                    u07 u07Var = new u07(context3, u07.j, eo.a, ic2.b);
                    v64[] v64VarArr = {fo7.k};
                    ip2.j("Requested API must not be null.", v64VarArr[0]);
                    so soVarA = so.a(Arrays.asList(v64VarArr), false);
                    if (soVarA.k.isEmpty()) {
                        tq3 tq3Var = new tq3(true, 0);
                        pt8VarC = new pt8();
                        pt8VarC.g(tq3Var);
                    } else {
                        k56 k56Var = new k56();
                        k56Var.a = new tx1[]{ev7.a};
                        k56Var.c = (short) 27301;
                        k56Var.b = false;
                        k56Var.d = new ln3(u07Var, soVarA);
                        pt8VarC = u07Var.c(0, k56Var.a());
                    }
                    ev6 ev6Var = new ev6(ut7Var);
                    pt8VarC.getClass();
                    ss8 ss8Var = m56.a;
                    pt8 pt8Var2 = new pt8();
                    pt8VarC.b.a(new y28(ss8Var, ev6Var, pt8Var2));
                    pt8VarC.k();
                    pt8Var = pt8Var2;
                }
                pt8Var.a(new h44() { // from class: com.aibrowser.runtime.o84
                    @Override // com.aibrowser.runtime.h44
                    public final void a(pt8 pt8Var3) {
                        pt8Var3.getClass();
                        k82Var7.A(new f30(pt8Var3, p6Var, f8Var3, (byte) 11));
                    }
                });
                return new zf();
            case 25:
                ml4 ml4Var = (ml4) this.l;
                d31 d31Var2 = (d31) this.m;
                nb3 nb3Var = (nb3) this.n;
                ya3 ya3Var3 = (ya3) obj;
                ya3Var3.getClass();
                List list5 = ml4Var.g;
                hl4 hl4Var = hl4.r;
                ya3Var3.N(list5.size(), new p8(list5, (byte) 14), new p8(list5, (byte) 15, false), new mv0(802480018, true, new w8(list5, d31Var2, nb3Var, b)));
                return nm6.a;
            case 26:
                ml4 ml4Var2 = (ml4) this.l;
                o82 o82Var2 = (o82) this.m;
                di4 di4Var = (di4) this.n;
                ya3 ya3Var4 = (ya3) obj;
                ya3Var4.getClass();
                ya3Var4.N(ml4Var2.c, new ov3((byte) 17), hb3.l, new mv0(101359439, true, new zk4(ml4Var2, o82Var2, di4Var, b4)));
                return nm6.a;
            case 27:
                ki5 ki5Var = (ki5) this.l;
                z72 z72Var2 = (z72) this.m;
                k82 k82Var8 = (k82) this.n;
                kg5 kg5Var = (kg5) obj;
                kg5Var.getClass();
                kg5 kg5Var2 = ki5Var.b;
                String str8 = ki5Var.d;
                hi5 hi5Var = ki5Var.h;
                kg5Var2.getClass();
                hi5Var.getClass();
                kg5 kg5Var3 = kg5.o;
                if (kg5Var == kg5Var3 && (str8 == null || kg5Var2 == kg5Var3 || hi5Var == hi5.n)) {
                    z72Var2.a();
                } else {
                    k82Var8.A(kg5Var);
                }
                return nm6.a;
            case 28:
                sr3 sr3Var = (sr3) this.l;
                rk5 rk5Var = (rk5) this.m;
                i15 i15Var3 = (i15) this.n;
                ap4 ap4Var = (ap4) obj;
                if (sr3Var.d(ap4Var.c, rk5Var)) {
                    ap4Var.a();
                    i15Var3.k = true;
                }
                return nm6.a;
            default:
                sl4 sl4Var = (sl4) this.l;
                up5 up5Var = (up5) this.m;
                ku3 ku3Var9 = (ku3) this.n;
                String str9 = (String) obj;
                str9.getClass();
                ku3Var9.setValue(null);
                k10 k10Var = sl4Var.a;
                k10 k10Var2 = k10.k;
                Uri uri = sl4Var.b;
                if (k10Var == k10Var2) {
                    up5Var.h(po5.m, str9, new pp5(up5Var, uri, sdVar2, b4));
                } else {
                    up5Var.h(po5.n, str9, new pp5(up5Var, uri, sdVar2, b5));
                }
                return nm6.a;
        }
    }

    public /* synthetic */ p6(ku3 ku3Var, ArrayList arrayList, List list, boolean z) {
        this.k = (byte) 19;
        this.l = ku3Var;
        this.m = arrayList;
        this.n = list;
    }

    public /* synthetic */ p6(uy5 uy5Var, k82 k82Var, z24 z24Var) {
        this.k = (byte) 22;
        this.l = uy5Var;
        this.n = k82Var;
        this.m = z24Var;
    }

    public /* synthetic */ p6(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
