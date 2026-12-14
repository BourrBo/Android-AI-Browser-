package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yh {
    public final zz4 a;

    public yh(zz4 zz4Var, yh yhVar) {
        this.a = zz4Var;
    }

    public static rd3 a(yi2 yi2Var) {
        g56 g56Var = yi2Var.c;
        Object context = g56Var instanceof bb2 ? ((bb2) g56Var).getView().getContext() : yi2Var.a;
        while (!(context instanceof od3)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((od3) context).m();
    }

    public static boolean c(yi2 yi2Var, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (!((Boolean) ji8.a(yi2Var, bj2.g)).booleanValue()) {
                return false;
            }
            g56 g56Var = yi2Var.c;
            if (g56Var instanceof bb2) {
                View view = ((bb2) g56Var).getView();
                if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                    return false;
                }
            }
        }
        return true;
    }

    public ym3 b(yi2 yi2Var, xm3 xm3Var, jt5 jt5Var, dd5 dd5Var) {
        ym3 ym3Var;
        boolean zC;
        int iAbs;
        ym3 ym3Var2;
        aj0 aj0Var = yi2Var.i;
        rr4 rr4Var = yi2Var.q;
        if (aj0Var.k) {
            e05 e05VarC = this.a.c();
            if (e05VarC != null) {
                synchronized (e05VarC.c) {
                    try {
                        i05 i05Var = (i05) ((j05) e05VarC.a.c).a.get(xm3Var);
                        ym3Var = i05Var != null ? new ym3(i05Var.a, i05Var.b) : null;
                        if (ym3Var == null) {
                            oa oaVar = e05VarC.b;
                            ArrayList arrayList = (ArrayList) ((LinkedHashMap) oaVar.m).get(xm3Var);
                            if (arrayList == null) {
                                ym3Var = null;
                            } else {
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i >= size) {
                                        ym3Var2 = null;
                                        break;
                                    }
                                    l05 l05Var = (l05) arrayList.get(i);
                                    ni2 ni2Var = (ni2) l05Var.a.get();
                                    ym3Var2 = ni2Var != null ? new ym3(ni2Var, l05Var.b) : null;
                                    if (ym3Var2 != null) {
                                        break;
                                    }
                                    i++;
                                }
                                oaVar.a();
                                ym3Var = ym3Var2;
                            }
                        }
                        if (ym3Var != null && !ym3Var.a.d()) {
                            synchronized (e05VarC.c) {
                                j05 j05Var = (j05) e05VarC.a.c;
                                Object objRemove = j05Var.a.remove(xm3Var);
                                if (objRemove != null) {
                                    j05Var.c = j05Var.b() - j05Var.c(xm3Var, objRemove);
                                    j05Var.a(xm3Var, objRemove, null);
                                }
                                if (objRemove != null) {
                                }
                                if (((LinkedHashMap) e05VarC.b.m).remove(xm3Var) != null) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                ym3Var = null;
            }
            if (ym3Var != null) {
                ni2 ni2Var2 = ym3Var.a;
                z40 z40Var = ni2Var2 instanceof z40 ? (z40) ni2Var2 : null;
                if (z40Var == null) {
                    zC = true;
                } else {
                    Bitmap.Config config = z40Var.a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    zC = c(yi2Var, config);
                }
                if (zC) {
                    String str = (String) xm3Var.b.get("coil#size");
                    if (str == null) {
                        Object obj = ym3Var.b.get("coil#is_sampled");
                        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                        if ((bool != null ? bool.booleanValue() : false) || (!qp2.o(jt5Var, jt5.c) && rr4Var != rr4.l)) {
                            int iB = ni2Var2.b();
                            int iA = ni2Var2.a();
                            jt5 jt5Var2 = ni2Var2 instanceof z40 ? (jt5) ji8.a(yi2Var, aj2.b) : jt5.c;
                            wh1 wh1Var = jt5Var.a;
                            int i2 = wh1Var instanceof uh1 ? ((uh1) wh1Var).a : Integer.MAX_VALUE;
                            wh1 wh1Var2 = jt5Var2.a;
                            int iMin = Math.min(i2, wh1Var2 instanceof uh1 ? ((uh1) wh1Var2).a : Integer.MAX_VALUE);
                            wh1 wh1Var3 = jt5Var.b;
                            int i3 = wh1Var3 instanceof uh1 ? ((uh1) wh1Var3).a : Integer.MAX_VALUE;
                            wh1 wh1Var4 = jt5Var2.b;
                            int iMin2 = Math.min(i3, wh1Var4 instanceof uh1 ? ((uh1) wh1Var4).a : Integer.MAX_VALUE);
                            double d = ((double) iMin) / ((double) iB);
                            double d2 = ((double) iMin2) / ((double) iA);
                            int iOrdinal = ((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? dd5.l : dd5Var).ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    bv1.p();
                                    return null;
                                }
                                if (d < d2) {
                                    iAbs = Math.abs(iMin - iB);
                                } else {
                                    iAbs = Math.abs(iMin2 - iA);
                                    d = d2;
                                }
                            } else if (d > d2) {
                                iAbs = Math.abs(iMin - iB);
                            } else {
                                iAbs = Math.abs(iMin2 - iA);
                                d = d2;
                            }
                            if (iAbs > 1) {
                                int iOrdinal2 = rr4Var.ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 != 1) {
                                        bv1.p();
                                        return null;
                                    }
                                    if (d <= 1.0d) {
                                    }
                                } else if (d == 1.0d) {
                                }
                            }
                        }
                        return ym3Var;
                    }
                    if (str.equals(jt5Var.toString())) {
                        return ym3Var;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    public xm3 d(yi2 yi2Var, Object obj, a74 a74Var, pc2 pc2Var) {
        String str;
        String strF;
        aj0 aj0Var = yi2Var.i;
        Map map = yi2Var.d;
        if (aj0Var != aj0.DISABLED) {
            List list = this.a.d.c;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    gh4 gh4Var = (gh4) list.get(i);
                    zh zhVar = (zh) gh4Var.k;
                    if (((gy2) gh4Var.l).L(obj)) {
                        zhVar.getClass();
                        switch (zhVar.a) {
                            case 0:
                                vn6 vn6Var = (vn6) obj;
                                if (!qp2.o(vn6Var.c, "android.resource")) {
                                    str = null;
                                } else {
                                    Configuration configuration = a74Var.a.getResources().getConfiguration();
                                    Bitmap.Config[] configArr = dp6.a;
                                    str = vn6Var + ":" + (configuration.uiMode & 48);
                                }
                                break;
                            case 1:
                                vn6 vn6Var2 = (vn6) obj;
                                String str2 = vn6Var2.c;
                                if (!(str2 == null || str2.equals("file")) || vn6Var2.e == null) {
                                    str = null;
                                } else {
                                    Bitmap.Config[] configArr2 = dp6.a;
                                    if ((qp2.o(vn6Var2.c, "file") && qp2.o(is0.F0(ea8.g(vn6Var2)), "android_asset")) || !((Boolean) ji8.b(a74Var, aj2.c)).booleanValue() || (strF = ea8.f(vn6Var2)) == null) {
                                        str = null;
                                    } else {
                                        ty1 ty1Var = a74Var.f;
                                        String str3 = pj4.l;
                                        str = vn6Var2 + "-" + ty1Var.D(zs8.F0(strF)).f;
                                    }
                                }
                                break;
                            default:
                                str = ((vn6) obj).a;
                                break;
                        }
                        if (str != null) {
                        }
                    }
                    i++;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                if (((List) ji8.a(yi2Var, aj2.a)).isEmpty()) {
                    return new xm3(str, map);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("coil#size", a74Var.b.toString());
                return new xm3(str, linkedHashMap);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x004b  */
    public a74 e(yi2 yi2Var, jt5 jt5Var) {
        boolean z;
        Context context = yi2Var.a;
        dd5 dd5Var = yi2Var.p;
        rr4 rr4Var = yi2Var.q;
        ty1 ty1Var = yi2Var.e;
        aj0 aj0Var = yi2Var.i;
        aj0 aj0Var2 = yi2Var.j;
        aj0 aj0Var3 = yi2Var.k;
        k3 k3Var = bj2.b;
        Bitmap.Config config = (Bitmap.Config) ji8.a(yi2Var, k3Var);
        k3 k3Var2 = bj2.h;
        boolean zBooleanValue = ((Boolean) ji8.a(yi2Var, k3Var2)).booleanValue();
        k3 k3Var3 = aj2.a;
        if (((List) ji8.a(yi2Var, k3Var3)).isEmpty()) {
            z = true;
        } else {
            if (ix.s0((Bitmap.Config) ji8.a(yi2Var, k3Var), dp6.a)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z2 = ((Bitmap.Config) ji8.a(yi2Var, k3Var)) != Bitmap.Config.HARDWARE || c(yi2Var, (Bitmap.Config) ji8.a(yi2Var, k3Var));
        if (!z || !z2) {
            config = Bitmap.Config.ARGB_8888;
        }
        boolean z3 = zBooleanValue && ((List) ji8.a(yi2Var, k3Var3)).isEmpty() && config != Bitmap.Config.ALPHA_8;
        LinkedHashMap linkedHashMap = new LinkedHashMap(il3.V(yi2Var.t.n.a, yi2Var.r.a));
        if (config != ((Bitmap.Config) ji8.a(yi2Var, k3Var))) {
            if (config != null) {
                linkedHashMap.put(k3Var, config);
            } else {
                linkedHashMap.remove(k3Var);
            }
        }
        if (z3 != ((Boolean) ji8.a(yi2Var, k3Var2)).booleanValue()) {
            linkedHashMap.put(k3Var2, Boolean.valueOf(z3));
        }
        return new a74(context, jt5Var, dd5Var, rr4Var, null, ty1Var, aj0Var, aj0Var2, aj0Var3, new cx1(gd8.b(linkedHashMap)));
    }

    public yh(zz4 zz4Var) {
        this.a = zz4Var;
    }
}
