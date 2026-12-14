package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bv1 implements kl0, gr5 {
    public static final bv1 k = new bv1();

    public static /* synthetic */ void b() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void c(int i, int i2) {
        throw new IllegalArgumentException("Callable expects " + i + ((Object) " arguments, but ") + i2 + ((Object) " were provided."));
    }

    public static /* synthetic */ void d(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void e(int i, int i2, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(("No parameter with index " + i + '+' + i2 + ((Object) " (name=") + obj + ((Object) " type=") + obj2 + ((Object) ") in ") + obj3).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(int i, Object obj, String str) {
        throw new IllegalArgumentException(str + obj + ((char) i));
    }

    public static /* synthetic */ void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static void h(p64 p64Var, List list) throws gp3 {
        throw new gp3("Operator " + p64Var.a + " has too few operands: " + list);
    }

    public static /* synthetic */ void i(Object obj, Object obj2) {
        throw new w16("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void j(String str, long j, Object obj, long j2) throws IOException {
        throw new IOException(str + j + obj + j2);
    }

    public static /* synthetic */ void k(String str, Object obj) {
        throw new AssertionError(str + obj);
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2) throws ProtocolException {
        throw new ProtocolException(str + obj + ((Object) " at ") + obj2);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3) {
        throw new h31(str + obj + obj2 + obj3 + ')');
    }

    public static /* synthetic */ void n(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void o(StringBuilder sb, Object obj, Object obj2) {
        sb.append('/');
        sb.append(obj);
        sb.append(' ');
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void p() {
        throw new lu0();
    }

    public static /* synthetic */ void q(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void r(String str, Object obj) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void s(String str, Object obj, Object obj2, Object obj3) {
        throw new h31(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void t() {
        throw new lu0();
    }

    public static /* synthetic */ void u(String str, Object obj) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void v(String str, Object obj, Object obj2, Object obj3) throws IOException {
        throw new IOException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void w(String str, Object obj) {
        throw new h31(str + obj);
    }

    public static /* synthetic */ void x(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void y(String str, Object obj) {
        throw new h31(str + obj);
    }

    public static /* synthetic */ void z(String str, Object obj) {
        throw new AssertionError(str + obj);
    }

    @Override // com.aibrowser.runtime.gr5
    public boolean a() {
        return false;
    }

    @Override // com.aibrowser.runtime.kl0
    public void cancel() {
    }
}
