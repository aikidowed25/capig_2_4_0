/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteClientSessionAuthToken;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.HealthCheckDataDTO;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0011J0\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0096@\u00a2\u0006\u0002\u0010\u0015J.\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "infraMigrationBackupService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "storeClientCredentials", "", "url", "username", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clientId", "clientSecret", "boostrapMigrationCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeClientCredentialsForTenant", "currentHostTenantId", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class InfraMigrationCredentialServiceImpl
extends InfraMigrationBaseService
implements InfraMigrationCredentialService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final InfraMigrationBackupService infraMigrationBackupService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final List<String> CB_ROLES = CollectionsKt.listOf((Object)"agency-admin");
    @NotNull
    private static final String GENERATE_CLIENT_ID_AND_SECRET_MUTATION = "mutation AddClientViewModal_AddClientMutation(\n  $id: String\n  $cbroles: [String]\n  $userPassword: String\n) {\n  clientSecretMutations {\n    generateClientSecret(id: $id, cbroles: $cbroles, userPassword: $userPassword) {\n      id\n      secret\n    }\n  }\n}\n";

    @Inject
    public InfraMigrationCredentialServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull InfraMigrationBackupService infraMigrationBackupService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationBackupService, (String)"infraMigrationBackupService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        super(remoteInstanceClient);
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.infraMigrationBackupService = infraMigrationBackupService;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object storeClientCredentials(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super String> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[CASE], 9[SWITCH]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object storeClientCredentials(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @Nullable String var4_4, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof storeClientCredentials.2)) ** GOTO lbl-1000
        var12_6 = $completion;
        if ((var12_6.label & -2147483648) != 0) {
            var12_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationCredentialServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.storeClientCredentials(null, null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                migrationId = InfraMigrationConfig.Companion.generateMigrationId();
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = clientId;
                $continuation.L$3 = clientSecret;
                $continuation.L$4 = boostrapMigrationCode;
                $continuation.L$5 = migrationId;
                $continuation.label = 1;
                v0 = this.getHealthCheckData(url, (Continuation<? super HealthCheckDataDTO>)$continuation);
                if (v0 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl33
            }
            case 1: {
                migrationId = (String)$continuation.L$5;
                boostrapMigrationCode = (String)$continuation.L$4;
                clientSecret = (String)$continuation.L$3;
                clientId = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                healthCheckData = (HealthCheckDataDTO)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = clientId;
                $continuation.L$3 = clientSecret;
                $continuation.L$4 = boostrapMigrationCode;
                $continuation.L$5 = migrationId;
                $continuation.L$6 = healthCheckData;
                $continuation.label = 2;
                v1 = this.getSystemAccessToken(url, clientId, clientSecret, (Continuation<? super String>)$continuation);
                if (v1 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl56
            }
            case 2: {
                healthCheckData = (HealthCheckDataDTO)$continuation.L$6;
                migrationId = (String)$continuation.L$5;
                boostrapMigrationCode = (String)$continuation.L$4;
                clientSecret = (String)$continuation.L$3;
                clientId = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl56:
                // 2 sources

                accessToken = (String)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = clientId;
                $continuation.L$3 = clientSecret;
                $continuation.L$4 = boostrapMigrationCode;
                $continuation.L$5 = migrationId;
                $continuation.L$6 = healthCheckData;
                $continuation.label = 3;
                v2 = InfraMigrationBaseService.getInstanceMetadata$default(this, url, null, accessToken, (Continuation)$continuation, 2, null);
                if (v2 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl79
            }
            case 3: {
                healthCheckData = (HealthCheckDataDTO)$continuation.L$6;
                migrationId = (String)$continuation.L$5;
                boostrapMigrationCode = (String)$continuation.L$4;
                clientSecret = (String)$continuation.L$3;
                clientId = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl79:
                // 2 sources

                instanceMetadata = (InstanceMetadata)v2;
                infraMigrationConfig = InfraMigrationConfig.copy$default((InfraMigrationConfig)InfraMigrationBaseService.createMigration$default(this, migrationId, MigrationStage.CLIENT_CREDENTIALS_STORED, new MigrationInstanceAccessData(url, clientId, clientSecret, false, null, 24, null), healthCheckData.getClusterType(), healthCheckData.getInstanceId(), false, false, null, false, instanceMetadata, 256, null), null, null, null, null, null, null, (long)0L, null, (boolean)false, null, null, (String)boostrapMigrationCode, (boolean)false, (boolean)false, (boolean)false, null, (int)63487, null);
                $continuation.L$0 = migrationId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 4;
                v3 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfig, (Continuation)$continuation);
                if (v3 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl97
            }
            case 4: {
                migrationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl97:
                // 2 sources

                return migrationId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object storeClientCredentialsForTenant(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof storeClientCredentialsForTenant.1)) ** GOTO lbl-1000
        var13_6 = $completion;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationCredentialServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.storeClientCredentialsForTenant(null, null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.L$4 = currentHostTenantId;
                $continuation.label = 1;
                v0 = this.getHealthCheckData(url, (Continuation<? super HealthCheckDataDTO>)$continuation);
                if (v0 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                currentHostTenantId = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                healthCheckData = (HealthCheckDataDTO)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.L$4 = currentHostTenantId;
                $continuation.L$5 = healthCheckData;
                $continuation.label = 2;
                v1 = this.getRemoteClientSessionAuthToken(url, username, password, (Continuation<? super RemoteClientSessionAuthToken>)$continuation);
                if (v1 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl51
            }
            case 2: {
                healthCheckData = (HealthCheckDataDTO)$continuation.L$5;
                currentHostTenantId = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl51:
                // 2 sources

                sessionCookie = (RemoteClientSessionAuthToken)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.L$4 = currentHostTenantId;
                $continuation.L$5 = healthCheckData;
                $continuation.L$6 = sessionCookie;
                $continuation.label = 3;
                v2 = InfraMigrationBaseService.getInstanceMetadata$default(this, url, sessionCookie, null, (Continuation)$continuation, 4, null);
                if (v2 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl74
            }
            case 3: {
                sessionCookie = (RemoteClientSessionAuthToken)$continuation.L$6;
                healthCheckData = (HealthCheckDataDTO)$continuation.L$5;
                currentHostTenantId = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl74:
                // 2 sources

                instanceMetadata = (InstanceMetadata)v2;
                this.validateVersionCompatibility(instanceMetadata, this.clusterMetadata);
                migrationId = InfraMigrationConfig.Companion.generateMigrationId();
                var11_13 = sessionCookie.getWebSessionCookie();
                infraMigrationConfig = InfraMigrationBaseService.createMigration$default(this, migrationId, MigrationStage.BACKUP, new MigrationInstanceAccessData(url, "", "", false, var11_13), healthCheckData.getClusterType(), healthCheckData.getInstanceId(), true, true, currentHostTenantId, false, instanceMetadata, 256, null);
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.L$4 = currentHostTenantId;
                $continuation.L$5 = healthCheckData;
                $continuation.L$6 = instanceMetadata;
                $continuation.L$7 = migrationId;
                $continuation.label = 4;
                v3 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfig, (Continuation)$continuation);
                if (v3 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl103
            }
            case 4: {
                migrationId = (String)$continuation.L$7;
                instanceMetadata = (InstanceMetadata)$continuation.L$6;
                healthCheckData = (HealthCheckDataDTO)$continuation.L$5;
                currentHostTenantId = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationCredentialServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl103:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 5;
                v4 = this.infraMigrationBackupService.saveBackupFromRemoteHostIntoOneTenant(var1_1, var2_2, var3_3, currentHostTenantId, healthCheckData.getClusterType(), migrationId, instanceMetadata, (Continuation<? super String>)$continuation);
                if (v4 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl119
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl119:
                // 2 sources

                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialServiceImpl$Companion;", "", "()V", "CB_ROLES", "", "", "GENERATE_CLIENT_ID_AND_SECRET_MUTATION", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

