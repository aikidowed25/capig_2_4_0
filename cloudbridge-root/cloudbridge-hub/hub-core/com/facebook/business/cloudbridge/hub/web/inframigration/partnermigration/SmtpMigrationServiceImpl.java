/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatureMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatures
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.client.HttpResponse
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerSMTPDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationServiceImpl;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatureMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatures;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.Json;
import io.vertx.ext.web.client.HttpResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\rJ \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;)V", "fetchRemoteInstanceSmtpConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleMigration", "", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSmtpMigrationStatusAsCompleted", "setSmtpMigrationStatusAsFailed", "errorMessage", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSmtpMigrationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmtpMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
public final class SmtpMigrationServiceImpl
implements SmtpMigrationService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RemoteInstanceClient remoteInstanceClient;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    public static final String GET_PARTNER_SMTP_QUERY = "query{\n  partner{\n      smtpConfiguration{\n          id\n          host\n          port\n          fromDisplayName\n          fromEmail\n          enableSSL\n          enableStartTLS\n          enableAuthentication\n          username\n          password\n          smtpStatus {\n            id\n            enabled\n          }\n      }\n  }\n}";

    @Inject
    public SmtpMigrationServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull ConfigDao configDao, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        this.remoteInstanceClient = remoteInstanceClient;
        this.configDao = configDao;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object handleMigration(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleMigration.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ SmtpMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleMigration(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                migrationId = (String)$continuation.L$1;
                this = (SmtpMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    throw new BadRequestSGException("Invalid migration id " + migrationId, null, 2, null);
                }
                infraMigrationConfig = v1;
                var4_7 /* !! */  = infraMigrationConfig.getPartnerMigrationData();
                v2 = var4_7 /* !! */  != null && (var5_9 = var4_7 /* !! */ .getPartnerConsentSettings()) != null ? Boxing.boxBoolean((boolean)var5_9.getShouldMigrateSmtpSettings()) : null;
                Intrinsics.checkNotNull(v2);
                if (!v2.booleanValue() || ((var4_7 /* !! */  = infraMigrationConfig.getPartnerMigrationData()) != null && (var5_9 = var4_7 /* !! */ .getPartnerFeatures()) != null && (var6_10 = var5_9.getSmtp()) != null && (var7_14 = var6_10.getMigrationResult()) != null ? var7_14.getStatus() : null) == EntityMigrationStatus.COMPLETED) {
                    return Unit.INSTANCE;
                }
                var4_7 /* !! */  = this;
                $this$handleMigration_u24lambda_u240 = (SmtpMigrationServiceImpl)var4_7 /* !! */ ;
                $i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = $this$handleMigration_u24lambda_u240;
                $continuation.label = 2;
                v3 = $this$handleMigration_u24lambda_u240.fetchRemoteInstanceSmtpConfiguration(infraMigrationConfig, (Continuation<? super PartnerSMTPDTO>)$continuation);
                ** if (v3 != var11_5) goto lbl46
lbl45:
                // 1 sources

                return var11_5;
lbl46:
                // 1 sources

                ** GOTO lbl56
            }
            case 2: {
                $i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2 = false;
                $this$handleMigration_u24lambda_u240 = (SmtpMigrationServiceImpl)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (SmtpMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl56:
                // 2 sources

                remoteSmtpConfig = (PartnerSMTPDTO)v3;
                v4 = remoteSmtpConfig.getHost();
                Intrinsics.checkNotNull((Object)v4);
                v5 = remoteSmtpConfig.getPort();
                v6 = remoteSmtpConfig.getFromEmail();
                Intrinsics.checkNotNull((Object)v6);
                partnerSMTPConfig = new PartnerSMTPConfig(v4, v5, v6, remoteSmtpConfig.getFromDisplayName(), remoteSmtpConfig.getEnableSSL(), remoteSmtpConfig.getEnableStartTLS(), remoteSmtpConfig.getEnableAuthentication(), remoteSmtpConfig.getUsername(), remoteSmtpConfig.getPassword());
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = $this$handleMigration_u24lambda_u240;
                $continuation.label = 3;
                v7 = $this$handleMigration_u24lambda_u240.configDao.writeConfig((BaseConfigObject)partnerSMTPConfig, (Continuation)$continuation);
                ** if (v7 != var11_5) goto lbl70
lbl69:
                // 1 sources

                return var11_5;
lbl70:
                // 1 sources

                ** GOTO lbl80
            }
            case 3: {
                $i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2 = false;
                $this$handleMigration_u24lambda_u240 = (SmtpMigrationServiceImpl)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (SmtpMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl80:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = $this$handleMigration_u24lambda_u240;
                $continuation.label = 4;
                v8 = $this$handleMigration_u24lambda_u240.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)handleMigration.2.1.INSTANCE, (Continuation)$continuation);
                ** if (v8 != var11_5) goto lbl87
lbl86:
                // 1 sources

                return var11_5;
lbl87:
                // 1 sources

                ** GOTO lbl97
            }
            case 4: {
                $i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2 = false;
                $this$handleMigration_u24lambda_u240 = (SmtpMigrationServiceImpl)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (SmtpMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl97:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = null;
                $continuation.label = 5;
                v9 = $this$handleMigration_u24lambda_u240.setSmtpMigrationStatusAsCompleted(infraMigrationConfig, (Continuation<? super Unit>)$continuation);
                ** if (v9 != var11_5) goto lbl104
lbl103:
                // 1 sources

                return var11_5;
lbl104:
                // 1 sources

                ** GOTO lbl113
            }
            case 5: {
                $i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2 = false;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (SmtpMigrationServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl113:
                    // 2 sources

                    var5_9 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2) {
                    var5_9 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-SmtpMigrationServiceImpl$handleMigration$2));
                }
                var4_7 /* !! */  = var5_9;
                v10 = Result.exceptionOrNull-impl((Object)var4_7 /* !! */ );
                if (v10 == null) break;
                ex = var5_9 = v10;
                $i$a$-onFailure-SmtpMigrationServiceImpl$handleMigration$3 = false;
                $continuation.L$0 = var4_7 /* !! */ ;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 6;
                v11 = this.setSmtpMigrationStatusAsFailed(infraMigrationConfig, ex.getMessage(), (Continuation<? super Unit>)$continuation);
                if (v11 == var11_5) {
                    return var11_5;
                }
                break;
            }
            case 6: {
                $i$a$-onFailure-SmtpMigrationServiceImpl$handleMigration$3 = false;
                var4_8 = $continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object fetchRemoteInstanceSmtpConfiguration(@NotNull InfraMigrationConfig var1_1, @NotNull Continuation<? super PartnerSMTPDTO> $completion) {
        if (!($completion instanceof fetchRemoteInstanceSmtpConfiguration.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ SmtpMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchRemoteInstanceSmtpConfiguration(null, (Continuation<? super PartnerSMTPDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.remoteInstanceClient.executeGraphQLCall((InfraMigrationConfig)infraMigrationConfig, "query{\n  partner{\n      smtpConfiguration{\n          id\n          host\n          port\n          fromDisplayName\n          fromEmail\n          enableSSL\n          enableStartTLS\n          enableAuthentication\n          username\n          password\n          smtpStatus {\n            id\n            enabled\n          }\n      }\n  }\n}", (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                getPartnerSMTPConfig = (HttpResponse)v0;
                v1 = getPartnerSMTPConfig.bodyAsJsonObject().getJsonObject("data").getJsonObject("partner").getJsonObject("smtpConfiguration").toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                smtpConfig = v1;
                v2 = Json.CODEC.fromString(smtpConfig, PartnerSMTPDTO.class);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"fromString(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object setSmtpMigrationStatusAsCompleted(InfraMigrationConfig infraMigrationConfig, Continuation<? super Unit> $completion) {
        PartnerFeatures partnerFeatures;
        PartnerMigrationData partnerMigrationData = infraMigrationConfig.getPartnerMigrationData();
        PartnerFeatures updatedPartnerFeatures = partnerMigrationData != null && (partnerFeatures = partnerMigrationData.getPartnerFeatures()) != null ? PartnerFeatures.copy$default((PartnerFeatures)partnerFeatures, (PartnerFeatureMigrationStatus)new PartnerFeatureMigrationStatus(new EntityMigrationResult(EntityMigrationStatus.COMPLETED, null, null, 6, null)), null, (int)2, null) : null;
        PartnerMigrationData partnerMigrationData2 = infraMigrationConfig.getPartnerMigrationData();
        InfraMigrationConfig updatedInfraMigrationConfig = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, null, null, (PartnerMigrationData)(partnerMigrationData2 != null ? PartnerMigrationData.copy$default((PartnerMigrationData)partnerMigrationData2, null, (boolean)false, null, null, updatedPartnerFeatures, (int)15, null) : null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65527, null);
        Object object = this.infraMigrationConfigDbDao.saveOrUpdate(updatedInfraMigrationConfig, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object setSmtpMigrationStatusAsFailed(InfraMigrationConfig infraMigrationConfig, String errorMessage, Continuation<? super Unit> $completion) {
        PartnerFeatures partnerFeatures;
        PartnerMigrationData partnerMigrationData = infraMigrationConfig.getPartnerMigrationData();
        PartnerFeatures updatedPartnerFeatures = partnerMigrationData != null && (partnerFeatures = partnerMigrationData.getPartnerFeatures()) != null ? PartnerFeatures.copy$default((PartnerFeatures)partnerFeatures, (PartnerFeatureMigrationStatus)new PartnerFeatureMigrationStatus(new EntityMigrationResult(EntityMigrationStatus.ERROR, null, errorMessage, 2, null)), null, (int)2, null) : null;
        PartnerMigrationData partnerMigrationData2 = infraMigrationConfig.getPartnerMigrationData();
        InfraMigrationConfig updatedInfraMigrationConfig = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, null, null, (PartnerMigrationData)(partnerMigrationData2 != null ? PartnerMigrationData.copy$default((PartnerMigrationData)partnerMigrationData2, null, (boolean)false, null, null, updatedPartnerFeatures, (int)15, null) : null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65527, null);
        Object object = this.infraMigrationConfigDbDao.saveOrUpdate(updatedInfraMigrationConfig, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$setSmtpMigrationStatusAsCompleted(SmtpMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.setSmtpMigrationStatusAsCompleted(infraMigrationConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$setSmtpMigrationStatusAsFailed(SmtpMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, String errorMessage, Continuation $completion) {
        return $this.setSmtpMigrationStatusAsFailed(infraMigrationConfig, errorMessage, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationServiceImpl$Companion;", "", "()V", "GET_PARTNER_SMTP_QUERY", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

