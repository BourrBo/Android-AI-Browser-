package com.aibrowser.runtime;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f8 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ f8(ku3 ku3Var, String str) {
        this.k = (byte) 18;
        this.m = ku3Var;
        this.l = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r14v65, types: [com.aibrowser.runtime.ku3] */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.lang.Object, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        x7 x7Var;
        String str;
        nm5 nm5Var;
        i63 i63Var;
        c15 c15Var;
        List listT0;
        ?? r11;
        ?? r8;
        long jA;
        String[] strArrNames;
        byte b = 0;
        ?? r7 = 0;
        sh2VarArr = null;
        sh2[] sh2VarArr = null;
        w14 w14Var = null;
        switch (this.k) {
            case 0:
                xg xgVar = (xg) this.l;
                List list = ((y8) ((ku3) this.m).getValue()).a;
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    x7 x7Var2 = (x7) objPrevious;
                    if (x7Var2.a == t9.m && !j06.o0(x7Var2.b)) {
                        r7 = objPrevious;
                        x7Var = (x7) r7;
                        if (x7Var != null && (str = x7Var.b) != null) {
                            xgVar.a(str);
                        }
                        return nm6.a;
                    }
                }
                x7Var = (x7) r7;
                if (x7Var != null) {
                    xgVar.a(str);
                }
                return nm6.a;
            case 1:
                return Boolean.valueOf(sd.f((sd) this.l, (KeyEvent) this.m));
            case 2:
                return Boolean.valueOf(sd.i((MotionEvent) this.m, (sd) this.l));
            case 3:
                ie5 ie5Var = (ie5) this.l;
                zd zdVar = (zd) this.m;
                vd5 vd5Var = ie5Var.o;
                vd5 vd5Var2 = ie5Var.p;
                Float f = ie5Var.m;
                Float f2 = ie5Var.n;
                float fFloatValue = (vd5Var == null || f == null) ? 0.0f : ((Number) vd5Var.a.a()).floatValue() - f.floatValue();
                float fFloatValue2 = (vd5Var2 == null || f2 == null) ? 0.0f : ((Number) vd5Var2.a.a()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iV = zdVar.v(ie5Var.k);
                    pm5 pm5Var = (pm5) zdVar.n().b(zdVar.u);
                    if (pm5Var != null) {
                        try {
                            l3 l3Var = zdVar.w;
                            if (l3Var != null) {
                                l3Var.a.setBoundsInScreen(zdVar.f(pm5Var));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    pm5 pm5Var2 = (pm5) zdVar.n().b(zdVar.v);
                    if (pm5Var2 != null) {
                        try {
                            l3 l3Var2 = zdVar.x;
                            if (l3Var2 != null) {
                                l3Var2.a.setBoundsInScreen(zdVar.f(pm5Var2));
                            }
                            break;
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    zdVar.n.invalidate();
                    pm5 pm5Var3 = (pm5) zdVar.n().b(iV);
                    if (pm5Var3 != null && (nm5Var = pm5Var3.a) != null && (i63Var = nm5Var.c) != null) {
                        if (vd5Var != null) {
                            zdVar.z.h(iV, vd5Var);
                        }
                        if (vd5Var2 != null) {
                            zdVar.A.h(iV, vd5Var2);
                        }
                        zdVar.r(i63Var);
                    }
                }
                if (vd5Var != null) {
                    ie5Var.m = (Float) vd5Var.a.a();
                }
                if (vd5Var2 != null) {
                    ie5Var.n = (Float) vd5Var2.a.a();
                }
                return nm6.a;
            case 4:
                ((m15) this.l).k = ((z72) this.m).a();
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((k82) this.l).A((xu) this.m);
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                up5 up5Var = (up5) this.l;
                ((ku3) this.m).setValue(null);
                up5Var.e();
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((ew0) this.l).c = (z72) this.m;
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ao4 ao4Var = (ao4) this.l;
                ((ku3) this.m).setValue(new ox5((ao4Var.d() ? 1 : 0) | (ao4Var.c() ? (byte) 2 : (byte) 0)));
                return nm6.a;
            case lo8.a /* 9 */:
                return Boolean.valueOf(((Boolean) ((uy5) this.m).getValue()).booleanValue() && ((hc3) ((hv6) this.l)).a());
            case lo8.b /* 10 */:
                qp2.U((d31) this.l, null, null, new j30((ff6) this.m, r7, b), 3);
                return Boolean.TRUE;
            case 11:
                z72 z72Var = (z72) this.l;
                qz3 qz3Var = (qz3) this.m;
                if (z72Var != null && (c15Var = (c15) z72Var.a()) != null) {
                    return c15Var;
                }
                if (!qz3Var.Y0().x) {
                    qz3Var = null;
                }
                if (qz3Var != null) {
                    return fo2.c(0L, fo2.D(qz3Var.m));
                }
                return null;
            case lo8.c /* 12 */:
                ((fx3) this.l).x.A(((da0) ((ea0) this.m)).a);
                return nm6.a;
            case 13:
                w72 w72Var = (w72) this.l;
                ku3 ku3Var = (ku3) this.m;
                uk ukVar = w72Var.a;
                if (qp2.o(ukVar.w, w72Var.b.a)) {
                    ukVar.c(false);
                }
                ku3Var.setValue(null);
                return nm6.a;
            case 14:
                q90 q90Var = (q90) this.l;
                ?? r14 = (ku3) this.m;
                String str2 = q90Var.a;
                String str3 = uc0.T(str2) ? str2 : null;
                if (str3 != null) {
                    r14.setValue(str3);
                }
                return nm6.a;
            case xb8.e /* 15 */:
                pa0 pa0Var = (pa0) this.l;
                k82 k82Var = (k82) this.m;
                r46 r46Var = pa0Var.e;
                v vVar = new v(pa0Var, k82Var, (byte) 27);
                String str4 = ((c46) r46Var.l.getValue()).a;
                if (str4 == null) {
                    str4 = ((m46) r46Var.o.k.getValue()).c;
                }
                vq5 vq5Var = new vq5(r46Var, str4, vVar, (byte) (1 == true ? 1 : 0));
                str4.getClass();
                qp2.U(b91.D(r46Var), null, null, new im1(r46Var, str4, vq5Var, (g11) null), 3);
                return nm6.a;
            case 16:
                Activity activity = (Activity) this.l;
                x90 x90Var = (x90) this.m;
                if (activity != null) {
                    View view = x90Var.b;
                    activity.setPictureInPictureParams(uc0.S(view));
                    activity.enterPictureInPictureMode(uc0.S(view));
                }
                return nm6.a;
            case 17:
                j15 j15Var = (j15) this.l;
                m8 m8Var = (m8) this.m;
                float f3 = j15Var.k;
                if (f3 > 96.0f) {
                    m8Var.A(-1);
                } else if (f3 < -96.0f) {
                    m8Var.A(1);
                }
                return nm6.a;
            case 18:
                ((k82) ((ku3) this.m).getValue()).A((String) this.l);
                return nm6.a;
            case 19:
                return qp2.V(new gh4((xx1) this.l, (gy2) this.m));
            case 20:
                rx0 rx0Var = (rx0) this.l;
                Object obj = this.m;
                z92 z92Var = rx0Var.k;
                bu5 bu5Var = z92Var.c;
                au5 au5VarC = bu5Var.c();
                int i = 0;
                while (true) {
                    try {
                        if (i < bu5Var.l) {
                            if (au5VarC.l(i)) {
                                Object objN = au5VarC.n(i);
                                if (objN != obj) {
                                    ea2 ea2Var = objN instanceof ea2 ? (ea2) objN : null;
                                    r8 = (ea2Var != null ? ea2Var.a : null) == obj;
                                }
                                if (r8 != false) {
                                    w14 w14Var2 = new w14(i, null);
                                    au5VarC.c();
                                    w14Var = w14Var2;
                                }
                            }
                            int[] iArr = au5VarC.b;
                            int i2 = i + 1;
                            int iD = (i2 < au5VarC.c ? iArr[(i2 * 5) + 4] : au5VarC.e) - du5.d(iArr, i);
                            int i3 = 0;
                            while (true) {
                                if (i3 >= iD) {
                                    i = i2;
                                } else {
                                    Object objH = au5VarC.h(i, i3);
                                    if (objH != obj) {
                                        ea2 ea2Var2 = objH instanceof ea2 ? (ea2) objH : null;
                                        r11 = (ea2Var2 != null ? ea2Var2.a : null) == obj;
                                    }
                                    if (r11 == true) {
                                        w14Var = new w14(i, Integer.valueOf(i3));
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        au5VarC.c();
                    } catch (Throwable th) {
                        au5VarC.c();
                        throw th;
                    }
                }
                if (w14Var != null) {
                    int i4 = w14Var.a;
                    Integer num = w14Var.b;
                    au5 au5VarC2 = bu5Var.c();
                    try {
                        ArrayList arrayListF = hd8.f(au5VarC2, i4, num);
                        au5VarC2.c();
                        listT0 = is0.T0(arrayListF, z92Var.D());
                    } catch (Throwable th2) {
                        au5VarC2.c();
                        throw th2;
                    }
                } else {
                    listT0 = lq1.k;
                }
                return new uw0(listT0, z92Var.C);
            case 21:
                return new vn2(pj6.q0(((n66) this.l).U((o53) ((z72) this.m).a())));
            case 22:
                ((u66) this.l).d.A((z66) this.m);
                return nm6.a;
            case 23:
                ((m15) this.l).k = t60.s((u32) this.m, sm4.a);
                return nm6.a;
            case 24:
                ((m15) this.l).k = ((w32) this.m).g1();
                return nm6.a;
            case 25:
                ((m15) this.l).k = t60.s((b42) this.m, sm4.a);
                return nm6.a;
            case 26:
                lh2 lh2Var = (lh2) this.l;
                lh2Var.k.a(lh2Var, (lo5) ((m15) this.m).k);
                return nm6.a;
            case 27:
                lh2 lh2Var2 = (lh2) this.l;
                sh2 sh2Var = (sh2) this.m;
                try {
                    lh2Var2.k.b(sh2Var);
                    break;
                } catch (IOException e) {
                    dc dcVar = jn4.a;
                    jn4.a.b("Http2Connection.Listener failure for " + lh2Var2.m, 4, e);
                    try {
                        sh2Var.c(ju1.PROTOCOL_ERROR, e);
                        break;
                    } catch (IOException unused3) {
                    }
                }
                return nm6.a;
            case 28:
                h2 h2Var = (h2) this.l;
                lo5 lo5Var = (lo5) this.m;
                m15 m15Var = new m15();
                lh2 lh2Var3 = (lh2) h2Var.l;
                synchronized (lh2Var3.H) {
                    synchronized (lh2Var3) {
                        try {
                            lo5 lo5Var2 = lh2Var3.C;
                            lo5 lo5Var3 = new lo5();
                            lo5Var2.getClass();
                            for (int i5 = 0; i5 < 10; i5++) {
                                if (((1 << i5) & lo5Var2.a) != 0) {
                                    lo5Var3.b(i5, lo5Var2.b[i5]);
                                }
                            }
                            for (int i6 = 0; i6 < 10; i6++) {
                                if (((1 << i6) & lo5Var.a) != 0) {
                                    lo5Var3.b(i6, lo5Var.b[i6]);
                                }
                            }
                            m15Var.k = lo5Var3;
                            jA = ((long) lo5Var3.a()) - ((long) lo5Var2.a());
                            if (jA != 0 && !lh2Var3.l.isEmpty()) {
                                sh2VarArr = (sh2[]) lh2Var3.l.values().toArray(new sh2[0]);
                            }
                            lo5 lo5Var4 = (lo5) m15Var.k;
                            lo5Var4.getClass();
                            lh2Var3.C = lo5Var4;
                            o56.b(lh2Var3.t, lh2Var3.m + " onSettings", new f8(lh2Var3, m15Var, (byte) 26));
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    try {
                        lh2Var3.H.a((lo5) m15Var.k);
                    } catch (IOException e2) {
                        ju1 ju1Var = ju1.PROTOCOL_ERROR;
                        lh2Var3.a(ju1Var, ju1Var, e2);
                    }
                    break;
                }
                if (sh2VarArr != null) {
                    for (sh2 sh2Var2 : sh2VarArr) {
                        synchronized (sh2Var2) {
                            sh2Var2.o += jA;
                            if (jA > 0) {
                                sh2Var2.notifyAll();
                            }
                            break;
                        }
                    }
                }
                return nm6.a;
            default:
                nn5 nn5Var = (nn5) this.l;
                nt2 nt2Var = (nt2) this.m;
                ?? linkedHashMap = new LinkedHashMap();
                b91.I(nt2Var, nn5Var);
                int iE = nn5Var.e();
                for (int i7 = 0; i7 < iE; i7++) {
                    List listG = nn5Var.g(i7);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listG) {
                        if (obj2 instanceof tu2) {
                            arrayList.add(obj2);
                        }
                    }
                    tu2 tu2Var = (tu2) is0.b1(arrayList);
                    if (tu2Var != null && (strArrNames = tu2Var.names()) != null) {
                        for (String str5 : strArrNames) {
                            String str6 = qp2.o(nn5Var.h(), sn5.b) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str5)) {
                                throw qm8.e("The suggested name '" + str5 + "' for " + str6 + ' ' + nn5Var.f(i7) + " is already one of the names for " + str6 + ' ' + nn5Var.f(((Number) il3.S(str5, linkedHashMap)).intValue()) + " in " + nn5Var);
                            }
                            linkedHashMap.put(str5, Integer.valueOf(i7));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? mq1.k : linkedHashMap;
        }
    }

    public /* synthetic */ f8(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
