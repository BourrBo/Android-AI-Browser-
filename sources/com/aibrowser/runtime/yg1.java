package com.aibrowser.runtime;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yg1 {
    public final AssetManager a;
    public final Executor b;
    public final eu4 c;
    public final byte[] d;
    public final File e;
    public final String f;
    public boolean g = false;
    public zg1[] h;
    public byte[] i;

    public yg1(AssetManager assetManager, Executor executor, eu4 eu4Var, String str, File file) {
        this.a = assetManager;
        this.b = executor;
        this.c = eu4Var;
        this.f = str;
        this.e = file;
        int i = Build.VERSION.SDK_INT;
        this.d = i >= 31 ? js7.a : (i == 29 || i == 30) ? js7.b : null;
    }

    public final boolean a() {
        if (this.d == null) {
            d(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        File file = this.e;
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    d(4, null);
                    return false;
                }
            } catch (IOException unused) {
                d(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            d(4, null);
            return false;
        }
        this.g = true;
        return true;
    }

    public final FileInputStream b(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.c.d();
            return null;
        }
    }

    public final yg1 c() {
        FileInputStream fileInputStreamB;
        zg1[] zg1VarArrH;
        AssetManager assetManager = this.a;
        eu4 eu4Var = this.c;
        yg1 yg1Var = null;
        if (!this.g) {
            lw.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return null;
        }
        byte[] bArr = this.d;
        if (bArr != null) {
            try {
                fileInputStreamB = b(assetManager, "dexopt/baseline.prof");
            } catch (FileNotFoundException e) {
                eu4Var.f(6, e);
                fileInputStreamB = null;
            } catch (IOException e2) {
                eu4Var.f(7, e2);
                fileInputStreamB = null;
            }
            try {
                if (fileInputStreamB != null) {
                    try {
                        try {
                            if (!Arrays.equals(gs7.a, ah8.b(fileInputStreamB, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            zg1VarArrH = gs7.h(fileInputStreamB, ah8.b(fileInputStreamB, 4), this.f);
                            try {
                                fileInputStreamB.close();
                            } catch (IOException e3) {
                                eu4Var.f(7, e3);
                            }
                            this.h = zg1VarArrH;
                        } catch (IOException e4) {
                            eu4Var.f(7, e4);
                            try {
                                fileInputStreamB.close();
                            } catch (IOException e5) {
                                eu4Var.f(7, e5);
                            }
                            zg1VarArrH = null;
                        }
                    } catch (IllegalStateException e6) {
                        eu4Var.f(8, e6);
                        fileInputStreamB.close();
                        zg1VarArrH = null;
                    }
                }
                zg1[] zg1VarArr = this.h;
                if (zg1VarArr != null && Build.VERSION.SDK_INT >= 31) {
                    try {
                        FileInputStream fileInputStreamB2 = b(assetManager, "dexopt/baseline.profm");
                        if (fileInputStreamB2 != null) {
                            try {
                                if (!Arrays.equals(gs7.b, ah8.b(fileInputStreamB2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                this.h = gs7.e(fileInputStreamB2, ah8.b(fileInputStreamB2, 4), bArr, zg1VarArr);
                                fileInputStreamB2.close();
                                yg1Var = this;
                            } catch (Throwable th) {
                                try {
                                    fileInputStreamB2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else if (fileInputStreamB2 != null) {
                            fileInputStreamB2.close();
                        }
                    } catch (FileNotFoundException e7) {
                        eu4Var.f(9, e7);
                    } catch (IOException e8) {
                        eu4Var.f(7, e8);
                    } catch (IllegalStateException e9) {
                        this.h = null;
                        eu4Var.f(8, e9);
                    }
                    if (yg1Var != null) {
                        return yg1Var;
                    }
                }
            } catch (Throwable th3) {
                try {
                    fileInputStreamB.close();
                } catch (IOException e10) {
                    eu4Var.f(7, e10);
                }
                throw th3;
            }
        }
        return this;
    }

    public final void d(int i, Serializable serializable) {
        this.b.execute(new xg1((byte) 0, i, this, serializable));
    }

    public final void e() {
        byte[] bArr;
        eu4 eu4Var = this.c;
        zg1[] zg1VarArr = this.h;
        if (zg1VarArr == null || (bArr = this.d) == null) {
            return;
        }
        if (!this.g) {
            lw.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(gs7.a);
                byteArrayOutputStream.write(bArr);
                if (gs7.j(byteArrayOutputStream, bArr, zg1VarArr)) {
                    this.i = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.h = null;
                } else {
                    eu4Var.f(5, null);
                    this.h = null;
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            eu4Var.f(7, e);
        } catch (IllegalStateException e2) {
            eu4Var.f(8, e2);
        }
    }

    public final boolean f() {
        byte[] bArr = this.i;
        if (bArr != null) {
            if (!this.g) {
                lw.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                return false;
            }
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.e);
                        try {
                            FileChannel channel = fileOutputStream.getChannel();
                            try {
                                FileLock fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    try {
                                        if (fileLockTryLock.isValid()) {
                                            byte[] bArr2 = new byte[512];
                                            while (true) {
                                                int i = byteArrayInputStream.read(bArr2);
                                                if (i <= 0) {
                                                    d(1, null);
                                                    fileLockTryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    this.i = null;
                                                    this.h = null;
                                                    return true;
                                                }
                                                fileOutputStream.write(bArr2, 0, i);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (fileLockTryLock != null) {
                                            try {
                                                fileLockTryLock.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            } catch (Throwable th3) {
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                        }
                        throw th7;
                    }
                } catch (FileNotFoundException e) {
                    d(6, e);
                    this.i = null;
                    this.h = null;
                    return false;
                } catch (IOException e2) {
                    d(7, e2);
                    this.i = null;
                    this.h = null;
                    return false;
                }
            } catch (Throwable th9) {
                this.i = null;
                this.h = null;
                throw th9;
            }
        }
        return false;
    }
}
