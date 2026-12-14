package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o76 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ cm3 o;

    public /* synthetic */ o76(ArrayList arrayList, cm3 cm3Var, int i, ArrayList arrayList2) {
        this.k = (byte) 2;
        this.l = arrayList;
        this.o = cm3Var;
        this.m = i;
        this.n = arrayList2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.n;
        cm3 cm3Var = this.o;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                r76 r76Var = (r76) obj3;
                um4 um4Var = (um4) obj2;
                tm4 tm4Var = (tm4) obj;
                r76Var.j1(tm4Var, this.m, um4Var.k, r76Var.D.d().n, cm3Var.getLayoutDirection());
                tm4.i(tm4Var, um4Var, -r76Var.H.a.g(), 0);
                break;
            case 1:
                r76 r76Var2 = (r76) obj3;
                um4 um4Var2 = (um4) obj2;
                tm4 tm4Var2 = (tm4) obj;
                r76Var2.j1(tm4Var2, this.m, um4Var2.l, r76Var2.D.d().n, cm3Var.getLayoutDirection());
                tm4.i(tm4Var2, um4Var2, 0, -r76Var2.H.a.g());
                break;
            default:
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                tm4 tm4Var3 = (tm4) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    List list = (List) arrayList.get(i);
                    int size2 = list.size();
                    int[] iArr = new int[size2];
                    int i2 = 0;
                    while (i2 < size2) {
                        iArr[i2] = ((um4) list.get(i2)).k + (i2 < list.size() + (-1) ? cm3Var.B0(8.0f) : 0);
                        i2++;
                    }
                    int[] iArr2 = new int[size2];
                    if (cm3Var.getLayoutDirection() == p53.k) {
                        int i3 = 0;
                        for (int i4 = 0; i4 < size2; i4++) {
                            i3 += iArr[i4];
                        }
                        int i5 = this.m - i3;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < size2) {
                            int i8 = iArr[i6];
                            iArr2[i7] = i5;
                            i5 += i8;
                            i6++;
                            i7++;
                        }
                    } else {
                        int i9 = 0;
                        for (int i10 = size2 - 1; -1 < i10; i10--) {
                            int i11 = iArr[i10];
                            iArr2[i10] = i9;
                            i9 += i11;
                        }
                    }
                    int size3 = list.size();
                    for (int i12 = 0; i12 < size3; i12++) {
                        tm4.f(tm4Var3, (um4) list.get(i12), iArr2[i12], ((Number) arrayList2.get(i)).intValue());
                    }
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ o76(r76 r76Var, int i, um4 um4Var, cm3 cm3Var, byte b) {
        this.k = b;
        this.l = r76Var;
        this.m = i;
        this.n = um4Var;
        this.o = cm3Var;
    }
}
