package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xv2 implements z72 {
    public final /* synthetic */ byte k;
    public final yq3 l;

    public /* synthetic */ xv2(yq3 yq3Var, byte b) {
        this.k = b;
        this.l = yq3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        yq3 yq3Var = this.l;
        switch (b) {
            case 0:
                return new yv2(yq3Var);
            case 1:
                ri1 ri1Var = yq3Var.q;
                if (ri1Var == null) {
                    String str = yq3Var.getName().k;
                    str.getClass();
                    lw.x("Dependencies of module ", str, " were not set before querying module content");
                    return null;
                }
                List list = ri1Var.a;
                yq3Var.s0();
                list.contains(yq3Var);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((yq3) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(js0.p0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    le4 le4Var = ((yq3) it2.next()).r;
                    le4Var.getClass();
                    arrayList.add(le4Var);
                }
                return new mx0(arrayList, "CompositeProvider@ModuleDescriptor for " + yq3Var.getName());
            default:
                return yq3Var.N(ey5.i).q;
        }
    }
}
