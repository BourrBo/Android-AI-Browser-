package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface ab5 extends AutoCloseable {
    String F(int i);

    default int U() {
        return (int) getLong(0);
    }

    boolean Y();

    void c(long j, int i);

    void f(int i, byte[] bArr);

    void g(int i);

    byte[] getBlob(int i);

    int getColumnCount();

    String getColumnName(int i);

    long getLong(int i);

    boolean isNull(int i);

    void k();

    void reset();

    void u(int i, String str);

    default boolean v() {
        return getLong(0) != 0;
    }
}
