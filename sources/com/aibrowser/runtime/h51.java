package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class h51 extends x26 implements o82 {
    public final /* synthetic */ byte k = 1;
    public byte l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h51(wj5 wj5Var, Object obj, pg6 pg6Var, g11 g11Var) {
        super(2, g11Var);
        this.p = wj5Var;
        this.m = obj;
        this.q = pg6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.q;
        switch (b) {
            case 0:
                h51 h51Var = new h51((List) this.p, (ArrayList) obj2, g11Var);
                h51Var.o = obj;
                return h51Var;
            case 1:
                return new h51((wj5) this.p, this.m, (pg6) obj2, g11Var);
            default:
                h51 h51Var2 = new h51((z72) obj2, g11Var);
                h51Var2.o = obj;
                return h51Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((h51) create(obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((h51) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                ((h51) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31.k;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0249 A[PHI: r11 r18 r25
  0x0249: PHI (r11v7 com.aibrowser.runtime.e31) = (r11v5 com.aibrowser.runtime.e31), (r11v11 com.aibrowser.runtime.e31) binds: [B:113:0x0246, B:50:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0249: PHI (r18v8 com.aibrowser.runtime.nm6) = (r18v3 com.aibrowser.runtime.nm6), (r18v9 com.aibrowser.runtime.nm6) binds: [B:113:0x0246, B:50:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0249: PHI (r25v5 float) = (r25v1 float), (r25v6 float) binds: [B:113:0x0246, B:50:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x025f  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:16:0x0046, B:27:0x008c, B:24:0x007b, B:29:0x0096, B:10:0x002c, B:19:0x0064), top: B:145:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0175  */
    /* JADX WARN: Code duplicated, block: B:77:0x018b A[PHI: r11
  0x018b: PHI (r11v5 com.aibrowser.runtime.e31) = (r11v3 com.aibrowser.runtime.e31), (r11v4 com.aibrowser.runtime.e31), (r11v10 com.aibrowser.runtime.e31) binds: [B:63:0x0156, B:75:0x0187, B:51:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0199  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.aibrowser.runtime.d45] */
    /* JADX WARN: Type inference failed for: r5v22, types: [com.aibrowser.runtime.d45, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v24, types: [com.aibrowser.runtime.d45, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v26, types: [com.aibrowser.runtime.d45] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0094 -> B:24:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x0012
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 738
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.h51.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h51(z72 z72Var, g11 g11Var) {
        super(2, g11Var);
        this.q = z72Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h51(List list, ArrayList arrayList, g11 g11Var) {
        super(2, g11Var);
        this.p = list;
        this.q = arrayList;
    }
}
