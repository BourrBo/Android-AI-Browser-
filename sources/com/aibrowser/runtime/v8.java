package com.aibrowser.runtime;

import android.os.Build;
import android.view.SoundEffectConstants;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v8 implements o82 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ v8(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        xx0 xx0Var = i63.c0;
        iq3 iq3Var = iq3.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mb6.b(ao2.B(((zx6) obj3).b, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                }
                break;
            case 1:
                int i = ((x22) obj).a;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Integer numC = e32.c(i);
                if (numC != null) {
                    int iIntValue2 = numC.intValue();
                    ((sd) obj3).playSoundEffect(Build.VERSION.SDK_INT >= 31 ? ko.a.a(iIntValue2, zBooleanValue) : SoundEffectConstants.getContantForFocusDirection(iIntValue2));
                }
                break;
            case 2:
                z92 z92Var2 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    mv0 mv0Var = (mv0) obj3;
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                    int iB = y75.B(z92Var2);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, iq3Var);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, gt0VarA);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    tv0 tv0Var = wz7.q;
                    if (z92Var2.S || !qp2.o(z92Var2.K(), Integer.valueOf(iB))) {
                        ps4.s(iB, z92Var2, iB, tv0Var);
                    }
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    mv0Var.f(ht0.a, z92Var2, 6);
                    z92Var2.p(true);
                }
                break;
            case 3:
                z92 z92Var3 = (z92) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                oz5 oz5Var = (oz5) obj3;
                if (!z92Var3.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    String strS = ip2.s(R.string.m3c_dialog, z92Var3);
                    ue4 ue4Var = ya.a;
                    lq3 lq3VarK = qt5.k(iq3Var, 280.0f, 0.0f, 560.0f, 10);
                    boolean zF = z92Var3.f(strS);
                    Object objK = z92Var3.K();
                    if (zF || objK == wz7Var) {
                        objK = new h30(strS, (byte) 5);
                        z92Var3.g0(objK);
                    }
                    lq3 lq3VarY0 = lq3VarK.y0(jm5.a(iq3Var, false, (k82) objK));
                    am3 am3VarC = g70.c(lr0.l, true);
                    int iB2 = y75.B(z92Var3);
                    zl4 zl4VarL2 = z92Var3.l();
                    lq3 lq3VarD1 = he.d0(z92Var3, lq3VarY0);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(wz7.p, z92Var3, am3VarC);
                    qu2.M(wz7.o, z92Var3, zl4VarL2);
                    tv0 tv0Var2 = wz7.q;
                    if (z92Var3.S || !qp2.o(z92Var3.K(), Integer.valueOf(iB2))) {
                        ps4.s(iB2, z92Var3, iB2, tv0Var2);
                    }
                    qu2.M(wz7.n, z92Var3, lq3VarD1);
                    ((mv0) oz5Var.n).invoke(z92Var3, 0);
                    z92Var3.p(true);
                }
                break;
            case 4:
                z92 z92Var4 = (z92) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                if (!z92Var4.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    z92Var4.Q();
                } else {
                    nw nwVar = ds3.b;
                    w30 w30Var = lr0.v;
                    mv0 mv0Var2 = ((ks5) obj3).f;
                    la5 la5VarA = ka5.a(nwVar, w30Var, z92Var4, 54);
                    int iB3 = y75.B(z92Var4);
                    zl4 zl4VarL3 = z92Var4.l();
                    lq3 lq3VarD2 = he.d0(z92Var4, iq3Var);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(wz7.p, z92Var4, la5VarA);
                    qu2.M(wz7.o, z92Var4, zl4VarL3);
                    tv0 tv0Var3 = wz7.q;
                    if (z92Var4.S || !qp2.o(z92Var4.K(), Integer.valueOf(iB3))) {
                        ps4.s(iB3, z92Var4, iB3, tv0Var3);
                    }
                    qu2.M(wz7.n, z92Var4, lq3VarD2);
                    mv0Var2.f(ma5.a, z92Var4, 6);
                    z92Var4.p(true);
                }
                break;
            default:
                z92 z92Var5 = (z92) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                if (!z92Var5.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    z92Var5.Q();
                } else {
                    Object objK2 = z92Var5.K();
                    if (objK2 == wz7Var) {
                        objK2 = new hn2((byte) 25);
                        z92Var5.g0(objK2);
                    }
                    lq3 lq3VarA = jm5.a(iq3Var, false, (k82) objK2);
                    ku3 ku3Var = (ku3) obj3;
                    am3 am3VarC2 = g70.c(lr0.l, false);
                    int iB4 = y75.B(z92Var5);
                    zl4 zl4VarL4 = z92Var5.l();
                    lq3 lq3VarD3 = he.d0(z92Var5, lq3VarA);
                    xw0.c.getClass();
                    z92Var5.Z();
                    if (z92Var5.S) {
                        z92Var5.k(xx0Var);
                    } else {
                        z92Var5.j0();
                    }
                    qu2.M(wz7.p, z92Var5, am3VarC2);
                    qu2.M(wz7.o, z92Var5, zl4VarL4);
                    tv0 tv0Var4 = wz7.q;
                    if (z92Var5.S || !qp2.o(z92Var5.K(), Integer.valueOf(iB4))) {
                        ps4.s(iB4, z92Var5, iB4, tv0Var4);
                    }
                    qu2.M(wz7.n, z92Var5, lq3VarD3);
                    ((o82) ku3Var.getValue()).invoke(z92Var5, 0);
                    z92Var5.p(true);
                }
                break;
        }
        return nm6Var;
    }
}
