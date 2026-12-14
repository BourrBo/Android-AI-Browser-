package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u40 extends a62 {
    public final /* synthetic */ byte l = 2;
    public Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u40(n34 n34Var, wd0 wd0Var) {
        super(wd0Var);
        this.m = n34Var;
    }

    @Override // com.aibrowser.runtime.a62, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.l) {
            case 1:
                ((ni0) this.m).l.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // com.aibrowser.runtime.a62, com.aibrowser.runtime.ow5
    public long l(id0 id0Var, long j) throws Exception {
        switch (this.l) {
            case 0:
                try {
                    return super.l(id0Var, j);
                } catch (Exception e) {
                    this.m = e;
                    throw e;
                }
            case 1:
            default:
                return super.l(id0Var, j);
            case 2:
                try {
                    return super.l(id0Var, j);
                } catch (IOException e2) {
                    ((n34) this.m).n = e2;
                    throw e2;
                }
        }
    }

    public /* synthetic */ u40(ow5 ow5Var) {
        super(ow5Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u40(ow5 ow5Var, ni0 ni0Var) {
        super(ow5Var);
        this.m = ni0Var;
    }
}
