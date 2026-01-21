/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.data.backup.BackupCompletionStatusDTO
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.AutomaticBackupConsentQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.BackupPrivateKeyQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.backup.AutomaticBackupConsentMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.backup.BackupPrivateKeyMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.backup.PerformBackupMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import com.facebook.business.cloudbridge.hub.graphql.data.backup.BackupCompletionStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.AutomaticBackupConsentQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.BackupPrivateKeyQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.AutomaticBackupConsentMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.BackupPrivateKeyMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.PerformBackupMutations;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/BackupWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "automaticBackupConsentQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/backup/AutomaticBackupConsentQuery;", "automaticBackupConsentMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/AutomaticBackupConsentMutations;", "performBackupMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/PerformBackupMutations;", "backupPrivateKeyQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/backup/BackupPrivateKeyQuery;", "backupPrivateKeyMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/BackupPrivateKeyMutations;", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/backup/AutomaticBackupConsentQuery;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/AutomaticBackupConsentMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/PerformBackupMutations;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/backup/BackupPrivateKeyQuery;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/BackupPrivateKeyMutations;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class BackupWiring
implements GraphQLWiring {
    @NotNull
    private final AutomaticBackupConsentQuery automaticBackupConsentQuery;
    @NotNull
    private final AutomaticBackupConsentMutations automaticBackupConsentMutations;
    @NotNull
    private final PerformBackupMutations performBackupMutations;
    @NotNull
    private final BackupPrivateKeyQuery backupPrivateKeyQuery;
    @NotNull
    private final BackupPrivateKeyMutations backupPrivateKeyMutations;

    @Inject
    public BackupWiring(@NotNull AutomaticBackupConsentQuery automaticBackupConsentQuery, @NotNull AutomaticBackupConsentMutations automaticBackupConsentMutations, @NotNull PerformBackupMutations performBackupMutations, @NotNull BackupPrivateKeyQuery backupPrivateKeyQuery, @NotNull BackupPrivateKeyMutations backupPrivateKeyMutations) {
        Intrinsics.checkNotNullParameter((Object)automaticBackupConsentQuery, (String)"automaticBackupConsentQuery");
        Intrinsics.checkNotNullParameter((Object)automaticBackupConsentMutations, (String)"automaticBackupConsentMutations");
        Intrinsics.checkNotNullParameter((Object)performBackupMutations, (String)"performBackupMutations");
        Intrinsics.checkNotNullParameter((Object)backupPrivateKeyQuery, (String)"backupPrivateKeyQuery");
        Intrinsics.checkNotNullParameter((Object)backupPrivateKeyMutations, (String)"backupPrivateKeyMutations");
        this.automaticBackupConsentQuery = automaticBackupConsentQuery;
        this.automaticBackupConsentMutations = automaticBackupConsentMutations;
        this.performBackupMutations = performBackupMutations;
        this.backupPrivateKeyQuery = backupPrivateKeyQuery;
        this.backupPrivateKeyMutations = backupPrivateKeyMutations;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("AutomaticBackupEnabledQuery", arg_0 -> BackupWiring.configure$lambda$0(this, arg_0)).type("BackupPrivateKeyQuery", arg_0 -> BackupWiring.configure$lambda$1(this, arg_0)).type("BackupCompletionStatus", BackupWiring::configure$lambda$2).type("BackupMutations", arg_0 -> BackupWiring.configure$lambda$3(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(BackupWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("automaticBackupEnabled", this$0.automaticBackupConsentQuery.get());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$1(BackupWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("backupPrivateKey", this$0.backupPrivateKeyQuery.get());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$2(TypeRuntimeWiring.Builder it) {
        return it.typeResolver(BackupCompletionStatusDTO.Companion.getGraphQLResolver());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$3(BackupWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("enableAutomaticBackup", this$0.automaticBackupConsentMutations.enable()).dataFetcher("backup", this$0.performBackupMutations.backup()).dataFetcher("refreshPrivateKey", this$0.backupPrivateKeyMutations.refresh());
    }
}

