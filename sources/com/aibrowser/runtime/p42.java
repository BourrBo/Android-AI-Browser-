package com.aibrowser.runtime;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p42 {
    public static final sj3 e = new sj3((byte) 22);
    public ba1 a;
    public LinkedHashMap b;
    public final ci6 c;
    public final HashMap d = new HashMap();

    public p42() {
        a("Courier", new ArrayList(Arrays.asList("CourierNew", "CourierNewPSMT", "LiberationMono", "NimbusMonL-Regu", "DroidSansMono")));
        a("Courier-Bold", new ArrayList(Arrays.asList("CourierNewPS-BoldMT", "CourierNew-Bold", "LiberationMono-Bold", "NimbusMonL-Bold", "DroidSansMono")));
        a("Courier-Oblique", new ArrayList(Arrays.asList("CourierNewPS-ItalicMT", "CourierNew-Italic", "LiberationMono-Italic", "NimbusMonL-ReguObli", "DroidSansMono")));
        a("Courier-BoldOblique", new ArrayList(Arrays.asList("CourierNewPS-BoldItalicMT", "CourierNew-BoldItalic", "LiberationMono-BoldItalic", "NimbusMonL-BoldObli", "DroidSansMono")));
        a("Helvetica", new ArrayList(Arrays.asList("ArialMT", "Arial", "LiberationSans", "NimbusSanL-Regu", "Roboto-Regular")));
        a("Helvetica-Bold", new ArrayList(Arrays.asList("Arial-BoldMT", "Arial-Bold", "LiberationSans-Bold", "NimbusSanL-Bold", "Roboto-Bold")));
        a("Helvetica-Oblique", new ArrayList(Arrays.asList("Arial-ItalicMT", "Arial-Italic", "Helvetica-Italic", "LiberationSans-Italic", "NimbusSanL-ReguItal", "Roboto-Italic")));
        a("Helvetica-BoldOblique", new ArrayList(Arrays.asList("Arial-BoldItalicMT", "Helvetica-BoldItalic", "LiberationSans-BoldItalic", "NimbusSanL-BoldItal", "Roboto-BoldItalic")));
        a("Times-Roman", new ArrayList(Arrays.asList("TimesNewRomanPSMT", "TimesNewRoman", "TimesNewRomanPS", "LiberationSerif", "NimbusRomNo9L-Regu", "Roboto-Regular")));
        a("Times-Bold", new ArrayList(Arrays.asList("TimesNewRomanPS-BoldMT", "TimesNewRomanPS-Bold", "TimesNewRoman-Bold", "LiberationSerif-Bold", "NimbusRomNo9L-Medi", "DroidSerif-Bold", "Roboto-Bold")));
        a("Times-Italic", new ArrayList(Arrays.asList("TimesNewRomanPS-ItalicMT", "TimesNewRomanPS-Italic", "TimesNewRoman-Italic", "LiberationSerif-Italic", "NimbusRomNo9L-ReguItal", "DroidSerif-Italic", "Roboto-Italic")));
        a("Times-BoldItalic", new ArrayList(Arrays.asList("TimesNewRomanPS-BoldItalicMT", "TimesNewRomanPS-BoldItalic", "TimesNewRoman-BoldItalic", "LiberationSerif-BoldItalic", "NimbusRomNo9L-MediItal", "DroidSerif-BoldItalic", "Roboto-BoldItalic")));
        a("Symbol", new ArrayList(Arrays.asList("Symbol", "SymbolMT", "StandardSymL")));
        a("ZapfDingbats", new ArrayList(Arrays.asList("ZapfDingbatsITCbyBT-Regular", "ZapfDingbatsITC", "Dingbats", "MS-Gothic")));
        for (String str : Collections.unmodifiableSet(wx5.a.keySet())) {
            HashMap map = this.d;
            String strReplace = str.replace(" ", "");
            Locale locale = Locale.ENGLISH;
            List list = (List) map.get(strReplace.toLowerCase(locale));
            if ((list == null ? Collections.EMPTY_LIST : list).isEmpty()) {
                a(str, new ArrayList((Collection) this.d.get(((String) wx5.a.get(str)).toLowerCase(locale))));
            }
        }
        try {
            InputStream inputStreamA = pp2.b() ? pp2.a("com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf") : p42.class.getResourceAsStream("/com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf");
            if (inputStreamA != null) {
                this.c = new a46(false, false).d(new BufferedInputStream(inputStreamA));
                return;
            }
            throw new IOException("resource 'com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf' not found");
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static LinkedHashMap b(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            uy1 uy1Var = (uy1) it.next();
            String str = uy1Var.a;
            HashSet hashSet = new HashSet(2);
            hashSet.add(str);
            hashSet.add(str.replace("-", ""));
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                linkedHashMap.put(((String) it2.next()).toLowerCase(Locale.ENGLISH), uy1Var);
            }
        }
        return linkedHashMap;
    }

    public static String f(za4 za4Var) {
        if (za4Var == null) {
            return "Times-Roman";
        }
        boolean z = false;
        if (za4Var.f() != null) {
            String lowerCase = za4Var.f().toLowerCase();
            if (lowerCase.contains("bold") || lowerCase.contains("black") || lowerCase.contains("heavy")) {
                z = true;
            }
        }
        if (za4Var.h(1)) {
            if (z && za4Var.h(64)) {
                return "Courier-BoldOblique";
            }
            if (z) {
                return "Courier-Bold";
            }
            return za4Var.h(64) ? "Courier-Oblique" : "Courier";
        }
        if (za4Var.h(2)) {
            if (z && za4Var.h(64)) {
                return "Times-BoldItalic";
            }
            if (z) {
                return "Times-Bold";
            }
            return za4Var.h(64) ? "Times-Italic" : "Times-Roman";
        }
        if (z && za4Var.h(64)) {
            return "Helvetica-BoldOblique";
        }
        if (z) {
            return "Helvetica-Bold";
        }
        return za4Var.h(64) ? "Helvetica-Oblique" : "Helvetica";
    }

    public final void a(String str, ArrayList arrayList) {
        this.d.put(str.toLowerCase(Locale.ENGLISH), arrayList);
    }

    public final e42 c(int i, String str) {
        if (str == null) {
            return null;
        }
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    ba1 ba1Var = n42.a;
                    synchronized (this) {
                        this.b = b((ArrayList) ba1Var.l);
                        this.a = ba1Var;
                    }
                }
            }
        }
        uy1 uy1VarG = g(i, str);
        if (uy1VarG != null) {
            return uy1VarG.a();
        }
        uy1 uy1VarG2 = g(i, str.replace("-", ""));
        if (uy1VarG2 != null) {
            return uy1VarG2.a();
        }
        List list = (List) this.d.get(str.replace(" ", "").toLowerCase(Locale.ENGLISH));
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uy1 uy1VarG3 = g(i, (String) it.next());
            if (uy1VarG3 != null) {
                return uy1VarG3.a();
            }
        }
        uy1 uy1VarG4 = g(i, str.replace(",", "-"));
        if (uy1VarG4 != null) {
            return uy1VarG4.a();
        }
        uy1 uy1VarG5 = g(i, str.concat("-Regular"));
        if (uy1VarG5 != null) {
            return uy1VarG5.a();
        }
        return null;
    }

    public final e42 d(String str) {
        ni6 ni6Var = (ni6) c(3, str);
        if (ni6Var != null) {
            return ni6Var;
        }
        ci6 ci6Var = (ci6) c(1, str);
        if (ci6Var != null) {
            return ci6Var;
        }
        d54 d54Var = (d54) c(2, str);
        if (d54Var != null) {
            return d54Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0272  */
    /* JADX WARN: Code duplicated, block: B:150:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    public final ih0 e(String str, za4 za4Var, j94 j94Var) {
        boolean z;
        d54 d54Var;
        byte b;
        o42 o42Var;
        ln3 ln3VarG;
        vh0 vh0Var;
        ci0 ci0Var;
        fr2 fr2Var;
        byte b2;
        double d;
        d54 d54Var2 = (d54) c(2, str);
        byte b3 = 0;
        if (d54Var2 != null) {
            return new ih0(d54Var2, null, false);
        }
        byte b4 = 1;
        ci6 ci6Var = (ci6) c(1, str);
        if (ci6Var != null) {
            return new ih0(null, ci6Var, false);
        }
        if (j94Var != null) {
            vh0 vh0Var2 = j94Var.l;
            String str2 = vh0Var2.u0(ci0.j4) + "-" + j94Var.h();
            if (str2.equals("Adobe-GB1") || str2.equals("Adobe-CNS1") || str2.equals("Adobe-Japan1") || str2.equals("Adobe-Korea1")) {
                PriorityQueue priorityQueue = new PriorityQueue(20);
                for (uy1 uy1Var : this.b.values()) {
                    yf yfVar = uy1Var.c;
                    String str3 = uy1Var.a;
                    int i = uy1Var.d;
                    if (yfVar == null) {
                        b = b3;
                        long j = ((((long) uy1Var.g) & 4294967295L) << 32) | (((long) uy1Var.f) & 4294967295L);
                        if ("MalgunGothic-Semilight".equals(str3)) {
                            j &= -1441793;
                        }
                        if ((j94Var.h().equals("GB1") && (j & 262144) == 262144) || ((j94Var.h().equals("CNS1") && (j & 1048576) == 1048576) || ((j94Var.h().equals("Japan1") && (j & 131072) == 131072) || (j94Var.h().equals("Korea1") && ((j & 524288) == 524288 || (j & 2097152) == 2097152))))) {
                            o42Var = new o42(uy1Var);
                            ln3VarG = za4Var.g();
                            vh0Var = za4Var.k;
                            if (ln3VarG != null) {
                                ci0Var = ci0.V1;
                                if (vh0Var.q0(ci0Var, 0.0f) > 0.0f) {
                                    o42Var.k = (1.0d - (((double) (Math.abs(vh0Var.q0(ci0Var, 0.0f) - i) / 100.0f)) * 0.5d)) + o42Var.k;
                                }
                                priorityQueue.add(o42Var);
                            } else {
                                ci0Var = ci0.V1;
                                if (vh0Var.q0(ci0Var, 0.0f) > 0.0f) {
                                    o42Var.k = (1.0d - (((double) (Math.abs(vh0Var.q0(ci0Var, 0.0f) - i) / 100.0f)) * 0.5d)) + o42Var.k;
                                }
                                priorityQueue.add(o42Var);
                            }
                        }
                    } else if (((String) yfVar.m).equals(vh0Var2.u0(ci0.j4)) && ((String) uy1Var.c.n).equals(j94Var.h())) {
                        b = b3;
                        o42Var = new o42(uy1Var);
                        ln3VarG = za4Var.g();
                        vh0Var = za4Var.k;
                        if (ln3VarG != null || (fr2Var = uy1Var.i) == null) {
                            ci0Var = ci0.V1;
                            if (vh0Var.q0(ci0Var, 0.0f) > 0.0f && i > 0) {
                                o42Var.k = (1.0d - (((double) (Math.abs(vh0Var.q0(ci0Var, 0.0f) - i) / 100.0f)) * 0.5d)) + o42Var.k;
                            }
                        } else {
                            byte[] bArr = (byte[]) fr2Var.l;
                            byte[] bArrCopyOfRange = Arrays.copyOfRange((byte[]) za4Var.g().l, 2, 12);
                            byte b5 = bArrCopyOfRange[b];
                            if (b5 == bArr[b]) {
                                if (b5 == 0) {
                                    b2 = b4;
                                    if (str3.toLowerCase().contains("barcode") || str3.startsWith(hy5.K)) {
                                        li0 li0Var = (li0) vh0Var.l0(ci0.P1);
                                        String strF0 = li0Var != null ? li0Var.f0() : null;
                                        if (strF0 == null) {
                                            strF0 = "";
                                        }
                                        String strF = za4Var.f();
                                        String str4 = strF != null ? strF : "";
                                        if (!strF0.startsWith(hy5.K) && !strF0.toLowerCase().contains("barcode") && !str4.startsWith(hy5.K) && !str4.toLowerCase().contains("barcode")) {
                                            b4 = b2;
                                            b3 = b;
                                        }
                                    }
                                } else {
                                    b2 = b4;
                                }
                                byte b6 = bArrCopyOfRange[b2];
                                byte b7 = bArr[b2];
                                byte b8 = 5;
                                if (b6 == b7) {
                                    d = 2.0d;
                                    o42Var.k += 2.0d;
                                } else {
                                    d = 2.0d;
                                    if (b6 >= 2 && b6 <= 5 && b7 >= 2 && b7 <= 5) {
                                        o42Var.k += 1.0d;
                                    } else if (b6 >= 11 && b6 <= 13 && b7 >= 11 && b7 <= 13) {
                                        o42Var.k += 1.0d;
                                    } else if (b6 != 0 && b7 != 0) {
                                        o42Var.k -= 1.0d;
                                    }
                                }
                                byte b9 = bArr[2];
                                if (i == 100) {
                                    b8 = 2;
                                } else if (i == 200) {
                                    b8 = 3;
                                } else if (i == 300) {
                                    b8 = 4;
                                } else if (i != 400) {
                                    if (i == 500) {
                                        b8 = 6;
                                    } else if (i == 600) {
                                        b8 = 7;
                                    } else if (i == 700) {
                                        b8 = 8;
                                    } else if (i != 800) {
                                        b8 = i != 900 ? b : (byte) 10;
                                    } else {
                                        b8 = 9;
                                    }
                                }
                                if (Math.abs(b9 - b8) > 2) {
                                    b9 = b8;
                                }
                                byte b10 = bArrCopyOfRange[2];
                                if (b10 == b9) {
                                    o42Var.k += d;
                                } else {
                                    byte b11 = b2;
                                    if (b10 > b11 && b9 > b11) {
                                        o42Var.k = (1.0d - (((double) Math.abs(b10 - b9)) * 0.5d)) + o42Var.k;
                                    }
                                }
                            }
                        }
                        priorityQueue.add(o42Var);
                    } else {
                        b = b3;
                    }
                    b3 = b;
                    b4 = 1;
                }
                o42 o42Var2 = (o42) priorityQueue.poll();
                if (o42Var2 != null) {
                    e42 e42VarA = o42Var2.l.a();
                    if (e42VarA instanceof d54) {
                        return new ih0((d54) e42VarA, null, true);
                    }
                    d54Var = null;
                    z = true;
                    if (e42VarA != null) {
                        return new ih0(null, e42VarA, true);
                    }
                } else {
                    d54Var = null;
                    z = true;
                }
            } else {
                z = true;
                d54Var = null;
            }
        } else {
            z = true;
            d54Var = null;
        }
        return new ih0(d54Var, this.c, z);
    }

    public final uy1 g(int i, String str) {
        if (str.contains("+")) {
            str = str.substring(str.indexOf(43) + 1);
        }
        uy1 uy1Var = (uy1) this.b.get(str.toLowerCase(Locale.ENGLISH));
        if (uy1Var == null || uy1Var.b != i) {
            return null;
        }
        return uy1Var;
    }

    public final qh0 h(String str, za4 za4Var) {
        e42 e42VarD = d(str);
        byte b = 2;
        if (e42VarD != null) {
            return new qh0(e42VarD, false, b);
        }
        e42 e42VarD2 = d(f(za4Var));
        if (e42VarD2 == null) {
            e42VarD2 = this.c;
        }
        return new qh0(e42VarD2, true, b);
    }

    public final qh0 i(String str, za4 za4Var) {
        boolean z = true;
        ci6 ci6Var = (ci6) c(1, str);
        byte b = 2;
        if (ci6Var != null) {
            return new qh0(ci6Var, false, b);
        }
        ci6 ci6Var2 = (ci6) c(1, f(za4Var));
        if (ci6Var2 == null) {
            ci6Var2 = this.c;
        }
        return new qh0(ci6Var2, z, b);
    }
}
