package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lf4 extends j92 implements z72 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf4(up5 up5Var) {
        super(0, up5Var, up5.class, "updatePrivacyFilters", "updatePrivacyFilters()V", 0);
        this.r = (byte) 19;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0319  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        Object value;
        Object value2;
        Object value3;
        int i;
        Type typeA;
        Object value4;
        Object value5;
        byte b = this.r;
        nm6 nm6Var = nm6.a;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((mf4) obj).c.l0(new gf4(false, hf4.e));
                return nm6Var;
            case 1:
                mj4 mj4Var = (mj4) obj;
                xy5 xy5Var = mj4Var.d;
                Boolean bool = Boolean.TRUE;
                xy5Var.getClass();
                xy5Var.j(null, bool);
                mj4Var.e.i(null);
                return nm6Var;
            case 2:
                pl4 pl4Var = (pl4) obj;
                xy5 xy5Var2 = pl4Var.e;
                wk4 wk4Var = pl4Var.g;
                if (wk4Var != null) {
                    String string = j06.K0(((ml4) xy5Var2.getValue()).e).toString();
                    vx5 vx5Var = pl4Var.i;
                    if (vx5Var != null) {
                        vx5Var.a(null);
                    }
                    int length = string.length();
                    lq1 lq1Var = lq1.k;
                    if (length < 2) {
                        do {
                            value2 = xy5Var2.getValue();
                        } while (!xy5Var2.h(value2, ml4.a((ml4) value2, 0, null, null, false, lq1Var, false, false, null, 927)));
                    } else {
                        do {
                            value = xy5Var2.getValue();
                        } while (!xy5Var2.h(value, ml4.a((ml4) value, 0, null, null, true, lq1Var, false, false, null, 927)));
                        pl4Var.i = qp2.U(b91.D(pl4Var), null, null, new j7(wk4Var, string, pl4Var, (g11) null), 3);
                    }
                }
                return nm6Var;
            case 3:
                pl4 pl4Var2 = (pl4) obj;
                xy5 xy5Var3 = pl4Var2.e;
                wk4 wk4Var2 = pl4Var2.g;
                if (wk4Var2 != null && !((ml4) xy5Var3.getValue()).h) {
                    do {
                        value3 = xy5Var3.getValue();
                    } while (!xy5Var3.h(value3, ml4.a((ml4) value3, 0, null, null, false, null, true, false, null, 639)));
                    qp2.U(b91.D(pl4Var2), null, null, new y(wk4Var2, pl4Var2, null, (byte) 25), 3);
                }
                return nm6Var;
            case 4:
                s25 s25Var = (s25) obj;
                s25Var.getClass();
                List<rz2> listG = s25Var.g();
                int size = (s25Var.i() ? 1 : 0) + listG.size();
                if (listG.isEmpty()) {
                    i = 0;
                } else {
                    i = 0;
                    for (rz2 rz2Var : listG) {
                        if (rz2Var.h() == qz2.n || rz2Var.h() == qz2.l) {
                            i++;
                            if (i < 0) {
                                qp2.k0();
                                throw null;
                            }
                        }
                    }
                }
                int i2 = (i + 31) / 32;
                Object[] objArr = new Object[size + i2 + 1];
                for (rz2 rz2Var2 : listG) {
                    if (rz2Var2.R() && !uo6.i(rz2Var2.getType())) {
                        int index = rz2Var2.getIndex();
                        a03 type = rz2Var2.getType();
                        type.getClass();
                        if (type instanceof v0) {
                            a35 a35Var = ((v0) type).k;
                            typeA = a35Var != null ? (Type) a35Var.a() : null;
                            if (typeA == null) {
                                typeA = yk6.a(type, false);
                            }
                        } else {
                            typeA = yk6.a(type, false);
                        }
                        objArr[index] = uo6.f(typeA);
                    } else if (rz2Var2.E()) {
                        objArr[rz2Var2.getIndex()] = t25.b(rz2Var2.getType());
                    }
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    objArr[size + i3] = 0;
                }
                return objArr;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                r50 r50Var = (r50) obj;
                r50Var.getClass();
                return new q50(new s85("SELECT * FROM bookmarks ORDER BY updatedAt DESC", new ov3((byte) 27)), r50Var, r50Var.a, new String[]{"bookmarks"}, (byte) 0);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                fk1 fk1Var = (fk1) obj;
                fk1Var.getClass();
                return new q50(new s85("SELECT * FROM downloads ORDER BY createdAt DESC", new ov3((byte) 27)), fk1Var, fk1Var.a, new String[]{"downloads"}, (byte) 1);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                xe2 xe2Var = (xe2) obj;
                xe2Var.getClass();
                return new q50(new s85("SELECT * FROM history ORDER BY lastVisitedAt DESC", new ov3((byte) 27)), xe2Var, xe2Var.a, new String[]{"history"}, (byte) 2);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                bj5 bj5Var = (bj5) obj;
                xy5 xy5Var4 = bj5Var.t;
                xy5 xy5Var5 = bj5Var.u;
                lv3 lv3Var = (lv3) bj5Var.l.getValue();
                if (lv3Var != null) {
                    String string2 = j06.K0((String) xy5Var4.getValue()).toString();
                    if (j06.o0(string2)) {
                        Boolean bool2 = Boolean.FALSE;
                        xy5Var5.getClass();
                        xy5Var5.j(null, bool2);
                        bj5Var.e(lv3.a(lv3Var, null, null, null, null, null, null, null, null, 191));
                    } else {
                        String strA = jg5.a(string2);
                        if (strA == null) {
                            Boolean bool3 = Boolean.TRUE;
                            xy5Var5.getClass();
                            xy5Var5.j(null, bool3);
                        } else {
                            xy5Var4.j(null, strA);
                            Boolean bool4 = Boolean.FALSE;
                            xy5Var5.getClass();
                            xy5Var5.j(null, bool4);
                            bj5Var.e(lv3.a(lv3Var, null, null, null, null, null, null, strA, null, 191));
                        }
                    }
                }
                return nm6Var;
            case lo8.a /* 9 */:
                bj5 bj5Var2 = (bj5) obj;
                xy5 xy5Var6 = bj5Var2.t;
                xy5Var6.getClass();
                xy5Var6.j(null, "");
                xy5 xy5Var7 = bj5Var2.u;
                Boolean bool5 = Boolean.FALSE;
                xy5Var7.getClass();
                xy5Var7.j(null, bool5);
                lv3 lv3Var2 = (lv3) bj5Var2.l.getValue();
                if (lv3Var2 != null) {
                    bj5Var2.e(lv3.a(lv3Var2, null, null, null, null, null, null, null, null, 191));
                }
                return nm6Var;
            case lo8.b /* 10 */:
                bj5 bj5Var3 = (bj5) obj;
                lv3 lv3Var3 = (lv3) bj5Var3.l.getValue();
                if (lv3Var3 != null) {
                    String string3 = j06.K0((String) bj5Var3.v.getValue()).toString();
                    if (!j06.o0(string3)) {
                        qp2.U(b91.D(bj5Var3), null, null, new r12(bj5Var3, new dj5(string3, lv3Var3.b, lv3Var3.c.name(), lv3Var3.d.name(), lv3Var3.e.name(), lv3Var3.g), null, (byte) 16), 3);
                    }
                }
                return nm6Var;
            case 11:
                bj5 bj5Var4 = (bj5) obj;
                String str = ((ki5) bj5Var4.z.k.getValue()).d;
                if (str != null) {
                    qp2.U(b91.D(bj5Var4), null, null, new ti5(bj5Var4, str, null, (byte) 1), 3);
                }
                return nm6Var;
            case lo8.c /* 12 */:
                bj5 bj5Var5 = (bj5) obj;
                bj5Var5.getClass();
                String str2 = (String) bj5Var5.i.getValue();
                kg5.n.getClass();
                String strH = wz7.h(str2);
                if (strH == null) {
                    xy5 xy5Var8 = bj5Var5.j;
                    Boolean bool6 = Boolean.TRUE;
                    xy5Var8.getClass();
                    xy5Var8.j(null, bool6);
                } else {
                    qp2.U(b91.D(bj5Var5), null, null, new mg(bj5Var5, strH, null, (byte) 6), 3);
                }
                return nm6Var;
            case 13:
                bj5 bj5Var6 = (bj5) obj;
                bj5Var6.getClass();
                qp2.U(b91.D(bj5Var6), null, null, new ni5(bj5Var6, null, (byte) 3), 3);
                return nm6Var;
            case 14:
                ((tb3) obj).d();
                return nm6Var;
            case xb8.e /* 15 */:
                ((tb3) obj).d();
                return nm6Var;
            case 16:
                hj5 hj5Var = (hj5) obj;
                if (hj5Var.e.l(nm6Var) instanceof qn0) {
                    hj5Var.b.K(-1);
                }
                return nm6Var;
            case 17:
                up5 up5Var = (up5) obj;
                up5Var.getClass();
                qp2.U(b91.D(up5Var), null, null, new r12((byte) 21, null, up5Var), 3);
                return nm6Var;
            case 18:
                up5 up5Var2 = (up5) obj;
                up5Var2.getClass();
                qp2.U(b91.D(up5Var2), null, null, new gn0((byte) 7, null, up5Var2), 3);
                return nm6Var;
            case 19:
                up5 up5Var3 = (up5) obj;
                up5Var3.getClass();
                qp2.U(b91.D(up5Var3), null, null, new qp5(up5Var3, null, (byte) 1), 3);
                return nm6Var;
            case 20:
                wg6 wg6Var = (wg6) obj;
                vx5 vx5Var2 = wg6Var.d;
                if (vx5Var2 != null) {
                    vx5Var2.a(null);
                }
                wg6Var.d = null;
                xy5 xy5Var9 = wg6Var.c;
                do {
                    value4 = xy5Var9.getValue();
                } while (!xy5Var9.h(value4, vg6.a((vg6) value4, null, null, null, false, null, 23)));
                return nm6Var;
            default:
                wg6 wg6Var2 = (wg6) obj;
                xy5 xy5Var10 = wg6Var2.c;
                vg6 vg6Var = (vg6) xy5Var10.getValue();
                if (!j06.o0(vg6Var.a) && !j06.o0(vg6Var.b) && !vg6Var.d) {
                    do {
                        value5 = xy5Var10.getValue();
                    } while (!xy5Var10.h(value5, vg6.a((vg6) value5, null, null, "", true, null, 3)));
                    wg6Var2.d = qp2.U(b91.D(wg6Var2), null, null, new oa5(wg6Var2, vg6Var, (g11) null, (byte) 10), 3);
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lf4(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }
}
