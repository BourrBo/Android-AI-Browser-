package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class de6 extends pd5 implements Runnable {
    public final long p;

    public de6(long j, h11 h11Var) {
        super(h11Var, h11Var.getContext());
        this.p = j;
    }

    @Override // com.aibrowser.runtime.m0, com.aibrowser.runtime.kt2
    public final String Y() {
        return super.Y() + "(timeMillis=" + this.p + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        u21 u21Var = this.n;
        he.Y(u21Var);
        String str = ((z21) u21Var.b0(z21.l)) != null ? "Room Invalidation Tracker Refresh" : null;
        String string = "Timed out waiting for " + this.p + " ms";
        if (str != null) {
            StringBuilder sb = new StringBuilder("Coroutine \"");
            sb.append(str);
            sb.append("\" ");
            if (string.length() > 0) {
                string = Character.toLowerCase(string.charAt(0)) + string.substring(1);
            }
            sb.append(string);
            string = sb.toString();
        }
        s(new ce6(string, this));
    }
}
