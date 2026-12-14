package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m8 extends j92 implements k82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(bh bhVar, byte b) {
        super(1, bhVar, bh.class, "paint", "paint(Landroidx/compose/ui/graphics/Canvas;)V", 0);
        this.r = b;
        switch (b) {
            case 4:
                super(1, bhVar, bh.class, "paint", "paint(Landroidx/compose/ui/graphics/Canvas;)V", 0);
                break;
            default:
                break;
        }
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Object value;
        byte b = this.r;
        byte b2 = 2;
        g11 g11Var = null;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((e9) obj2).h(str);
                return nm6Var;
            case 1:
                m9 m9Var = (m9) obj;
                m9Var.getClass();
                ((e9) obj2).f(m9Var);
                return nm6Var;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                ((e9) obj2).h(str2);
                return nm6Var;
            case 3:
                ((bh) obj2).d((pl0) obj);
                return nm6Var;
            case 4:
                ((bh) obj2).d((pl0) obj);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                long jLongValue = ((Number) obj).longValue();
                a60 a60Var = (a60) obj2;
                a60Var.getClass();
                qp2.U(b91.D(a60Var), null, null, new ef(a60Var, jLongValue, null, (byte) 3), 3);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j80 j80Var = (j80) obj2;
                if (!j80Var.p && j80Var.n != zBooleanValue) {
                    j80Var.n = zBooleanValue;
                    j80Var.d();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return Boolean.valueOf(((m35) obj2).d(charSequence));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                int iIntValue = ((Number) obj).intValue();
                r46 r46Var = (r46) obj2;
                m46 m46Var = (m46) r46Var.o.k.getValue();
                vc0 vc0Var = m46Var.a;
                Iterator it = vc0Var.a.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        String str3 = ((wc0) it.next()).a;
                        wc0 wc0Var = m46Var.b;
                        if (!qp2.o(str3, wc0Var != null ? wc0Var.a : null)) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    List list = vc0Var.a;
                    if (list.size() >= 2) {
                        int i2 = i + iIntValue;
                        int size = list.size();
                        int i3 = i2 % size;
                        r46Var.g((wc0) list.get(i3 + (size & (((i3 ^ size) & ((-i3) | i3)) >> 31))));
                    }
                }
                return nm6Var;
            case lo8.a /* 9 */:
                String str4 = (String) obj;
                str4.getClass();
                r46 r46Var2 = (r46) obj2;
                r46Var2.getClass();
                xy5 xy5Var = r46Var2.l;
                xy5Var.j(null, c46.a((c46) xy5Var.getValue(), str4, false, null, false, false, null, null, null, 254));
                return nm6Var;
            case lo8.b /* 10 */:
                wc0 wc0Var2 = (wc0) obj;
                wc0Var2.getClass();
                ((r46) obj2).g(wc0Var2);
                return nm6Var;
            case 11:
                wc0 wc0Var3 = (wc0) obj;
                wc0Var3.getClass();
                r46 r46Var3 = (r46) obj2;
                r46Var3.getClass();
                if (!wc0Var3.g) {
                    qp2.U(b91.D(r46Var3), null, null, new p46(r46Var3, wc0Var3, g11Var, b2), 3);
                }
                return nm6Var;
            case lo8.c /* 12 */:
                wc0 wc0Var4 = (wc0) obj;
                wc0Var4.getClass();
                r46 r46Var4 = (r46) obj2;
                r46Var4.getClass();
                if (!wc0Var4.g) {
                    qp2.U(b91.D(r46Var4), null, null, new q7(r46Var4, ((m46) r46Var4.o.k.getValue()).a.b.size() + 1, wc0Var4, (g11) null), 3);
                }
                return nm6Var;
            case 13:
                String str5 = (String) obj;
                str5.getClass();
                return (xe0) ((Map) obj2).get(str5);
            case 14:
                String str6 = (String) obj;
                str6.getClass();
                return ((mf1) obj2).l(str6);
            case xb8.e /* 15 */:
                x43 x43Var = (x43) obj;
                x43Var.getClass();
                return new fg1((hg1) obj2, x43Var);
            case 16:
                long jLongValue2 = ((Number) obj).longValue();
                tk1 tk1Var = (tk1) obj2;
                tk1Var.getClass();
                qp2.U(b91.D(tk1Var), null, null, new ef(tk1Var, jLongValue2, null, (byte) 4), 3);
                return nm6Var;
            case 17:
                long jLongValue3 = ((Number) obj).longValue();
                cf2 cf2Var = (cf2) obj2;
                cf2Var.getClass();
                qp2.U(b91.D(cf2Var), null, null, new ef(cf2Var, jLongValue3, null, (byte) 5), 3);
                return nm6Var;
            case 18:
                ((ft2) obj2).n((Throwable) obj);
                return nm6Var;
            case 19:
                cv3 cv3Var = (cv3) obj;
                cv3Var.getClass();
                return ((q83) obj2).N(cv3Var);
            case 20:
                cv3 cv3Var2 = (cv3) obj;
                cv3Var2.getClass();
                return ((q83) obj2).O(cv3Var2);
            case 21:
                return ((tv) obj2).h((g11) obj);
            case 22:
                jv3 jv3Var = (jv3) obj2;
                hn6 hn6Var = jv3Var.a;
                int iIntValue2 = ((Number) hn6Var.a.a(obj)).intValue();
                String str7 = (String) is0.G0(iIntValue2 - (hn6Var.b ? 1 : 0), jv3Var.b);
                return str7 == null ? ps4.n(ps4.p("The value ", iIntValue2, " of "), hn6Var.d, " does not have a corresponding string representation") : str7;
            case 23:
                String str8 = (String) obj;
                str8.getClass();
                z24 z24Var = (z24) obj2;
                z24Var.getClass();
                qp2.U(b91.D(z24Var), null, null, new r12(z24Var, str8, g11Var, (byte) 6), 3);
                return nm6Var;
            case 24:
                return ((pu4) obj2).k.get(obj);
            case 25:
                return Boolean.valueOf(((bs4) obj2).test(obj));
            case 26:
                ((di6) obj2).getClass();
                return Boolean.TRUE;
            case 27:
                long jLongValue4 = ((Number) obj).longValue();
                mj4 mj4Var = (mj4) obj2;
                if (((Boolean) mj4Var.d.getValue()).booleanValue()) {
                    qp2.U(b91.D(mj4Var), null, null, new ef(mj4Var, jLongValue4, null, (byte) 6), 3);
                }
                return nm6Var;
            case 28:
                String str9 = (String) obj;
                str9.getClass();
                pl4 pl4Var = (pl4) obj2;
                pl4Var.getClass();
                xy5 xy5Var2 = pl4Var.e;
                do {
                    value = xy5Var2.getValue();
                } while (!xy5Var2.h(value, ml4.a((ml4) value, 0, null, j06.J0(200, str9), false, null, false, false, null, 1007)));
                return nm6Var;
            default:
                return (Integer) ((pu4) obj2).a(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m8(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(tv tvVar) {
        super(1, tvVar, tv.class, "quickUnlockAwait", "quickUnlockAwait(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.r = (byte) 21;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(Object obj) {
        super(1, obj, ft2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        this.r = (byte) 18;
    }
}
