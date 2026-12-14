package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase_Impl;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g7 extends m85 {
    public final /* synthetic */ AiBrowserDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(AiBrowserDatabase_Impl aiBrowserDatabase_Impl) {
        super("1baa7cc372d3dc05614751da0dc572bf", 8, "273af41066dd8cfe69fd6d996ba70a9a");
        this.d = aiBrowserDatabase_Impl;
    }

    @Override // com.aibrowser.runtime.m85
    public final void d(va5 va5Var) {
        va5Var.getClass();
        ir7.h(va5Var, "PRAGMA foreign_keys = ON");
        gq2 gq2VarF = this.d.f();
        yh6 yh6Var = gq2VarF.b;
        yh6Var.getClass();
        ab5 ab5VarD0 = va5Var.d0("PRAGMA query_only");
        try {
            ab5VarD0.Y();
            boolean zV = ab5VarD0.v();
            a98.a(ab5VarD0, null);
            if (!zV) {
                ir7.h(va5Var, "PRAGMA temp_store = MEMORY");
                ir7.h(va5Var, "PRAGMA recursive_triggers = 1");
                ir7.h(va5Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (yh6Var.d) {
                    ir7.h(va5Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    ir7.h(va5Var, q06.a0("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                a24 a24Var = yh6Var.h;
                ReentrantLock reentrantLock = a24Var.a;
                reentrantLock.lock();
                try {
                    a24Var.d = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (gq2VarF.h) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                a98.a(ab5VarD0, th2);
                throw th3;
            }
        }
    }
}
