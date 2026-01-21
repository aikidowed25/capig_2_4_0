/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.InfraMigrationInstanceDetailsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.PartnerFeatureMigrationConsentRequestDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/StoreClientCredentialsMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dataMigrationAuthService", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;", "infraMigrationCredentialService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialService;", "infraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;)V", "storeClientCredentials", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/InfraMigrationInstanceDetailsResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class StoreClientCredentialsMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DataMigrationAuthService dataMigrationAuthService;
    @NotNull
    private final InfraMigrationCredentialService infraMigrationCredentialService;
    @NotNull
    private final InfraTenantPreMigrationService infraTenantPreMigrationService;

    @Inject
    public StoreClientCredentialsMutations(@NotNull CloudBridgeScopes scopes, @NotNull DataMigrationAuthService dataMigrationAuthService, @NotNull InfraMigrationCredentialService infraMigrationCredentialService, @NotNull InfraTenantPreMigrationService infraTenantPreMigrationService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthService, (String)"dataMigrationAuthService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationCredentialService, (String)"infraMigrationCredentialService");
        Intrinsics.checkNotNullParameter((Object)infraTenantPreMigrationService, (String)"infraTenantPreMigrationService");
        this.scopes = scopes;
        this.dataMigrationAuthService = dataMigrationAuthService;
        this.infraMigrationCredentialService = infraMigrationCredentialService;
        this.infraTenantPreMigrationService = infraTenantPreMigrationService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<InfraMigrationInstanceDetailsResultDTO>> storeClientCredentials() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super InfraMigrationInstanceDetailsResultDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ StoreClientCredentialsMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = StoreClientCredentialsMutations.access$getDataMigrationAuthService$p(this.this$0).isAgencyUser(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
                        if (v0 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        isPartnerUser = (Boolean)v0;
                        v1 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v1);
                        inputMap = (Map)v1;
                        v2 = inputMap.get("url");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        url = (String)v2;
                        v3 = inputMap.get("username");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        username = (String)v3;
                        v4 = inputMap.get("password");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                        password = (String)v4;
                        if (!isPartnerUser) break;
                        this.L$0 = null;
                        this.label = 2;
                        v5 = StoreClientCredentialsMutations.access$getInfraMigrationCredentialService$p(this.this$0).storeClientCredentials(url, username, password, (Continuation<? super String>)((Continuation)this));
                        if (v5 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl39
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl39:
                        // 2 sources

                        migrationId = (String)v5;
                        this.L$0 = migrationId;
                        this.label = 3;
                        v6 = StoreClientCredentialsMutations.access$getInfraTenantPreMigrationService$p(this.this$0).getAllTenantsFromRemoteHost(migrationId, (Continuation<? super List<TenantMigrationData>>)((Continuation)this));
                        if (v6 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl50
                    }
                    case 3: {
                        migrationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl50:
                        // 2 sources

                        this.L$0 = migrationId;
                        this.label = 4;
                        v7 = StoreClientCredentialsMutations.access$getInfraTenantPreMigrationService$p(this.this$0).partnerFeatureMigrationConsentRequest(migrationId, (Continuation<? super PartnerFeatureMigrationConsentRequestDTO>)((Continuation)this));
                        if (v7 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl60
                    }
                    case 4: {
                        migrationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl60:
                        // 2 sources

                        partnerConsentRequest = (PartnerFeatureMigrationConsentRequestDTO)v7;
                        v8 = new InfraMigrationInstanceDetailsResultDTO(migrationId, partnerConsentRequest);
                        ** GOTO lbl99
                    }
                }
                tenantId = (String)inputMap.get("tenantId");
                partnerConsentRequest = tenantId;
                if (partnerConsentRequest == null || StringsKt.isBlank((CharSequence)partnerConsentRequest) != false) {
                    throw new BadRequestSGException("AccountId is required", null, 2, null);
                }
                this.L$0 = url;
                this.L$1 = username;
                this.L$2 = password;
                this.L$3 = tenantId;
                this.label = 5;
                v9 = StoreClientCredentialsMutations.access$getDataMigrationAuthService$p(this.this$0).canUserAccessTenant(tenantId, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
                if (v9 == var11_2) {
                    return var11_2;
                }
                ** GOTO lbl83
                {
                    case 5: {
                        tenantId = (String)this.L$3;
                        password = (String)this.L$2;
                        username = (String)this.L$1;
                        url = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl83:
                        // 2 sources

                        if (!(canUserAccessTenant = ((Boolean)v9).booleanValue())) {
                            throw new ForbiddenSGException("User do not have access to the tenantId: " + tenantId, null, 2, null);
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 6;
                        v10 = StoreClientCredentialsMutations.access$getInfraMigrationCredentialService$p(this.this$0).storeClientCredentialsForTenant(url, username, password, tenantId, (Continuation<? super String>)((Continuation)this));
                        if (v10 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl97
                    }
                    case 6: {
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl97:
                        // 2 sources

                        migrationId = (String)v10;
                        v8 = new InfraMigrationInstanceDetailsResultDTO(migrationId, null, 2, null);
lbl99:
                        // 2 sources

                        return v8;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super InfraMigrationInstanceDetailsResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataMigrationAuthService access$getDataMigrationAuthService$p(StoreClientCredentialsMutations $this) {
        return $this.dataMigrationAuthService;
    }

    public static final /* synthetic */ InfraMigrationCredentialService access$getInfraMigrationCredentialService$p(StoreClientCredentialsMutations $this) {
        return $this.infraMigrationCredentialService;
    }

    public static final /* synthetic */ InfraTenantPreMigrationService access$getInfraTenantPreMigrationService$p(StoreClientCredentialsMutations $this) {
        return $this.infraTenantPreMigrationService;
    }
}

