package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m7 {
    public static final m7 a = new m7();
    public static final pu2 b = qu2.a(new w1((byte) 8));

    public static gi5 a(String str) {
        Object a65Var;
        int size;
        Object a65Var2;
        str.getClass();
        try {
            yu2 yu2VarG = gu2.g(b.c(str));
            eu2 eu2Var = (eu2) yu2VarG.get("instance_name");
            String strA = eu2Var != null ? gu2.h(eu2Var).a() : null;
            if (strA == null) {
                strA = "";
            }
            String strJ0 = j06.J0(100, j06.K0(strA).toString());
            eu2 eu2Var2 = (eu2) yu2VarG.get("categories");
            Iterable iterableF = eu2Var2 != null ? gu2.f(eu2Var2) : null;
            if (iterableF == null) {
                iterableF = lq1.k;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterableF.iterator();
            while (it.hasNext()) {
                try {
                    a65Var2 = gu2.h((eu2) it.next()).a();
                } catch (Throwable th) {
                    a65Var2 = new a65(th);
                }
                if (a65Var2 instanceof a65) {
                    a65Var2 = null;
                }
                String str2 = (String) a65Var2;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            Set setN1 = is0.n1(arrayList);
            wt1 wt1Var = mf5.q;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            wt1Var.getClass();
            int i = 0;
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (x0Var.hasNext()) {
                Object next = x0Var.next();
                if (setN1.contains(((mf5) next).k)) {
                    linkedHashSet.add(next);
                }
            }
            eu2 eu2Var3 = (eu2) yu2VarG.get("engines");
            if (eu2Var3 != null) {
                size = gu2.f(eu2Var3).k.size();
                if (size > 1000) {
                    size = 1000;
                }
            } else {
                size = 0;
            }
            eu2 eu2Var4 = (eu2) yu2VarG.get("locales");
            if (eu2Var4 != null) {
                int size2 = gu2.g(eu2Var4).k.size();
                i = size2 > 1000 ? 1000 : size2;
            }
            a65Var = new gi5(strJ0, size, linkedHashSet, i);
            if (j06.o0(strJ0) || !linkedHashSet.contains(mf5.WEB)) {
                a65Var = null;
            }
        } catch (Throwable th2) {
            a65Var = new a65(th2);
        }
        return (gi5) (a65Var instanceof a65 ? null : a65Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static List c(String str) {
        Object a65Var;
        ?? r5;
        Object a65Var2;
        pt2 pt2VarF;
        Object obj = lq1.k;
        str.getClass();
        try {
            eu2 eu2Var = (eu2) is0.G0(1, gu2.f(b.c(str)));
            if (eu2Var != null) {
                pt2VarF = gu2.f(eu2Var);
            } else {
                r5 = 0;
            }
            if (r5 == 0) {
                r5 = pt2VarF;
                r5 = obj;
            }
            r5 = pt2VarF;
            ArrayList arrayList = new ArrayList();
            Iterator it = r5.iterator();
            while (it.hasNext()) {
                try {
                    a65Var2 = j06.J0(200, j06.K0(gu2.h((eu2) it.next()).a()).toString());
                } catch (Throwable th) {
                    a65Var2 = new a65(th);
                }
                if (a65Var2 instanceof a65) {
                    a65Var2 = null;
                }
                String str2 = (String) a65Var2;
                if (str2 == null || j06.o0(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            a65Var = is0.e1(is0.j1(is0.m1(arrayList)), 8);
        } catch (Throwable th2) {
            a65Var = new a65(th2);
        }
        if (!(a65Var instanceof a65)) {
            obj = a65Var;
        }
        return (List) obj;
    }

    public static String d(yu2 yu2Var, String str) {
        eu2 eu2Var = (eu2) yu2Var.get(str);
        String strA = eu2Var != null ? gu2.h(eu2Var).a() : null;
        return strA == null ? "" : strA;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d5  */
    public static t7 e(yu2 yu2Var, String str) {
        Object a65Var;
        Object next;
        String str2;
        Object a65Var2;
        Long l;
        Object a65Var3;
        Object obj;
        String strD = d(yu2Var, "url");
        try {
            yh2 yh2Var = new yh2();
            yh2Var.d(null, strD);
            a65Var = Boolean.valueOf(ix.f1(new String[]{"http", "https"}).contains(yh2Var.b().a));
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Object obj2 = Boolean.FALSE;
        if (a65Var instanceof a65) {
            a65Var = obj2;
        }
        String str3 = ((Boolean) a65Var).booleanValue() ? strD : null;
        if (str3 == null) {
            return null;
        }
        Iterator it = ix.r0(new String[]{d(yu2Var, "thumbnail"), d(yu2Var, "img_src")}).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (j06.o0((String) next));
        String str4 = (String) next;
        if (str4 != null) {
            if (str != null) {
                try {
                    yh2 yh2Var2 = new yh2();
                    yh2Var2.d(null, str);
                    zh2 zh2VarB = yh2Var2.b();
                    zh2 zh2VarI = zh2VarB.i(str4);
                    if (zh2VarI != null) {
                        if (!qp2.o(zh2VarI.a, "https") || !qp2.o(zh2VarI.d, zh2VarB.d) || zh2VarI.e != zh2VarB.e) {
                            zh2VarI = null;
                        }
                        if (zh2VarI != null) {
                            obj = zh2VarI.i;
                        } else {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                } catch (Throwable th2) {
                    a65Var3 = new a65(th2);
                }
            } else {
                obj = null;
            }
            a65Var3 = obj;
            if (a65Var3 instanceof a65) {
                a65Var3 = null;
            }
            str2 = (String) a65Var3;
        } else {
            str2 = null;
        }
        String strD2 = d(yu2Var, "title");
        if (j06.o0(strD2)) {
            strD2 = str3;
        }
        String strJ0 = j06.J0(300, strD2);
        String strD3 = d(yu2Var, "content");
        Pattern patternCompile = Pattern.compile("<[^>]+>");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strD3).replaceAll(" ");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("\\s+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
        strReplaceAll2.getClass();
        String strJ1 = j06.J0(1000, j06.K0(strReplaceAll2).toString());
        try {
            eu2 eu2Var = (eu2) yu2Var.get("engines");
            if (eu2Var != null) {
                pt2 pt2VarF = gu2.f(eu2Var);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = pt2VarF.k.iterator();
                while (it2.hasNext()) {
                    String strA = gu2.h((eu2) it2.next()).a();
                    if (j06.o0(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        arrayList.add(strA);
                    }
                }
                a65Var2 = is0.L0(is0.j1(is0.m1(arrayList)), null, null, null, null, 63);
            } else {
                a65Var2 = null;
            }
        } catch (Throwable th3) {
            a65Var2 = new a65(th3);
        }
        if (a65Var2 instanceof a65) {
            a65Var2 = null;
        }
        String str5 = (String) a65Var2;
        if (str5 == null) {
            str5 = "";
        }
        String strJ2 = j06.J0(200, str5);
        String strD4 = d(yu2Var, "publishedDate");
        if (j06.o0(strD4)) {
            strD4 = d(yu2Var, "published_date");
        }
        String strJ3 = j06.J0(100, strD4);
        String str6 = !j06.o0(strJ3) ? strJ3 : null;
        String strJ4 = j06.J0(160, d(yu2Var, "author"));
        String str7 = !j06.o0(strJ4) ? strJ4 : null;
        Long lE0 = q06.e0(10, d(yu2Var, "length"));
        if (lE0 != null) {
            long jLongValue = lE0.longValue();
            if (1 > jLongValue || jLongValue >= 604801) {
                l = null;
            } else {
                l = lE0;
            }
        } else {
            l = null;
        }
        String strJ5 = j06.J0(40, d(yu2Var, "resolution"));
        String str8 = !j06.o0(strJ5) ? strJ5 : null;
        String strJ6 = j06.J0(120, d(yu2Var, "source"));
        return new t7(strJ0, str3, strJ1, strJ2, str2, str6, str7, l, str8, !j06.o0(strJ6) ? strJ6 : null);
    }

    public final n7 b(String str, String str2) throws IOException {
        Object a65Var;
        Object a65Var2;
        str.getClass();
        try {
            yu2 yu2VarG = gu2.g(b.c(str));
            eu2 eu2Var = (eu2) yu2VarG.get("results");
            Iterable iterableF = eu2Var != null ? gu2.f(eu2Var) : null;
            if (iterableF == null) {
                iterableF = lq1.k;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterableF.iterator();
            while (it.hasNext()) {
                try {
                    a65Var2 = e(gu2.g((eu2) it.next()), str2);
                } catch (Throwable th) {
                    a65Var2 = new a65(th);
                }
                if (a65Var2 instanceof a65) {
                    a65Var2 = null;
                }
                t7 t7Var = (t7) a65Var2;
                if (t7Var != null) {
                    arrayList.add(t7Var);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((t7) obj).b)) {
                    arrayList2.add(obj);
                }
            }
            List listE1 = is0.e1(arrayList2, 50);
            int i = 0;
            List listQ = hn5.Q(hn5.P(new nj1(new fz1(hn5.O(new i02(ix.r0(new String[]{"corrections", "suggestions"}), new f0(yu2VarG, (byte) 2), ln5.r), new w1((byte) 9)), true, l7.r), new uc5((byte) 27), (byte) 0), 6));
            eu2 eu2Var2 = (eu2) yu2VarG.get("unresponsive_engines");
            if (eu2Var2 != null) {
                int size = gu2.f(eu2Var2).k.size();
                i = size > 100 ? 100 : size;
            }
            a65Var = new n7(listE1, listQ, i);
        } catch (Throwable th2) {
            a65Var = new a65(th2);
        }
        Throwable thA = b65.a(a65Var);
        if (thA == null) {
            return (n7) a65Var;
        }
        throw new IOException("Private search returned invalid JSON.", thA);
    }
}
