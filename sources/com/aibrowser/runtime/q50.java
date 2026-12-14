package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q50 extends bh4 {
    public final s85 b;
    public final x75 c;
    public final yt0 d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public q50(s85 s85Var, Object obj, x75 x75Var, String[] strArr, byte b) {
        this.e = b;
        this.f = obj;
        this.b = s85Var;
        this.c = x75Var;
        this.d = new yt0(strArr, this, new ce3(3, this, q50.class, "convertRows", "convertRows(Landroidx/room/RoomRawQuery;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 0));
    }

    @Override // com.aibrowser.runtime.bh4
    public final Object c(wg4 wg4Var, h11 h11Var) {
        return this.d.e(wg4Var, h11Var);
    }
}
