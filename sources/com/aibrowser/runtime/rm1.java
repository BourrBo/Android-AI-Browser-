package com.aibrowser.runtime;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.inputmethod.InputConnection;
import android.widget.Toast;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ rm1(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x032a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0331  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        String strConcat;
        int length;
        int i;
        String str;
        u73 u73Var;
        byte b = this.k;
        int i2 = -1;
        float f = 0.0f;
        u73 u73Var2 = null;
        Object[] objArr = 0;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                cb2 cb2Var = (cb2) obj;
                return Boolean.valueOf(cb2Var instanceof qm1 ? ((Boolean) ((dm1) obj2).A(cb2Var)).booleanValue() : true);
            case 1:
                vo1 vo1Var = (vo1) obj;
                String str2 = ((vo1) obj2) == vo1Var ? " > " : "   ";
                if (!(vo1Var instanceof pt0)) {
                    if (vo1Var instanceof fo5) {
                        fo5 fo5Var = (fo5) vo1Var;
                        length = fo5Var.a.l.length();
                        i = fo5Var.b;
                        str = "SetComposingTextCommand(text.length=";
                    } else if (vo1Var instanceof eo5) {
                        strConcat = ((eo5) vo1Var).toString();
                    } else if (vo1Var instanceof rc1) {
                        strConcat = ((rc1) vo1Var).toString();
                    } else if (vo1Var instanceof sc1) {
                        strConcat = ((sc1) vo1Var).toString();
                    } else if (vo1Var instanceof io5) {
                        strConcat = ((io5) vo1Var).toString();
                    } else if (vo1Var instanceof lz1) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (vo1Var instanceof qc1) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strC = f35.a.b(vo1Var.getClass()).C();
                        if (strC == null) {
                            strC = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strC);
                    }
                    return str2.concat(strConcat);
                }
                pt0 pt0Var = (pt0) vo1Var;
                length = pt0Var.a.l.length();
                i = pt0Var.b;
                str = "CommitTextCommand(text.length=";
                strConcat = ps4.j(str, length, ", newCursorPosition=", i, ")");
                return str2.concat(strConcat);
            case 2:
                ed2 ed2Var = (ed2) obj2;
                gp6 gp6Var = (gp6) obj;
                ed2Var.g(gp6Var);
                k82 k82Var = ed2Var.i;
                if (k82Var != null) {
                    k82Var.A(gp6Var);
                }
                return nm6Var;
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                Toast.makeText((Context) obj2, str3, 1).show();
                return nm6Var;
            case 4:
                ((u03) obj).getClass();
                ((hf2) obj2).b.a();
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                hm2 hm2Var = (hm2) obj2;
                g14 g14Var = (g14) obj;
                InputConnection inputConnection = g14Var.b;
                if (inputConnection != null) {
                    inputConnection.closeConnection();
                    g14Var.b = null;
                }
                nu3 nu3Var = hm2Var.d;
                Object[] objArr2 = nu3Var.k;
                int i3 = nu3Var.m;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (qp2.o((xt6) objArr2[i4], g14Var)) {
                        i2 = i4;
                        if (i2 >= 0) {
                            nu3Var.k(i2);
                        }
                        if (nu3Var.m == 0) {
                            hm2Var.b.a();
                        }
                        return nm6Var;
                    }
                }
                if (i2 >= 0) {
                    nu3Var.k(i2);
                }
                if (nu3Var.m == 0) {
                    hm2Var.b.a();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf(((z73) obj2).c(((Integer) obj).intValue()));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                d83 d83Var = (d83) obj2;
                float f2 = -((Float) obj).floatValue();
                if ((f2 >= 0.0f || d83Var.c()) && (f2 <= 0.0f || d83Var.b())) {
                    if (Math.abs(d83Var.g) > 0.5f) {
                        ul2.c("entered drag with non-zero pending scroll");
                    }
                    float f3 = d83Var.g + f2;
                    d83Var.g = f3;
                    if (Math.abs(f3) > 0.5f) {
                        float f4 = d83Var.g;
                        int iU = rl3.U(f4);
                        u73 u73VarH = ((u73) d83Var.e.getValue()).h(iU, !d83Var.b);
                        if (u73VarH == null || (u73Var = d83Var.c) == null) {
                            u73Var2 = u73VarH;
                        } else {
                            u73 u73VarH2 = u73Var.h(iU, true);
                            if (u73VarH2 != null) {
                                d83Var.c = u73VarH2;
                                u73Var2 = u73VarH;
                            }
                        }
                        if (u73Var2 != null) {
                            d83Var.f(u73Var2, d83Var.b, true);
                            d83Var.r.setValue(nm6Var);
                            d83Var.h(f4 - d83Var.g, u73Var2);
                        } else {
                            i63 i63Var = d83Var.j;
                            if (i63Var != null) {
                                i63Var.k();
                            }
                            d83Var.h(f4 - d83Var.g, d83Var.g());
                        }
                    }
                    if (Math.abs(d83Var.g) > 0.5f) {
                        f2 -= d83Var.g;
                        d83Var.g = 0.0f;
                    }
                    f = f2;
                }
                return Float.valueOf(-f);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                db3 db3Var = (db3) obj2;
                return db3Var.w(db3Var.d, ((Integer) obj).intValue());
            case lo8.a /* 9 */:
                p65 p65Var = (p65) obj;
                p65Var.getClass();
                p65Var.c(((lv) obj2).a() ? 1.0f : 0.0f);
                return nm6Var;
            case lo8.b /* 10 */:
                return ((ml3) obj2).b(((Integer) obj).intValue());
            case 11:
                p65 p65Var2 = (p65) obj;
                float fFloatValue = ((Number) ((al) obj2).d()).floatValue();
                float fD = aq3.d(p65Var2, fFloatValue);
                float fE = aq3.e(p65Var2, fFloatValue);
                p65Var2.g(fE != 0.0f ? fD / fE : 1.0f);
                p65Var2.p(aq3.a);
                return nm6Var;
            case lo8.c /* 12 */:
                qp3 qp3Var = (qp3) obj2;
                qp3Var.show();
                return new ze(qp3Var, (byte) 8);
            case 13:
                ((bv3) obj2).b(null);
                return nm6Var;
            case 14:
                String str4 = (String) obj;
                str4.getClass();
                return Boolean.valueOf(!((Bundle) obj2).containsKey(str4));
            case xb8.e /* 15 */:
                bw3 bw3Var = (bw3) obj;
                bw3Var.getClass();
                Map mapB = bw3Var.b();
                LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(mapB.size()));
                for (Map.Entry entry : mapB.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((nv3) entry.getValue()).a);
                }
                return fo2.q(obj2, linkedHashMap);
            case 16:
                px3 px3Var = (px3) obj2;
                pv3 pv3Var = (pv3) obj;
                pv3Var.getClass();
                bw3 bw3Var2 = pv3Var.l;
                if (bw3Var2 == null) {
                    bw3Var2 = null;
                }
                if (bw3Var2 == null) {
                    return null;
                }
                pv3Var.b();
                bw3 bw3VarC = px3Var.c(bw3Var2);
                if (bw3VarC == null) {
                    return null;
                }
                return bw3VarC.equals(bw3Var2) ? pv3Var : px3Var.b().b(bw3VarC, bw3VarC.a(pv3Var.b()));
            case 17:
                j24 j24Var = (j24) obj2;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    xy5 xy5Var = j24Var.d;
                    if (!((i24) xy5Var.getValue()).c) {
                        xy5Var.j(null, new i24(uri, 26));
                        qp2.U(b91.D(j24Var), null, null, new y(j24Var, uri, objArr == true ? 1 : 0, (byte) 20), 3);
                    }
                }
                return nm6Var;
            case 18:
                ((ej1) obj).getClass();
                return new ze((xg) obj2, (byte) 10);
            case 19:
                for (t64 t64Var : ((u64) obj2).c) {
                    t64Var.a.o(obj, t64Var.b);
                }
                return nm6Var;
            case 20:
                return obj == ((ut3) obj2) ? "(this)" : String.valueOf(obj);
            case 21:
                o62 o62Var = (o62) obj2;
                k40 k40Var = (k40) obj;
                k40Var.getClass();
                return new sj3(o62Var, o62Var.getMainExecutor(), k40Var);
            case 22:
                nn5 nn5Var = (nn5) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return nn5Var.f(iIntValue) + ": " + nn5Var.i(iIntValue).a();
            case 23:
                ((yj) ((hp4) obj2).a()).A((MotionEvent) obj);
                return nm6Var;
            case 24:
                hq0 hq0Var = (hq0) obj;
                hq0Var.getClass();
                hq0Var.a("type", e06.b);
                hq0Var.a("value", hq2.l("kotlinx.serialization.Polymorphic<" + ((np4) obj2).a.C() + '>', rn5.b, new nn5[0]));
                hq0Var.b = lq1.k;
                return nm6Var;
            case 25:
                ((a15) obj2).a((vo1) obj);
                return nm6Var;
            case 26:
                o72 o72Var = (o72) obj;
                o72Var.getClass();
                ((xl3) obj2).h = o72Var;
                return nm6Var;
            case 27:
                return obj == ((eu3) obj2) ? "(this)" : String.valueOf(obj);
            case 28:
                le5 le5Var = (le5) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                ei4 ei4Var = le5Var.a;
                float fG = ei4Var.g() + fFloatValue2 + le5Var.g;
                float fN = et2.n(fG, 0.0f, le5Var.f.g());
                i4 = fG == fN ? 1 : 0;
                float fG2 = fN - ei4Var.g();
                int iRound = Math.round(fG2);
                ei4Var.h(ei4Var.g() + iRound);
                le5Var.g = fG2 - iRound;
                if (i4 == 0) {
                    fFloatValue2 = fG2;
                }
                return Float.valueOf(fFloatValue2);
            default:
                hj5 hj5Var = (hj5) obj2;
                if (!((s32) obj).b()) {
                    hj5Var.b.K(-1);
                }
                return nm6Var;
        }
    }

    public /* synthetic */ rm1(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
    }
}
