package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bw3 {
    public static final /* synthetic */ int o = 0;
    public final String k;
    public final ew3 l;
    public fw3 m;
    public final ax5 n;

    static {
        new LinkedHashMap();
    }

    public bw3(px3 px3Var) {
        LinkedHashMap linkedHashMap = qx3.b;
        this.k = qu2.u(px3Var.getClass());
        ew3 ew3Var = new ew3();
        ew3Var.b = this;
        ew3Var.c = new ArrayList();
        ew3Var.d = new LinkedHashMap();
        this.l = ew3Var;
        this.n = new ax5(0);
    }

    public final Bundle a(Bundle bundle) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.l.d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            ((nv3) entry.getValue()).getClass();
            str.getClass();
        }
        if (bundle != null) {
            bundleB.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                nv3 nv3Var = (nv3) entry2.getValue();
                boolean z = nv3Var.d;
                dx3 dx3Var = nv3Var.a;
                if (!z) {
                    str2.getClass();
                    if (nv3Var.b || !bundleB.containsKey(str2) || !et2.G(str2, bundleB)) {
                        try {
                            dx3Var.a(str2, bundleB);
                        } catch (IllegalStateException unused) {
                        }
                    }
                    lw.e(ps4.m("Wrong argument type for '", str2, "' in argument savedState. ", dx3Var.b(), " expected."));
                    return null;
                }
            }
        }
        return bundleB;
    }

    public final Map b() {
        return il3.Y((LinkedHashMap) this.l.d);
    }

    public aw3 c(kr krVar) {
        boolean zD;
        m35 m35Var;
        nl3 nl3VarC;
        ew3 ew3Var = this.l;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ew3Var.d;
        Uri uri = (Uri) krVar.l;
        ArrayList<zv3> arrayList = (ArrayList) ew3Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        aw3 aw3Var = null;
        for (zv3 zv3Var : arrayList) {
            zv3Var.getClass();
            o36 o36Var = zv3Var.d;
            if (((m35) o36Var.getValue()) == null) {
                zD = true;
            } else if (uri == null) {
                zD = false;
            } else {
                m35 m35Var2 = (m35) o36Var.getValue();
                m35Var2.getClass();
                zD = m35Var2.d(uri.toString());
            }
            if (zD) {
                Bundle bundleD = uri != null ? zv3Var.d(uri, linkedHashMap) : null;
                int iB = zv3Var.b(uri);
                String str = (String) krVar.m;
                boolean z = str != null && str.equals(null);
                if (bundleD == null) {
                    if (z) {
                        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                        if (uri != null && (m35Var = (m35) o36Var.getValue()) != null && (nl3VarC = m35Var.c(uri.toString())) != null) {
                            zv3Var.e(nl3VarC, bundleB, linkedHashMap);
                            if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                                zv3Var.f(uri, bundleB, linkedHashMap);
                            }
                        }
                        if (et2.H(linkedHashMap, new rm1(bundleB, (byte) 14)).isEmpty()) {
                        }
                    }
                }
                aw3 aw3Var2 = new aw3((bw3) ew3Var.b, bundleD, zv3Var.l, iB, z);
                if (aw3Var == null || aw3Var2.compareTo(aw3Var) > 0) {
                    aw3Var = aw3Var2;
                }
            }
        }
        return aw3Var;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof bw3)) {
                ew3 ew3Var = this.l;
                ArrayList arrayList = (ArrayList) ew3Var.c;
                bw3 bw3Var = (bw3) obj;
                ax5 ax5Var = bw3Var.n;
                ew3 ew3Var2 = bw3Var.l;
                boolean zEquals = arrayList.equals((ArrayList) ew3Var2.c);
                ax5 ax5Var2 = this.n;
                if (ax5Var2.e() != ax5Var.e()) {
                    z = false;
                    break;
                }
                Iterator it = ((sz0) hn5.G(new bx5(ax5Var2))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!qp2.o(qp2.z(ax5Var2, iIntValue), qp2.z(ax5Var, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) ew3Var.d;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) ew3Var2.d;
                if (linkedHashMap.size() != linkedHashMap2.size()) {
                    z2 = false;
                    break;
                }
                Iterator it2 = ((Iterable) is0.x0(linkedHashMap.entrySet()).b).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!linkedHashMap2.containsKey(entry.getKey()) || !qp2.o(linkedHashMap2.get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (ew3Var.a != ew3Var2.a || !qp2.o((String) ew3Var.e, (String) ew3Var2.e) || !zEquals || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        ew3 ew3Var = this.l;
        int i = ew3Var.a * 31;
        String str = (String) ew3Var.e;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        Iterator it = ((ArrayList) ew3Var.c).iterator();
        while (it.hasNext()) {
            iHashCode = (((zv3) it.next()).a.hashCode() + (iHashCode * 31)) * 961;
        }
        ax5 ax5Var = this.n;
        ax5Var.getClass();
        if (ax5Var.e() > 0) {
            ax5Var.f(0).getClass();
            zu3.c();
            return 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) ew3Var.d;
        for (String str2 : linkedHashMap.keySet()) {
            int iC = ps4.c(iHashCode * 31, str2, 31);
            Object obj = linkedHashMap.get(str2);
            iHashCode = iC + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("(0x");
        ew3 ew3Var = this.l;
        ew3Var.getClass();
        sb.append(Integer.toHexString(ew3Var.a));
        sb.append(")");
        String str = (String) ew3Var.e;
        if (str != null && !j06.o0(str)) {
            sb.append(" route=");
            sb.append((String) ew3Var.e);
        }
        return sb.toString();
    }
}
