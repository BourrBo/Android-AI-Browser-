package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zi5 extends x26 implements s82 {
    public /* synthetic */ String k;
    public /* synthetic */ kg5 l;
    public /* synthetic */ hh3 m;
    public /* synthetic */ List n;
    public /* synthetic */ of5 o;

    public zi5(g11 g11Var) {
        super(6, g11Var);
    }

    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        zi5 zi5Var = new zi5((g11) serializable);
        zi5Var.k = (String) obj;
        zi5Var.l = (kg5) obj2;
        zi5Var.m = (hh3) obj3;
        zi5Var.n = (List) obj4;
        zi5Var.o = (of5) obj5;
        return zi5Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        List listV;
        int i;
        String str;
        boolean z;
        List list;
        boolean z2;
        int i2;
        mf5 mf5Var;
        ji5 ji5Var;
        yg5 yg5Var;
        int i3;
        Long l;
        yg5 yg5Var2;
        tg5 tg5Var;
        String str2 = this.k;
        kg5 kg5Var = this.l;
        hh3 hh3Var = this.m;
        List list2 = this.n;
        of5 of5Var = this.o;
        et2.M(obj);
        js1 js1Var = of5Var.a;
        ay6 ay6Var = of5Var.b;
        gh5 gh5Var = of5Var.c;
        List list3 = hh3Var.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list3) {
            if (j06.f0((String) obj2, str2, true)) {
                arrayList.add(obj2);
            }
        }
        List listE1 = is0.e1(is0.j1(is0.m1(is0.T0(arrayList, list2))), 10);
        String str3 = js1Var.a;
        d55 d55Var = js1Var.e;
        lv3 lv3Var = js1Var.d;
        String str4 = js1Var.b;
        if (str4 == null) {
            str4 = str3 == null ? "" : str3;
        }
        boolean z3 = js1Var.c;
        String str5 = lv3Var != null ? lv3Var.b : null;
        hi5 hi5Var = d55Var.a;
        hh5 hh5Var = d55Var.b;
        boolean z4 = d55Var.c;
        List list4 = hh3Var.b.a;
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        patternCompile.getClass();
        j06.y0(0);
        Matcher matcher = patternCompile.matcher(lowerCase);
        if (matcher.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int iEnd = 0;
            while (true) {
                arrayList2.add(lowerCase.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
                if (!matcher.find()) {
                    break;
                }
                hh5Var = hh5Var;
                z4 = z4;
                str5 = str5;
            }
            arrayList2.add(lowerCase.subSequence(iEnd, lowerCase.length()).toString());
            listV = arrayList2;
        } else {
            listV = qp2.V(lowerCase.toString());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listV.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Iterator it2 = it;
            if (((String) next).length() >= 2) {
                arrayList3.add(next);
            }
            it = it2;
        }
        List listJ1 = is0.j1(is0.m1(arrayList3));
        if (listJ1.isEmpty()) {
            list = lq1.k;
            str = str3;
            z = z3;
        } else {
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                int i4 = i;
                wc0 wc0Var = (wc0) it3.next();
                List list5 = listJ1;
                String str6 = wc0Var.c;
                Iterator it4 = it3;
                Locale locale = Locale.ROOT;
                String lowerCase2 = str6.toLowerCase(locale);
                lowerCase2.getClass();
                String str7 = str3;
                String lowerCase3 = wc0Var.b.toLowerCase(locale);
                lowerCase3.getClass();
                Iterator it5 = list5.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Iterator it6 = it5;
                    String str8 = (String) it5.next();
                    if (lowerCase2.equals(str8)) {
                        i2 = 8;
                        z2 = z3;
                    } else {
                        z2 = z3;
                        i2 = j06.f0(lowerCase2, str8, false) ? 4 : j06.f0(lowerCase3, str8, false) ? i4 : 0;
                    }
                    i5 += i2;
                    z3 = z2;
                    it5 = it6;
                }
                boolean z5 = z3;
                Integer numValueOf = Integer.valueOf(i5);
                if (i5 <= 0) {
                    numValueOf = null;
                }
                gh4 gh4Var = numValueOf != null ? new gh4(wc0Var, Integer.valueOf(numValueOf.intValue())) : null;
                if (gh4Var != null) {
                    arrayList4.add(gh4Var);
                }
                listJ1 = list5;
                it3 = it4;
                i = i4;
                str3 = str7;
                z3 = z5;
            }
            str = str3;
            z = z3;
            List listE2 = is0.e1(is0.d1(arrayList4, new ix1(new j31((byte) 23), (byte) 6)), 6);
            ArrayList arrayList5 = new ArrayList(js0.p0(listE2, 10));
            Iterator it7 = listE2.iterator();
            while (it7.hasNext()) {
                wc0 wc0Var2 = (wc0) ((gh4) it7.next()).k;
                arrayList5.add(new c54(wc0Var2.a, wc0Var2.c, wc0Var2.b));
            }
            list = arrayList5;
        }
        if (lv3Var == null || (mf5Var = lv3Var.c) == null) {
            mf5Var = mf5.WEB;
        }
        if (lv3Var == null || (ji5Var = lv3Var.d) == null) {
            ji5Var = ji5.ANY;
        }
        if (lv3Var == null || (yg5Var = lv3Var.e) == null) {
            yg5Var = yg5.k;
        }
        ob5 ob5Var = of5Var.d;
        if (ob5Var == null) {
            ob5Var = ob5.STRICT;
        }
        boolean z6 = of5Var.e;
        String str9 = lv3Var != null ? lv3Var.g : null;
        String str10 = ay6Var.a;
        boolean z7 = ay6Var.b;
        String str11 = ay6Var.c;
        List list6 = ay6Var.d;
        gi5 gi5Var = d55Var.d;
        List list7 = d55Var.e;
        int i6 = d55Var.f;
        List list8 = gh5Var.a;
        if (list8.isEmpty()) {
            tg5Var = new tg5();
            yg5Var2 = yg5Var;
        } else {
            ArrayList arrayList6 = new ArrayList(js0.p0(list8, 10));
            for (Iterator it8 = list8.iterator(); it8.hasNext(); it8 = it8) {
                arrayList6.add(Long.valueOf(((qg5) it8.next()).d));
            }
            List listC1 = is0.c1(arrayList6);
            int size = list8.size();
            if (list8.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it9 = list8.iterator();
                int i7 = 0;
                while (it9.hasNext()) {
                    if (((qg5) it9.next()).c && (i7 = i7 + 1) < 0) {
                        qp2.k0();
                        throw null;
                    }
                }
                i3 = i7;
            }
            long jLongValue = ((Number) listC1.get((listC1.size() - 1) / 2)).longValue();
            Iterator it10 = list8.iterator();
            if (it10.hasNext()) {
                Long lValueOf = Long.valueOf(((qg5) it10.next()).g);
                while (it10.hasNext()) {
                    yg5 yg5Var3 = yg5Var;
                    Long lValueOf2 = Long.valueOf(((qg5) it10.next()).g);
                    if (lValueOf.compareTo(lValueOf2) < 0) {
                        lValueOf = lValueOf2;
                    }
                    yg5Var = yg5Var3;
                }
                l = lValueOf;
            } else {
                l = null;
            }
            yg5Var2 = yg5Var;
            u65 u65Var = new u65(is0.e1(list8, 12));
            ArrayList arrayList7 = new ArrayList(js0.p0(u65Var, 10));
            Iterator it11 = u65Var.iterator();
            while (true) {
                ListIterator listIterator = ((t65) it11).k;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                arrayList7.add(Boolean.valueOf(((qg5) listIterator.previous()).c));
            }
            tg5Var = new tg5(size, i3, jLongValue, l, arrayList7);
        }
        return new ki5(str2, kg5Var, listE1, str, str4, z, str5, hi5Var, hh5Var, z4, list, mf5Var, ji5Var, yg5Var2, ob5Var, z6, str9, str10, z7, str11, list6, gi5Var, list7, i6, tg5Var, gh5Var.b, gh5Var.c, gh5Var.d, gh5Var.e, gh5Var.f, gh5Var.g, gh5Var.h, gh5Var.i);
    }
}
