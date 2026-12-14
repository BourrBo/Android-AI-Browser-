package com.aibrowser.runtime;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iy3 {
    public static final SparseArray k;
    public static final /* synthetic */ iy3[] l;

    /* JADX INFO: Fake field, exist only in values array */
    iy3 EF1;

    static {
        iy3 iy3Var = new iy3("MOBILE", 0);
        iy3 iy3Var2 = new iy3("WIFI", 1);
        iy3 iy3Var3 = new iy3("MOBILE_MMS", 2);
        iy3 iy3Var4 = new iy3("MOBILE_SUPL", 3);
        iy3 iy3Var5 = new iy3("MOBILE_DUN", 4);
        iy3 iy3Var6 = new iy3("MOBILE_HIPRI", 5);
        iy3 iy3Var7 = new iy3("WIMAX", 6);
        iy3 iy3Var8 = new iy3("BLUETOOTH", 7);
        iy3 iy3Var9 = new iy3("DUMMY", 8);
        iy3 iy3Var10 = new iy3("ETHERNET", 9);
        iy3 iy3Var11 = new iy3("MOBILE_FOTA", 10);
        iy3 iy3Var12 = new iy3("MOBILE_IMS", 11);
        iy3 iy3Var13 = new iy3("MOBILE_CBS", 12);
        iy3 iy3Var14 = new iy3("WIFI_P2P", 13);
        iy3 iy3Var15 = new iy3("MOBILE_IA", 14);
        iy3 iy3Var16 = new iy3("MOBILE_EMERGENCY", 15);
        iy3 iy3Var17 = new iy3("PROXY", 16);
        iy3 iy3Var18 = new iy3("VPN", 17);
        iy3 iy3Var19 = new iy3("NONE", 18);
        l = new iy3[]{iy3Var, iy3Var2, iy3Var3, iy3Var4, iy3Var5, iy3Var6, iy3Var7, iy3Var8, iy3Var9, iy3Var10, iy3Var11, iy3Var12, iy3Var13, iy3Var14, iy3Var15, iy3Var16, iy3Var17, iy3Var18, iy3Var19};
        SparseArray sparseArray = new SparseArray();
        k = sparseArray;
        sparseArray.put(0, iy3Var);
        sparseArray.put(1, iy3Var2);
        sparseArray.put(2, iy3Var3);
        sparseArray.put(3, iy3Var4);
        sparseArray.put(4, iy3Var5);
        sparseArray.put(5, iy3Var6);
        sparseArray.put(6, iy3Var7);
        sparseArray.put(7, iy3Var8);
        sparseArray.put(8, iy3Var9);
        sparseArray.put(9, iy3Var10);
        sparseArray.put(10, iy3Var11);
        sparseArray.put(11, iy3Var12);
        sparseArray.put(12, iy3Var13);
        sparseArray.put(13, iy3Var14);
        sparseArray.put(14, iy3Var15);
        sparseArray.put(15, iy3Var16);
        sparseArray.put(16, iy3Var17);
        sparseArray.put(17, iy3Var18);
        sparseArray.put(-1, iy3Var19);
    }

    public static iy3 valueOf(String str) {
        return (iy3) Enum.valueOf(iy3.class, str);
    }

    public static iy3[] values() {
        return (iy3[]) l.clone();
    }
}
