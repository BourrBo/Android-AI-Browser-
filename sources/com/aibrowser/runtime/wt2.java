package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wt2 implements r14 {
    public static final wt2 b = new wt2(0);
    public static final /* synthetic */ wt2 c = new wt2(1);
    public static final /* synthetic */ wt2 d = new wt2(2);
    public static final /* synthetic */ wt2 e = new wt2(3);
    public static final /* synthetic */ wt2 f = new wt2(4);
    public final /* synthetic */ byte a;

    public /* synthetic */ wt2(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                yt2 yt2Var = zt2.e;
                throw new er1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                s14 s14Var = (s14) obj2;
                s14Var.a(bk7.f, entry.getKey());
                s14Var.a(bk7.g, entry.getValue());
                return;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                s14 s14Var2 = (s14) obj2;
                s14Var2.a(ek7.f, entry2.getKey());
                s14Var2.a(ek7.g, entry2.getValue());
                return;
            case 3:
                throw new er1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                throw new er1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                Map.Entry entry3 = (Map.Entry) obj;
                s14 s14Var3 = (s14) obj2;
                s14Var3.a(qq7.f, entry3.getKey());
                s14Var3.a(qq7.g, entry3.getValue());
                return;
            default:
                throw new er1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
