package com.aibrowser.runtime;

import android.os.Looper;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i50 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ i50(x86 x86Var, mg6 mg6Var, ku3 ku3Var) {
        this.k = (byte) 13;
        this.l = mg6Var;
        this.m = ku3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean z;
        byte b = 5;
        byte b2 = 6;
        byte b3 = 3;
        byte b4 = 4;
        byte b5 = 1;
        switch (this.k) {
            case 0:
                tm4.l((tm4) obj, (um4) this.l, ((j50) this.m).y);
                return nm6.a;
            case 1:
                gh ghVar = (gh) this.l;
                ed0 ed0Var = (ed0) this.m;
                k63 k63Var = (k63) obj;
                k63Var.b();
                zm1.B(k63Var, ghVar, ed0Var, 0.0f, null, 60);
                return nm6.a;
            case 2:
                uc3 uc3Var = (uc3) this.l;
                ed0 ed0Var2 = (ed0) this.m;
                k63 k63Var2 = (k63) obj;
                k63Var2.b();
                if (((Boolean) uc3Var.s.getValue()).booleanValue() || ((Boolean) uc3Var.t.getValue()).booleanValue()) {
                    zm1.u0(k63Var2, ed0Var2, 0L, 0L, 0.0f, null, 126);
                }
                return nm6.a;
            case 3:
                ((od2) this.l).m.removeCallbacks((ou0) this.m);
                return nm6.a;
            case 4:
                gl2 gl2Var = (gl2) this.l;
                el2 el2Var = (el2) this.m;
                gl2Var.a.b(el2Var);
                gl2Var.b.setValue(Boolean.TRUE);
                return new il2(gl2Var, el2Var, (byte) 0);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                wb3 wb3Var = (wb3) this.l;
                Object obj2 = this.m;
                wb3Var.m.i(obj2);
                return new il2(wb3Var, obj2, b5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new wb3((ub5) this.l, (Map) obj, (rb5) this.m);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                re4 re4Var = (re4) this.m;
                um4 um4Var = (um4) this.l;
                tm4 tm4Var = (tm4) obj;
                boolean z2 = re4Var.C;
                float f = re4Var.y;
                if (z2) {
                    tm4.i(tm4Var, um4Var, tm4Var.B0(f), tm4Var.B0(re4Var.z));
                } else {
                    tm4.f(tm4Var, um4Var, tm4Var.B0(f), tm4Var.B0(re4Var.z));
                }
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                tx0 tx0Var = (tx0) this.l;
                eu3 eu3Var = (eu3) this.m;
                tx0Var.z(obj);
                if (eu3Var != null) {
                    eu3Var.a(obj);
                }
                return nm6.a;
            case lo8.a /* 9 */:
                x72 x72Var = (x72) this.l;
                z72 z72Var = (z72) this.m;
                synchronized (x72Var.c) {
                    z = x72Var.f;
                }
                return z ? new sh((byte) 3) : new dj(new o45(x72Var, z72Var), (byte) 6);
            case lo8.b /* 10 */:
                ((pu3) this.l).a.setValue(new ov1((jv6) this.m, (jv6) obj));
                return nm6.a;
            case 11:
                mo5 mo5Var = (mo5) this.l;
                ku3 ku3Var = (ku3) this.m;
                cd0 cd0Var = (cd0) obj;
                cd0Var.getClass();
                ku3Var.setValue(Boolean.FALSE);
                mo5Var.b.A(cd0Var);
                return nm6.a;
            case lo8.c /* 12 */:
                tm4.l((tm4) obj, (um4) this.l, ((vr5) this.m).R);
                return nm6.a;
            case 13:
                uy5 uy5Var = (uy5) this.l;
                ku3 ku3Var2 = (ku3) this.m;
                kt5 kt5Var = (kt5) obj;
                float fFloatValue = ((Number) uy5Var.getValue()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (kt5Var.a >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kt5Var.a & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((kt5) ku3Var2.getValue()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((kt5) ku3Var2.getValue()).a & 4294967295L)) != fIntBitsToFloat2) {
                    ku3Var2.setValue(new kt5((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                }
                return nm6.a;
            case 14:
                xi0 xi0Var = (xi0) obj;
                return xi0Var.b(new b6(new i50(((bq5) this.l).a(xi0Var.k.h(), xi0Var.k.getLayoutDirection(), xi0Var), (e86) this.m, (byte) 15), (byte) 5));
            case xb8.e /* 15 */:
                hw2.f((zm1) obj, (qu2) this.l, ((ps0) ((e86) this.m).k.get()).a);
                return nm6.a;
            case 16:
                return new il2((ku3) this.l, (gt3) this.m, (byte) 2);
            case 17:
                qp2.U((d31) this.l, null, g31.n, new tw3((pg6) this.m, null), 1);
                return new sh((byte) 4);
            case 18:
                g83 g83Var = (g83) this.l;
                ((wj5) g83Var).E(new ew5(new i50(Thread.currentThread(), (d31) this.m, (byte) 21)));
                return new dj(g83Var, (byte) 7);
            case 19:
                pg6 pg6Var = (pg6) this.l;
                rg6 rg6Var = (rg6) this.m;
                pg6Var.k.add(rg6Var);
                return new il2(pg6Var, rg6Var, b3);
            case 20:
                return new il2((pg6) this.l, (ig6) this.m, b4);
            case 21:
                Object obj3 = this.l;
                d31 d31Var = (d31) this.m;
                z72 z72Var2 = (z72) obj;
                if (obj3 == Thread.currentThread()) {
                    z72Var2.a();
                } else {
                    qp2.U(d31Var, null, null, new sk((byte) 9, null, z72Var2), 3);
                }
                return nm6.a;
            case 22:
                pg6 pg6Var2 = (pg6) this.l;
                mg6 mg6Var = (mg6) this.m;
                pg6Var2.j.add(mg6Var);
                return new il2(pg6Var2, mg6Var, b);
            case 23:
                qw6 qw6Var = (qw6) this.l;
                View view = (View) this.m;
                qw6Var.a(view);
                return new il2(qw6Var, view, b2);
            default:
                fy6 fy6Var = (fy6) this.l;
                mv0 mv0Var = (mv0) this.m;
                bx0 bx0Var = (bx0) obj;
                if (!fy6Var.m) {
                    od3 od3VarD = bx0Var.d();
                    View view2 = bx0Var.a;
                    rd3 rd3VarM = od3VarD.m();
                    fy6Var.o = mv0Var;
                    if (fy6Var.n == null) {
                        if (qp2.o(Looper.myLooper(), view2.getHandler().getLooper())) {
                            fy6Var.n = rd3VarM;
                            rd3VarM.a(fy6Var);
                        } else {
                            view2.post(new ke(fy6Var, rd3VarM, (byte) 8));
                        }
                    } else if (rd3VarM.i.compareTo(cd3.m) >= 0) {
                        fy6Var.l.A(new mv0(-1723985096, true, new fp5(fy6Var, bx0Var, mv0Var, (byte) 4)));
                    }
                }
                return nm6.a;
        }
    }

    public /* synthetic */ i50(re4 re4Var, um4 um4Var) {
        this.k = (byte) 7;
        this.m = re4Var;
        this.l = um4Var;
    }

    public /* synthetic */ i50(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
