package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p8 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ List l;

    public p8(List list, byte b) {
        this.k = b;
        switch (b) {
            case 4:
                qc0 qc0Var = qc0.r;
                this.l = list;
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                vw1 vw1Var = vw1.r;
                this.l = list;
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                wf2 wf2Var = wf2.r;
                this.l = list;
                break;
            case lo8.b /* 10 */:
                x24 x24Var = x24.r;
                this.l = list;
                break;
            case lo8.c /* 12 */:
                hj4 hj4Var = hj4.r;
                this.l = list;
                break;
            case 14:
                hl4 hl4Var = hl4.r;
                this.l = list;
                break;
            case 16:
                di5 di5Var = di5.r;
                this.l = list;
                break;
            case 19:
                lu6 lu6Var = lu6.r;
                this.l = list;
                break;
            default:
                u8 u8Var = u8.r;
                this.l = list;
                break;
        }
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                list.get(((Number) obj).intValue());
                return null;
            case 1:
                list.get(((Number) obj).intValue());
                return null;
            case 2:
                return u8.r.get(list.get(((Number) obj).intValue()));
            case 3:
                list.get(((Number) obj).intValue());
                return null;
            case 4:
                return qc0.r.get(list.get(((Number) obj).intValue()));
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                list.get(((Number) obj).intValue());
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return vw1.r.get(list.get(((Number) obj).intValue()));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                list.get(((Number) obj).intValue());
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return wf2.r.get(list.get(((Number) obj).intValue()));
            case lo8.a /* 9 */:
                list.get(((Number) obj).intValue());
                return null;
            case lo8.b /* 10 */:
                return x24.r.get(list.get(((Number) obj).intValue()));
            case 11:
                list.get(((Number) obj).intValue());
                return null;
            case lo8.c /* 12 */:
                return hj4.r.get(list.get(((Number) obj).intValue()));
            case 13:
                list.get(((Number) obj).intValue());
                return null;
            case 14:
                return hl4.r.get(list.get(((Number) obj).intValue()));
            case xb8.e /* 15 */:
                list.get(((Number) obj).intValue());
                return null;
            case 16:
                return di5.r.get(list.get(((Number) obj).intValue()));
            case 17:
                list.get(((Number) obj).intValue());
                return null;
            case 18:
                list.get(((Number) obj).intValue());
                return null;
            case 19:
                return lu6.r.get(list.get(((Number) obj).intValue()));
            default:
                list.get(((Number) obj).intValue());
                return null;
        }
    }

    public /* synthetic */ p8(List list, byte b, boolean z) {
        this.k = b;
        this.l = list;
    }
}
