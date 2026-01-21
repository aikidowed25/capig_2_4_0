/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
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
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.CloudflareMigrationConfigDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/DomainMigrationConfigQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DomainMigrationConfigDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainMigrationConfigQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public DomainMigrationConfigQuery(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.scopes = scopes;
        this.configDao = configDao;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DomainMigrationConfigDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DomainMigrationConfigDTO>, Object>(this, null){
            int label;
            final /* synthetic */ DomainMigrationConfigQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = DomainMigrationConfigQuery.access$getConfigDao$p(this.this$0).readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)this);
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        var3_3 = v0;
                        it = (CloudflareConfig)var3_3;
                        $i$a$-takeUnless-DomainMigrationConfigQuery$get$1$cloudflareConfig$1 = false;
                        v1 = cloudflareConfig = (CloudflareConfig)(((CharSequence)it.getToken()).length() == 0 == false ? var3_3 : null);
                        if (v1 != null) {
                            it = v1;
                            $i$a$-let-DomainMigrationConfigQuery$get$1$cloudflareMigrationDTO$1 = false;
                            v2 = new CloudflareMigrationConfigDTO(it.getToken(), it.getZoneId(), it.isSetupComplete(), it.getDomain(), it.getHubDomain());
                        } else {
                            v2 = null;
                        }
                        cloudflareMigrationDTO = v2;
                        return new DomainMigrationConfigDTO(cloudflareMigrationDTO);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DomainMigrationConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(DomainMigrationConfigQuery $this) {
        return $this.configDao;
    }
}

