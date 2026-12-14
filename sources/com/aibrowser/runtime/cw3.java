package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cw3 {
    public final px3 a;
    public final int b;
    public final String c;
    public final LinkedHashMap d;
    public final ArrayList e;
    public final LinkedHashMap f;

    public cw3(px3 px3Var, gy2 gy2Var, Map map) {
        String str;
        int iP = gy2Var != null ? fo2.p(qu2.H(gy2Var)) : -1;
        if (gy2Var != null) {
            zz2 zz2VarH = qu2.H(gy2Var);
            if (zz2VarH instanceof np4) {
                gy2 gy2VarA = qd8.a(((np4) zz2VarH).d());
                throw new IllegalArgumentException(ps4.l("Cannot generate route pattern from polymorphic class ", gy2VarA != null ? gy2VarA.C() : null, ". Routes can only be generated from concrete classes or objects."));
            }
            u51 u51Var = new u51(zz2VarH);
            v5 v5Var = new v5(u51Var, (byte) 2);
            int iE = zz2VarH.d().e();
            for (int i = 0; i < iE; i++) {
                String strF = zz2VarH.d().f(i);
                dx3 dx3VarL = fo2.l(zz2VarH.d().i(i), map);
                if (dx3VarL == null) {
                    lw.n(fo2.I(strF, zz2VarH.d().i(i).a(), zz2VarH.d().a(), map.toString()));
                    throw null;
                }
                v5Var.f(Integer.valueOf(i), strF, dx3VarL);
            }
            str = ((String) u51Var.l) + ((String) u51Var.m) + ((String) u51Var.n);
        } else {
            str = null;
        }
        this.a = px3Var;
        this.b = iP;
        this.c = str;
        this.d = new LinkedHashMap();
        this.e = new ArrayList();
        this.f = new LinkedHashMap();
        if (gy2Var != null) {
            zz2 zz2VarH2 = qu2.H(gy2Var);
            if (zz2VarH2 instanceof np4) {
                lw.v("Cannot generate NavArguments for polymorphic serializer ", zz2VarH2, ". Arguments can only be generated from concrete classes or objects.");
                throw null;
            }
            int iE2 = zz2VarH2.d().e();
            ArrayList<iv3> arrayList = new ArrayList(iE2);
            for (int i2 = 0; i2 < iE2; i2++) {
                String strF2 = zz2VarH2.d().f(i2);
                strF2.getClass();
                nn5 nn5VarI = zz2VarH2.d().i(i2);
                boolean zC = nn5VarI.c();
                dx3 dx3VarL2 = fo2.l(nn5VarI, map);
                if (dx3VarL2 == null) {
                    lw.n(fo2.I(strF2, nn5VarI.a(), zz2VarH2.d().a(), map.toString()));
                    throw null;
                }
                arrayList.add(new iv3(strF2, new nv3(dx3VarL2, zC, zz2VarH2.d().k(i2))));
            }
            for (iv3 iv3Var : arrayList) {
                this.d.put(iv3Var.a, iv3Var.b);
            }
        }
    }

    public bw3 a() {
        bw3 bw3VarB = b();
        bw3VarB.getClass();
        ew3 ew3Var = bw3VarB.l;
        for (Map.Entry entry : this.d.entrySet()) {
            String str = (String) entry.getKey();
            nv3 nv3Var = (nv3) entry.getValue();
            str.getClass();
            nv3Var.getClass();
            ew3Var.getClass();
            ((LinkedHashMap) ew3Var.d).put(str, nv3Var);
        }
        for (final zv3 zv3Var : this.e) {
            zv3Var.getClass();
            ew3Var.getClass();
            final byte b = 1;
            ArrayList arrayListH = et2.H((LinkedHashMap) ew3Var.d, new k82() { // from class: com.aibrowser.runtime.dw3
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    boolean zContains;
                    byte b2 = b;
                    zv3 zv3Var2 = zv3Var;
                    String str2 = (String) obj;
                    switch (b2) {
                        case 0:
                            str2.getClass();
                            zContains = zv3Var2.c().contains(str2);
                            break;
                        default:
                            str2.getClass();
                            zContains = zv3Var2.c().contains(str2);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListH.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + zv3Var.a + " can't be used to open destination " + ((bw3) ew3Var.b) + ".\nFollowing required arguments are missing: " + arrayListH).toString());
            }
            ((ArrayList) ew3Var.c).add(zv3Var);
        }
        Iterator it = this.f.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            ((Number) entry2.getKey()).intValue();
            entry2.getValue().getClass();
            zu3.c();
            return null;
        }
        String str2 = this.c;
        if (str2 != null) {
            ew3Var.getClass();
            if (j06.o0(str2)) {
                lw.n("Cannot have an empty route");
                return null;
            }
            String strConcat = "android-app://androidx.navigation/".concat(str2);
            final zv3 zv3Var2 = new zv3(strConcat);
            final byte b2 = 0;
            ArrayList arrayListH2 = et2.H((LinkedHashMap) ew3Var.d, new k82() { // from class: com.aibrowser.runtime.dw3
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    boolean zContains;
                    byte b3 = b2;
                    zv3 zv3Var3 = zv3Var2;
                    String str3 = (String) obj;
                    switch (b3) {
                        case 0:
                            str3.getClass();
                            zContains = zv3Var3.c().contains(str3);
                            break;
                        default:
                            str3.getClass();
                            zContains = zv3Var3.c().contains(str3);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListH2.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str2 + "\" for destination " + ((bw3) ew3Var.b) + ". Following required arguments are missing: " + arrayListH2).toString());
            }
            ew3Var.f = new o36(new ai(strConcat, (byte) 17));
            ew3Var.a = strConcat.hashCode();
            ew3Var.e = str2;
        }
        int i = this.b;
        if (i != -1) {
            ew3Var.a = i;
        }
        return bw3VarB;
    }

    public bw3 b() {
        return this.a.a();
    }
}
