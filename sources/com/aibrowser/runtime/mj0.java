package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mj0 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ f12 l;

    public mj0(f12 f12Var, fr2 fr2Var) {
        this.k = (byte) 9;
        this.l = f12Var;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:140:0x0353  */
    /* JADX WARN: Code duplicated, block: B:160:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:175:0x0400  */
    /* JADX WARN: Code duplicated, block: B:198:0x0473  */
    /* JADX WARN: Code duplicated, block: B:215:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:230:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:256:0x0594  */
    /* JADX WARN: Code duplicated, block: B:273:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        lj0 lj0Var;
        ly0 ly0Var;
        f71 f71Var;
        j71 j71Var;
        q22 q22Var;
        Object objD;
        p75 p75Var;
        e85 e85Var;
        j85 j85Var;
        q85 q85Var;
        v85 v85Var;
        x85 x85Var;
        b95 b95Var;
        f95 f95Var;
        o95 o95Var;
        byte b = this.k;
        char c = 0;
        int i = 6;
        nm6 nm6Var = nm6.a;
        f12 f12Var = this.l;
        Object obj2 = e31.k;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i2 = 1;
        switch (b) {
            case 0:
                if (g11Var instanceof lj0) {
                    lj0Var = (lj0) g11Var;
                    int i3 = lj0Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        lj0Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        lj0Var = new lj0(this, g11Var);
                    }
                } else {
                    lj0Var = new lj0(this, g11Var);
                }
                Object obj3 = lj0Var.k;
                int i4 = lj0Var.l;
                if (i4 != 0) {
                    if (i4 == 1) {
                        et2.M(obj3);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj3);
                ss3 ss3Var = (ss3) obj;
                v12 v12Var = new v12(new x12(new sk((byte) 6, objArr2 == true ? 1 : 0, ss3Var), (d45) ss3Var.b.p), new fq2((byte) 1, objArr == true ? 1 : 0, ss3Var), (byte) 0);
                lg4 lg4Var = ss3Var.a;
                Object lg4Var2 = new lg4(v12Var, lg4Var.b, lg4Var.c, new p73(ss3Var, (byte) 5));
                lj0Var.l = 1;
                return f12Var.d(lg4Var2, lj0Var) == obj2 ? obj2 : nm6Var;
            case 1:
                if (g11Var instanceof ly0) {
                    ly0Var = (ly0) g11Var;
                    int i5 = ly0Var.l;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ly0Var.l = i5 - Integer.MIN_VALUE;
                    } else {
                        ly0Var = new ly0(this, g11Var);
                    }
                } else {
                    ly0Var = new ly0(this, g11Var);
                }
                Object obj4 = ly0Var.k;
                int i6 = ly0Var.l;
                if (i6 != 0) {
                    if (i6 == 1) {
                        et2.M(obj4);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj4);
                Object obj5 = ((gh4) obj).l;
                if (obj5 == null) {
                    return nm6Var;
                }
                ly0Var.l = 1;
                return f12Var.d(obj5, ly0Var) == obj2 ? obj2 : nm6Var;
            case 2:
                if (g11Var instanceof f71) {
                    f71Var = (f71) g11Var;
                    int i7 = f71Var.l;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        f71Var.l = i7 - Integer.MIN_VALUE;
                    } else {
                        f71Var = new f71(this, g11Var);
                    }
                } else {
                    f71Var = new f71(this, g11Var);
                }
                Object obj6 = f71Var.k;
                int i8 = f71Var.l;
                if (i8 != 0) {
                    if (i8 == 1) {
                        et2.M(obj6);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj6);
                yt3 yt3Var = (yt3) obj;
                String str = (String) yt3Var.c(g71.j);
                kg5.n.getClass();
                String strH = wz7.h(str);
                String str2 = (String) yt3Var.c(g71.l);
                List listB0 = j06.B0(str2 != null ? str2 : "", new String[]{","}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj7 : listB0) {
                    if (!j06.o0((String) obj7)) {
                        arrayList.add(obj7);
                    }
                }
                Set setN1 = is0.n1(arrayList);
                Object objC = yt3Var.c(g71.k);
                Boolean bool = Boolean.TRUE;
                Object k7Var = new k7(strH, qp2.o(objC, bool), setN1, qp2.o(yt3Var.c(g71.m), bool), (String) yt3Var.c(g71.n));
                f71Var.l = 1;
                return f12Var.d(k7Var, f71Var) == obj2 ? obj2 : nm6Var;
            case 3:
                if (g11Var instanceof j71) {
                    j71Var = (j71) g11Var;
                    int i9 = j71Var.l;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        j71Var.l = i9 - Integer.MIN_VALUE;
                    } else {
                        j71Var = new j71(this, g11Var);
                    }
                } else {
                    j71Var = new j71(this, g11Var);
                }
                Object obj8 = j71Var.k;
                int i10 = j71Var.l;
                if (i10 == 0) {
                    et2.M(obj8);
                    Object objC2 = ((yt3) obj).c(is1.c);
                    j71Var.l = 1;
                    return f12Var.d(objC2, j71Var) == obj2 ? obj2 : nm6Var;
                }
                if (i10 == 1) {
                    et2.M(obj8);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (g11Var instanceof q22) {
                    q22Var = (q22) g11Var;
                    int i11 = q22Var.l;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        q22Var.l = i11 - Integer.MIN_VALUE;
                    } else {
                        q22Var = new q22(this, g11Var);
                    }
                } else {
                    q22Var = new q22(this, g11Var);
                }
                Object obj9 = q22Var.k;
                int i12 = q22Var.l;
                if (i12 != 0) {
                    if (i12 == 1) {
                        et2.M(obj9);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj9);
                if (obj == null) {
                    return nm6Var;
                }
                q22Var.l = 1;
                return f12Var.d(obj, q22Var) == obj2 ? obj2 : nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                fz1 fz1Var = new fz1(is0.x0(((Message) obj).getContents().getContents()), true, hb3.n);
                l44 l44Var = l44.r;
                String strM = hn5.M(fz1Var, "", 30);
                String str3 = strM.length() > 0 ? strM : null;
                return (str3 == null || (objD = f12Var.d(new z9(str3), g11Var)) != obj2) ? nm6Var : objD;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (g11Var instanceof p75) {
                    p75Var = (p75) g11Var;
                    int i13 = p75Var.l;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        p75Var.l = i13 - Integer.MIN_VALUE;
                    } else {
                        p75Var = new p75(this, g11Var);
                    }
                } else {
                    p75Var = new p75(this, g11Var);
                }
                Object obj10 = p75Var.k;
                int i14 = p75Var.l;
                if (i14 == 0) {
                    et2.M(obj10);
                    Object objC3 = hz6.c((lg4) obj, r75.r);
                    p75Var.l = 1;
                    return f12Var.d(objC3, p75Var) == obj2 ? obj2 : nm6Var;
                }
                if (i14 == 1) {
                    et2.M(obj10);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                if (g11Var instanceof e85) {
                    e85Var = (e85) g11Var;
                    int i15 = e85Var.l;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        e85Var.l = i15 - Integer.MIN_VALUE;
                    } else {
                        e85Var = new e85(this, g11Var);
                    }
                } else {
                    e85Var = new e85(this, g11Var);
                }
                Object obj11 = e85Var.k;
                int i16 = e85Var.l;
                if (i16 == 0) {
                    et2.M(obj11);
                    Object objC4 = hz6.c((lg4) obj, f85.r);
                    e85Var.l = 1;
                    return f12Var.d(objC4, e85Var) == obj2 ? obj2 : nm6Var;
                }
                if (i16 == 1) {
                    et2.M(obj11);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (g11Var instanceof j85) {
                    j85Var = (j85) g11Var;
                    int i17 = j85Var.l;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        j85Var.l = i17 - Integer.MIN_VALUE;
                    } else {
                        j85Var = new j85(this, g11Var);
                    }
                } else {
                    j85Var = new j85(this, g11Var);
                }
                Object obj12 = j85Var.k;
                int i18 = j85Var.l;
                if (i18 != 0) {
                    if (i18 == 1) {
                        et2.M(obj12);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj12);
                List<q24> list = (List) obj;
                ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
                for (q24 q24Var : list) {
                    arrayList2.add(new l24(q24Var.a, q24Var.b, q24Var.c, q24Var.d, q24Var.e, q24Var.f));
                }
                j85Var.l = 1;
                return f12Var.d(arrayList2, j85Var) == obj2 ? obj2 : nm6Var;
            case lo8.a /* 9 */:
                if (g11Var instanceof q85) {
                    q85Var = (q85) g11Var;
                    int i19 = q85Var.l;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        q85Var.l = i19 - Integer.MIN_VALUE;
                    } else {
                        q85Var = new q85(this, g11Var);
                    }
                } else {
                    q85Var = new q85(this, g11Var);
                }
                Object obj13 = q85Var.k;
                int i20 = q85Var.l;
                if (i20 != 0) {
                    if (i20 == 1) {
                        et2.M(obj13);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj13);
                List<dj4> list2 = (List) obj;
                ArrayList arrayList3 = new ArrayList(js0.p0(list2, 10));
                for (dj4 dj4Var : list2) {
                    long j = dj4Var.a;
                    String str4 = dj4Var.b;
                    String str5 = dj4Var.c;
                    byte[] bArr = dj4Var.d;
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                    byte[] bArr2 = dj4Var.e;
                    arrayList3.add(new sr1(j, str4, str5, bArrCopyOf, Arrays.copyOf(bArr2, bArr2.length), dj4Var.f, dj4Var.g));
                }
                q85Var.l = 1;
                return f12Var.d(arrayList3, q85Var) == obj2 ? obj2 : nm6Var;
            case lo8.b /* 10 */:
                if (g11Var instanceof v85) {
                    v85Var = (v85) g11Var;
                    int i21 = v85Var.l;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        v85Var.l = i21 - Integer.MIN_VALUE;
                    } else {
                        v85Var = new v85(this, g11Var);
                    }
                } else {
                    v85Var = new v85(this, g11Var);
                }
                Object obj14 = v85Var.k;
                int i22 = v85Var.l;
                if (i22 != 0) {
                    if (i22 == 1) {
                        et2.M(obj14);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj14);
                List<cg5> list3 = (List) obj;
                ArrayList arrayList4 = new ArrayList(js0.p0(list3, 10));
                for (cg5 cg5Var : list3) {
                    String str6 = cg5Var.a;
                    String str7 = cg5Var.b;
                    String str8 = cg5Var.c;
                    String str9 = cg5Var.d;
                    char[] cArr = new char[1];
                    cArr[c] = ',';
                    List listA0 = j06.A0(str9, cArr, i);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj15 : listA0) {
                        if (!j06.o0((String) obj15)) {
                            arrayList5.add(obj15);
                        }
                    }
                    Set setN2 = is0.n1(arrayList5);
                    String str10 = cg5Var.e;
                    char[] cArr2 = new char[1];
                    cArr2[c] = ',';
                    List listA1 = j06.A0(str10, cArr2, i);
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj16 : listA1) {
                        if (!j06.o0((String) obj16)) {
                            arrayList6.add(obj16);
                        }
                    }
                    arrayList4.add(new xf5(str6, str7, str8, setN2, is0.n1(arrayList6), cg5Var.f, cg5Var.g, cg5Var.h, cg5Var.i, cg5Var.j));
                    c = 0;
                    i = 6;
                }
                v85Var.l = 1;
                return f12Var.d(arrayList4, v85Var) == obj2 ? obj2 : nm6Var;
            case 11:
                if (g11Var instanceof x85) {
                    x85Var = (x85) g11Var;
                    int i23 = x85Var.l;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        x85Var.l = i23 - Integer.MIN_VALUE;
                    } else {
                        x85Var = new x85(this, g11Var);
                    }
                } else {
                    x85Var = new x85(this, g11Var);
                }
                Object obj17 = x85Var.k;
                int i24 = x85Var.l;
                if (i24 != 0) {
                    if (i24 == 1) {
                        et2.M(obj17);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj17);
                List<sg5> list4 = (List) obj;
                ArrayList arrayList7 = new ArrayList(js0.p0(list4, 10));
                for (sg5 sg5Var : list4) {
                    arrayList7.add(new qg5(sg5Var.a, pg5.valueOf(sg5Var.b), sg5Var.c, sg5Var.d, sg5Var.e, sg5Var.f, sg5Var.g));
                }
                x85Var.l = 1;
                return f12Var.d(arrayList7, x85Var) == obj2 ? obj2 : nm6Var;
            case lo8.c /* 12 */:
                if (g11Var instanceof b95) {
                    b95Var = (b95) g11Var;
                    int i25 = b95Var.l;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        b95Var.l = i25 - Integer.MIN_VALUE;
                    } else {
                        b95Var = new b95(this, g11Var);
                    }
                } else {
                    b95Var = new b95(this, g11Var);
                }
                Object obj18 = b95Var.k;
                int i26 = b95Var.l;
                if (i26 != 0) {
                    if (i26 == 1) {
                        et2.M(obj18);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj18);
                List list5 = (List) obj;
                ArrayList arrayList8 = new ArrayList(js0.p0(list5, 10));
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    arrayList8.add(((xg5) it.next()).b);
                }
                b95Var.l = 1;
                return f12Var.d(arrayList8, b95Var) == obj2 ? obj2 : nm6Var;
            case 13:
                if (g11Var instanceof f95) {
                    f95Var = (f95) g11Var;
                    int i27 = f95Var.l;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        f95Var.l = i27 - Integer.MIN_VALUE;
                    } else {
                        f95Var = new f95(this, g11Var);
                    }
                } else {
                    f95Var = new f95(this, g11Var);
                }
                Object obj19 = f95Var.k;
                int i28 = f95Var.l;
                if (i28 != 0) {
                    if (i28 == 1) {
                        et2.M(obj19);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj19);
                List<ej5> list6 = (List) obj;
                ArrayList arrayList9 = new ArrayList(js0.p0(list6, 10));
                for (ej5 ej5Var : list6) {
                    arrayList9.add(new zb5(ej5Var.a, ej5Var.b, ej5Var.c, ej5Var.d, ej5Var.e, ej5Var.f, ej5Var.g, ej5Var.h, ej5Var.i));
                }
                f95Var.l = 1;
                return f12Var.d(arrayList9, f95Var) == obj2 ? obj2 : nm6Var;
            default:
                if (g11Var instanceof o95) {
                    o95Var = (o95) g11Var;
                    int i29 = o95Var.l;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        o95Var.l = i29 - Integer.MIN_VALUE;
                    } else {
                        o95Var = new o95(this, g11Var);
                    }
                } else {
                    o95Var = new o95(this, g11Var);
                }
                Object obj20 = o95Var.k;
                int i30 = o95Var.l;
                if (i30 != 0) {
                    if (i30 == 1) {
                        et2.M(obj20);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj20);
                List<fu6> list7 = (List) obj;
                ArrayList arrayList10 = new ArrayList(js0.p0(list7, 10));
                for (fu6 fu6Var : list7) {
                    arrayList10.add(new cn2(fu6Var.a, fu6Var.b, fu6Var.c, fu6Var.d, fu6Var.e, fu6Var.f, fu6Var.g, fu6Var.h, fu6Var.i, fu6Var.j));
                    i2 = 1;
                }
                o95Var.l = i2;
                return f12Var.d(arrayList10, o95Var) == obj2 ? obj2 : nm6Var;
        }
    }

    public /* synthetic */ mj0(f12 f12Var, byte b) {
        this.k = b;
        this.l = f12Var;
    }

    public mj0(m44 m44Var, f12 f12Var) {
        this.k = (byte) 5;
        this.l = f12Var;
    }
}
