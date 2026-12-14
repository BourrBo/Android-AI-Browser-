package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class d7 extends wo3 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d7(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // com.aibrowser.runtime.wo3
    public final void a(va5 va5Var) {
        byte b = this.c;
        va5Var.getClass();
        switch (b) {
            case 0:
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `downloads` (`systemId` INTEGER NOT NULL, `url` TEXT NOT NULL, `fileName` TEXT NOT NULL, `mimeType` TEXT, `status` TEXT NOT NULL, `bytesDownloaded` INTEGER NOT NULL, `totalBytes` INTEGER NOT NULL, `localUri` TEXT, `failureReason` INTEGER, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`systemId`))");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_downloads_createdAt` ON `downloads` (`createdAt`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_downloads_status` ON `downloads` (`status`)");
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `passwords` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `origin` TEXT NOT NULL, `username` TEXT NOT NULL, `ciphertext` BLOB NOT NULL, `initializationVector` BLOB NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)");
                ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_passwords_origin_username` ON `passwords` (`origin`, `username`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_passwords_origin` ON `passwords` (`origin`)");
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `query` TEXT NOT NULL, `searchedAt` INTEGER NOT NULL)");
                ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_search_history_query` ON `search_history` (`query`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_history_searchedAt` ON `search_history` (`searchedAt`)");
                break;
            default:
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `ai_conversations` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `provider` TEXT NOT NULL, `sourceUrl` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_ai_conversations_updatedAt` ON `ai_conversations` (`updatedAt`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_ai_conversations_sourceUrl` ON `ai_conversations` (`sourceUrl`)");
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `ai_messages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `conversationId` TEXT NOT NULL, `role` TEXT NOT NULL, `content` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, FOREIGN KEY(`conversationId`) REFERENCES `ai_conversations`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_ai_messages_conversationId_createdAt` ON `ai_messages` (`conversationId`, `createdAt`)");
                break;
        }
    }
}
