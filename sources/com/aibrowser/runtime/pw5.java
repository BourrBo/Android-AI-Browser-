package com.aibrowser.runtime;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pw5 implements qw5, yv5, f42, rs8, eo1 {
    public final /* synthetic */ byte k;

    public /* synthetic */ pw5(byte b) {
        this.k = b;
    }

    public static String g(String str) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((str.startsWith("Windows 9") ? runtime.exec("command.com /c echo %windir%") : runtime.exec("cmd.exe /c echo %windir%")).getInputStream(), io0.a));
        String line = bufferedReader.readLine();
        bufferedReader.close();
        return line;
    }

    @Override // com.aibrowser.runtime.f42
    public ArrayList a() {
        String strG;
        ArrayList arrayList = new ArrayList();
        try {
            strG = System.getProperty("env.windir");
        } catch (SecurityException unused) {
            strG = null;
        }
        String property = System.getProperty("os.name");
        if (strG == null) {
            try {
                strG = g(property);
            } catch (IOException | SecurityException unused2) {
            }
        }
        if (strG != null && strG.length() > 2) {
            if (strG.endsWith("/")) {
                strG = strG.substring(0, strG.length() - 1);
            }
            StringBuilder sb = new StringBuilder(strG);
            String str = File.separator;
            File file = new File(ps4.n(sb, str, "FONTS"));
            if (file.exists() && file.canRead()) {
                arrayList.add(file);
            }
            File file2 = new File(ps4.n(new StringBuilder(strG.substring(0, 2)), str, "PSFONTS"));
            if (!file2.exists() || !file2.canRead()) {
                break;
                break;
            }
            arrayList.add(file2);
            break;
        }
        String str2 = property.endsWith("NT") ? "WINNT" : "WINDOWS";
        for (char c = 'C'; c <= 'E'; c = (char) (c + 1)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c);
            sb2.append(":");
            String str3 = File.separator;
            sb2.append(str3);
            sb2.append(str2);
            sb2.append(str3);
            sb2.append("FONTS");
            File file3 = new File(sb2.toString());
            try {
                if (file3.exists() && file3.canRead()) {
                    arrayList.add(file3);
                    break;
                }
            } catch (SecurityException unused3) {
            }
        }
        for (char c2 = 'C'; c2 <= 'E'; c2 = (char) (c2 + 1)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(c2);
            sb3.append(":");
            File file4 = new File(ps4.n(sb3, File.separator, "PSFONTS"));
            try {
                if (file4.exists() && file4.canRead()) {
                    arrayList.add(file4);
                    break;
                }
            } catch (SecurityException unused4) {
            }
        }
        try {
            String str4 = System.getenv("LOCALAPPDATA");
            if (str4 != null && !str4.isEmpty()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str4);
                String str5 = File.separator;
                sb4.append(str5);
                sb4.append("Microsoft");
                sb4.append(str5);
                sb4.append("Windows");
                sb4.append(str5);
                sb4.append("Fonts");
                File file5 = new File(sb4.toString());
                if (file5.exists() && file5.canRead()) {
                    arrayList.add(file5);
                }
            }
        } catch (SecurityException unused5) {
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.eo1
    public do1 b(Context context, String str, co1 co1Var) {
        do1 do1Var = new do1((byte) 0);
        int iB = co1Var.b(context, str);
        do1Var.b = iB;
        if (iB != 0) {
            do1Var.d = -1;
            return do1Var;
        }
        int iA = co1Var.a(context, str, true);
        do1Var.c = iA;
        if (iA != 0) {
            do1Var.d = 1;
        }
        return do1Var;
    }

    public void c(wn wnVar, wn wnVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = wnVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((jn) it.next()).e());
        }
        Iterator it2 = wnVar2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((jn) it2.next()).e());
        }
    }

    @Override // com.aibrowser.runtime.rs8
    public Object d(Object obj) {
        et8 et8Var = (et8) obj;
        z56 z56Var = new z56(et8Var.k, et8Var.l, et8Var.m, et8Var.n, null);
        md8.b(et8Var.o, new qd5((byte) 6));
        return z56Var;
    }

    public zr5 e(o oVar, ui6 ui6Var, boolean z, int i, boolean z2) {
        ui6 ui6VarB0;
        vg1 vg1Var = (vg1) oVar.m;
        zj6 zj6VarF = f(new jy5(vg1Var.v0(), yp6.m), oVar, null, i);
        s43 s43VarB = zj6VarF.b();
        s43VarB.getClass();
        zr5 zr5VarA = r98.a(s43VarB);
        if (zo8.a(zr5VarA)) {
            return zr5VarA;
        }
        zj6VarF.a();
        c(zr5VarA.getAnnotations(), ao.a(ui6Var));
        if (!zo8.a(zr5VarA)) {
            if (zo8.a(zr5VarA)) {
                ui6VarB0 = zr5VarA.n0();
            } else {
                ui6 ui6VarN0 = zr5VarA.n0();
                d14 d14Var = ui6.l;
                ui6VarN0.getClass();
                if (ui6Var.isEmpty() && ui6VarN0.isEmpty()) {
                    ui6VarB0 = ui6Var;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) d14Var.l).values();
                    collectionValues.getClass();
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        zn znVar = (zn) ui6Var.k.get(iIntValue);
                        zn znVar2 = (zn) ui6VarN0.k.get(iIntValue);
                        if (znVar != null) {
                            if (znVar2 != null) {
                                wn ynVar = znVar.a;
                                wn wnVar = znVar2.a;
                                ynVar.getClass();
                                wnVar.getClass();
                                if (ynVar.isEmpty()) {
                                    ynVar = wnVar;
                                } else if (!wnVar.isEmpty()) {
                                    ynVar = new yn(new wn[]{ynVar, wnVar});
                                }
                                znVar = new zn(ynVar);
                            }
                            znVar2 = znVar;
                        } else if (znVar2 == null) {
                            znVar2 = null;
                        } else if (znVar != null) {
                            wn ynVar2 = znVar2.a;
                            wn wnVar2 = znVar.a;
                            ynVar2.getClass();
                            wnVar2.getClass();
                            if (ynVar2.isEmpty()) {
                                ynVar2 = wnVar2;
                            } else if (!wnVar2.isEmpty()) {
                                ynVar2 = new yn(new wn[]{ynVar2, wnVar2});
                            }
                            znVar2 = new zn(ynVar2);
                        }
                        if (znVar2 != null) {
                            arrayList.add(znVar2);
                        }
                    }
                    ui6VarB0 = d14.B0(arrayList);
                }
            }
            zr5VarA = r98.e(zr5VarA, null, ui6VarB0, 1);
        }
        zr5 zr5VarI = lk6.i(zr5VarA, z);
        if (!z2) {
            return zr5VarI;
        }
        e2 e2Var = vg1Var.r;
        e2Var.getClass();
        return kw7.d(zr5VarI, yo8.d(tm3.b, ui6Var, e2Var, (List) oVar.n, z));
    }

    public zj6 f(zj6 zj6Var, o oVar, tj6 tj6Var, int i) {
        yp6 yp6VarD;
        vg1 vg1Var = (vg1) oVar.m;
        if (i > 100) {
            bv1.k("Too deep recursion while expanding type alias ", vg1Var.getName());
            return null;
        }
        if (zj6Var.c()) {
            tj6Var.getClass();
            return lk6.j(tj6Var);
        }
        s43 s43VarB = zj6Var.b();
        s43VarB.getClass();
        zi6 zi6VarO0 = s43VarB.o0();
        zi6VarO0.getClass();
        pq0 pq0VarA = zi6VarO0.A();
        zj6 zj6Var2 = pq0VarA instanceof tj6 ? (zj6) ((Map) oVar.o).get(pq0VarA) : null;
        int i2 = 0;
        yp6 yp6Var = yp6.m;
        if (zj6Var2 == null) {
            zr5 zr5VarA = r98.a(zj6Var.b().r0());
            if (!zo8.a(zr5VarA) && lk6.c(zr5VarA, dj6.t, null)) {
                zi6 zi6VarO1 = zr5VarA.o0();
                pq0 pq0VarA2 = zi6VarO1.A();
                zi6VarO1.g().size();
                zr5VarA.m0().size();
                if (!(pq0VarA2 instanceof tj6)) {
                    if (!(pq0VarA2 instanceof vg1)) {
                        zr5 zr5VarH = h(zr5VarA, oVar, i);
                        gk6.d(zr5VarH);
                        for (Object obj : zr5VarH.m0()) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                qp2.l0();
                                throw null;
                            }
                            zj6 zj6Var3 = (zj6) obj;
                            if (!zj6Var3.c()) {
                                s43 s43VarB2 = zj6Var3.b();
                                s43VarB2.getClass();
                                if (!lk6.c(s43VarB2, dj6.s, null)) {
                                }
                            }
                            i2 = i3;
                        }
                        return new jy5(zr5VarH, zj6Var.a());
                    }
                    vg1 vg1Var2 = (vg1) pq0VarA2;
                    if (oVar.A(vg1Var2)) {
                        String str = vg1Var2.getName().k;
                        str.getClass();
                        return new jy5(xu1.c(vu1.p, str), yp6Var);
                    }
                    List listM0 = zr5VarA.m0();
                    ArrayList arrayList = new ArrayList(js0.p0(listM0, 10));
                    for (Object obj2 : listM0) {
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            qp2.l0();
                            throw null;
                        }
                        arrayList.add(f((zj6) obj2, oVar, (tj6) zi6VarO1.g().get(i2), i + 1));
                        i2 = i4;
                    }
                    List listG = vg1Var2.r.g();
                    ArrayList arrayList2 = new ArrayList(js0.p0(listG, 10));
                    Iterator it = listG.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((tj6) it.next()).s0());
                    }
                    return new jy5(kw7.d(e(new o(oVar, vg1Var2, arrayList, il3.X(is0.p1(arrayList2, arrayList)), (byte) 22), zr5VarA.n0(), zr5VarA.p0(), i + 1, false), h(zr5VarA, oVar, i)), zj6Var.a());
                }
            }
            return zj6Var;
        }
        if (zj6Var2.c()) {
            tj6Var.getClass();
            return lk6.j(tj6Var);
        }
        pn6 pn6VarR0 = zj6Var2.b().r0();
        yp6 yp6VarA = zj6Var2.a();
        yp6VarA.getClass();
        yp6 yp6VarA2 = zj6Var.a();
        yp6VarA2.getClass();
        if (yp6VarA2 != yp6VarA && yp6VarA2 != yp6Var && yp6VarA == yp6Var) {
            yp6VarA = yp6VarA2;
        }
        if (tj6Var == null || (yp6VarD = tj6Var.D()) == null) {
            yp6VarD = yp6Var;
        }
        if (yp6VarD == yp6VarA || yp6VarD == yp6Var || yp6VarA != yp6Var) {
            yp6Var = yp6VarA;
        }
        c(s43VarB.getAnnotations(), pn6VarR0.getAnnotations());
        zr5 zr5VarI = lk6.i(r98.a(pn6VarR0), s43VarB.p0());
        ui6 ui6VarN0 = s43VarB.n0();
        if (!zo8.a(zr5VarI)) {
            if (zo8.a(zr5VarI)) {
                ui6VarN0 = zr5VarI.n0();
            } else {
                ui6 ui6VarN1 = zr5VarI.n0();
                ui6VarN0.getClass();
                d14 d14Var = ui6.l;
                ui6VarN1.getClass();
                if (!ui6VarN0.isEmpty() || !ui6VarN1.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) d14Var.l).values();
                    collectionValues.getClass();
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        zn znVar = (zn) ui6VarN0.k.get(iIntValue);
                        zn znVar2 = (zn) ui6VarN1.k.get(iIntValue);
                        if (znVar != null) {
                            if (znVar2 != null) {
                                wn ynVar = znVar.a;
                                wn wnVar = znVar2.a;
                                ynVar.getClass();
                                wnVar.getClass();
                                if (ynVar.isEmpty()) {
                                    ynVar = wnVar;
                                } else if (!wnVar.isEmpty()) {
                                    ynVar = new yn(new wn[]{ynVar, wnVar});
                                }
                                znVar = new zn(ynVar);
                            }
                            znVar2 = znVar;
                        } else if (znVar2 == null) {
                            znVar2 = null;
                        } else if (znVar != null) {
                            wn ynVar2 = znVar2.a;
                            wn wnVar2 = znVar.a;
                            ynVar2.getClass();
                            wnVar2.getClass();
                            if (ynVar2.isEmpty()) {
                                ynVar2 = wnVar2;
                            } else if (!wnVar2.isEmpty()) {
                                ynVar2 = new yn(new wn[]{ynVar2, wnVar2});
                            }
                            znVar2 = new zn(ynVar2);
                        }
                        if (znVar2 != null) {
                            arrayList3.add(znVar2);
                        }
                    }
                    ui6VarN0 = d14.B0(arrayList3);
                }
            }
            zr5VarI = r98.e(zr5VarI, null, ui6VarN0, 1);
        }
        return new jy5(zr5VarI, yp6Var);
    }

    public zr5 h(zr5 zr5Var, o oVar, int i) {
        zi6 zi6VarO0 = zr5Var.o0();
        List listM0 = zr5Var.m0();
        ArrayList arrayList = new ArrayList(js0.p0(listM0, 10));
        int i2 = 0;
        for (Object obj : listM0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                qp2.l0();
                throw null;
            }
            zj6 zj6Var = (zj6) obj;
            zj6 zj6VarF = f(zj6Var, oVar, (tj6) zi6VarO0.g().get(i2), i + 1);
            if (!zj6VarF.c()) {
                zj6VarF = new jy5(lk6.h(zj6VarF.b(), zj6Var.b().p0()), zj6VarF.a());
            }
            arrayList.add(zj6VarF);
            i2 = i3;
        }
        return r98.e(zr5Var, arrayList, null, 2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x003b A[RETURN] */
    @Override // com.aibrowser.runtime.yv5
    public boolean j(Object obj, Object obj2) {
        a96 a96Var = (a96) obj;
        a96 a96Var2 = (a96) obj2;
        if (a96Var == null || a96Var2 == null) {
            if ((a96Var == null) ^ (a96Var2 == null)) {
                return false;
            }
            return true;
        }
        if (a96Var.a == a96Var2.a && qp2.o(a96Var.b, a96Var2.b) && a96Var.c == a96Var2.c && a96Var.d == a96Var2.d && a96Var.e == a96Var2.e) {
            return true;
        }
        return false;
    }

    public String toString() {
        switch (this.k) {
            case 0:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }
}
