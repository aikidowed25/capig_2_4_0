/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.BootstrapMigrationInformation
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.data.InstallationDetailsDTO;
import com.facebook.business.cloudbridge.infra.core.BootstrapMigrationInformation;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationService;", "", "checkOnLatestVersion", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchInstallationLink", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InstallationDetailsDTO;", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "region", "", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerBootstrapMigration", "", "bootstrapMigrationInformation", "Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;", "(Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runBootstrapMigration", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface AutomaticInfraMigrationService {
    @Nullable
    public Object registerBootstrapMigration(@NotNull BootstrapMigrationInformation var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object fetchInstallationLink(@NotNull ClusterType var1, @NotNull String var2, @NotNull Continuation<? super InstallationDetailsDTO> var3);

    @Nullable
    public Object checkOnLatestVersion(@NotNull Continuation<? super Boolean> var1);

    @Nullable
    public Object runBootstrapMigration(@NotNull Continuation<? super Unit> var1);
}

