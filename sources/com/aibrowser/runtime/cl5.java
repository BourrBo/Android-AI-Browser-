package com.aibrowser.runtime;

import android.content.ClipDescription;
import android.graphics.drawable.Drawable;
import android.view.autofill.AutofillValue;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cl5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ cl5(cl5 cl5Var, fi5 fi5Var) {
        this.k = (byte) 6;
        this.l = cl5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        boolean z = true;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                ap4 ap4Var = (ap4) obj;
                if (((sr3) obj2).a(ap4Var.c)) {
                    ap4Var.a();
                }
                return nm6Var;
            case 1:
                zp5 zp5Var = (zp5) obj2;
                p65 p65Var = (p65) obj;
                p65Var.i(p65Var.D.a() * 3.0f);
                p65Var.k(zp5Var.k);
                p65Var.e(zp5Var.l);
                p65Var.d(zp5Var.m);
                p65Var.l(zp5Var.n);
                return nm6Var;
            case 2:
                vr5 vr5Var = (vr5) obj2;
                p65 p65Var2 = (p65) obj;
                p65Var2.f(vr5Var.y);
                p65Var2.g(vr5Var.z);
                p65Var2.c(vr5Var.A);
                float f = vr5Var.B;
                if (p65Var2.o != f) {
                    p65Var2.k |= 8;
                    p65Var2.o = f;
                }
                float f2 = vr5Var.C;
                if (p65Var2.p != f2) {
                    p65Var2.k |= 16;
                    p65Var2.p = f2;
                }
                p65Var2.i(vr5Var.D);
                float f3 = vr5Var.E;
                if (p65Var2.t != f3) {
                    p65Var2.k |= 256;
                    p65Var2.t = f3;
                }
                float f4 = vr5Var.F;
                if (p65Var2.u != f4) {
                    p65Var2.k |= 512;
                    p65Var2.u = f4;
                }
                float f5 = vr5Var.G;
                if (p65Var2.v != f5) {
                    p65Var2.k |= 1024;
                    p65Var2.v = f5;
                }
                float f6 = vr5Var.H;
                if (p65Var2.w != f6) {
                    p65Var2.k |= 2048;
                    p65Var2.w = f6;
                }
                p65Var2.p(vr5Var.I);
                p65Var2.k(vr5Var.J);
                p65Var2.e(vr5Var.K);
                p65Var2.d(vr5Var.L);
                p65Var2.l(vr5Var.M);
                int i = vr5Var.N;
                if (p65Var2.A != i) {
                    p65Var2.k |= 32768;
                    p65Var2.A = i;
                }
                int i2 = vr5Var.O;
                if (p65Var2.G != i2) {
                    p65Var2.k |= 524288;
                    p65Var2.G = i2;
                }
                g50 g50Var = vr5Var.P;
                if (!qp2.o(p65Var2.F, g50Var)) {
                    p65Var2.k |= 262144;
                    p65Var2.F = g50Var;
                }
                k53 k53Var = vr5Var.Q;
                if (!qp2.o(p65Var2.C, k53Var)) {
                    p65Var2.k |= 1048576;
                    p65Var2.C = k53Var;
                }
                return nm6Var;
            case 3:
                return Boolean.valueOf(qp2.o(((ex1) obj).a, (xu5) obj2));
            case 4:
                Drawable drawable = (Drawable) obj2;
                zm1 zm1Var = (zm1) obj;
                pl0 pl0VarV = zm1Var.r0().v();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (zm1Var.h() >> 32)), (int) Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)));
                drawable.draw(vc.a(pl0VarV));
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((k82) obj).A((k66) obj2);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                cl5 cl5Var = (cl5) obj2;
                dh6 dh6Var = (dh6) obj;
                if (dh6Var instanceof z5) {
                    cl5Var.A(((z5) dh6Var).y);
                    return Boolean.TRUE;
                }
                lw.r("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                r76 r76Var = (r76) obj2;
                o53 o53Var = (o53) obj;
                c15 c15Var = (c15) r76Var.E.y.getValue();
                if (c15Var == null) {
                    c15Var = c15.e;
                }
                o53 o53VarE = r76Var.C.e();
                if (o53VarE != null) {
                    return rl3.a0(c15Var, o53VarE, o53Var);
                }
                ul2.d("Required value was null.");
                bv1.t();
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ClipDescription clipDescription = ((al1) obj).a.getClipDescription();
                Iterable<jm3> iterable = (Iterable) ((w76) obj2).a();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z = false;
                } else {
                    for (jm3 jm3Var : iterable) {
                        if (qp2.o(jm3Var, jm3.c) || (clipDescription != null && clipDescription.hasMimeType(jm3Var.a))) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case lo8.a /* 9 */:
                um5 um5Var = (um5) obj2;
                AutofillValue autofillValue = ((pf) obj).a;
                Boolean boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    sm5.q(um5Var, boolValueOf.booleanValue() ? ke6.k : ke6.l);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                ai6 ai6Var = (ai6) obj2;
                hq0 hq0Var = (hq0) obj;
                hq0Var.getClass();
                hq0Var.a("first", ai6Var.a.d());
                hq0Var.a("second", ai6Var.b.d());
                hq0Var.a("third", ai6Var.c.d());
                return nm6Var;
        }
    }

    public /* synthetic */ cl5(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
