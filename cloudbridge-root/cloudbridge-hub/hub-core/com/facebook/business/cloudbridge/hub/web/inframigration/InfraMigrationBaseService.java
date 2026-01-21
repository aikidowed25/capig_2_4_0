/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.client.HttpResponse
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteClientSessionAuthToken;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.HealthCheckDataDTO;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.client.HttpResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eJ\\\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"JN\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020.2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ.\u0010/\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u00101J \u00102\u001a\u0004\u0018\u0001032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00104J&\u00105\u001a\u00020*2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00108J\u0016\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010;J(\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00108J@\u0010>\u001a\u0004\u0018\u0001H?\"\b\b\u0000\u0010?*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000e2\f\u0010@\u001a\b\u0012\u0004\u0012\u0002H?0AH\u0086@\u00a2\u0006\u0002\u0010BJ&\u0010C\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00108J.\u0010D\u001a\u00020E2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020HH\u0086@\u00a2\u0006\u0002\u0010IJ\u0016\u0010J\u001a\u00020E2\u0006\u0010!\u001a\u00020\"2\u0006\u0010K\u001a\u00020LR\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006M"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;)V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "getRemoteInstanceClient", "()Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "checkHubStatus", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compareVersion", "", "version1", "version2", "createMigration", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "migrationId", "stage", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;", "instanceAccessData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;", "migratingCluster", "migratingInstanceId", "skipPartnerData", "isTenantLevelMigration", "tenantId", "shouldAskForCloudflareMigrationConsent", "instanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "executeGraphQLCall", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "query", "variables", "", "remoteClientSessionAuthToken", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;", "accessToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHealthCheckData", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/HealthCheckDataDTO;", "getInstanceMetadata", "sessionCookie", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRemoteClientSessionAuthToken", "username", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSystemAccessToken", "infraMigrationConfig", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clientId", "clientSecret", "getTenantDataFromRemoteHost", "T", "type", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebSession", "recordTenantMigrationError", "", "error", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateVersionCompatibility", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInfraMigrationBaseService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfraMigrationBaseService.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1557#2:238\n1628#2,3:239\n1557#2:242\n1628#2,3:243\n1#3:246\n*S KotlinDebug\n*F\n+ 1 InfraMigrationBaseService.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService\n*L\n163#1:238\n163#1:239,3\n164#1:242\n164#1:243,3\n*E\n"})
public abstract class InfraMigrationBaseService {
    @NotNull
    private final RemoteInstanceClient remoteInstanceClient;
    @NotNull
    private final KLogger logger;

    public InfraMigrationBaseService(@NotNull RemoteInstanceClient remoteInstanceClient) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        this.remoteInstanceClient = remoteInstanceClient;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final RemoteInstanceClient getRemoteInstanceClient() {
        return this.remoteInstanceClient;
    }

    @NotNull
    protected final KLogger getLogger() {
        return this.logger;
    }

    private final Object checkHubStatus(String url, Continuation<? super Boolean> $completion) {
        return this.remoteInstanceClient.checkHubStatus(url, $completion);
    }

    @Nullable
    public final Object executeGraphQLCall(@NotNull String url, @NotNull String query, @Nullable Map<String, ? extends Object> variables, @Nullable RemoteClientSessionAuthToken remoteClientSessionAuthToken, @Nullable String accessToken, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        return this.remoteInstanceClient.executeGraphQLCall(url, query, variables, remoteClientSessionAuthToken, accessToken, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getSystemAccessToken(@NotNull InfraMigrationConfig var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getSystemAccessToken.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBaseService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSystemAccessToken(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = infraMigrationConfig.getInstanceAccessData();
                url = v0 != null ? v0.getUrl() : null;
                v1 = infraMigrationConfig.getInstanceAccessData();
                clientId = v1 != null ? v1.getClientId() : null;
                v2 = infraMigrationConfig.getInstanceAccessData();
                clientSecret = v2 != null ? v2.getClientSecret() : null;
                migrationId = infraMigrationConfig.getId();
                var7_10 = url;
                if (var7_10 == null || var7_10.length() == 0) {
                    throw new BadRequestSGException("url is empty for migrationId - " + migrationId, null, 2, null);
                }
                var7_10 = clientId;
                if (var7_10 == null || var7_10.length() == 0) {
                    throw new BadRequestSGException("clientId is empty for migrationId - " + migrationId, null, 2, null);
                }
                var7_10 = clientSecret;
                if (var7_10 == null || var7_10.length() == 0) {
                    throw new BadRequestSGException("clientSecret is empty for migrationId - " + migrationId, null, 2, null);
                }
                $continuation.label = 1;
                v3 = this.remoteInstanceClient.getSystemAccessToken(url, clientId, clientSecret, (Continuation<? super String>)$continuation);
                if (v3 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl36:
                // 2 sources

                v4 = (String)v3;
                if (v4 == null) {
                    throw new BadRequestSGException("Unable to fetch access token from the client credentials provided.", null, 2, null);
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getSystemAccessToken(@NotNull String url, @NotNull String clientId, @NotNull String clientSecret, @NotNull Continuation<? super String> $completion) {
        return this.remoteInstanceClient.getSystemAccessToken(url, clientId, clientSecret, $completion);
    }

    @Nullable
    public final <T> Object getTenantDataFromRemoteHost(@NotNull String url, @NotNull InfraMigrationConfig infraMigrationConfig, @NotNull String tenantId, @NotNull KClass<T> type, @NotNull Continuation<? super T> $completion) {
        return this.remoteInstanceClient.getTenantDataFromRemoteHost(url, infraMigrationConfig, tenantId, type, $completion);
    }

    @Nullable
    public final Object getPartnerData(@NotNull String url, @NotNull String accessToken, @NotNull Continuation<? super PartnerData> $completion) {
        return this.remoteInstanceClient.getPartnerData(url, accessToken, $completion);
    }

    @Nullable
    public final Object getHealthCheckData(@NotNull String url, @NotNull Continuation<? super HealthCheckDataDTO> $completion) {
        return this.remoteInstanceClient.getHealthCheckData(url, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object recordTenantMigrationError(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull TenantMigrationConfigDbDao var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof recordTenantMigrationError.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBaseService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.recordTenantMigrationError(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = migrationId;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = error;
                $continuation.L$3 = tenantMigrationConfigDbDao;
                $continuation.label = 1;
                v0 = tenantMigrationConfigDbDao.get(migrationId, tenantId, (Continuation)$continuation);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                tenantMigrationConfigDbDao = (TenantMigrationConfigDbDao)$continuation.L$3;
                error = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                migrationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                v1 = (tenantMigrationConfig = (TenantMigrationConfig)v0) != null && (var7_11 = TenantMigrationConfig.copy$default((TenantMigrationConfig)tenantMigrationConfig, null, (EntityMigrationResult)(var8_10 = new EntityMigrationResult(EntityMigrationStatus.ERROR, error, null, 4, null)), null, (boolean)false, (int)0, (boolean)false, (boolean)false, (boolean)false, (String)tenantId, null, null, (int)1789, null)) != null ? var7_11 : new TenantMigrationConfig(null, new EntityMigrationResult(EntityMigrationStatus.ERROR, error, null, 4, null), null, false, 0, false, false, false, var2_2, null, null, 1788, null);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v2 = tenantMigrationConfigDbDao.saveOrUpdate(var1_1, tenantId, v1, (Continuation)$continuation);
                if (v2 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl41
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl41:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getWebSession(@NotNull String url, @NotNull String username, @NotNull String password, @NotNull Continuation<? super String> $completion) {
        return this.remoteInstanceClient.getWebSessionCookie(url, username, password, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getRemoteClientSessionAuthToken(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super RemoteClientSessionAuthToken> $completion) {
        if (!($completion instanceof getRemoteClientSessionAuthToken.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBaseService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getRemoteClientSessionAuthToken(null, null, null, (Continuation<? super RemoteClientSessionAuthToken>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.label = 1;
                v0 = this.remoteInstanceClient.getWebSessionCookie(url, (String)username, (String)password, (Continuation<? super String>)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl24
            }
            case 1: {
                url = (String)$continuation.L$1;
                this = (InfraMigrationBaseService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                webSessionCookie = (String)v0;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.remoteInstanceClient.getXSRFTokenAndRefreshedWebSessionCookie(var1_1, webSessionCookie, (Continuation<? super RemoteClientSessionAuthToken>)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                xsrfTokenAndRefreshedWebSessionCookie = (RemoteClientSessionAuthToken)v1;
                return new RemoteClientSessionAuthToken(xsrfTokenAndRefreshedWebSessionCookie.getWebSessionCookie(), xsrfTokenAndRefreshedWebSessionCookie.getXsrfToken());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getInstanceMetadata(@NotNull String url, @Nullable RemoteClientSessionAuthToken sessionCookie, @Nullable String accessToken, @NotNull Continuation<? super InstanceMetadata> $completion) {
        return this.remoteInstanceClient.getInstanceMetadata(url, sessionCookie, accessToken, $completion);
    }

    public static /* synthetic */ Object getInstanceMetadata$default(InfraMigrationBaseService infraMigrationBaseService, String string, RemoteClientSessionAuthToken remoteClientSessionAuthToken, String string2, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInstanceMetadata");
        }
        if ((n & 2) != 0) {
            remoteClientSessionAuthToken = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        return infraMigrationBaseService.getInstanceMetadata(string, remoteClientSessionAuthToken, string2, (Continuation<? super InstanceMetadata>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    public final int compareVersion(@NotNull String version1, @NotNull String version2) {
        void $this$mapTo$iv$iv;
        Collection collection;
        void $this$mapTo$iv$iv2;
        Intrinsics.checkNotNullParameter((Object)version1, (String)"version1");
        Intrinsics.checkNotNullParameter((Object)version2, (String)"version2");
        if (StringsKt.isBlank((CharSequence)version1)) {
            throw new BadRequestSGException("Origin version is empty", null, 2, null);
        }
        if (StringsKt.isBlank((CharSequence)version2)) {
            throw new BadRequestSGException("Destination version is empty", null, 2, null);
        }
        String[] stringArray = new String[]{"-"};
        CharSequence charSequence = (CharSequence)StringsKt.split$default((CharSequence)version1, (String[])stringArray, (boolean)false, (int)0, (int)6, null).get(0);
        stringArray = new String[]{"."};
        Iterable $this$map$iv = StringsKt.split$default((CharSequence)charSequence, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        boolean $i$f$map22 = false;
        Iterable iterable = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            void it;
            String string = (String)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Integer.parseInt((String)it));
        }
        List parts1 = (List)destination$iv$iv;
        String[] $i$f$map22 = new String[]{"-"};
        CharSequence charSequence2 = (CharSequence)StringsKt.split$default((CharSequence)version2, (String[])$i$f$map22, (boolean)false, (int)0, (int)6, null).get(0);
        $i$f$map22 = new String[]{"."};
        Iterable $this$map$iv2 = StringsKt.split$default((CharSequence)charSequence2, (String[])$i$f$map22, (boolean)false, (int)0, (int)6, null);
        boolean $i$f$map = false;
        destination$iv$iv = $this$map$iv2;
        Collection destination$iv$iv22 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
        boolean $i$f$mapTo2 = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            String bl = (String)item$iv$iv;
            collection = destination$iv$iv22;
            boolean bl2 = false;
            collection.add(Integer.parseInt((String)it));
        }
        List parts2 = (List)destination$iv$iv22;
        int n = Math.max(parts1.size(), parts2.size());
        for (int i = 0; i < n; ++i) {
            Object object;
            Object object2;
            List destination$iv$iv22 = parts1;
            boolean bl = 0 <= i ? i < destination$iv$iv22.size() : false;
            if (bl) {
                object2 = destination$iv$iv22.get(i);
            } else {
                int it = i;
                boolean bl3 = false;
                object2 = 0;
            }
            int v1 = ((Number)object2).intValue();
            List list = parts2;
            boolean bl4 = 0 <= i ? i < list.size() : false;
            if (bl4) {
                object = list.get(i);
            } else {
                int it = i;
                boolean bl5 = false;
                object = 0;
            }
            int v2 = ((Number)object).intValue();
            if (v1 == v2) continue;
            return Intrinsics.compare((int)v1, (int)v2);
        }
        return 0;
    }

    @NotNull
    public final InfraMigrationConfig createMigration(@NotNull String migrationId, @NotNull MigrationStage stage, @NotNull MigrationInstanceAccessData instanceAccessData, @NotNull String migratingCluster, @NotNull String migratingInstanceId, boolean skipPartnerData, boolean isTenantLevelMigration, @Nullable String tenantId, boolean shouldAskForCloudflareMigrationConsent, @Nullable InstanceMetadata instanceMetadata) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        Intrinsics.checkNotNullParameter((Object)stage, (String)"stage");
        Intrinsics.checkNotNullParameter((Object)instanceAccessData, (String)"instanceAccessData");
        Intrinsics.checkNotNullParameter((Object)migratingCluster, (String)"migratingCluster");
        Intrinsics.checkNotNullParameter((Object)migratingInstanceId, (String)"migratingInstanceId");
        CharSequence charSequence = tenantId;
        if ((charSequence == null || charSequence.length() == 0) && isTenantLevelMigration) {
            throw new BadRequestSGException("Account Id cannot be empty", null, 2, null);
        }
        charSequence = tenantId;
        if (!(charSequence == null || charSequence.length() == 0) && !isTenantLevelMigration) {
            throw new BadRequestSGException("Account Id should be empty", null, 2, null);
        }
        long l = System.currentTimeMillis();
        long l2 = System.currentTimeMillis();
        return new InfraMigrationConfig(migrationId, stage, instanceAccessData, null, null, Long.valueOf(l2), l, migratingCluster, isTenantLevelMigration, tenantId, migratingInstanceId, null, skipPartnerData, false, shouldAskForCloudflareMigrationConsent, instanceMetadata, 10264, null);
    }

    public static /* synthetic */ InfraMigrationConfig createMigration$default(InfraMigrationBaseService infraMigrationBaseService, String string, MigrationStage migrationStage, MigrationInstanceAccessData migrationInstanceAccessData, String string2, String string3, boolean bl, boolean bl2, String string4, boolean bl3, InstanceMetadata instanceMetadata, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMigration");
        }
        if ((n & 0x100) != 0) {
            bl3 = false;
        }
        return infraMigrationBaseService.createMigration(string, migrationStage, migrationInstanceAccessData, string2, string3, bl, bl2, string4, bl3, instanceMetadata);
    }

    public final void validateVersionCompatibility(@NotNull InstanceMetadata instanceMetadata, @NotNull ClusterMetadata clusterMetadata) {
        boolean skipVersionCheck;
        Intrinsics.checkNotNullParameter((Object)instanceMetadata, (String)"instanceMetadata");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        int compareVersions = this.compareVersion(clusterMetadata.getAppVersion(), instanceMetadata.getAppVersion());
        boolean bl = skipVersionCheck = clusterMetadata.getClusterType() == ClusterType.SKAFFOLD;
        if (!(skipVersionCheck || instanceMetadata.isAhpSchemaEnabled() && compareVersions == 0)) {
            if (compareVersions > 0) {
                throw new BadRequestSGException("To complete your migration, the origin and destination accounts must be using the same version of Signals Gateway. Update your origin Signals Gateway to " + clusterMetadata.getAppVersion() + " to continue.", null, 2, null);
            }
            throw new BadRequestSGException("To complete your migration, the origin and destination accounts must be using the same version of Signals Gateway. Update your current Signals Gateway to " + instanceMetadata.getAppVersion() + " to continue.", null, 2, null);
        }
    }

    public static final /* synthetic */ Object access$checkHubStatus(InfraMigrationBaseService $this, String url, Continuation $completion) {
        return $this.checkHubStatus(url, (Continuation<? super Boolean>)$completion);
    }
}

