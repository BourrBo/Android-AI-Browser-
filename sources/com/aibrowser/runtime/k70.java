package com.aibrowser.runtime;

import android.content.Context;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k70 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ k70(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.m = obj;
        this.l = obj2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        zb6 zb6Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                f16 f16Var = (f16) obj;
                tz0 tz0Var = (tz0) obj2;
                return ((am3) obj4).i(f16Var, f16Var.O(new mv0(-431986394, true, new k70((mv0) obj3, (Object) new m70(f16Var, tz0Var.a), (byte) 1)), nm6Var), tz0Var.a);
            case 1:
                mv0 mv0Var = (mv0) obj3;
                m70 m70Var = (m70) obj4;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mv0Var.f(m70Var, z92Var, 0);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 2:
                ((Integer) obj2).getClass();
                he.a(hw2.z(1), (k82) obj3, (z92) obj, (lq3) obj4);
                return nm6Var;
            case 3:
                ((Integer) obj2).getClass();
                qp2.l((List) obj4, (Collection) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 4:
                o63 o63Var = (o63) obj4;
                o82 o82Var = (o82) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Boolean bool = (Boolean) o63Var.g.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    z92Var2.Y(bool);
                    boolean zG = z92Var2.g(zBooleanValue);
                    if (zBooleanValue) {
                        o82Var.invoke(z92Var2, 0);
                    } else {
                        if (z92Var2.l != 0) {
                            ix0.a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!z92Var2.S) {
                            if (zG) {
                                au5 au5Var = z92Var2.G;
                                int i = au5Var.g;
                                int i2 = au5Var.h;
                                fx0 fx0Var = z92Var2.M;
                                fx0Var.getClass();
                                fx0Var.d(false);
                                fx0Var.b.s.V(k54.c);
                                ds3.h0(i, i2, z92Var2.s);
                                z92Var2.G.t();
                            } else {
                                z92Var2.P();
                            }
                        }
                    }
                    if (z92Var2.y && z92Var2.G.i == z92Var2.z) {
                        z92Var2.z = -1;
                        z92Var2.y = false;
                    }
                    z92Var2.p(false);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                x93 x93Var = (x93) obj4;
                w93 w93Var = (w93) obj3;
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    y93 y93Var = (y93) x93Var.b.a();
                    int iD = w93Var.c;
                    Object obj5 = w93Var.a;
                    if ((iD >= y93Var.a() || !y93Var.b(iD).equals(obj5)) && (iD = y93Var.d(obj5)) != -1) {
                        w93Var.c = iD;
                    }
                    int i3 = iD;
                    if (i3 != -1) {
                        z92Var3.W(-1664741271);
                        ip2.d(y93Var, x93Var.a, i3, w93Var.a, z92Var3, 0);
                        z92Var3.p(false);
                    } else {
                        z92Var3.W(-1664505826);
                        z92Var3.p(false);
                    }
                    boolean zH = z92Var3.h(w93Var);
                    Object objK = z92Var3.K();
                    if (zH || objK == dx0.a) {
                        objK = new b6(w93Var, (byte) 12);
                        z92Var3.g0(objK);
                    }
                    rl3.f(obj5, (k82) objK, z92Var3);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((ba3) obj3).a(new ca3((x93) obj4, (f16) obj), ((tz0) obj2).a);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                mv0 mv0Var2 = (mv0) obj3;
                wb3 wb3Var = (wb3) obj4;
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    mv0Var2.f(wb3Var, z92Var4, 0);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                qu2.e((rb5) obj4, (mv0) obj3, (z92) obj, hw2.z(49));
                return nm6Var;
            case lo8.a /* 9 */:
                qz3 qz3Var = (qz3) obj4;
                lz3 lz3Var = (lz3) obj3;
                pl0 pl0Var = (pl0) obj;
                sc2 sc2Var = (sc2) obj2;
                i63 i63Var = qz3Var.E;
                if (i63Var.J()) {
                    qz3Var.Z = pl0Var;
                    qz3Var.Y = sc2Var;
                    ((sd) l63.a(i63Var)).getSnapshotObserver().a.d(qz3Var, qz3.f0, lz3Var);
                    qz3Var.c0 = false;
                } else {
                    qz3Var.c0 = true;
                }
                return nm6Var;
            case lo8.b /* 10 */:
                ((Integer) obj2).getClass();
                ds3.a((nj5) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 11:
                ((Integer) obj2).getClass();
                ds3.r((String) obj4, (mv0) obj3, (z92) obj, hw2.z(49));
                return nm6Var;
            case lo8.c /* 12 */:
                ((Integer) obj2).getClass();
                ip2.c((lq3) obj4, (mv0) obj3, (z92) obj, hw2.z(49));
                return nm6Var;
            default:
                y96 y96Var = (y96) obj4;
                d31 d31Var = (d31) obj3;
                k66 k66Var = (k66) obj;
                Context context = (Context) obj2;
                boolean zH2 = y96Var.h();
                an anVarK = y96Var.k();
                String str = anVarK != null ? anVarK.l : null;
                zb6 zb6Var2 = y96Var.w;
                if (zb6Var2 != null) {
                    long j = zb6Var2.a;
                    k34 k34Var = y96Var.b;
                    zb6Var = new zb6(fo2.d(k34Var.i((int) (j >> 32)), k34Var.i((int) (j & 4294967295L))));
                } else {
                    zb6Var = null;
                }
                ho4.a(k66Var, context, zH2, str, zb6Var, y96Var.j, new vq5(y96Var, d31Var, context, (byte) 4));
                return nm6Var;
        }
    }

    public /* synthetic */ k70(mv0 mv0Var, Object obj, byte b) {
        this.k = b;
        this.l = mv0Var;
        this.m = obj;
    }

    public /* synthetic */ k70(Object obj, Object obj2, byte b) {
        this.k = b;
        this.m = obj;
        this.l = obj2;
    }
}
