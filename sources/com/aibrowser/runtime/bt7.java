package com.aibrowser.runtime;

import android.net.Uri;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bt7 {
    public static final void A(final String str, final z72 z72Var, z72 z72Var2, z72 z72Var3, z92 z92Var, final int i, final int i2) {
        z72 z72Var4;
        int i3;
        z72 z72Var5;
        int i4;
        final z72 z72Var6;
        final z72 z72Var7;
        z72 z72Var8;
        z72 z72Var9;
        z92 z92Var2 = z92Var;
        z92Var2.X(1384929938);
        int i5 = i | (z92Var2.f(str) ? 4 : 2) | (z92Var2.h(z72Var) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            z72Var4 = z72Var2;
        } else {
            z72Var4 = z72Var2;
            i3 = i5 | (z92Var2.h(z72Var4) ? 256 : 128);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i4 = i3 | 3072;
            z72Var5 = z72Var3;
        } else {
            z72Var5 = z72Var3;
            i4 = i3 | (z92Var2.h(z72Var5) ? 2048 : 1024);
        }
        if (z92Var2.N(i4 & 1, (i4 & 1171) != 1170)) {
            z72 z72Var10 = i6 != 0 ? null : z72Var4;
            z72 z72Var11 = i7 != 0 ? null : z72Var5;
            lq3 lq3VarW = ds3.W(qt5.a, 16.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.y, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            String strB = ao2.B(R.string.search_results_failed, z92Var2);
            zn1 zn1Var = bl6.a;
            int i8 = i4;
            boolean z2 = false;
            mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).i, z92Var, 0, 0, 131070);
            z92 z92Var3 = z92Var;
            iq3 iq3Var = iq3.k;
            if (str == null) {
                z92Var3.W(1321466608);
                z92Var3.p(false);
            } else {
                z92Var3.W(1321466609);
                mb6.b(str, ds3.Z(iq3Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((us0) z92Var3.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).l, z92Var, 48, 0, 131064);
                z92Var3 = z92Var;
                z2 = false;
                z92Var3.p(false);
            }
            mb6.b(ao2.B(R.string.search_private_network_hint, z92Var3), ds3.Z(iq3Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).l, z92Var, 48, 0, 131068);
            z92Var2 = z92Var;
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var2, 0);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, iq3Var);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            y75.l(z72Var, null, false, null, null, null, am7.l, z92Var2, ((i8 >> 3) & 14) | 805306368, 510);
            if (z72Var11 == null) {
                z92Var2.W(-951561610);
                z92Var2.p(false);
                z72Var8 = z72Var11;
            } else {
                z92Var2.W(-951561609);
                z72 z72Var12 = z72Var11;
                y75.l(z72Var12, null, false, null, null, null, am7.m, z92Var2, 805306368, 510);
                z72Var8 = z72Var12;
                z92Var2.p(false);
            }
            if (z72Var10 == null) {
                z92Var2.W(-951410578);
                z92Var2.p(false);
                z72Var9 = z72Var10;
            } else {
                z92Var2.W(-951410577);
                z72Var9 = z72Var10;
                y75.l(z72Var9, null, false, null, null, null, am7.n, z92Var2, 805306368, 510);
                z92Var2.p(false);
            }
            z92Var2.p(true);
            z92Var2.p(true);
            z72Var6 = z72Var9;
            z72Var7 = z72Var8;
        } else {
            z92Var2.Q();
            z72Var6 = z72Var4;
            z72Var7 = z72Var5;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(str, z72Var, z72Var6, z72Var7, i, i2) { // from class: com.aibrowser.runtime.yh5
                public final /* synthetic */ String k;
                public final /* synthetic */ z72 l;
                public final /* synthetic */ z72 m;
                public final /* synthetic */ z72 n;
                public final /* synthetic */ byte o;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.o = i2;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    bt7.A(this.k, this.l, this.m, this.n, (z92) obj, iZ, this.o);
                    return nm6.a;
                }
            };
        }
    }

    public static final void B(int i, z92 z92Var) {
        z92 z92Var2;
        z92Var.X(-495114559);
        if (z92Var.N(i & 1, i != 0)) {
            lq3 lq3VarW = ds3.W(qt5.a, 12.0f);
            la5 la5VarA = ka5.a(ds3.d, lr0.u, z92Var, 6);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            z92Var2 = z92Var;
            ou4.a(qt5.h(iq3.k, 28.0f), 0L, 3.0f, 0L, 0, 0.0f, z92Var2, 390, 58);
            z92Var2.p(true);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new tc5(i);
        }
    }

    public static final void C(String str, z72 z72Var, k82 k82Var, bj5 bj5Var, h53 h53Var, z92 z92Var, int i) {
        bj5 bj5Var2;
        h53 h53Var2;
        h53 h53Var3;
        int i2;
        final bj5 bj5Var3;
        h53 h53Var4;
        fh5 fh5Var;
        Object lf4Var;
        z72Var.getClass();
        k82Var.getClass();
        z92Var.X(1655179939);
        int i3 = i | (z92Var.f(str) ? 4 : 2) | (z92Var.h(z72Var) ? 32 : 16) | (z92Var.h(k82Var) ? 256 : 128) | 9216;
        if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                ks6 ks6VarF0 = ds3.f0(hq2.z(ns6VarA), z92Var);
                o31 o31VarY = hq2.y(ns6VarA);
                g35 g35Var = f35.a;
                bj5 bj5Var4 = (bj5) vp2.B(g35Var.b(bj5.class), ns6VarA, ks6VarF0, o31VarY, z92Var);
                ns6 ns6VarA2 = oh3.a(z92Var);
                if (ns6VarA2 == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    h53Var3 = (h53) vp2.B(g35Var.b(h53.class), ns6VarA2, ds3.f0(hq2.z(ns6VarA2), z92Var), hq2.y(ns6VarA2), z92Var);
                    i2 = i3 & (-64513);
                    bj5Var3 = bj5Var4;
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-64513);
                bj5Var3 = bj5Var;
                h53Var3 = h53Var;
            }
            z92Var.q();
            mz4 mz4Var = bj5Var3.z;
            fh5 fh5Var2 = bj5Var3.f;
            ku3 ku3VarY = qp2.y(mz4Var, z92Var);
            ku3 ku3VarY2 = qp2.y(h53Var3.d, z92Var);
            tb3 tb3VarA = vb3.a(bj5Var3.A, z92Var);
            boolean zH = z92Var.h(h53Var3);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new fi5(1, h53Var3, h53.class, "pair", "pair(Ljava/lang/String;)V", 0, (byte) 16);
                z92Var.g0(objK);
            }
            k82 k82Var2 = (k82) ((zy2) objK);
            boolean zH2 = z92Var.h(h53Var3);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                h53 h53Var5 = h53Var3;
                fi5 fi5Var = new fi5(1, h53Var5, h53.class, "reportScannerError", "reportScannerError(Ljava/lang/String;)V", 0, (byte) 17);
                h53Var4 = h53Var5;
                z92Var.g0(fi5Var);
                objK2 = fi5Var;
            } else {
                h53Var4 = h53Var3;
            }
            z72 z72VarD = ha8.d(k82Var2, (k82) ((zy2) objK2), z92Var);
            kg5 kg5Var = ((ki5) ku3VarY.getValue()).b;
            String str2 = ((ki5) ku3VarY.getValue()).d;
            boolean zH3 = ((i2 & 14) == 4) | z92Var.h(bj5Var3);
            Object objK3 = z92Var.K();
            if (zH3 || objK3 == wz7Var) {
                objK3 = new tu(str, bj5Var3, null, (byte) 15);
                z92Var.g0(objK3);
            }
            rl3.k(str, kg5Var, str2, (o82) objK3, z92Var);
            ki5 ki5Var = (ki5) ku3VarY.getValue();
            boolean zH4 = z92Var.h(bj5Var3);
            Object objK4 = z92Var.K();
            if (zH4 || objK4 == wz7Var) {
                fh5Var = fh5Var2;
                fi5 fi5Var2 = new fi5(1, bj5Var3, bj5.class, "updateQuery", "updateQuery(Ljava/lang/String;)V", 0, (byte) 6);
                z92Var.g0(fi5Var2);
                objK4 = fi5Var2;
            } else {
                fh5Var = fh5Var2;
            }
            k82 k82Var3 = (k82) ((zy2) objK4);
            ki5 ki5Var2 = (ki5) ku3VarY.getValue();
            boolean zH5 = z92Var.h(bj5Var3);
            Object objK5 = z92Var.K();
            if (zH5 || objK5 == wz7Var) {
                objK5 = new fi5(1, bj5Var3, bj5.class, "selectEngine", "selectEngine(Lcom/aibrowser/core/browser/SearchEngine;)V", 0, (byte) 12);
                z92Var.g0(objK5);
            }
            p6 p6Var = new p6(ki5Var2, z72VarD, (k82) ((zy2) objK5), (byte) 27);
            boolean zH6 = z92Var.h(bj5Var3);
            Object objK6 = z92Var.K();
            if (zH6 || objK6 == wz7Var) {
                fi5 fi5Var3 = new fi5(1, bj5Var3, bj5.class, "updateAiBrowserEndpoint", "updateAiBrowserEndpoint(Ljava/lang/String;)V", 0, (byte) 13);
                z92Var.g0(fi5Var3);
                objK6 = fi5Var3;
            }
            k82 k82Var4 = (k82) ((zy2) objK6);
            boolean zH7 = z92Var.h(bj5Var3);
            Object objK7 = z92Var.K();
            if (zH7 || objK7 == wz7Var) {
                objK7 = new lf4(0, bj5Var3, bj5.class, "saveAiBrowserEndpoint", "saveAiBrowserEndpoint()V", 0, (byte) 12);
                z92Var.g0(objK7);
            }
            z72 z72Var2 = (z72) ((zy2) objK7);
            boolean zH8 = z92Var.h(bj5Var3);
            Object objK8 = z92Var.K();
            if (zH8 || objK8 == wz7Var) {
                lf4 lf4Var2 = new lf4(0, bj5Var3, bj5.class, "clearHistory", "clearHistory()V", 0, (byte) 13);
                z92Var.g0(lf4Var2);
                objK8 = lf4Var2;
            }
            z72 z72Var3 = (z72) ((zy2) objK8);
            int i4 = i2 & 896;
            boolean zH9 = z92Var.h(bj5Var3) | (i4 == 256);
            Object objK9 = z92Var.K();
            if (zH9 || objK9 == wz7Var) {
                objK9 = new gl1(bj5Var3, k82Var, (byte) 29);
                z92Var.g0(objK9);
            }
            k82 k82Var5 = (k82) objK9;
            boolean zH10 = z92Var.h(bj5Var3);
            Object objK10 = z92Var.K();
            if (zH10 || objK10 == wz7Var) {
                fi5 fi5Var4 = new fi5(1, bj5Var3, bj5.class, "selectCategory", "selectCategory(Lcom/aibrowser/feature/search/SearchCategory;)V", 0, (byte) 14);
                z92Var.g0(fi5Var4);
                objK10 = fi5Var4;
            }
            k82 k82Var6 = (k82) ((zy2) objK10);
            boolean zH11 = z92Var.h(bj5Var3);
            Object objK11 = z92Var.K();
            if (zH11 || objK11 == wz7Var) {
                fi5 fi5Var5 = new fi5(1, bj5Var3, bj5.class, "selectTimeRange", "selectTimeRange(Lcom/aibrowser/feature/search/SearchTimeRange;)V", 0, (byte) 15);
                z92Var.g0(fi5Var5);
                objK11 = fi5Var5;
            }
            k82 k82Var7 = (k82) ((zy2) objK11);
            boolean zH12 = z92Var.h(bj5Var3);
            Object objK12 = z92Var.K();
            if (zH12 || objK12 == wz7Var) {
                fi5 fi5Var6 = new fi5(1, bj5Var3, bj5.class, "selectLanguage", "selectLanguage(Lcom/aibrowser/feature/search/SearchLanguage;)V", 0, (byte) 0);
                z92Var.g0(fi5Var6);
                objK12 = fi5Var6;
            }
            k82 k82Var8 = (k82) ((zy2) objK12);
            boolean zH13 = z92Var.h(bj5Var3);
            Object objK13 = z92Var.K();
            if (zH13 || objK13 == wz7Var) {
                fi5 fi5Var7 = new fi5(1, bj5Var3, bj5.class, "selectSafeSearch", "selectSafeSearch(Lcom/aibrowser/feature/search/SafeSearchLevel;)V", 0, (byte) 1);
                z92Var.g0(fi5Var7);
                objK13 = fi5Var7;
            }
            k82 k82Var9 = (k82) ((zy2) objK13);
            boolean zH14 = z92Var.h(bj5Var3);
            Object objK14 = z92Var.K();
            if (zH14 || objK14 == wz7Var) {
                fi5 fi5Var8 = new fi5(1, bj5Var3, bj5.class, "updateDomainDraft", "updateDomainDraft(Ljava/lang/String;)V", 0, (byte) 2);
                z92Var.g0(fi5Var8);
                objK14 = fi5Var8;
            }
            k82 k82Var10 = (k82) ((zy2) objK14);
            boolean zH15 = z92Var.h(bj5Var3);
            Object objK15 = z92Var.K();
            if (zH15 || objK15 == wz7Var) {
                lf4 lf4Var3 = new lf4(0, bj5Var3, bj5.class, "applyDomainScope", "applyDomainScope()V", 0, (byte) 8);
                z92Var.g0(lf4Var3);
                objK15 = lf4Var3;
            }
            z72 z72Var4 = (z72) ((zy2) objK15);
            boolean zH16 = z92Var.h(bj5Var3);
            Object objK16 = z92Var.K();
            if (zH16 || objK16 == wz7Var) {
                lf4 lf4Var4 = new lf4(0, bj5Var3, bj5.class, "clearDomainScope", "clearDomainScope()V", 0, (byte) 9);
                z92Var.g0(lf4Var4);
                objK16 = lf4Var4;
            }
            z72 z72Var5 = (z72) ((zy2) objK16);
            boolean zH17 = z92Var.h(bj5Var3);
            Object objK17 = z92Var.K();
            if (zH17 || objK17 == wz7Var) {
                fi5 fi5Var9 = new fi5(1, bj5Var3, bj5.class, "updateWorkspaceName", "updateWorkspaceName(Ljava/lang/String;)V", 0, (byte) 3);
                z92Var.g0(fi5Var9);
                objK17 = fi5Var9;
            }
            k82 k82Var11 = (k82) ((zy2) objK17);
            boolean zH18 = z92Var.h(bj5Var3);
            Object objK18 = z92Var.K();
            if (zH18 || objK18 == wz7Var) {
                lf4 lf4Var5 = new lf4(0, bj5Var3, bj5.class, "saveWorkspace", "saveWorkspace()V", 0, (byte) 10);
                z92Var.g0(lf4Var5);
                objK18 = lf4Var5;
            }
            z72 z72Var6 = (z72) ((zy2) objK18);
            boolean zH19 = z92Var.h(bj5Var3);
            Object objK19 = z92Var.K();
            if (zH19 || objK19 == wz7Var) {
                fi5 fi5Var10 = new fi5(1, bj5Var3, bj5.class, "restoreWorkspace", "restoreWorkspace(Ljava/lang/String;)V", 0, (byte) 4);
                z92Var.g0(fi5Var10);
                objK19 = fi5Var10;
            }
            k82 k82Var12 = (k82) ((zy2) objK19);
            boolean zH20 = z92Var.h(bj5Var3);
            Object objK20 = z92Var.K();
            if (zH20 || objK20 == wz7Var) {
                fi5 fi5Var11 = new fi5(1, bj5Var3, bj5.class, "deleteWorkspace", "deleteWorkspace(Ljava/lang/String;)V", 0, (byte) 5);
                z92Var.g0(fi5Var11);
                objK20 = fi5Var11;
            }
            k82 k82Var13 = (k82) ((zy2) objK20);
            boolean z = i4 == 256;
            Object objK21 = z92Var.K();
            if (z || objK21 == wz7Var) {
                objK21 = new eb2(k82Var, (byte) 3);
                z92Var.g0(objK21);
            }
            k82 k82Var14 = (k82) objK21;
            boolean zH21 = z92Var.h(bj5Var3);
            Object objK22 = z92Var.K();
            if (zH21 || objK22 == wz7Var) {
                lf4Var = new lf4(0, bj5Var3, bj5.class, "refreshServiceInspection", "refreshServiceInspection()V", 0, (byte) 11);
                z92Var.g0(lf4Var);
            } else {
                lf4Var = objK22;
            }
            z72 z72Var7 = (z72) ((zy2) lf4Var);
            boolean zH22 = z92Var.h(bj5Var3);
            Object objK23 = z92Var.K();
            if (zH22 || objK23 == wz7Var) {
                final byte b = 0;
                objK23 = new z72() { // from class: com.aibrowser.runtime.qh5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        bj5 bj5Var5 = bj5Var3;
                        switch (b2) {
                            case 0:
                                bj5Var5.i(rf5.a);
                                break;
                            case 1:
                                bj5Var5.i(pf5.a);
                                break;
                            default:
                                bj5Var5.i(qf5.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK23);
            }
            z72 z72Var8 = (z72) objK23;
            boolean zH23 = z92Var.h(fh5Var);
            Object objK24 = z92Var.K();
            if (zH23 || objK24 == wz7Var) {
                fi5 fi5Var12 = new fi5(1, fh5Var, fh5.class, "updateConnectorEndpoint", "updateConnectorEndpoint(Ljava/lang/String;)V", 0, (byte) 7);
                z92Var.g0(fi5Var12);
                objK24 = fi5Var12;
            }
            k82 k82Var15 = (k82) ((zy2) objK24);
            boolean zH24 = z92Var.h(fh5Var);
            Object objK25 = z92Var.K();
            if (zH24 || objK25 == wz7Var) {
                fi5 fi5Var13 = new fi5(1, fh5Var, fh5.class, "updateConnectorConsent", "updateConnectorConsent(Z)V", 0, (byte) 8);
                z92Var.g0(fi5Var13);
                objK25 = fi5Var13;
            }
            k82 k82Var16 = (k82) ((zy2) objK25);
            boolean zH25 = z92Var.h(fh5Var);
            Object objK26 = z92Var.K();
            if (zH25 || objK26 == wz7Var) {
                fi5 fi5Var14 = new fi5(1, fh5Var, fh5.class, "updateAuthenticationEnabled", "updateAuthenticationEnabled(Z)V", 0, (byte) 9);
                z92Var.g0(fi5Var14);
                objK26 = fi5Var14;
            }
            k82 k82Var17 = (k82) ((zy2) objK26);
            boolean zH26 = z92Var.h(fh5Var);
            Object objK27 = z92Var.K();
            if (zH26 || objK27 == wz7Var) {
                fi5 fi5Var15 = new fi5(1, fh5Var, fh5.class, "updateBearerToken", "updateBearerToken(Ljava/lang/String;)V", 0, (byte) 10);
                z92Var.g0(fi5Var15);
                objK27 = fi5Var15;
            }
            k82 k82Var18 = (k82) ((zy2) objK27);
            boolean zH27 = z92Var.h(fh5Var);
            Object objK28 = z92Var.K();
            if (zH27 || objK28 == wz7Var) {
                fi5 fi5Var16 = new fi5(1, fh5Var, fh5.class, "updateCertificatePins", "updateCertificatePins(Ljava/lang/String;)V", 0, (byte) 11);
                z92Var.g0(fi5Var16);
                objK28 = fi5Var16;
            }
            k82 k82Var19 = (k82) ((zy2) objK28);
            boolean zH28 = z92Var.h(bj5Var3);
            Object objK29 = z92Var.K();
            if (zH28 || objK29 == wz7Var) {
                final byte b2 = 1;
                objK29 = new z72() { // from class: com.aibrowser.runtime.qh5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        bj5 bj5Var5 = bj5Var3;
                        switch (b3) {
                            case 0:
                                bj5Var5.i(rf5.a);
                                break;
                            case 1:
                                bj5Var5.i(pf5.a);
                                break;
                            default:
                                bj5Var5.i(qf5.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK29);
            }
            z72 z72Var9 = (z72) objK29;
            boolean zH29 = z92Var.h(bj5Var3);
            Object objK30 = z92Var.K();
            if (zH29 || objK30 == wz7Var) {
                final byte b3 = 0;
                objK30 = new k82() { // from class: com.aibrowser.runtime.rh5
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        byte b4 = b3;
                        nm6 nm6Var = nm6.a;
                        bj5 bj5Var5 = bj5Var3;
                        String str3 = (String) obj;
                        switch (b4) {
                            case 0:
                                str3.getClass();
                                bj5Var5.i(new tf5(str3));
                                break;
                            default:
                                str3.getClass();
                                bj5Var5.i(new sf5(str3));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK30);
            }
            k82 k82Var20 = (k82) objK30;
            boolean zH30 = z92Var.h(bj5Var3);
            Object objK31 = z92Var.K();
            if (zH30 || objK31 == wz7Var) {
                final byte b4 = 2;
                objK31 = new z72() { // from class: com.aibrowser.runtime.qh5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b5 = b4;
                        nm6 nm6Var = nm6.a;
                        bj5 bj5Var5 = bj5Var3;
                        switch (b5) {
                            case 0:
                                bj5Var5.i(rf5.a);
                                break;
                            case 1:
                                bj5Var5.i(pf5.a);
                                break;
                            default:
                                bj5Var5.i(qf5.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK31);
            }
            z72 z72Var10 = (z72) objK31;
            boolean zH31 = z92Var.h(bj5Var3);
            Object objK32 = z92Var.K();
            if (zH31 || objK32 == wz7Var) {
                objK32 = new aq4(bj5Var3, (byte) 3);
                z92Var.g0(objK32);
            }
            o82 o82Var = (o82) objK32;
            boolean zH32 = z92Var.h(bj5Var3);
            Object objK33 = z92Var.K();
            if (zH32 || objK33 == wz7Var) {
                final byte b5 = 1;
                objK33 = new k82() { // from class: com.aibrowser.runtime.rh5
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        byte b6 = b5;
                        nm6 nm6Var = nm6.a;
                        bj5 bj5Var5 = bj5Var3;
                        String str3 = (String) obj;
                        switch (b6) {
                            case 0:
                                str3.getClass();
                                bj5Var5.i(new tf5(str3));
                                break;
                            default:
                                str3.getClass();
                                bj5Var5.i(new sf5(str3));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK33);
            }
            D(ki5Var, new lf5(z72Var, k82Var3, p6Var, k82Var4, z72Var2, z72VarD, z72Var3, k82Var5, k82Var, k82Var6, k82Var7, k82Var8, k82Var9, k82Var10, z72Var4, z72Var5, k82Var11, z72Var6, k82Var12, k82Var13, k82Var14, z72Var7, z72Var8, k82Var15, k82Var16, k82Var17, k82Var18, k82Var19, z72Var9, k82Var20, z72Var10, o82Var, (k82) objK33), tb3VarA, (g53) ku3VarY2.getValue(), z92Var, 520);
            bj5Var2 = bj5Var3;
            h53Var2 = h53Var4;
        } else {
            z92Var.Q();
            bj5Var2 = bj5Var;
            h53Var2 = h53Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new k8(str, z72Var, k82Var, bj5Var2, h53Var2, i);
        }
    }

    public static final void D(ki5 ki5Var, lf5 lf5Var, tb3 tb3Var, g53 g53Var, z92 z92Var, int i) {
        z92Var.X(-1815058067);
        int i2 = (z92Var.h(ki5Var) ? 4 : 2) | i | (z92Var.f(lf5Var) ? 32 : 16) | (z92Var.h(tb3Var) ? 256 : 128) | (z92Var.f(g53Var) ? 2048 : 1024);
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            qp2.a(qt5.c, ds3.e0(383158535, new h24(ki5Var, lf5Var, tb3Var, g53Var, (byte) 2), z92Var), z92Var, 54);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(ki5Var, lf5Var, tb3Var, g53Var, i, (byte) 10);
        }
    }

    public static final void E(ki5 ki5Var, z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(1611285585);
        int i2 = (z92Var.h(ki5Var) ? 4 : 2) | i | (z92Var.h(z72Var) ? 32 : 16) | (z92Var.h(z72Var2) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var2 = z92Var;
            b91.j(he.n0(ds3.Y(qt5.a, 0.0f, 8.0f, 1), "search_service_diagnostics"), null, null, null, ds3.e0(475414156, new d8(ki5Var, z72Var2, z72Var, (byte) 5), z92Var), z92Var2, 24582, 14);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 24, i, ki5Var, z72Var, z72Var2);
        }
    }

    public static final void F(ji5 ji5Var, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(1349348308);
        int i2 = 32;
        int i3 = (z92Var.d(ji5Var.ordinal()) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16);
        boolean z = false;
        boolean z2 = true;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            lq3 lq3VarB = ys7.b(qt5.a, ys7.a(z92Var), false);
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            z92Var.W(-326649193);
            wt1 wt1Var = ji5.n;
            wt1Var.getClass();
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (x0Var.hasNext()) {
                ji5 ji5Var2 = (ji5) x0Var.next();
                boolean z3 = ji5Var2 == ji5Var ? z2 : z;
                boolean zD = ((i3 & 112) == i2 ? z2 : z) | z92Var.d(ji5Var2.ordinal());
                Object objK = z92Var.K();
                if (zD || objK == dx0.a) {
                    objK = new m73(k82Var, ji5Var2, (byte) 15);
                    z92Var.g0(objK);
                }
                lp0.d(z3, (z72) objK, ds3.e0(-41733636, new aq4(ji5Var2, (byte) 5), z92Var), ds3.Z(iq3.k, 0.0f, 0.0f, 8.0f, 8.0f, 3), false, null, null, null, null, z92Var, 3456, 4080);
                z = z;
                x0Var = x0Var;
                z2 = true;
                i2 = 32;
            }
            z92Var.p(z);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 11, i, ji5Var, k82Var);
        }
    }

    public static final void G(List list, k82 k82Var, lq3 lq3Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-1899154254);
        int i2 = 32;
        int i3 = i | (z92Var2.f(list) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16);
        boolean z = true;
        if (!z92Var2.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var2.Q();
        } else if (list.isEmpty()) {
            z92Var2.W(-100064472);
            mb6.b(ao2.B(R.string.search_no_suggestions, z92Var2), ds3.W(lq3Var, 12.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262140);
            z92Var2 = z92Var;
            z92Var2.p(false);
        } else {
            z92Var2.W(-99948997);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3Var);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            z92Var2.W(-1185310211);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                boolean zF = ((i3 & 112) == i2 ? z : false) | z92Var2.f(str);
                Object objK = z92Var2.K();
                if (zF || objK == dx0.a) {
                    objK = new uh5(k82Var, str, (byte) 0);
                    z92Var2.g0(objK);
                }
                y75.l((z72) objK, qt5.a, false, null, null, null, ds3.e0(1844373445, new vh5(str, (byte) 0), z92Var2), z92Var2, 805306416, 508);
                z = z;
                i2 = 32;
            }
            z92Var2.p(false);
            z92Var2.p(z);
            z92Var2.p(false);
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 23, i, list, k82Var, lq3Var);
        }
    }

    public static final void H(int i, z92 z92Var, int i2) {
        z92Var.X(1900735529);
        int i3 = i2 | (z92Var.d(i) ? 4 : 2);
        if (z92Var.N(i3 & 1, (i3 & 3) != 2)) {
            mb6.b(ao2.v(R.plurals.search_upstream_warning, i, new Object[]{Integer.valueOf(i)}, z92Var), ds3.Y(qt5.a, 0.0f, 8.0f, 1), ((us0) z92Var.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262136);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new va0(i, i2, (byte) 1);
        }
    }

    public static final void I(t7 t7Var, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(1564606135);
        int i2 = (z92Var.f(t7Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16);
        byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objK = z92Var.K();
            byte b2 = 3;
            if (z || objK == dx0.a) {
                objK = new kh5(k82Var, t7Var, (byte) 3);
                z92Var.g0(objK);
            }
            b91.i((z72) objK, ds3.Y(qt5.a, 0.0f, 6.0f, 1), false, null, null, null, ds3.e0(-687340999, new lh5(t7Var, b2), z92Var), z92Var, 12582960);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jh5(t7Var, k82Var, i, b);
        }
    }

    public static final void J(t7 t7Var, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(-1336609346);
        byte b = 2;
        int i2 = (z92Var.f(t7Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new kh5(k82Var, t7Var, (byte) 2);
                z92Var.g0(objK);
            }
            b91.i((z72) objK, ds3.Y(qt5.a, 0.0f, 6.0f, 1), false, null, null, null, ds3.e0(-1687555648, new lh5(t7Var, b), z92Var), z92Var, 12582960);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jh5(t7Var, k82Var, i, b);
        }
    }

    public static final void K(String str, k82 k82Var, z72 z72Var, z92 z92Var, int i) {
        z92Var.X(-2092728219);
        int i2 = i | (z92Var.f(str) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            b91.j(ds3.Y(qt5.a, 0.0f, 8.0f, 1), null, null, null, ds3.e0(869674464, new d8(str, k82Var, z72Var), z92Var), z92Var, 24582, 14);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8(str, k82Var, z72Var, i, (byte) 27);
        }
    }

    public static final String L(mf5 mf5Var, z92 z92Var) {
        int i;
        int iOrdinal = mf5Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.search_category_web;
        } else if (iOrdinal == 1) {
            i = R.string.search_category_images;
        } else if (iOrdinal == 2) {
            i = R.string.search_category_news;
        } else {
            if (iOrdinal != 3) {
                bv1.p();
                return null;
            }
            i = R.string.search_category_videos;
        }
        return ao2.B(i, z92Var);
    }

    public static String M(Set set) {
        set.getClass();
        return is0.L0(is0.c1(set), "\n", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078 A[LOOP:0: B:6:0x002e->B:27:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[SYNTHETIC] */
    public static LinkedHashSet N(String str) {
        Object a65Var;
        boolean z;
        Object obj;
        String str2;
        str.getClass();
        List<String> listQ = hn5.Q(new fz1(new eg6(new lx(str, (byte) 4), dg5.r), true, eg5.r));
        if (listQ.size() <= 3) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str3 : listQ) {
                try {
                    if (q06.c0(str3, "sha256/", false)) {
                        String strW0 = j06.w0("sha256/", str3);
                        byte[] bArrDecode = Base64.getDecoder().decode(strW0);
                        if (bArrDecode.length != 32 || !qp2.o(Base64.getEncoder().encodeToString(bArrDecode), strW0)) {
                        }
                        a65Var = str3;
                        z = a65Var instanceof a65;
                        obj = a65Var;
                        if (z) {
                            obj = null;
                        }
                        str2 = (String) obj;
                        if (str2 == null) {
                            linkedHashSet.add(str2);
                        }
                    }
                    a65Var = str3;
                    a65Var = null;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                a65Var = str3;
                z = a65Var instanceof a65;
                obj = a65Var;
                if (z) {
                    obj = null;
                }
                str2 = (String) obj;
                if (str2 == null) {
                    linkedHashSet.add(str2);
                }
            }
            return linkedHashSet;
        }
        return null;
    }

    public static final String O(t7 t7Var) {
        String str = t7Var.b;
        Uri uri = Uri.parse(str);
        uri.getClass();
        String host = uri.getHost();
        if (host == null) {
            host = "";
        }
        String strW0 = j06.w0("www.", host);
        return j06.o0(strW0) ? str : strW0;
    }

    public static final void a(ki5 ki5Var, lf5 lf5Var, z92 z92Var, int i) {
        z92Var.X(294554053);
        byte b = 2;
        int i2 = i | (z92Var.h(ki5Var) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= z92Var.f(lf5Var) ? 32 : 16;
        }
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            ao2.d(ki5Var.e, lf5Var.d, he.n0(ds3.Z(qt5.a, 0.0f, 8.0f, 0.0f, 0.0f, 13), "search_endpoint"), false, null, am7.w, null, null, ds3.e0(-1233249988, new aq4(lf5Var, (byte) 4), z92Var), ds3.e0(1176335084, new mh5(ki5Var, b), z92Var), ki5Var.f, null, null, null, true, 0, 0, null, null, z92Var, 806879616, 12583296, 8244664);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wh5(ki5Var, lf5Var, i, (byte) 0);
        }
    }

    public static final void b(boolean z, z72 z72Var, z92 z92Var, int i) {
        z92Var.X(639760752);
        int i2 = (z92Var.g(z) ? 4 : 2) | i | (z92Var.h(z72Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            y75.l(z72Var, null, false, null, null, null, ds3.e0(1164029101, new cu((byte) 1, z), z92Var), z92Var, ((i2 >> 3) & 14) | 805306368, 510);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new z00(z, z72Var, i, (byte) 2);
        }
    }

    public static final void c(ki5 ki5Var, g53 g53Var, lf5 lf5Var, z92 z92Var, int i) {
        z92 z92Var2;
        boolean z;
        z92Var.X(-1908839193);
        int i2 = i | (z92Var.h(ki5Var) ? 4 : 2) | (z92Var.f(g53Var) ? 32 : 16) | (z92Var.f(lf5Var) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            Object[] objArr = new Object[0];
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new nq4((byte) 16);
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) ip2.B(objArr, (z72) objK, z92Var);
            mb6.b(ao2.B(R.string.search_ai_browser_description, z92Var), ds3.Z(iq3.k, 0.0f, 12.0f, 0.0f, 0.0f, 13), ((us0) z92Var.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262136);
            z92Var2 = z92Var;
            int i3 = i2 >> 3;
            k(g53Var, lf5Var.f, z92Var2, i3 & 14);
            boolean zBooleanValue = ((Boolean) ku3Var.getValue()).booleanValue();
            boolean zF = z92Var2.f(ku3Var);
            Object objK2 = z92Var2.K();
            if (zF || objK2 == wz7Var) {
                objK2 = new b8(ku3Var, (byte) 21);
                z92Var2.g0(objK2);
            }
            b(zBooleanValue, (z72) objK2, z92Var2, 0);
            if (((Boolean) ku3Var.getValue()).booleanValue()) {
                z92Var2.W(-443411251);
                a(ki5Var, lf5Var, z92Var2, (i2 & 14) | 8 | (i3 & 112));
                z = false;
            } else {
                z = false;
                z92Var2.W(-860810373);
            }
            z92Var2.p(z);
            if (ki5Var.b != kg5.o || ki5Var.d == null) {
                z92Var2.W(-860569317);
                z92Var2.p(false);
            } else {
                z92Var2.W(-860714428);
                int i4 = (i2 & 14) | 8;
                E(ki5Var, lf5Var.v, lf5Var.w, z92Var2, i4);
                u(ki5Var, lf5Var, z92Var2, (i3 & 112) | i4);
                z92Var2.p(false);
            }
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 22, i, ki5Var, g53Var, lf5Var);
        }
    }

    public static final void d(ki5 ki5Var, lf5 lf5Var, z92 z92Var, int i) {
        ki5 ki5Var2;
        lf5 lf5Var2 = lf5Var;
        z92 z92Var2 = z92Var;
        z92Var2.X(-1797986133);
        int i2 = i | (z92Var2.h(ki5Var) ? 4 : 2) | (z92Var2.f(lf5Var2) ? 32 : 16);
        byte b = 1;
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            iq3 iq3Var = iq3.k;
            lq3 lq3VarD0 = he.d0(z92Var2, iq3Var);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, la5VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            rc8.a(ki5Var.B, lf5Var2.y, null, false, null, z92Var2, 0, 60);
            mb6.b(ao2.B(R.string.search_connector_consent, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).l, z92Var, 0, 0, 131070);
            z92Var.p(true);
            la5 la5VarA2 = ka5.a(new pw(8.0f, new lw((byte) 0)), lr0.u, z92Var, 6);
            int iHashCode2 = Long.hashCode(z92Var.T);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, iq3Var);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, la5VarA2);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            lf5Var2 = lf5Var;
            ki5Var2 = ki5Var;
            y75.i(lf5Var2.C, null, (!ki5Var2.B || j06.o0(ki5Var2.A) || ki5Var2.C == lz0.l) ? false : true, null, null, null, null, ds3.e0(439211454, new th5(ki5Var2, b), z92Var), z92Var, 805306368, 506);
            z92Var2 = z92Var;
            if (ki5Var2.G != null) {
                z92Var2.W(2664080);
                y75.l(lf5Var2.E, null, false, null, null, null, am7.E, z92Var, 805306368, 510);
                z92Var2 = z92Var;
                z92Var2.p(false);
            } else {
                z92Var2.W(2819762);
                z92Var2.p(false);
            }
            z92Var2.p(true);
        } else {
            ki5Var2 = ki5Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new nh5(ki5Var2, lf5Var2, i, (byte) 2);
        }
    }

    public static final void e(ki5 ki5Var, lf5 lf5Var, z92 z92Var, int i) {
        z92Var.X(-1280197140);
        int i2 = i | (z92Var.h(ki5Var) ? 4 : 2) | (z92Var.f(lf5Var) ? 32 : 16);
        boolean z = false;
        byte b = 1;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            String str = ki5Var.A;
            lz0 lz0Var = ki5Var.C;
            k82 k82Var = lf5Var.x;
            lq3 lq3VarN0 = he.n0(ds3.Z(qt5.a, 0.0f, 8.0f, 0.0f, 0.0f, 13), "search_connector_endpoint");
            boolean zContains = ix.f1(new lz0[]{lz0.m, lz0.n, lz0.o}).contains(lz0Var);
            if (lz0Var != lz0.l && ki5Var.G == null) {
                z = true;
            }
            ao2.d(str, k82Var, lq3VarN0, z, null, am7.A, null, null, null, ds3.e0(285211045, new mh5(ki5Var, b), z92Var), zContains, null, null, null, true, 0, 0, null, null, z92Var, 1573248, 12583296, 8245168);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nh5(ki5Var, lf5Var, i, (byte) 1);
        }
    }

    public static final void f(final xf5 xf5Var, k82 k82Var, o82 o82Var, final k82 k82Var2, z92 z92Var, int i) {
        final k82 k82Var3;
        boolean z;
        z92 z92Var2 = z92Var;
        z92Var2.X(-1179576355);
        int i2 = i | (z92Var2.h(xf5Var) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16) | (z92Var2.h(o82Var) ? 256 : 128) | (z92Var2.h(k82Var2) ? 2048 : 1024);
        if (z92Var2.N(i2 & 1, (i2 & 1171) != 1170)) {
            lq3 lq3VarZ = ds3.Z(qt5.a, 0.0f, 12.0f, 0.0f, 0.0f, 13);
            mw mwVar = ds3.c;
            v30 v30Var = lr0.x;
            gt0 gt0VarA = et0.a(mwVar, v30Var, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarZ);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z2 = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z2) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            w30 w30Var = lr0.v;
            nw nwVar = ds3.a;
            la5 la5VarA = ka5.a(nwVar, w30Var, z92Var2, 48);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            iq3 iq3Var = iq3.k;
            lq3 lq3VarD1 = he.d0(z92Var2, iq3Var);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            y63 y63Var = new y63(1.0f, true);
            final byte b = 0;
            gt0 gt0VarA2 = et0.a(mwVar, v30Var, z92Var2, 0);
            int iHashCode3 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL3 = z92Var2.l();
            lq3 lq3VarD2 = he.d0(z92Var2, y63Var);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, gt0VarA2);
            qu2.M(tv0Var2, z92Var2, zl4VarL3);
            ps4.t(iHashCode3, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD2);
            String str = xf5Var.b;
            Set set = xf5Var.e;
            zn1 zn1Var = bl6.a;
            mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).i, z92Var, 0, 0, 131070);
            mb6.b(xf5Var.c, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var, 0, 24960, 241662);
            mb6.b(ao2.C(R.string.search_connector_categories, new Object[]{is0.L0(is0.c1(xf5Var.d), null, null, null, null, 63)}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).o, z92Var, 0, 0, 131070);
            mb6.b(ao2.C(R.string.search_connector_security, new Object[]{xf5Var.f ? l8.h(z92Var, -1207589530, R.string.search_connector_authenticated, z92Var, false) : l8.h(z92Var, -1207473404, R.string.search_connector_unauthenticated, z92Var, false), ao2.v(R.plurals.search_connector_pin_count, set.size(), new Object[]{Integer.valueOf(set.size())}, z92Var)}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).o, z92Var, 0, 0, 131070);
            z92Var.p(true);
            boolean z3 = xf5Var.g;
            boolean zH = z92Var.h(xf5Var) | ((i2 & 896) == 256);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                z = true;
                objK = new ai5(o82Var, xf5Var, (byte) 1);
                z92Var.g0(objK);
            } else {
                z = true;
            }
            j36.a(z3, (k82) objK, null, false, null, z92Var, 0, 124);
            z92Var2 = z92Var;
            z92Var2.p(z);
            la5 la5VarA2 = ka5.a(nwVar, lr0.u, z92Var2, 0);
            int iHashCode4 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL4 = z92Var2.l();
            lq3 lq3VarD3 = he.d0(z92Var2, iq3Var);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA2);
            qu2.M(tv0Var2, z92Var2, zl4VarL4);
            ps4.t(iHashCode4, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD3);
            boolean zH2 = z92Var2.h(xf5Var) | ((i2 & 112) == 32);
            Object objK2 = z92Var2.K();
            if (zH2 || objK2 == wz7Var) {
                k82Var3 = k82Var;
                objK2 = new z72() { // from class: com.aibrowser.runtime.ci5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        xf5 xf5Var2 = xf5Var;
                        k82 k82Var4 = k82Var3;
                        switch (b2) {
                            case 0:
                                k82Var4.A(xf5Var2.a);
                                break;
                            default:
                                k82Var4.A(xf5Var2.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK2);
            } else {
                k82Var3 = k82Var;
            }
            y75.l((z72) objK2, null, false, null, null, null, am7.F, z92Var2, 805306368, 510);
            boolean zH3 = z92Var2.h(xf5Var) | ((i2 & 7168) == 2048);
            Object objK3 = z92Var2.K();
            if (zH3 || objK3 == wz7Var) {
                final byte b2 = 1;
                objK3 = new z72() { // from class: com.aibrowser.runtime.ci5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        xf5 xf5Var2 = xf5Var;
                        k82 k82Var4 = k82Var2;
                        switch (b3) {
                            case 0:
                                k82Var4.A(xf5Var2.a);
                                break;
                            default:
                                k82Var4.A(xf5Var2.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK3);
            }
            y75.l((z72) objK3, null, false, null, null, null, am7.G, z92Var2, 805306368, 510);
            z92Var2.p(true);
            z92Var2.p(true);
        } else {
            k82Var3 = k82Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(xf5Var, k82Var3, o82Var, k82Var2, i, (byte) 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(ki5 ki5Var, lf5 lf5Var, z92 z92Var, int i) {
        byte b;
        lz0 lz0Var;
        lz0 lz0Var2;
        z92Var.X(1780187169);
        int i2 = i | (z92Var.h(ki5Var) ? 4 : 2) | (z92Var.f(lf5Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            iq3 iq3Var = iq3.k;
            lq3 lq3VarD0 = he.d0(z92Var, iq3Var);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            boolean z = ki5Var.D;
            lz0 lz0Var3 = ki5Var.C;
            k82 k82Var = lf5Var.z;
            lz0 lz0Var4 = lz0.l;
            rc8.a(z, k82Var, he.n0(iq3Var, "search_connector_authentication"), lz0Var3 != lz0Var4, null, z92Var, 384, 48);
            mb6.b(ao2.B(R.string.search_connector_bearer_enabled, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 0, 0, 131070);
            z92Var.p(true);
            if (ki5Var.D) {
                z92Var.W(-699570745);
                b = 0;
                lz0Var = lz0Var3;
                lz0Var2 = lz0Var4;
                ao2.d(ki5Var.E, lf5Var.A, he.n0(qt5.a, "search_connector_token"), lz0Var3 != lz0Var4, null, am7.B, null, null, null, ds3.e0(2122898975, new mh5(ki5Var, (byte) 0), z92Var), false, new nj4(), null, null, true, 0, 0, null, null, z92Var, 1573248, 12583296, 8236976);
                z92Var.p(false);
            } else {
                lz0Var = lz0Var3;
                lz0Var2 = lz0Var4;
                b = 0;
                z92Var.W(-698709503);
                z92Var.p(false);
            }
            ao2.d(ki5Var.F, lf5Var.B, he.n0(ds3.Z(qt5.a, 0.0f, 8.0f, 0.0f, 0.0f, 13), "search_connector_pins"), lz0Var != lz0Var2 ? (byte) 1 : b, null, am7.C, null, null, null, am7.D, false, null, null, null, false, 3, 2, null, null, z92Var, 1573248, 905970048, 7598000);
        } else {
            b = 0;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nh5(ki5Var, lf5Var, i, b);
        }
    }

    public static final void h(t7 t7Var, k82 k82Var, lq3 lq3Var, z92 z92Var, int i) {
        z92Var.X(-1572430740);
        int i2 = i | (z92Var.f(t7Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.f(lq3Var) ? 256 : 128);
        byte b = 1;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new kh5(k82Var, t7Var, (byte) 1);
                z92Var.g0(objK);
            }
            b91.i((z72) objK, ds3.Y(lq3Var, 0.0f, 4.0f, 1), false, null, null, null, ds3.e0(-1327535318, new lh5(t7Var, b), z92Var), z92Var, 12582912);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 20, i, t7Var, k82Var, lq3Var);
        }
    }

    public static final void i(t7 t7Var, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(994045507);
        int i2 = (z92Var.f(t7Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16);
        byte b = 0;
        byte b2 = 1;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new kh5(k82Var, t7Var, (byte) 0);
                z92Var.g0(objK);
            }
            b91.i((z72) objK, ds3.Y(qt5.a, 0.0f, 6.0f, 1), false, null, null, null, ds3.e0(-1295355263, new lh5(t7Var, b), z92Var), z92Var, 12582960);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jh5(t7Var, k82Var, i, b2);
        }
    }

    public static final void j(c54 c54Var, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(-208844524);
        int i2 = (z92Var.f(c54Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new m73(k82Var, c54Var, (byte) 12);
                z92Var.g0(objK);
            }
            b91.i((z72) objK, ds3.Y(qt5.a, 0.0f, 4.0f, 1), false, null, null, null, ds3.e0(554167958, new z50(c54Var, (byte) 3), z92Var), z92Var, 12582960);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 7, i, c54Var, k82Var);
        }
    }

    public static final void k(g53 g53Var, z72 z72Var, z92 z92Var, int i) {
        int i2;
        z92 z92Var2;
        z92Var.X(1935317705);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(g53Var) : z92Var.h(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var2 = z92Var;
            b91.j(he.n0(ds3.Z(qt5.a, 0.0f, 10.0f, 0.0f, 0.0f, 13), "pair_private_server"), null, null, null, ds3.e0(799446276, new cc0(g53Var, z72Var, (byte) 1), z92Var), z92Var2, 24582, 14);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new eu((byte) 6, i, g53Var, z72Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static final void l(kg5 kg5Var, p6 p6Var, z92 z92Var, int i) {
        z92Var.X(-240470334);
        int i2 = 32;
        int i3 = (z92Var.d(kg5Var.ordinal()) ? 4 : 2) | i | (z92Var.h(p6Var) ? 32 : 16);
        boolean z = false;
        byte b = 1;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            lq3 lq3VarB = ys7.b(qt5.a, ys7.a(z92Var), false);
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            z92Var.W(2133309031);
            wt1 wt1Var = kg5.t;
            wt1Var.getClass();
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (x0Var.hasNext()) {
                kg5 kg5Var2 = (kg5) x0Var.next();
                ?? r6 = kg5Var2 == kg5Var ? b : z;
                lq3 lq3VarX = ds3.X(iq3.k, 2.0f, 4.0f);
                ?? r8 = ((i3 & 112) == i2 ? b : z) | (z92Var.d(kg5Var2.ordinal()) ? 1 : 0);
                Object objK = z92Var.K();
                if (r8 != 0 || objK == dx0.a) {
                    objK = new m73(p6Var, kg5Var2, (byte) 11);
                    z92Var.g0(objK);
                }
                lp0.d(r6, (z72) objK, ds3.e0(-1184457176, new pf2(kg5Var2, b), z92Var), lq3VarX, false, null, null, null, null, z92Var, 3456, 4080);
                z = z;
                x0Var = x0Var;
                b = 1;
                i2 = 32;
            }
            z92Var.p(z);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 6, i, kg5Var, p6Var);
        }
    }

    public static final void m(List list, k82 k82Var, z92 z92Var, int i) {
        k82 k82Var2;
        byte b;
        z92 z92Var2 = z92Var;
        z92Var2.X(-1759616967);
        int i2 = i | (z92Var2.f(list) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16);
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            zy1 zy1Var = qt5.a;
            lq3 lq3VarY = ds3.Y(zy1Var, 0.0f, 6.0f, 1);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            mb6.b(ao2.B(R.string.search_related_queries, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).i, z92Var, 0, 0, 131070);
            z92Var2 = z92Var;
            lq3 lq3VarB = ys7.b(zy1Var, ys7.a(z92Var2), false);
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var2, 0);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, lq3VarB);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            z92Var2.W(-692114968);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                boolean zF = z92Var2.f(str) | ((i2 & 112) == 32);
                Object objK = z92Var2.K();
                if (zF || objK == dx0.a) {
                    b = 2;
                    objK = new uh5(k82Var, str, (byte) 2);
                    z92Var2.g0(objK);
                } else {
                    b = 2;
                }
                y75.i((z72) objK, ds3.Z(iq3.k, 0.0f, 0.0f, 8.0f, 0.0f, 11), false, null, null, null, null, ds3.e0(49933889, new vh5(str, b), z92Var2), z92Var2, 805306416, 508);
            }
            k82Var2 = k82Var;
            z92Var2.p(false);
            z92Var2.p(true);
            z92Var2.p(true);
        } else {
            k82Var2 = k82Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 9, i, list, k82Var2);
        }
    }

    public static final void n(hh5 hh5Var, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(1916795492);
        int i2 = (z92Var.h(hh5Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            Object[] objArr = {hh5Var.a};
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new nq4((byte) 17);
                z92Var.g0(objK);
            }
            b91.j(ds3.Y(qt5.a, 0.0f, 8.0f, 1), null, null, null, ds3.e0(1429569993, new d8(hh5Var, (ku3) ip2.B(objArr, (z72) objK, z92Var), k82Var, (byte) 4), z92Var), z92Var, 24582, 14);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 8, i, hh5Var, k82Var);
        }
    }

    public static final void o(t7 t7Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-1780834448);
        int i2 = i | (z92Var2.f(t7Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            ArrayList arrayListI0 = ix.I0(new String[]{t7Var.g, t7Var.f});
            if (arrayListI0.isEmpty()) {
                z92Var2.W(-1402678766);
                z92Var2.p(false);
            } else {
                z92Var2.W(-1402841361);
                mb6.b(is0.L0(arrayListI0, " · ", null, null, null, 62), ds3.Z(iq3.k, 0.0f, 4.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).o, z92Var, 48, 0, 131068);
                z92Var2 = z92Var;
                z92Var2.p(false);
            }
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new oh5(t7Var, i, (byte) 1);
        }
    }

    public static final void p(t7 t7Var, z92 z92Var, int i) {
        z92Var.X(-228908427);
        int i2 = i | (z92Var.f(t7Var) ? 4 : 2);
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            mb6.b(O(t7Var), ds3.Z(iq3.k, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((us0) z92Var.j(ws0.a)).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).n, z92Var, 48, 0, 131064);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new oh5(t7Var, i, (byte) 0);
        }
    }

    public static final void q(String str, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(2060578327);
        int i2 = i | (z92Var2.f(str) ? 4 : 2);
        if (!z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            z92Var2.Q();
        } else if (j06.o0(str)) {
            z92Var2.W(-1278348277);
            z92Var2.p(false);
        } else {
            z92Var2.W(-1278539702);
            mb6.b(ao2.C(R.string.search_result_sources, new Object[]{str}, z92Var2), ds3.Z(iq3.k, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).o, z92Var, 48, 0, 131068);
            z92Var2 = z92Var;
            z92Var2.p(false);
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o80(i, str);
        }
    }

    public static final void r(ob5 ob5Var, k82 k82Var, z92 z92Var, int i) {
        k82 k82Var2;
        z92 z92Var2 = z92Var;
        z92Var2.X(335820269);
        int i2 = i | (z92Var2.d(ob5Var.ordinal()) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16);
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            lq3 lq3VarB = ys7.b(qt5.a, ys7.a(z92Var2), false);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarB);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            mb6.b(ao2.B(R.string.search_safe_search, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).m, z92Var, 0, 0, 131070);
            z92Var2 = z92Var;
            z92Var2.W(630485234);
            wt1 wt1Var = ob5.o;
            wt1Var.getClass();
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (x0Var.hasNext()) {
                ob5 ob5Var2 = (ob5) x0Var.next();
                boolean z = ob5Var2 == ob5Var;
                boolean zD = ((i2 & 112) == 32) | z92Var2.d(ob5Var2.ordinal());
                Object objK = z92Var2.K();
                if (zD || objK == dx0.a) {
                    objK = new m73(k82Var, ob5Var2, (byte) 17);
                    z92Var2.g0(objK);
                }
                lp0.d(z, (z72) objK, ds3.e0(1172632476, new aq4(ob5Var2, (byte) 7), z92Var2), ds3.Z(iq3.k, 8.0f, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, z92Var2, 3456, 4080);
            }
            k82Var2 = k82Var;
            z92Var2.p(false);
            z92Var2.p(true);
        } else {
            k82Var2 = k82Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 13, i, ob5Var, k82Var2);
        }
    }

    public static final void s(zb5 zb5Var, k82 k82Var, k82 k82Var2, z92 z92Var, int i) {
        z92Var.X(-1992036313);
        int i2 = i | (z92Var.h(zb5Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(k82Var2) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            b91.j(ds3.Y(qt5.a, 0.0f, 4.0f, 1), null, null, null, ds3.e0(1450655052, new d8(k82Var, zb5Var, k82Var2, (byte) 6), z92Var), z92Var, 24582, 14);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 25, i, zb5Var, k82Var, k82Var2);
        }
    }

    public static final void t(mf5 mf5Var, Set set, k82 k82Var, z92 z92Var, int i) {
        z92Var.X(-1403457147);
        byte b = 2;
        int i2 = i | (z92Var.d(mf5Var.ordinal()) ? 4 : 2) | (z92Var.f(set) ? 32 : 16) | (z92Var.h(k82Var) ? 256 : 128);
        boolean z = false;
        boolean z2 = true;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarB = ys7.b(qt5.a, ys7.a(z92Var), false);
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            z92Var.W(1277854428);
            wt1 wt1Var = mf5.q;
            wt1Var.getClass();
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (x0Var.hasNext()) {
                mf5 mf5Var2 = (mf5) x0Var.next();
                x0 x0Var2 = x0Var;
                boolean z3 = mf5Var2 == mf5Var ? z2 : z;
                boolean zContains = set.contains(mf5Var2);
                lq3 lq3VarZ = ds3.Z(iq3.k, 0.0f, 0.0f, 8.0f, 4.0f, 3);
                boolean zD = ((i2 & 896) == 256 ? z2 : z) | z92Var.d(mf5Var2.ordinal());
                Object objK = z92Var.K();
                if (zD || objK == dx0.a) {
                    objK = new m73(k82Var, mf5Var2, (byte) 10);
                    z92Var.g0(objK);
                }
                lp0.d(z3, (z72) objK, ds3.e0(927990959, new aq4(mf5Var2, b), z92Var), lq3VarZ, zContains, null, null, null, null, z92Var, 3456, 4064);
                z2 = z2;
                z = z;
                x0Var = x0Var2;
                b = 2;
            }
            z92Var.p(z);
            z92Var.p(z2);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 21, i, mf5Var, set, k82Var);
        }
    }

    public static final void u(ki5 ki5Var, lf5 lf5Var, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(984312851);
        int i2 = (z92Var.h(ki5Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= z92Var.f(lf5Var) ? 32 : 16;
        }
        byte b = 1;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var2 = z92Var;
            b91.j(he.n0(ds3.Y(qt5.a, 0.0f, 8.0f, 1), "search_connectors"), null, null, null, ds3.e0(912043576, new sh5(ki5Var, lf5Var, b), z92Var), z92Var2, 24582, 14);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wh5(ki5Var, lf5Var, i, b);
        }
    }

    public static final void v(final ki5 ki5Var, final lf5 lf5Var, final tb3 tb3Var, final g53 g53Var, final int i, lq3 lq3Var, z92 z92Var, int i2) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-1222382694);
        int i3 = i2 | (z92Var2.h(ki5Var) ? 4 : 2) | (z92Var2.f(lf5Var) ? 32 : 16) | (z92Var2.h(tb3Var) ? 256 : 128) | (z92Var2.f(g53Var) ? 2048 : 1024) | (z92Var2.d(i) ? 16384 : 8192) | (z92Var2.f(lq3Var) ? 131072 : 65536);
        if (z92Var2.N(i3 & 1, (74899 & i3) != 74898)) {
            Object[] objArr = {ki5Var.g};
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new nq4((byte) 18);
                z92Var2.g0(objK);
            }
            final ku3 ku3Var = (ku3) ip2.B(objArr, (z72) objK, z92Var2);
            mw mwVar = ds3.c;
            v30 v30Var = lr0.x;
            gt0 gt0VarA = et0.a(mwVar, v30Var, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3Var);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            zy1 zy1Var = qt5.a;
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, zy1Var);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            y75.l(lf5Var.a, null, false, null, null, null, am7.a, z92Var2, 805306368, 510);
            mb6.b(ao2.B(R.string.search_title, z92Var2), ds3.Y(iq3.k, 8.0f, 0.0f, 2), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).g, z92Var, 48, 0, 131068);
            z92Var.p(true);
            y(ki5Var.a, lf5Var.b, lf5Var.h, z92Var, 0);
            lq3 lq3VarY0 = zy1Var.y0(new y63(1.0f, true));
            boolean zF = ((i3 & 14) == 4 || z92Var.h(ki5Var)) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256 || z92Var.h(tb3Var)) | ((i3 & 57344) == 16384) | z92Var.f(ku3Var);
            Object objK2 = z92Var.K();
            if (zF || objK2 == wz7Var) {
                k82 k82Var = new k82() { // from class: com.aibrowser.runtime.xh5
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        ya3 ya3Var = (ya3) obj;
                        ya3Var.getClass();
                        ki5 ki5Var2 = ki5Var;
                        String str = ki5Var2.g;
                        List list = ki5Var2.k;
                        byte b = 0;
                        lf5 lf5Var2 = lf5Var;
                        byte b2 = 1;
                        if (str == null) {
                            ya3.M(ya3Var, am7.b);
                            ya3.M(ya3Var, new mv0(-1476134089, true, new sh5(ki5Var2, lf5Var2, (byte) 9)));
                            if (ki5Var2.b == kg5.o) {
                                ya3.M(ya3Var, new mv0(-714165669, true, new d8(ki5Var2, g53Var, lf5Var2, (byte) 10)));
                            }
                            ya3.M(ya3Var, new mv0(353072248, true, new z50(lf5Var2, (byte) 15)));
                            if (!list.isEmpty()) {
                                ya3.M(ya3Var, am7.d);
                                di5 di5Var = di5.r;
                                ya3Var.N(list.size(), new p8(list, (byte) 16), new p8(list, (byte) 17, false), new mv0(802480018, true, new ei5(list, lf5Var2, b)));
                            }
                            ya3.M(ya3Var, new mv0(-2112688711, true, new sh5(ki5Var2, lf5Var2, b)));
                        } else {
                            ku3 ku3Var2 = ku3Var;
                            boolean zBooleanValue = ((Boolean) ku3Var2.getValue()).booleanValue();
                            b8 b8Var = new b8(ku3Var2, (byte) 20);
                            ya3.M(ya3Var, new mv0(-602920713, true, new sh5(ki5Var2, lf5Var2, (byte) 3)));
                            ya3.M(ya3Var, new mv0(-758184402, true, new mi((byte) 1, b8Var, zBooleanValue)));
                            ya3.M(ya3Var, new mv0(190305327, true, new sh5(ki5Var2, lf5Var2, (byte) 4)));
                            boolean z2 = ki5Var2.p;
                            List list2 = ki5Var2.u;
                            if (z2) {
                                ya3.M(ya3Var, am7.i);
                            }
                            byte b3 = 5;
                            if (zBooleanValue) {
                                ya3.M(ya3Var, am7.j);
                                ya3.M(ya3Var, new mv0(-737190528, true, new sh5(ki5Var2, lf5Var2, b3)));
                                ya3.M(ya3Var, new mv0(-564776447, true, new sh5(ki5Var2, lf5Var2, (byte) 6)));
                                ya3.M(ya3Var, new mv0(-392362366, true, new sh5(ki5Var2, lf5Var2, (byte) 7)));
                                ya3.M(ya3Var, new mv0(-219948285, true, new sh5(ki5Var2, lf5Var2, (byte) 8)));
                                if (!list2.isEmpty()) {
                                    ya3.M(ya3Var, am7.k);
                                    ya3Var.N(list2.size(), new a2(new uc5((byte) 16), list2, (byte) 12), new p8(list2, (byte) 18, false), new mv0(802480018, true, new ei5(list2, lf5Var2, b2)));
                                }
                            }
                            if (ki5Var2.x > 0) {
                                ya3.M(ya3Var, new mv0(-1053686766, true, new th5(ki5Var2, (byte) 0)));
                            }
                            if (!ki5Var2.w.isEmpty()) {
                                ya3.M(ya3Var, new mv0(1525086267, true, new sh5(ki5Var2, lf5Var2, (byte) 2)));
                            }
                            if (ki5Var2.j) {
                                ya3.M(ya3Var, am7.e);
                            }
                            hh5 hh5Var = ki5Var2.i;
                            if (hh5Var != null) {
                                ya3.M(ya3Var, new mv0(-1371741443, true, new cc0(hh5Var, lf5Var2, (byte) 4)));
                            }
                            mf5 mf5Var = ki5Var2.l;
                            final k82 k82Var2 = lf5Var2.i;
                            mf5 mf5Var2 = mf5.IMAGES;
                            final tb3 tb3Var2 = tb3Var;
                            if (mf5Var == mf5Var2) {
                                int iB = tb3Var2.b();
                                final int i4 = i;
                                ya3Var.N(((iB + i4) - 1) / i4, new uc5((byte) 17), hb3.l, new mv0(-881690849, true, new q82() { // from class: com.aibrowser.runtime.zh5
                                    @Override // com.aibrowser.runtime.q82
                                    public final Object F(Object obj2, Object obj3, Object obj4, Object obj5) {
                                        int iIntValue = ((Integer) obj3).intValue();
                                        z92 z92Var3 = (z92) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        ((h83) obj2).getClass();
                                        if ((iIntValue2 & 48) == 0) {
                                            iIntValue2 |= z92Var3.d(iIntValue) ? 32 : 16;
                                        }
                                        if (z92Var3.N(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                            zy1 zy1Var2 = qt5.a;
                                            la5 la5VarA2 = ka5.a(new pw(8.0f, new lw((byte) 0)), lr0.u, z92Var3, 6);
                                            int iHashCode3 = Long.hashCode(z92Var3.T);
                                            zl4 zl4VarL3 = z92Var3.l();
                                            lq3 lq3VarD2 = he.d0(z92Var3, zy1Var2);
                                            xw0.c.getClass();
                                            z92Var3.Z();
                                            if (z92Var3.S) {
                                                z92Var3.k(i63.c0);
                                            } else {
                                                z92Var3.j0();
                                            }
                                            qu2.M(wz7.p, z92Var3, la5VarA2);
                                            qu2.M(wz7.o, z92Var3, zl4VarL3);
                                            qu2.M(wz7.q, z92Var3, Integer.valueOf(iHashCode3));
                                            qu2.F(z92Var3);
                                            qu2.M(wz7.n, z92Var3, lq3VarD2);
                                            z92Var3.W(-2117507920);
                                            int i5 = 0;
                                            while (true) {
                                                int i6 = i4;
                                                if (i5 >= i6) {
                                                    break;
                                                }
                                                int i7 = (i6 * iIntValue) + i5;
                                                tb3 tb3Var3 = tb3Var2;
                                                t7 t7Var = i7 < tb3Var3.b() ? (t7) tb3Var3.a(i7) : null;
                                                if (t7Var == null) {
                                                    z92Var3.W(784280324);
                                                    vp2.a(z92Var3, ma5.a(1.0f));
                                                    z92Var3.p(false);
                                                } else {
                                                    z92Var3.W(784361637);
                                                    bt7.h(t7Var, k82Var2, ma5.a(1.0f), z92Var3, 0);
                                                    z92Var3.p(false);
                                                }
                                                i5++;
                                            }
                                            z92Var3.p(false);
                                            z92Var3.p(true);
                                        } else {
                                            z92Var3.Q();
                                        }
                                        return nm6.a;
                                    }
                                }));
                            } else {
                                ya3Var.N(tb3Var2.b(), new w50(tb3Var2, (byte) 3), hb3.l, new mv0(-590589656, true, new zk4(tb3Var2, mf5Var, k82Var2, b2)));
                            }
                            mo0 mo0Var = tb3Var2.c().a;
                            kg3 kg3Var = kg3.b;
                            if (qp2.o(mo0Var, kg3Var)) {
                                ya3.M(ya3Var, am7.f);
                            } else if (mo0Var instanceof jg3) {
                                ya3.M(ya3Var, new mv0(1512929781, true, new h24(mo0Var, tb3Var2, lf5Var2, ki5Var2, (byte) 5)));
                            } else {
                                if (!(mo0Var instanceof lg3)) {
                                    bv1.p();
                                    return null;
                                }
                                if (tb3Var2.b() == 0) {
                                    ya3.M(ya3Var, am7.g);
                                }
                            }
                            mo0 mo0Var2 = tb3Var2.c().c;
                            if (qp2.o(mo0Var2, kg3Var)) {
                                ya3.M(ya3Var, am7.h);
                            } else if (mo0Var2 instanceof jg3) {
                                ya3.M(ya3Var, new mv0(650625620, true, new cc0(mo0Var2, tb3Var2, (byte) 5)));
                            } else if (!(mo0Var2 instanceof lg3)) {
                                bv1.p();
                                return null;
                            }
                        }
                        return nm6.a;
                    }
                };
                z92Var.g0(k82Var);
                objK2 = k82Var;
            }
            qu2.b(lq3VarY0, null, null, null, v30Var, null, false, null, (k82) objK2, z92Var, 196608, 478);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new sa0(ki5Var, lf5Var, tb3Var, g53Var, i, lq3Var, i2);
        }
    }

    public static final void w(String str, String str2, boolean z, k82 k82Var, z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(1362442885);
        int i2 = i | (z92Var2.f(str) ? 4 : 2) | (z92Var2.f(str2) ? 32 : 16) | (z92Var2.g(z) ? 256 : 128) | (z92Var2.h(k82Var) ? 2048 : 1024) | (z92Var2.h(z72Var) ? 16384 : 8192) | (z92Var2.h(z72Var2) ? 131072 : 65536);
        if (z92Var2.N(i2 & 1, (i2 & 74899) != 74898)) {
            ao2.d(str, k82Var, he.n0(ds3.Z(qt5.a, 0.0f, 0.0f, 0.0f, 8.0f, 7), "search_domain"), false, null, am7.o, am7.p, null, ds3.e0(982369980, new j8(z72Var, (byte) 8), z92Var2), ds3.e0(-112346004, new se(z, str2), z92Var2), z, null, null, null, true, 0, 0, null, null, z92Var, (i2 & 14) | 819462528 | ((i2 >> 6) & 112), ((i2 << 3) & 7168) | 12583296, 8244536);
            if (str2 != null) {
                z92Var.W(1096166873);
                z92Var2 = z92Var;
                y75.l(z72Var2, ds3.Z(iq3.k, 0.0f, 0.0f, 0.0f, 8.0f, 7), false, null, null, null, am7.r, z92Var2, ((i2 >> 15) & 14) | 805306416, 508);
                z92Var2.p(false);
            } else {
                z92Var2 = z92Var;
                z92Var2.W(1096324477);
                z92Var2.p(false);
            }
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ec0(str, str2, z, k82Var, z72Var, z72Var2, i);
        }
    }

    public static final void x(final tg5 tg5Var, final z72 z72Var, z92 z92Var, final int i) {
        final tg5 tg5Var2;
        final byte b;
        long j;
        z92Var.X(295907212);
        int i2 = i | (z92Var.h(tg5Var) ? 4 : 2) | (z92Var.h(z72Var) ? 32 : 16);
        final byte b2 = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            int i3 = tg5Var.a;
            iq3 iq3Var = iq3.k;
            if (i3 == 0) {
                z92Var.W(2098977986);
                mb6.b(ao2.B(R.string.search_health_empty, z92Var), ds3.Z(iq3Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 48, 0, 131068);
                z92Var.p(false);
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82(tg5Var, z72Var, i, b2) { // from class: com.aibrowser.runtime.bi5
                        public final /* synthetic */ byte k;
                        public final /* synthetic */ tg5 l;
                        public final /* synthetic */ z72 m;

                        {
                            this.k = b2;
                        }

                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.k;
                            nm6 nm6Var = nm6.a;
                            z72 z72Var2 = this.m;
                            tg5 tg5Var3 = this.l;
                            z92 z92Var2 = (z92) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    bt7.x(tg5Var3, z72Var2, z92Var2, hw2.z(9));
                                    break;
                                default:
                                    bt7.x(tg5Var3, z72Var2, z92Var2, hw2.z(9));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            z92Var.W(2099181718);
            z92Var.p(false);
            mb6.b(ao2.v(R.plurals.search_health_summary, i3, new Object[]{Integer.valueOf((tg5Var.b * 100) / i3), Long.valueOf(tg5Var.c), Integer.valueOf(i3)}, z92Var), ds3.Z(iq3Var, 0.0f, 10.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 48, 0, 131068);
            lq3 lq3VarZ = ds3.Z(qt5.a, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            la5 la5VarA = ka5.a(new pw(4.0f, new lw((byte) 0)), lr0.u, z92Var, 6);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarZ);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            z92Var.W(1392046651);
            tg5Var2 = tg5Var;
            Iterator it = tg5Var2.e.iterator();
            while (it.hasNext()) {
                boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                lq3 lq3VarD = qt5.d(new y63(1.0f, true), 7.0f);
                if (zBooleanValue) {
                    z92Var.W(-2064211234);
                    j = ((us0) z92Var.j(ws0.a)).a;
                } else {
                    z92Var.W(-2064209988);
                    j = ((us0) z92Var.j(ws0.a)).w;
                }
                z92Var.p(false);
                g70.a(y75.n(lq3VarD, j, ba5.a(4.0f)), z92Var, 0);
            }
            b = 1;
            z92Var.p(false);
            z92Var.p(true);
            y75.l(z72Var, null, false, null, null, null, am7.z, z92Var, ((i2 >> 3) & 14) | 805306368, 510);
        } else {
            tg5Var2 = tg5Var;
            b = 1;
            z92Var.Q();
        }
        s05 s05VarR2 = z92Var.r();
        if (s05VarR2 != null) {
            s05VarR2.d = new o82(tg5Var2, z72Var, i, b) { // from class: com.aibrowser.runtime.bi5
                public final /* synthetic */ byte k;
                public final /* synthetic */ tg5 l;
                public final /* synthetic */ z72 m;

                {
                    this.k = b;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.k;
                    nm6 nm6Var = nm6.a;
                    z72 z72Var2 = this.m;
                    tg5 tg5Var3 = this.l;
                    z92 z92Var2 = (z92) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            bt7.x(tg5Var3, z72Var2, z92Var2, hw2.z(9));
                            break;
                        default:
                            bt7.x(tg5Var3, z72Var2, z92Var2, hw2.z(9));
                            break;
                    }
                    return nm6Var;
                }
            };
        }
    }

    public static final void y(String str, k82 k82Var, k82 k82Var2, z92 z92Var, int i) {
        z92Var.X(-1568506268);
        int i2 = i | (z92Var.f(str) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(k82Var2) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarN0 = he.n0(ds3.Y(qt5.a, 0.0f, 4.0f, 1), "search_query");
            x03 x03Var = new x03(3, 119);
            int i3 = i2 & 14;
            boolean z = ((i2 & 896) == 256) | (i3 == 4);
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new ai5(k82Var2, str, (byte) 0);
                z92Var.g0(objK);
            }
            ao2.d(str, k82Var, lq3VarN0, false, null, am7.H, null, null, ds3.e0(-596883365, new ow3(k82Var2, str, (byte) 10), z92Var), null, false, null, x03Var, new v03(null, (k82) objK, null, 47), true, 0, 0, null, null, z92Var, 806879616 | i3 | (i2 & 112), 12779520, 8158648);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8(str, k82Var, k82Var2, i, (byte) 26);
        }
    }

    public static final void z(yg5 yg5Var, k82 k82Var, z92 z92Var, int i) {
        k82 k82Var2;
        char c;
        z92 z92Var2 = z92Var;
        z92Var2.X(-1963102181);
        int i2 = i | (z92Var2.d(yg5Var.ordinal()) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16);
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            mb6.b(ao2.B(R.string.search_language, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).m, z92Var, 0, 0, 131070);
            z92Var2 = z92Var;
            lq3 lq3VarB = ys7.b(qt5.a, ys7.a(z92Var2), false);
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarB);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            z92Var2.W(433758657);
            wt1 wt1Var = yg5.m;
            wt1Var.getClass();
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (x0Var.hasNext()) {
                yg5 yg5Var2 = (yg5) x0Var.next();
                boolean z = yg5Var2 == yg5Var;
                boolean zD = ((i2 & 112) == 32) | z92Var2.d(yg5Var2.ordinal());
                Object objK = z92Var2.K();
                if (zD || objK == dx0.a) {
                    c = 16;
                    objK = new m73(k82Var, yg5Var2, (byte) 16);
                    z92Var2.g0(objK);
                } else {
                    c = 16;
                }
                lp0.d(z, (z72) objK, ds3.e0(1372632619, new aq4(yg5Var2, (byte) 6), z92Var2), ds3.Z(iq3.k, 0.0f, 0.0f, 8.0f, 8.0f, 3), false, null, null, null, null, z92Var2, 3456, 4080);
            }
            k82Var2 = k82Var;
            z92Var2.p(false);
            z92Var2.p(true);
        } else {
            k82Var2 = k82Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 12, i, yg5Var, k82Var2);
        }
    }
}
