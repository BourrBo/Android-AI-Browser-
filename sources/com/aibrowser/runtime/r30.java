package com.aibrowser.runtime;

import android.graphics.Paint;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r30 extends s64 {
    public final /* synthetic */ byte b;

    public /* synthetic */ r30(byte b) {
        this.b = b;
    }

    @Override // com.aibrowser.runtime.s64
    public final String b() {
        switch (this.b) {
            case 0:
                return "BMC";
            case 1:
                return "BDC";
            case 2:
                return "BT";
            case 3:
                return "cm";
            case 4:
                return "Do";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "EMC";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "ET";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "Td";
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return hy5.B;
            case lo8.a /* 9 */:
                return "T*";
            case lo8.b /* 10 */:
                return "Q";
            case 11:
                return "q";
            case lo8.c /* 12 */:
                return "Tc";
            case 13:
                return "i";
            case 14:
                return "Tf";
            case xb8.e /* 15 */:
                return "gs";
            case 16:
                return "J";
            case 17:
                return "d";
            case 18:
                return "j";
            case 19:
                return "M";
            case 20:
                return "w";
            case 21:
                return "Tm";
            case 22:
                return "cs";
            case 23:
                return "ri";
            case 24:
                return "CS";
            case 25:
                return "Tz";
            case 26:
                return "TL";
            case 27:
                return "Tr";
            case 28:
                return "Ts";
            default:
                return "Tw";
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:204:0x03eb  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a0, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aibrowser.runtime.s64
    public final void c(p64 p64Var, List list) throws IOException {
        Paint.Cap cap;
        Paint.Join join;
        ub4 ub4Var;
        id4 id4Var;
        j94 j94Var;
        int iH0;
        ci0 ci0Var = null;
        Paint.Join join2 = null;
        Paint.Cap cap2 = null;
        ci0 ci0Var2 = null;
        boolean zEquals = false;
        int i = 0;
        zEquals = false;
        switch (this.b) {
            case 0:
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    th0 th0Var = (th0) it.next();
                    if (th0Var instanceof ci0) {
                        ci0Var = (ci0) th0Var;
                    }
                }
                this.a.b(ci0Var);
                return;
            case 1:
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    th0 th0Var2 = (th0) it2.next();
                    if (th0Var2 instanceof ci0) {
                        ci0Var2 = (ci0) th0Var2;
                    }
                }
                this.a.b(ci0Var2);
                return;
            case 2:
                na4 na4Var = this.a;
                na4Var.b = new sl3();
                na4Var.c = new sl3();
                na4Var.c();
                return;
            case 3:
                if (list.size() < 6) {
                    bv1.h(p64Var, list);
                    return;
                } else {
                    if (s64.a(list)) {
                        sl3 sl3Var = new sl3(((ei0) list.get(0)).f0(), ((ei0) list.get(1)).f0(), ((ei0) list.get(2)).f0(), ((ei0) list.get(3)).f0(), ((ei0) list.get(4)).f0(), ((ei0) list.get(5)).f0());
                        sl3 sl3Var2 = this.a.g().n;
                        sl3Var2.getClass();
                        sl3Var.p(sl3Var2, sl3Var2);
                        return;
                    }
                    return;
                }
            case 4:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var3 = (th0) list.get(0);
                if (th0Var3 instanceof ci0) {
                    ci0 ci0Var3 = (ci0) th0Var3;
                    wc4 wc4Var = this.a.e;
                    wc4Var.getClass();
                    th0 th0VarD = wc4Var.d(ci0.r5, ci0Var3);
                    if (th0VarD != null) {
                        if (th0VarD instanceof fi0) {
                            th0VarD = ((fi0) th0VarD).k;
                        }
                        if (th0VarD instanceof ki0) {
                            zEquals = ci0.s2.equals(((ki0) th0VarD).j0(ci0.M4));
                        }
                    }
                    if (zEquals) {
                        return;
                    }
                    fe4 fe4VarK = this.a.e.k(ci0Var3);
                    if (fe4VarK instanceof bb4) {
                        try {
                            na4 na4Var2 = this.a;
                            int i2 = na4Var2.g + 1;
                            na4Var2.g = i2;
                            if (i2 > 50) {
                                Log.e("PdfBox-Android", "recursion is too deep, skipping form XObject");
                            } else if (fe4VarK instanceof ud4) {
                                na4Var2.t((ud4) fe4VarK);
                            } else {
                                na4Var2.q((bb4) fe4VarK);
                            }
                            return;
                        } finally {
                            this.a.d();
                        }
                    }
                    return;
                }
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                this.a.e();
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                na4 na4Var3 = this.a;
                na4Var3.b = null;
                na4Var3.c = null;
                na4Var3.f();
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                if (list.size() < 2) {
                    bv1.h(p64Var, list);
                    return;
                }
                sl3 sl3Var3 = this.a.c;
                if (sl3Var3 == null) {
                    Log.w("PdfBox-Android", "TextLineMatrix is null, Td operator will be ignored");
                    return;
                }
                th0 th0Var4 = (th0) list.get(0);
                th0 th0Var5 = (th0) list.get(1);
                if ((th0Var4 instanceof ei0) && (th0Var5 instanceof ei0)) {
                    new sl3(1.0f, 0.0f, 0.0f, 1.0f, ((ei0) th0Var4).f0(), ((ei0) th0Var5).f0()).p(sl3Var3, sl3Var3);
                    this.a.b = sl3Var3.clone();
                    return;
                }
                return;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (list.size() < 2) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var6 = (th0) list.get(1);
                if (th0Var6 instanceof ei0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new yh0(-((ei0) th0Var6).f0()));
                    na4 na4Var4 = this.a;
                    na4Var4.getClass();
                    na4Var4.h(p64.a("TL"), arrayList);
                    na4 na4Var5 = this.a;
                    na4Var5.getClass();
                    na4Var5.h(p64.a("Td"), list);
                    return;
                }
                return;
            case lo8.a /* 9 */:
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(new yh0(0.0f));
                arrayList2.add(new yh0(-this.a.g().s.n));
                na4 na4Var6 = this.a;
                na4Var6.getClass();
                na4Var6.h(p64.a("Td"), arrayList2);
                return;
            case lo8.b /* 10 */:
                if (this.a.d.size() <= 1) {
                    throw new jq1("Cannot execute restore, the graphics stack is empty");
                }
                this.a.d.pop();
                return;
            case 11:
                Deque deque = this.a.d;
                deque.push(((lb4) deque.peek()).clone());
                return;
            case lo8.c /* 12 */:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                Object obj = list.get(list.size() - 1);
                if (obj instanceof ei0) {
                    this.a.g().s.k = ((ei0) obj).f0();
                    return;
                }
                return;
            case 13:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                } else {
                    if (s64.a(list)) {
                        ei0 ei0Var = (ei0) list.get(0);
                        lb4 lb4VarG = this.a.g();
                        ei0Var.f0();
                        lb4VarG.getClass();
                        return;
                    }
                    return;
                }
            case 14:
                if (list.size() < 2) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var7 = (th0) list.get(0);
                th0 th0Var8 = (th0) list.get(1);
                if ((th0Var7 instanceof ci0) && (th0Var8 instanceof ei0)) {
                    ci0 ci0Var4 = (ci0) th0Var7;
                    this.a.g().s.p = ((ei0) th0Var8).f0();
                    ya4 ya4VarG = this.a.e.g(ci0Var4);
                    if (ya4VarG == null) {
                        Log.w("PdfBox-Android", "font '" + ci0Var4.k + "' not found in resources");
                    }
                    this.a.g().s.o = ya4VarG;
                    return;
                }
                return;
            case xb8.e /* 15 */:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var9 = (th0) list.get(0);
                if (th0Var9 instanceof ci0) {
                    ci0 ci0Var5 = (ci0) th0Var9;
                    ja4 ja4VarF = this.a.e.f(ci0Var5);
                    if (ja4VarF == null) {
                        Log.e("PdfBox-Android", "name for 'gs' operator not found in resources: /" + ci0Var5.k);
                        return;
                    }
                    vh0 vh0Var = ja4VarF.k;
                    lb4 lb4VarG2 = this.a.g();
                    for (ci0 ci0Var6 : vh0Var.k.keySet()) {
                        ci0 ci0Var7 = ci0.V2;
                        if (ci0Var6.equals(ci0Var7)) {
                            Float fD = ja4VarF.d(ci0Var7);
                            lb4VarG2.t = fD != null ? fD.floatValue() : 1.0f;
                        } else {
                            ci0 ci0Var8 = ci0.K2;
                            if (ci0Var6.equals(ci0Var8)) {
                                int iR0 = vh0Var.r0(ci0Var8, null, -1);
                                if (iR0 == 0) {
                                    cap = Paint.Cap.BUTT;
                                } else if (iR0 != 1) {
                                    cap = iR0 != 2 ? null : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                lb4VarG2.u = cap;
                            } else {
                                ci0 ci0Var9 = ci0.Q2;
                                if (ci0Var6.equals(ci0Var9)) {
                                    int iR1 = vh0Var.r0(ci0Var9, null, -1);
                                    if (iR1 == 0) {
                                        join = Paint.Join.MITER;
                                    } else if (iR1 != 1) {
                                        join = iR1 != 2 ? null : Paint.Join.BEVEL;
                                    } else {
                                        join = Paint.Join.ROUND;
                                    }
                                    lb4VarG2.v = join;
                                } else {
                                    ci0 ci0Var10 = ci0.j3;
                                    if (ci0Var6.equals(ci0Var10)) {
                                        Float fD2 = ja4VarF.d(ci0Var10);
                                        lb4VarG2.w = fD2 != null ? fD2.floatValue() : 10.0f;
                                    } else {
                                        ci0 ci0Var11 = ci0.S0;
                                        if (ci0Var6.equals(ci0Var11)) {
                                            th0 th0VarL0 = vh0Var.l0(ci0Var11);
                                            if (th0VarL0 instanceof rh0) {
                                                rh0 rh0Var = (rh0) th0VarL0;
                                                if (rh0Var.k.size() == 2) {
                                                    th0 th0VarJ0 = rh0Var.j0(0);
                                                    th0 th0VarJ1 = rh0Var.j0(1);
                                                    if ((th0VarJ0 instanceof rh0) && (th0VarJ1 instanceof ei0)) {
                                                        ub4Var = new ub4((rh0) th0VarJ0, ((ei0) th0VarJ1).h0());
                                                    } else {
                                                        ub4Var = null;
                                                    }
                                                } else {
                                                    ub4Var = null;
                                                }
                                            } else {
                                                ub4Var = null;
                                            }
                                            lb4VarG2.x = ub4Var;
                                        } else if (ci0Var6.equals(ci0.m4)) {
                                            String strU0 = vh0Var.u0(ci0.f0("RI"));
                                            if (strU0 != null) {
                                                int[] iArrY = ps4.y(4);
                                                int length = iArrY.length;
                                                for (int i3 = 0; i3 < length && !gt2.b(iArrY[i3]).equals(strU0); i3++) {
                                                }
                                            }
                                            lb4VarG2.getClass();
                                        } else {
                                            ci0 ci0Var12 = ci0.G3;
                                            if (ci0Var6.equals(ci0Var12)) {
                                                ja4VarF.d(ci0Var12);
                                                lb4VarG2.getClass();
                                            } else {
                                                ci0 ci0Var13 = ci0.E3;
                                                if (ci0Var6.equals(ci0Var13)) {
                                                    vh0Var.g0(ci0Var13, null, false);
                                                    lb4VarG2.getClass();
                                                } else {
                                                    ci0 ci0Var14 = ci0.F3;
                                                    if (ci0Var6.equals(ci0Var14)) {
                                                        vh0Var.g0(ci0Var14, null, vh0Var.g0(ci0Var13, null, false));
                                                        lb4VarG2.getClass();
                                                    } else {
                                                        ci0 ci0Var15 = ci0.M1;
                                                        if (ci0Var6.equals(ci0Var15)) {
                                                            th0 th0VarL1 = vh0Var.l0(ci0Var15);
                                                            if (th0VarL1 instanceof rh0) {
                                                                id4Var = new id4((byte) 2);
                                                                id4Var.l = (rh0) th0VarL1;
                                                            } else {
                                                                id4Var = null;
                                                            }
                                                            if (id4Var != null) {
                                                                rh0 rh0Var2 = (rh0) id4Var.l;
                                                                sd4 sd4Var = lb4VarG2.s;
                                                                th0 th0VarJ2 = rh0Var2.j0(0);
                                                                sd4Var.o = th0VarJ2 instanceof vh0 ? t25.a((vh0) th0VarJ2, null) : null;
                                                                lb4VarG2.s.p = ((ei0) rh0Var2.g0(1)).f0();
                                                            }
                                                        } else {
                                                            ci0 ci0Var16 = ci0.I1;
                                                            if (ci0Var6.equals(ci0Var16)) {
                                                                ja4VarF.d(ci0Var16);
                                                                lb4VarG2.getClass();
                                                            } else {
                                                                ci0 ci0Var17 = ci0.C4;
                                                                if (ci0Var6.equals(ci0Var17)) {
                                                                    ja4VarF.d(ci0Var17);
                                                                    lb4VarG2.getClass();
                                                                } else {
                                                                    ci0 ci0Var18 = ci0.u4;
                                                                    if (ci0Var6.equals(ci0Var18)) {
                                                                        vh0Var.g0(ci0Var18, null, false);
                                                                        lb4VarG2.getClass();
                                                                    } else {
                                                                        ci0 ci0Var19 = ci0.j0;
                                                                        if (ci0Var6.equals(ci0Var19)) {
                                                                            Float fD3 = ja4VarF.d(ci0Var19);
                                                                            lb4VarG2.z = fD3 != null ? fD3.floatValue() : 1.0f;
                                                                        } else {
                                                                            ci0 ci0Var20 = ci0.k0;
                                                                            if (ci0Var6.equals(ci0Var20)) {
                                                                                ja4VarF.d(ci0Var20);
                                                                                lb4VarG2.getClass();
                                                                            } else {
                                                                                ci0 ci0Var21 = ci0.u;
                                                                                if (ci0Var6.equals(ci0Var21)) {
                                                                                    vh0Var.g0(ci0Var21, null, false);
                                                                                    lb4VarG2.getClass();
                                                                                } else {
                                                                                    ci0 ci0Var22 = ci0.S4;
                                                                                    if (ci0Var6.equals(ci0Var22)) {
                                                                                        sd4 sd4Var2 = lb4VarG2.s;
                                                                                        vh0Var.g0(ci0Var22, null, true);
                                                                                        sd4Var2.getClass();
                                                                                    } else {
                                                                                        ci0 ci0Var23 = ci0.D4;
                                                                                        if (ci0Var6.equals(ci0Var23)) {
                                                                                            if (vh0Var.k.containsKey(ci0Var23)) {
                                                                                                th0 th0VarL2 = vh0Var.l0(ci0Var23);
                                                                                                if (th0VarL2 instanceof ci0) {
                                                                                                    if (!ci0.q3.equals(th0VarL2)) {
                                                                                                        Log.w("PdfBox-Android", "Invalid SMask " + th0VarL2);
                                                                                                    }
                                                                                                } else if (th0VarL2 instanceof vh0) {
                                                                                                    j94Var = new j94((vh0) th0VarL2, (byte) 9);
                                                                                                } else {
                                                                                                    Log.w("PdfBox-Android", "Invalid SMask " + th0VarL2);
                                                                                                }
                                                                                                j94Var = null;
                                                                                            } else {
                                                                                                j94Var = null;
                                                                                            }
                                                                                            if (j94Var != null) {
                                                                                                lb4VarG2.n.clone();
                                                                                            }
                                                                                            lb4VarG2.y = j94Var;
                                                                                        } else if (ci0Var6.equals(ci0.a0)) {
                                                                                            ja4VarF.c();
                                                                                            lb4VarG2.getClass();
                                                                                        } else {
                                                                                            ci0 ci0Var24 = ci0.U4;
                                                                                            if (!ci0Var6.equals(ci0Var24)) {
                                                                                                ci0 ci0Var25 = ci0.V4;
                                                                                                if (ci0Var6.equals(ci0Var25)) {
                                                                                                    th0 th0VarL3 = vh0Var.l0(ci0Var25);
                                                                                                    if ((th0VarL3 instanceof rh0) && ((rh0) th0VarL3).k.size() != 4) {
                                                                                                        th0VarL3 = null;
                                                                                                    }
                                                                                                    lb4VarG2.A = th0VarL3;
                                                                                                }
                                                                                            } else if (!vh0Var.k.containsKey(ci0.V4)) {
                                                                                                th0 th0VarL4 = vh0Var.l0(ci0Var24);
                                                                                                if ((th0VarL4 instanceof rh0) && ((rh0) th0VarL4).k.size() != 4) {
                                                                                                    th0VarL4 = null;
                                                                                                }
                                                                                                lb4VarG2.A = th0VarL4;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 16:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                int iH1 = ((ei0) list.get(0)).h0();
                if (iH1 == 0) {
                    cap2 = Paint.Cap.BUTT;
                } else if (iH1 == 1) {
                    cap2 = Paint.Cap.ROUND;
                } else if (iH1 == 2) {
                    cap2 = Paint.Cap.SQUARE;
                }
                this.a.g().u = cap2;
                return;
            case 17:
                if (list.size() < 2) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var10 = (th0) list.get(0);
                if (th0Var10 instanceof rh0) {
                    th0 th0Var11 = (th0) list.get(1);
                    if (th0Var11 instanceof ei0) {
                        rh0 rh0Var3 = (rh0) th0Var10;
                        int iH2 = ((ei0) th0Var11).h0();
                        for (th0 th0Var12 : rh0Var3.k) {
                            if (!(th0Var12 instanceof ei0)) {
                                Log.w("PdfBox-Android", "dash array has non number element " + th0Var12 + ", ignored");
                                rh0Var3 = new rh0();
                            } else if (((ei0) th0Var12).f0() != 0.0f) {
                            }
                            na4 na4Var7 = this.a;
                            na4Var7.getClass();
                            if (iH2 < 0) {
                                Log.w("PdfBox-Android", "Dash phase has negative value " + iH2 + ", set to 0");
                            } else {
                                i = iH2;
                            }
                            na4Var7.g().x = new ub4(rh0Var3, i);
                            return;
                        }
                        na4 na4Var8 = this.a;
                        na4Var8.getClass();
                        if (iH2 < 0) {
                            Log.w("PdfBox-Android", "Dash phase has negative value " + iH2 + ", set to 0");
                        } else {
                            i = iH2;
                        }
                        na4Var8.g().x = new ub4(rh0Var3, i);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                int iH3 = ((ei0) list.get(0)).h0();
                if (iH3 == 0) {
                    join2 = Paint.Join.MITER;
                } else if (iH3 == 1) {
                    join2 = Paint.Join.ROUND;
                } else if (iH3 == 2) {
                    join2 = Paint.Join.BEVEL;
                }
                this.a.g().v = join2;
                return;
            case 19:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                } else {
                    this.a.g().w = ((ei0) list.get(0)).f0();
                    return;
                }
            case 20:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                } else {
                    this.a.g().t = ((ei0) list.get(0)).f0();
                    return;
                }
            case 21:
                if (list.size() < 6) {
                    bv1.h(p64Var, list);
                    return;
                } else {
                    if (s64.a(list)) {
                        sl3 sl3Var4 = new sl3(((ei0) list.get(0)).f0(), ((ei0) list.get(1)).f0(), ((ei0) list.get(2)).f0(), ((ei0) list.get(3)).f0(), ((ei0) list.get(4)).f0(), ((ei0) list.get(5)).f0());
                        na4 na4Var9 = this.a;
                        na4Var9.b = sl3Var4;
                        na4Var9.c = sl3Var4.clone();
                        return;
                    }
                    return;
                }
            case 22:
                if (list.isEmpty()) {
                    return;
                }
                th0 th0Var13 = (th0) list.get(0);
                if (th0Var13 instanceof ci0) {
                    x94 x94VarE = this.a.e.e((ci0) th0Var13, false);
                    this.a.g().r = x94VarE;
                    this.a.g().p = x94VarE.e();
                    return;
                }
                return;
            case 23:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var14 = (th0) list.get(0);
                if (th0Var14 instanceof ci0) {
                    lb4 lb4VarG3 = this.a.g();
                    String str = ((ci0) th0Var14).k;
                    int[] iArrY2 = ps4.y(4);
                    int length2 = iArrY2.length;
                    for (int i4 = 0; i4 < length2 && !gt2.b(iArrY2[i4]).equals(str); i4++) {
                    }
                    lb4VarG3.getClass();
                    return;
                }
                return;
            case 24:
                if (list.isEmpty()) {
                    return;
                }
                th0 th0Var15 = (th0) list.get(0);
                if (th0Var15 instanceof ci0) {
                    x94 x94VarE2 = this.a.e.e((ci0) th0Var15, false);
                    this.a.g().q = x94VarE2;
                    this.a.g().o = x94VarE2.e();
                    return;
                }
                return;
            case 25:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var16 = (th0) list.get(0);
                if (th0Var16 instanceof ei0) {
                    this.a.g().s.m = ((ei0) th0Var16).f0();
                    return;
                }
                return;
            case 26:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var17 = (th0) list.get(0);
                if (th0Var17 instanceof ei0) {
                    this.a.g().s.n = ((ei0) th0Var17).f0();
                    return;
                }
                return;
            case 27:
                if (list.isEmpty()) {
                    bv1.h(p64Var, list);
                    return;
                }
                th0 th0Var18 = (th0) list.get(0);
                if ((th0Var18 instanceof ei0) && (iH0 = ((ei0) th0Var18).h0()) >= 0 && iH0 < k45.values().length) {
                    this.a.g().s.q = k45.s[iH0];
                    return;
                }
                return;
            case 28:
                if (list.isEmpty()) {
                    return;
                }
                th0 th0Var19 = (th0) list.get(0);
                if (th0Var19 instanceof ei0) {
                    this.a.g().s.r = ((ei0) th0Var19).f0();
                    return;
                }
                return;
            default:
                if (list.isEmpty()) {
                    return;
                }
                th0 th0Var20 = (th0) list.get(0);
                if (th0Var20 instanceof ei0) {
                    this.a.g().s.l = ((ei0) th0Var20).f0();
                    return;
                }
                return;
        }
    }
}
