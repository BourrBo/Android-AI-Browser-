package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e7 extends wo3 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(byte b) {
        super(3, 4);
        this.c = b;
        switch (b) {
            case 1:
                super(4, 5);
                break;
            case 2:
                super(5, 6);
                break;
            case 3:
                super(6, 7);
                break;
            case 4:
                super(7, 8);
                break;
            default:
                break;
        }
    }

    @Override // com.aibrowser.runtime.wo3
    public final void a(va5 va5Var) {
        byte b = this.c;
        va5Var.getClass();
        switch (b) {
            case 0:
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `offline_pages` (`id` TEXT NOT NULL, `url` TEXT NOT NULL, `title` TEXT NOT NULL, `archivePath` TEXT NOT NULL, `sizeBytes` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_offline_pages_createdAt` ON `offline_pages` (`createdAt`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_offline_pages_url` ON `offline_pages` (`url`)");
                break;
            case 1:
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_workspaces` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `query` TEXT NOT NULL, `category` TEXT NOT NULL, `timeRange` TEXT NOT NULL, `language` TEXT NOT NULL, `domain` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_workspaces_updatedAt` ON `search_workspaces` (`updatedAt`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_workspaces_name` ON `search_workspaces` (`name`)");
                break;
            case 2:
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_health_samples` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `operation` TEXT NOT NULL, `successful` INTEGER NOT NULL, `latencyMillis` INTEGER NOT NULL, `resultCount` INTEGER NOT NULL, `unavailableEngineCount` INTEGER NOT NULL, `recordedAt` INTEGER NOT NULL)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_health_samples_recordedAt` ON `search_health_samples` (`recordedAt`)");
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_connectors` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `baseUrl` TEXT NOT NULL, `categories` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `consentedAt` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_search_connectors_baseUrl` ON `search_connectors` (`baseUrl`)");
                ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_connectors_updatedAt` ON `search_connectors` (`updatedAt`)");
                break;
            case 3:
                ir7.h(va5Var, "ALTER TABLE `search_connectors` ADD COLUMN `certificatePins` TEXT NOT NULL DEFAULT ''");
                ir7.h(va5Var, "ALTER TABLE `search_connectors` ADD COLUMN `authenticated` INTEGER NOT NULL DEFAULT 0");
                break;
            default:
                ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `web_apps` (`id` TEXT NOT NULL, `manifestUrl` TEXT NOT NULL, `startUrl` TEXT NOT NULL, `scopeUrl` TEXT NOT NULL, `name` TEXT NOT NULL, `shortName` TEXT NOT NULL, `displayMode` TEXT NOT NULL, `themeColorArgb` INTEGER, `installedAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_web_apps_manifestUrl` ON `web_apps` (`manifestUrl`)");
                break;
        }
    }
}
