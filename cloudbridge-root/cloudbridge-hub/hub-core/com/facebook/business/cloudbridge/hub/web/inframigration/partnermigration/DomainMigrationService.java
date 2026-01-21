/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationService;", "", "fetchRemoteInstanceDomainConfiguration", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DomainMigrationConfigDTO;", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrate", "", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface DomainMigrationService {
    @Nullable
    public Object fetchRemoteInstanceDomainConfiguration(@NotNull InfraMigrationConfig var1, @NotNull Continuation<? super DomainMigrationConfigDTO> var2);

    @Nullable
    public Object migrate(@NotNull String var1, @NotNull Continuation<? super Unit> var2);
}

