package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ki6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li6 b;

    public /* synthetic */ ki6(li6 li6Var, byte b) {
        this.a = b;
        this.b = li6Var;
    }

    public static final void a(fe2 fe2Var, String str, String str2) {
        fe2Var.getClass();
        str.getClass();
        str2.getClass();
        ArrayList arrayList = fe2Var.a;
        arrayList.add(str);
        arrayList.add(j06.K0(str2).toString());
    }

    public static final he2 b(fe2 fe2Var) {
        fe2Var.getClass();
        return new he2((String[]) fe2Var.a.toArray(new String[0]));
    }

    public static final String c(he2 he2Var, int i) {
        he2Var.getClass();
        String str = (String) ix.O0(i * 2, he2Var.k);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i + ']');
    }

    public static final fe2 d(he2 he2Var) {
        he2Var.getClass();
        fe2 fe2Var = new fe2();
        String[] strArr = he2Var.k;
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        fe2Var.a.addAll(listAsList);
        return fe2Var;
    }

    public static final String e(he2 he2Var, int i) {
        he2Var.getClass();
        String str = (String) ix.O0((i * 2) + 1, he2Var.k);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i + ']');
    }

    public static final void g(String str) {
        str.getClass();
        if (str.length() <= 0) {
            lw.n("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                rl3.u(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = sb4.R0.concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final void h(String str, String str2) {
        str.getClass();
        str2.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                rl3.u(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = sb4.R0.concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(kz6.m(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:245:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:248:0x07c0 A[Catch: IOException -> 0x0807, TryCatch #0 {IOException -> 0x0807, blocks: (B:246:0x07b4, B:248:0x07c0, B:249:0x07de), top: B:307:0x07b4 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x07de A[Catch: IOException -> 0x0807, TRY_LEAVE, TryCatch #0 {IOException -> 0x0807, blocks: (B:246:0x07b4, B:248:0x07c0, B:249:0x07de), top: B:307:0x07b4 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a27 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:248:0x07c0, please report this as an issue */
    /* JADX WARN: Unexpected iteration count in SwitchBreakVisitor. Please report as an issue */
    public void f(List list) {
        Iterator it;
        Number number;
        Number number2;
        String str;
        li6 li6VarU;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next instanceof do0) {
                do0 do0Var = (do0) next;
                it = it2;
                ArrayList arrayList3 = null;
                switch (this.a) {
                    case 0:
                        li6 li6Var = this.b;
                        ArrayList arrayList4 = li6Var.i;
                        PointF pointF = li6Var.g;
                        String str2 = li6Var.c;
                        String str3 = li6Var.b;
                        li6Var.k++;
                        String str4 = (String) do0.b.get(do0Var.a);
                        if ("rmoveto".equals(str4)) {
                            if (arrayList2.size() >= 2) {
                                if (li6Var.h) {
                                    arrayList4.add(new PointF(((Number) arrayList2.get(0)).floatValue(), ((Number) arrayList2.get(1)).floatValue()));
                                } else {
                                    li6Var.e((Number) arrayList2.get(0), (Number) arrayList2.get(1));
                                }
                            }
                        } else if ("vmoveto".equals(str4)) {
                            if (!arrayList2.isEmpty()) {
                                if (li6Var.h) {
                                    arrayList4.add(new PointF(0.0f, ((Number) arrayList2.get(0)).floatValue()));
                                } else {
                                    li6Var.e(0, (Number) arrayList2.get(0));
                                }
                            }
                        } else if ("hmoveto".equals(str4)) {
                            if (!arrayList2.isEmpty()) {
                                if (li6Var.h) {
                                    arrayList4.add(new PointF(((Number) arrayList2.get(0)).floatValue(), 0.0f));
                                } else {
                                    li6Var.e((Number) arrayList2.get(0), 0);
                                }
                            }
                        } else if ("rlineto".equals(str4)) {
                            if (arrayList2.size() >= 2) {
                                li6Var.d((Number) arrayList2.get(0), (Number) arrayList2.get(1));
                            }
                        } else if ("hlineto".equals(str4)) {
                            if (!arrayList2.isEmpty()) {
                                li6Var.d((Number) arrayList2.get(0), 0);
                            }
                        } else if ("vlineto".equals(str4)) {
                            if (!arrayList2.isEmpty()) {
                                li6Var.d(0, (Number) arrayList2.get(0));
                            }
                        } else if ("rrcurveto".equals(str4)) {
                            if (arrayList2.size() >= 6) {
                                li6Var.f((Number) arrayList2.get(0), (Number) arrayList2.get(1), (Number) arrayList2.get(2), (Number) arrayList2.get(3), (Number) arrayList2.get(4), (Number) arrayList2.get(5));
                            }
                        } else if ("closepath".equals(str4)) {
                            if (li6Var.d.isEmpty()) {
                                Log.w("PdfBox-Android", "closepath without initial moveTo in font " + str3 + ", glyph " + str2);
                            } else {
                                li6Var.d.close();
                            }
                            li6Var.d.moveTo(pointF.x, pointF.y);
                        } else if ("sbw".equals(str4)) {
                            if (arrayList2.size() >= 3) {
                                li6Var.f = new PointF(((Number) arrayList2.get(0)).floatValue(), ((Number) arrayList2.get(1)).floatValue());
                                li6Var.e = ((Number) arrayList2.get(2)).intValue();
                                pointF.set(li6Var.f);
                            }
                        } else if ("hsbw".equals(str4)) {
                            if (arrayList2.size() >= 2) {
                                li6Var.f = new PointF(((Number) arrayList2.get(0)).floatValue(), 0.0f);
                                li6Var.e = ((Number) arrayList2.get(1)).intValue();
                                pointF.set(li6Var.f);
                            }
                        } else if ("vhcurveto".equals(str4)) {
                            if (arrayList2.size() >= 4) {
                                li6Var.f(0, (Number) arrayList2.get(0), (Number) arrayList2.get(1), (Number) arrayList2.get(2), (Number) arrayList2.get(3), 0);
                            }
                        } else if ("hvcurveto".equals(str4)) {
                            if (arrayList2.size() >= 4) {
                                li6Var.f((Number) arrayList2.get(0), 0, (Number) arrayList2.get(1), (Number) arrayList2.get(2), 0, (Number) arrayList2.get(3));
                            }
                        } else if ("seac".equals(str4)) {
                            if (arrayList2.size() >= 5) {
                                Number number3 = (Number) arrayList2.get(0);
                                Number number4 = (Number) arrayList2.get(1);
                                Number number5 = (Number) arrayList2.get(2);
                                Number number6 = (Number) arrayList2.get(3);
                                Number number7 = (Number) arrayList2.get(4);
                                mi6 mi6Var = li6Var.a;
                                String str5 = (String) ((HashMap) ay5.d.a).get(Integer.valueOf(number6.intValue()));
                                if (str5 == null) {
                                    str5 = ".notdef";
                                }
                                try {
                                    try {
                                        number = number3;
                                        try {
                                            number2 = number4;
                                            try {
                                                li6Var.d.op(mi6Var.u(str5).a(), Path.Op.UNION);
                                            } catch (IOException unused) {
                                                Log.w("PdfBox-Android", "invalid seac character in glyph " + str2 + " of font " + str3);
                                            }
                                        } catch (IOException unused2) {
                                            number2 = number4;
                                            Log.w("PdfBox-Android", "invalid seac character in glyph " + str2 + " of font " + str3);
                                            String str6 = (String) ((HashMap) ay5.d.a).get(Integer.valueOf(number7.intValue()));
                                            str = str6 != null ? str6 : ".notdef";
                                            li6VarU = mi6Var.u(str);
                                            if (li6Var.d == li6VarU.a()) {
                                                Log.w("PdfBox-Android", "Path for " + str5 + " and for accent " + str + " are same, ignored");
                                            } else {
                                                g6.e((li6Var.f.x + number2.floatValue()) - number.floatValue(), li6Var.f.y + number5.floatValue());
                                                li6Var.d.op(li6VarU.a(), Path.Op.UNION);
                                            }
                                            arrayList = arrayList3;
                                            arrayList2.clear();
                                            if (arrayList != null) {
                                                arrayList2.addAll(arrayList);
                                            }
                                            it2 = it;
                                        }
                                    } catch (IOException unused3) {
                                        number = number3;
                                    }
                                    li6VarU = mi6Var.u(str);
                                    if (li6Var.d == li6VarU.a()) {
                                        Log.w("PdfBox-Android", "Path for " + str5 + " and for accent " + str + " are same, ignored");
                                    } else {
                                        g6.e((li6Var.f.x + number2.floatValue()) - number.floatValue(), li6Var.f.y + number5.floatValue());
                                        li6Var.d.op(li6VarU.a(), Path.Op.UNION);
                                    }
                                } catch (IOException unused4) {
                                    Log.w("PdfBox-Android", "invalid seac character in glyph " + str2 + " of font " + str3);
                                }
                                String str7 = (String) ((HashMap) ay5.d.a).get(Integer.valueOf(number7.intValue()));
                                if (str7 != null) {
                                }
                            }
                            break;
                        } else if ("setcurrentpoint".equals(str4)) {
                            if (arrayList2.size() >= 2) {
                                pointF.set(((Number) arrayList2.get(0)).floatValue(), ((Number) arrayList2.get(1)).floatValue());
                            }
                        } else if ("callothersubr".equals(str4)) {
                            if (!arrayList2.isEmpty()) {
                                int iIntValue = ((Number) arrayList2.get(0)).intValue();
                                if (iIntValue == 0) {
                                    li6Var.h = false;
                                    if (arrayList4.size() < 7) {
                                        StringBuilder sbR = ps4.r("flex without moveTo in font ", str3, ", glyph ", str2, ", command ");
                                        sbR.append(li6Var.k);
                                        Log.w("PdfBox-Android", sbR.toString());
                                    } else {
                                        PointF pointF2 = (PointF) arrayList4.get(0);
                                        pointF2.set(pointF.x + pointF2.x, pointF.y + pointF2.y);
                                        PointF pointF3 = (PointF) arrayList4.get(1);
                                        pointF3.set(pointF2.x + pointF3.x, pointF2.y + pointF3.y);
                                        pointF3.set(pointF3.x - pointF.x, pointF3.y - pointF.y);
                                        PointF pointF4 = (PointF) arrayList4.get(1);
                                        PointF pointF5 = (PointF) arrayList4.get(2);
                                        PointF pointF6 = (PointF) arrayList4.get(3);
                                        li6Var.f(Float.valueOf(pointF4.x), Float.valueOf(pointF4.y), Float.valueOf(pointF5.x), Float.valueOf(pointF5.y), Float.valueOf(pointF6.x), Float.valueOf(pointF6.y));
                                        PointF pointF7 = (PointF) arrayList4.get(4);
                                        PointF pointF8 = (PointF) arrayList4.get(5);
                                        PointF pointF9 = (PointF) arrayList4.get(6);
                                        li6Var.f(Float.valueOf(pointF7.x), Float.valueOf(pointF7.y), Float.valueOf(pointF8.x), Float.valueOf(pointF8.y), Float.valueOf(pointF9.x), Float.valueOf(pointF9.y));
                                        arrayList4.clear();
                                    }
                                } else if (iIntValue == 1) {
                                    li6Var.h = true;
                                } else {
                                    Log.w("PdfBox-Android", "Invalid callothersubr parameter: " + iIntValue);
                                }
                            }
                        } else if ("div".equals(str4)) {
                            if (arrayList2.size() >= 2) {
                                float fFloatValue = ((Number) ps4.e(2, arrayList2)).floatValue() / ((Number) ps4.e(1, arrayList2)).floatValue();
                                ArrayList arrayList5 = new ArrayList(arrayList2);
                                arrayList5.remove(arrayList5.size() - 1);
                                arrayList5.remove(arrayList5.size() - 1);
                                arrayList5.add(Float.valueOf(fFloatValue));
                                arrayList3 = arrayList5;
                            }
                        } else if (!"hstem".equals(str4) && !"vstem".equals(str4) && !"hstem3".equals(str4) && !"vstem3".equals(str4) && !"dotsection".equals(str4) && !"endchar".equals(str4)) {
                            if ("return".equals(str4) || "callsubr".equals(str4)) {
                                StringBuilder sbR2 = ps4.r("Unexpected charstring command: ", str4, " in glyph ", str2, " of font ");
                                sbR2.append(str3);
                                Log.w("PdfBox-Android", sbR2.toString());
                            } else if (str4 == null) {
                                Log.w("PdfBox-Android", "Unknown charstring command: " + do0Var.a + " in glyph " + str2 + " of font " + str3);
                            } else {
                                lw.n("Unhandled command: ".concat(str4));
                            }
                        }
                        break;
                    default:
                        pi6 pi6Var = (pi6) this.b;
                        pi6Var.k++;
                        String str8 = (String) do0.c.get(do0Var.a);
                        if (!"hstem".equals(str8)) {
                            if ("vstem".equals(str8)) {
                                pi6Var.i(arrayList2, arrayList2.size() % 2 != 0);
                            } else if ("vmoveto".equals(str8)) {
                                List listI = pi6Var.i(arrayList2, arrayList2.size() > 1);
                                if (pi6Var.n > 0) {
                                    pi6Var.j();
                                }
                                pi6Var.n++;
                                pi6Var.g(listI, do0Var);
                            } else if ("rlineto".equals(str8)) {
                                pi6Var.h(pi6.n(2, arrayList2), do0Var);
                            } else if ("hlineto".equals(str8)) {
                                pi6Var.l(arrayList2, true);
                            } else if ("vlineto".equals(str8)) {
                                pi6Var.l(arrayList2, false);
                            } else if ("rrcurveto".equals(str8)) {
                                pi6Var.h(pi6.n(6, arrayList2), do0Var);
                            } else if ("endchar".equals(str8)) {
                                List listI2 = pi6Var.i(arrayList2, arrayList2.size() == 5 || arrayList2.size() == 1);
                                pi6Var.j();
                                if (listI2.size() == 4) {
                                    listI2.add(0, 0);
                                    pi6Var.g(listI2, new do0(12, 6));
                                } else {
                                    pi6Var.g(listI2, do0Var);
                                }
                            } else if ("rmoveto".equals(str8)) {
                                List listI3 = pi6Var.i(arrayList2, arrayList2.size() > 2);
                                if (pi6Var.n > 0) {
                                    pi6Var.j();
                                }
                                pi6Var.n++;
                                pi6Var.g(listI3, do0Var);
                            } else if ("hmoveto".equals(str8)) {
                                List listI4 = pi6Var.i(arrayList2, arrayList2.size() > 1);
                                if (pi6Var.n > 0) {
                                    pi6Var.j();
                                }
                                pi6Var.n++;
                                pi6Var.g(listI4, do0Var);
                            } else if ("vhcurveto".equals(str8)) {
                                pi6Var.k(arrayList2, false);
                            } else if ("hvcurveto".equals(str8)) {
                                pi6Var.k(arrayList2, true);
                            } else if ("hflex".equals(str8)) {
                                if (arrayList2.size() >= 7) {
                                    pi6Var.h(Arrays.asList(Arrays.asList((Number) arrayList2.get(0), 0, (Number) arrayList2.get(1), (Number) arrayList2.get(2), (Number) arrayList2.get(3), 0), Arrays.asList((Number) arrayList2.get(4), 0, (Number) arrayList2.get(5), Float.valueOf(-((Number) arrayList2.get(2)).floatValue()), (Number) arrayList2.get(6), 0)), new do0(8));
                                }
                            } else if ("flex".equals(str8)) {
                                pi6Var.h(Arrays.asList(arrayList2.subList(0, 6), arrayList2.subList(6, 12)), new do0(8));
                            } else if ("hflex1".equals(str8)) {
                                if (arrayList2.size() >= 9) {
                                    pi6Var.h(Arrays.asList(Arrays.asList((Number) arrayList2.get(0), (Number) arrayList2.get(1), (Number) arrayList2.get(2), (Number) arrayList2.get(3), (Number) arrayList2.get(4), 0), Arrays.asList((Number) arrayList2.get(5), 0, (Number) arrayList2.get(6), (Number) arrayList2.get(7), (Number) arrayList2.get(8), 0)), new do0(8));
                                }
                            } else if ("flex1".equals(str8)) {
                                int iIntValue2 = 0;
                                int iIntValue3 = 0;
                                for (int i = 0; i < 5; i++) {
                                    int i2 = i * 2;
                                    iIntValue2 += ((Number) arrayList2.get(i2)).intValue();
                                    iIntValue3 += ((Number) arrayList2.get(i2 + 1)).intValue();
                                }
                                pi6Var.h(Arrays.asList(arrayList2.subList(0, 6), Arrays.asList((Number) arrayList2.get(6), (Number) arrayList2.get(7), (Number) arrayList2.get(8), (Number) arrayList2.get(9), Math.abs(iIntValue2) > Math.abs(iIntValue3) ? (Number) arrayList2.get(10) : Integer.valueOf(-iIntValue2), Math.abs(iIntValue2) > Math.abs(iIntValue3) ? Integer.valueOf(-iIntValue3) : (Number) arrayList2.get(10))), new do0(8));
                            } else if ("hstemhm".equals(str8)) {
                                pi6Var.i(arrayList2, arrayList2.size() % 2 != 0);
                            } else if ("hintmask".equals(str8) || "cntrmask".equals(str8)) {
                                pi6Var.i(arrayList2, arrayList2.size() % 2 != 0).isEmpty();
                            } else if ("vstemhm".equals(str8)) {
                                pi6Var.i(arrayList2, arrayList2.size() % 2 != 0);
                            } else if ("rcurveline".equals(str8)) {
                                if (arrayList2.size() >= 2) {
                                    pi6Var.h(pi6.n(6, arrayList2.subList(0, arrayList2.size() - 2)), new do0(8));
                                    pi6Var.g(arrayList2.subList(arrayList2.size() - 2, arrayList2.size()), new do0(5));
                                }
                            } else if ("rlinecurve".equals(str8)) {
                                if (arrayList2.size() >= 6) {
                                    pi6Var.h(pi6.n(2, arrayList2.subList(0, arrayList2.size() - 6)), new do0(5));
                                    pi6Var.g(arrayList2.subList(arrayList2.size() - 6, arrayList2.size()), new do0(8));
                                }
                            } else if ("vvcurveto".equals(str8)) {
                                pi6Var.m(arrayList2, false);
                            } else if ("hhcurveto".equals(str8)) {
                                pi6Var.m(arrayList2, true);
                            } else {
                                pi6Var.g(arrayList2, do0Var);
                            }
                            break;
                        } else {
                            pi6Var.i(arrayList2, arrayList2.size() % 2 != 0);
                            break;
                        }
                        break;
                }
                arrayList = arrayList3;
                arrayList2.clear();
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                }
            } else {
                it = it2;
                arrayList2.add((Number) next);
            }
            it2 = it;
        }
    }
}
