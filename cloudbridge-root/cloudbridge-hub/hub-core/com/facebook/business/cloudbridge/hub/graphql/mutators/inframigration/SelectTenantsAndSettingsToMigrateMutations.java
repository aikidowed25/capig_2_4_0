/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SelectTenantsAndSettingsToMigrateResultDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.AccountAndSettingsMigrationState;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/SelectTenantsAndSettingsToMigrateMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "infraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;)V", "selectTenantsAndSettingsToMigrate", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/SelectTenantsAndSettingsToMigrateResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SelectTenantsAndSettingsToMigrateMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthManager;
    @NotNull
    private final InfraTenantPreMigrationService infraTenantPreMigrationService;

    @Inject
    public SelectTenantsAndSettingsToMigrateMutations(@NotNull CloudBridgeScopes scopes, @NotNull DataMigrationAuthManager dataMigrationAuthManager, @NotNull InfraTenantPreMigrationService infraTenantPreMigrationService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        Intrinsics.checkNotNullParameter((Object)infraTenantPreMigrationService, (String)"infraTenantPreMigrationService");
        this.scopes = scopes;
        this.dataMigrationAuthManager = dataMigrationAuthManager;
        this.infraTenantPreMigrationService = infraTenantPreMigrationService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<SelectTenantsAndSettingsToMigrateResultDTO>> selectTenantsAndSettingsToMigrate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SelectTenantsAndSettingsToMigrateResultDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SelectTenantsAndSettingsToMigrateMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var30_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputMap = (Map)v0;
                        v1 = inputMap.get("migrationId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        migrationId = (String)v1;
                        this.L$0 = inputMap;
                        this.L$1 = migrationId;
                        this.label = 1;
                        v2 = SelectTenantsAndSettingsToMigrateMutations.access$getDataMigrationAuthManager$p(this.this$0).canUserAdminMigration(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), migrationId, (Continuation)this);
                        ** if (v2 != var30_2) goto lbl20
lbl19:
                        // 1 sources

                        return var30_2;
lbl20:
                        // 1 sources

                        ** GOTO lbl28
                    }
                    case 1: {
                        migrationId = (String)this.L$1;
                        inputMap = (Map)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl28:
                        // 2 sources

                        if (!((Boolean)v2).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to the fetch tenant migration data", null, 2, null);
                        }
                        v3 = inputMap.get("excludedTenants");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.collections.List<*>");
                        excludedTenants = (List)v3;
                        settings = inputMap.get("partnerConsentSettings");
                        $i$a$-let-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$partnerConsentSettings$1 = false;
                        Intrinsics.checkNotNull(settings, (String)"null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                        map = (Map)settings;
                        v4 = map.get("shouldMigrateSmtpSettings");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        v5 = (Boolean)v4;
                        v6 = map.get("shouldMigrateUsers");
                        Intrinsics.checkNotNull(v6, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        v7 = (Boolean)v6;
                        v8 = map.get("shouldMigrateCloudflare");
                        Intrinsics.checkNotNull(v8, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        partnerConsentSettings = new PartnerConsentSettings(v5, v7, ((Boolean)v8).booleanValue());
                        $this$map$iv = excludedTenants;
                        $i$f$map = false;
                        map = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var13_16 = $this$mapTo$iv$iv.iterator();
                        while (var13_16.hasNext()) {
                            var15_20 = item$iv$iv = var13_16.next();
                            var27_26 = destination$iv$iv;
                            $i$a$-map-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$excludedTenantsHashSet$1 = false;
                            var27_26.add(String.valueOf(it));
                        }
                        excludedTenantsHashSet = CollectionsKt.toHashSet((Iterable)((List)destination$iv$iv));
                        var9_10 = (List)inputMap.get("excludedTenantsAndDataset");
                        if (var9_10 != null) {
                            $this$map$iv = var9_10;
                            $i$f$map = false;
                            var13_16 = $this$map$iv;
                            destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $i$f$mapTo = false;
                            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                                var18_30 = item$iv$iv;
                                var27_26 = destination$iv$iv /* !! */ ;
                                $i$a$-map-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$excludedTenantDatasetList$1 = false;
                                Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                tenantDatasetSelection = (Map)it;
                                v9 = tenantDatasetSelection.get("tenantId");
                                Intrinsics.checkNotNull(v9, (String)"null cannot be cast to non-null type kotlin.String");
                                tenantId = (String)v9;
                                v10 = tenantDatasetSelection.get("datasetId");
                                Intrinsics.checkNotNull(v10, (String)"null cannot be cast to non-null type kotlin.String");
                                datasetId = (String)v10;
                                var27_26.add(TuplesKt.to((Object)tenantId, (Object)datasetId));
                            }
                            $this$groupBy$iv = (List)destination$iv$iv /* !! */ ;
                            $i$f$groupBy = false;
                            destination$iv$iv /* !! */  = $this$groupBy$iv;
                            destination$iv$iv = new LinkedHashMap<K, V>();
                            $i$f$groupByTo = false;
                            for (E element$iv$iv : $this$groupByTo$iv$iv) {
                                it = (Pair)element$iv$iv;
                                $i$a$-groupBy-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$excludedTenantDatasetList$2 = false;
                                key$iv$iv = (String)it.getFirst();
                                $this$getOrPut$iv$iv$iv = destination$iv$iv;
                                $i$f$getOrPut = false;
                                value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                                if (value$iv$iv$iv == null) {
                                    $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$2$iv$iv = false;
                                    answer$iv$iv$iv = new ArrayList<E>();
                                    $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                                    v11 /* !! */  = answer$iv$iv$iv;
                                } else {
                                    v11 /* !! */  = value$iv$iv$iv;
                                }
                                list$iv$iv = (List)v11 /* !! */ ;
                                $i$a$-groupBy-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$excludedTenantDatasetList$2 = (Pair)element$iv$iv;
                                var27_26 = list$iv$iv;
                                $i$a$-groupBy-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$excludedTenantDatasetList$3 = false;
                                var27_26.add((String)it.getSecond());
                            }
                            $this$mapValues$iv = destination$iv$iv;
                            $i$f$mapValues = false;
                            destination$iv$iv = $this$mapValues$iv;
                            destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                            $i$f$mapValuesTo = false;
                            $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                            $i$f$associateByTo = false;
                            for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                                $this$getOrPut$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
                                var23_39 = destination$iv$iv;
                                $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                                answer$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
                                var28_45 = it$iv$iv.getKey();
                                var27_26 = var23_39;
                                $i$a$-mapValues-SelectTenantsAndSettingsToMigrateMutations$selectTenantsAndSettingsToMigrate$1$excludedTenantDatasetList$4 = false;
                                var29_46 = CollectionsKt.toHashSet((Iterable)((Iterable)entry.getValue()));
                                var27_26.put(var28_45, var29_46);
                            }
                            v12 = destination$iv$iv;
                        } else {
                            v12 = MapsKt.emptyMap();
                        }
                        excludedTenantDatasetList = v12;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v13 = SelectTenantsAndSettingsToMigrateMutations.access$getInfraTenantPreMigrationService$p(this.this$0).saveSelectedTenantsAndSettingsForMigration(migrationId, new AccountAndSettingsMigrationState(excludedTenantDatasetList, excludedTenantsHashSet, partnerConsentSettings), (Continuation<? super Unit>)((Continuation)this));
                        ** if (v13 != var30_2) goto lbl143
lbl142:
                        // 1 sources

                        return var30_2;
lbl143:
                        // 1 sources

                        ** GOTO lbl149
                    }
                    case 2: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v13 = $result;
lbl149:
                            // 2 sources

                            var3_4 = new SelectTenantsAndSettingsToMigrateResultDTO(true);
                        }
                        catch (Exception var4_6) {
                            var3_4 = new SelectTenantsAndSettingsToMigrateResultDTO(false);
                        }
                        return var3_4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SelectTenantsAndSettingsToMigrateResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataMigrationAuthManager access$getDataMigrationAuthManager$p(SelectTenantsAndSettingsToMigrateMutations $this) {
        return $this.dataMigrationAuthManager;
    }

    public static final /* synthetic */ InfraTenantPreMigrationService access$getInfraTenantPreMigrationService$p(SelectTenantsAndSettingsToMigrateMutations $this) {
        return $this.infraTenantPreMigrationService;
    }
}

