package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sl8 {
    public static int a(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            vl3 vl3Var = (vl3) list.get(i3);
            float fU = ip2.u(ip2.r(vl3Var));
            if (fU == 0.0f) {
                int iMin2 = Math.min(vl3Var.w(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, vl3Var.b(iMin2));
            } else if (fU > 0.0f) {
                f += fU;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            vl3 vl3Var2 = (vl3) list.get(i4);
            float fU2 = ip2.u(ip2.r(vl3Var2));
            if (fU2 > 0.0f) {
                iMax = Math.max(iMax, vl3Var2.b(iRound != Integer.MAX_VALUE ? Math.round(iRound * fU2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int b(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            vl3 vl3Var = (vl3) list.get(i4);
            float fU = ip2.u(ip2.r(vl3Var));
            int iW = vl3Var.w(i);
            if (fU == 0.0f) {
                i3 += iW;
            } else if (fU > 0.0f) {
                f += fU;
                iMax = Math.max(iMax, Math.round(iW / fU));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int c(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            vl3 vl3Var = (vl3) list.get(i3);
            float fU = ip2.u(ip2.r(vl3Var));
            if (fU == 0.0f) {
                int iMin2 = Math.min(vl3Var.w(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, vl3Var.V(iMin2));
            } else if (fU > 0.0f) {
                f += fU;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            vl3 vl3Var2 = (vl3) list.get(i4);
            float fU2 = ip2.u(ip2.r(vl3Var2));
            if (fU2 > 0.0f) {
                iMax = Math.max(iMax, vl3Var2.V(iRound != Integer.MAX_VALUE ? Math.round(iRound * fU2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int d(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            vl3 vl3Var = (vl3) list.get(i4);
            float fU = ip2.u(ip2.r(vl3Var));
            int iQ = vl3Var.q(i);
            if (fU == 0.0f) {
                i3 += iQ;
            } else if (fU > 0.0f) {
                f += fU;
                iMax = Math.max(iMax, Math.round(iQ / fU));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int e(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            vl3 vl3Var = (vl3) list.get(i4);
            float fU = ip2.u(ip2.r(vl3Var));
            int iB = vl3Var.b(i);
            if (fU == 0.0f) {
                i3 += iB;
            } else if (fU > 0.0f) {
                f += fU;
                iMax = Math.max(iMax, Math.round(iB / fU));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int f(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            vl3 vl3Var = (vl3) list.get(i3);
            float fU = ip2.u(ip2.r(vl3Var));
            if (fU == 0.0f) {
                int iMin2 = Math.min(vl3Var.b(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, vl3Var.w(iMin2));
            } else if (fU > 0.0f) {
                f += fU;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            vl3 vl3Var2 = (vl3) list.get(i4);
            float fU2 = ip2.u(ip2.r(vl3Var2));
            if (fU2 > 0.0f) {
                iMax = Math.max(iMax, vl3Var2.w(iRound != Integer.MAX_VALUE ? Math.round(iRound * fU2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int g(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            vl3 vl3Var = (vl3) list.get(i4);
            float fU = ip2.u(ip2.r(vl3Var));
            int iV = vl3Var.V(i);
            if (fU == 0.0f) {
                i3 += iV;
            } else if (fU > 0.0f) {
                f += fU;
                iMax = Math.max(iMax, Math.round(iV / fU));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int h(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            vl3 vl3Var = (vl3) list.get(i3);
            float fU = ip2.u(ip2.r(vl3Var));
            if (fU == 0.0f) {
                int iMin2 = Math.min(vl3Var.b(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, vl3Var.q(iMin2));
            } else if (fU > 0.0f) {
                f += fU;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            vl3 vl3Var2 = (vl3) list.get(i4);
            float fU2 = ip2.u(ip2.r(vl3Var2));
            if (fU2 > 0.0f) {
                iMax = Math.max(iMax, vl3Var2.q(iRound != Integer.MAX_VALUE ? Math.round(iRound * fU2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }
}
