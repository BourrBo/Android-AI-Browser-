package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ow3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ ow3(nf2 nf2Var, l84 l84Var, z4 z4Var) {
        this.k = (byte) 2;
        this.l = nf2Var;
        this.m = z4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        Object a65Var;
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                pv3 pv3Var = (pv3) obj4;
                ql qlVar = (ql) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    bw3 bw3Var = pv3Var.l;
                    bw3Var.getClass();
                    ((jw0) bw3Var).p.F(qlVar, pv3Var, z92Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                y24.b((String) obj4, (lq3) obj3, (z92) obj, hw2.z(49));
                break;
            case 2:
                nf2 nf2Var = (nf2) obj4;
                try {
                    a65Var = ((z4) obj3).c((Intent) obj2, ((Integer) obj).intValue());
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                nf2Var.A(new b65(a65Var));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ir7.f((z72) obj4, (mj4) obj3, (z92) obj, hw2.z(1));
                break;
            case 4:
                ml4 ml4Var = (ml4) obj4;
                z72 z72Var = (z72) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else if (!ml4Var.f) {
                    z92Var2.W(2131599140);
                    ym7.a(z72Var, null, false, null, null, wl7.e, z92Var2, 1572864, 62);
                    z92Var2.p(false);
                } else {
                    z92Var2.W(2131499754);
                    ou4.a(ds3.W(iq3.k, 12.0f), 0L, 0.0f, 0L, 0, 0.0f, z92Var2, 6, 62);
                    z92Var2.p(false);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                qm7.a((gz4) obj4, (z72) obj3, (z92) obj, hw2.z(1));
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                bt7.l((kg5) obj4, (p6) obj3, (z92) obj, hw2.z(1));
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                bt7.j((c54) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                bt7.n((hh5) obj4, (k82) obj3, (z92) obj, hw2.z(9));
                break;
            case lo8.a /* 9 */:
                ((Integer) obj2).getClass();
                bt7.m((List) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case lo8.b /* 10 */:
                k82 k82Var = (k82) obj4;
                String str = (String) obj3;
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    boolean zF = z92Var3.f(k82Var) | z92Var3.f(str);
                    Object objK = z92Var3.K();
                    if (zF || objK == wz7Var) {
                        objK = new uh5(k82Var, str, (byte) 1);
                        z92Var3.g0(objK);
                    }
                    y75.l((z72) objK, null, false, null, null, null, am7.I, z92Var3, 805306368, 510);
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                bt7.F((ji5) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case lo8.c /* 12 */:
                ((Integer) obj2).getClass();
                bt7.z((yg5) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                bt7.r((ob5) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 14:
                k82 k82Var2 = (k82) obj4;
                ku3 ku3Var = (ku3) obj3;
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                } else {
                    boolean zF2 = z92Var4.f(k82Var2);
                    Object objK2 = z92Var4.K();
                    if (zF2 || objK2 == wz7Var) {
                        objK2 = new uo5(k82Var2, ku3Var, (byte) 1);
                        z92Var4.g0(objK2);
                    }
                    y75.a((z72) objK2, null, ((cd0) ku3Var.getValue()).b(), null, null, null, null, null, pj6.e, z92Var4, 805306368, 506);
                }
                break;
            case xb8.e /* 15 */:
                ((Integer) obj2).getClass();
                ds3.d((z72) obj4, (k82) obj3, (z92) obj, hw2.z(7));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ds3.n((mp5) obj4, (z72) obj3, (z92) obj, hw2.z(9));
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((sr8) obj4).a((Drawable) obj3, (z92) obj, hw2.z(49));
                break;
            case 18:
                ra6 ra6Var = (ra6) obj4;
                Context context = (Context) obj2;
                boolean zN = ra6Var.n();
                bg6 bg6Var = ra6Var.a;
                ho4.a((k66) obj, context, zN, bg6Var.d().m, new zb6(bg6Var.d().n), ra6Var.g, new vq5(ra6Var, (d31) obj3, context, (byte) 7));
                break;
            default:
                ((Integer) obj2).getClass();
                x88.a((z72) obj4, (wg6) obj3, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ow3(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    public /* synthetic */ ow3(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
