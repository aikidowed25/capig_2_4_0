/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerVO
 *  com.facebook.business.audience.consumer.vos.PaginatedAudienceRecordsDTO
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.services.interfaces.AudienceService$DefaultImpls
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO
 *  com.facebook.business.audience.vos.AudienceCriteriaGroupVO
 *  com.facebook.business.audience.vos.AudienceCriteriaVO
 *  com.facebook.business.audience.vos.AudienceCriterionOperatorVO
 *  com.facebook.business.audience.vos.AudienceCriterionTypeVO
 *  com.facebook.business.audience.vos.AudienceCriterionVO
 *  com.facebook.business.audience.vos.AudienceRecordVO
 *  com.facebook.business.audience.vos.AudienceRuleVO
 *  com.facebook.business.audience.vos.PaginatedAudienceVO
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.apache.commons.text.StringEscapeUtils
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.consumer.vos.PaginatedAudienceRecordsDTO;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO;
import com.facebook.business.audience.vos.AudienceCriteriaGroupVO;
import com.facebook.business.audience.vos.AudienceCriteriaVO;
import com.facebook.business.audience.vos.AudienceCriterionOperatorVO;
import com.facebook.business.audience.vos.AudienceCriterionTypeVO;
import com.facebook.business.audience.vos.AudienceCriterionVO;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.util.AuthUtil;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.apache.commons.text.StringEscapeUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u001c\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0014H\u0002J\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u000eJ\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000f0\u000eJ\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "audienceStoreService", "Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "audienceConsumerService", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;Lcom/facebook/business/audience/services/interfaces/AudienceService;Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;)V", "logger", "Lmu/KLogger;", "createAudience", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO;", "criteriaGroupFromMap", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "input", "", "", "deleteAudience", "downloadAudience", "Lcom/facebook/business/audience/consumer/vos/PaginatedAudienceRecordsDTO;", "serializeTheRecords", "records", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "updateAudience", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1557#2:248\n1628#2,2:249\n1557#2:251\n1628#2,3:252\n1630#2:255\n*S KotlinDebug\n*F\n+ 1 AudienceMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceMutations\n*L\n37#1:248\n37#1:249,2\n39#1:251\n39#1:252,3\n37#1:255\n*E\n"})
public final class AudienceMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AudienceStoreService audienceStoreService;
    @NotNull
    private final AudienceService audienceService;
    @NotNull
    private final AudienceConsumerService audienceConsumerService;
    @NotNull
    private final KLogger logger;

    @Inject
    public AudienceMutations(@NotNull CloudBridgeScopes scopes, @NotNull AudienceStoreService audienceStoreService, @NotNull AudienceService audienceService, @NotNull AudienceConsumerService audienceConsumerService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)audienceStoreService, (String)"audienceStoreService");
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerService, (String)"audienceConsumerService");
        this.scopes = scopes;
        this.audienceStoreService = audienceStoreService;
        this.audienceService = audienceService;
        this.audienceConsumerService = audienceConsumerService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaGroupVO criteriaGroupFromMap(Map<String, ? extends Object> input) {
        void $this$mapTo$iv$iv;
        Object object = input.get("operator");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        AudienceCriteriaGroupOperatorVO criteriaGroupOperator = AudienceCriteriaGroupOperatorVO.valueOf((String)((String)object));
        Object object2 = input.get("criteriaList");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
        Iterable $this$map$iv = (List)object2;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void $this$mapTo$iv$iv2;
            void criteriaAsMap;
            Map map = (Map)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Object v = criteriaAsMap.get("conditions");
            Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            Iterable $this$map$iv2 = (List)v;
            boolean $i$f$map2 = false;
            Iterable iterable2 = $this$map$iv2;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
            boolean $i$f$mapTo2 = false;
            for (Object item$iv$iv2 : $this$mapTo$iv$iv2) {
                void it;
                Map map2 = (Map)item$iv$iv2;
                Collection collection2 = destination$iv$iv2;
                boolean bl2 = false;
                Object v2 = it.get("type");
                Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                AudienceCriterionTypeVO audienceCriterionTypeVO = AudienceCriterionTypeVO.valueOf((String)((String)v2));
                Object v3 = it.get("operator");
                Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                AudienceCriterionOperatorVO audienceCriterionOperatorVO = AudienceCriterionOperatorVO.valueOf((String)((String)v3));
                Object v4 = it.get("value");
                Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                collection2.add(new AudienceCriterionVO(audienceCriterionTypeVO, audienceCriterionOperatorVO, (String)v4));
            }
            List conditions = (List)destination$iv$iv2;
            collection.add(new AudienceCriteriaVO(conditions));
        }
        List criteriaList = (List)destination$iv$iv;
        if (!((Collection)criteriaList).isEmpty()) {
            return new AudienceCriteriaGroupVO(criteriaGroupOperator, criteriaList);
        }
        return new AudienceCriteriaGroupVO(criteriaGroupOperator, CollectionsKt.emptyList());
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceDTO>> createAudience() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        V v = inputAsMap.get("storageId");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String storageId = (String)v;
                        V v2 = inputAsMap.get("name");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        String name = (String)v2;
                        V v3 = inputAsMap.get("description");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        String description = (String)v3;
                        V v4 = inputAsMap.get("criteriaGroup");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        AudienceCriteriaGroupVO criteriaGroup = AudienceMutations.access$criteriaGroupFromMap(this.this$0, (Map)v4);
                        if (StringsKt.isBlank((CharSequence)storageId) || StringsKt.isBlank((CharSequence)name)) {
                            throw new BadRequestSGException("Input fields cannot be empty", null, 2, null);
                        }
                        if (AudienceMutations.access$getAudienceStoreService$p(this.this$0).getStoreById(storageId) == null) {
                            throw new BadRequestSGException("Audience store with id: " + storageId + " does not exist.", null, 2, null);
                        }
                        AudienceStoreService audienceStoreService = AudienceMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validatePermissionOnAudienceObject(audienceStoreService, storageId, tenantId);
                        AudienceRuleVO audienceVO = AudienceMutations.access$getAudienceService$p(this.this$0).createRule(storageId, name, description, criteriaGroup);
                        return AudienceDTO.Companion.fromAudienceRuleVO$default(AudienceDTO.Companion, audienceVO, null, 2, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceDTO>> updateAudience() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        List list;
                        void var3_3;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        V v = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String id = (String)v;
                        V v2 = inputAsMap.get("name");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        String name = (String)v2;
                        V v3 = inputAsMap.get("description");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        String description = (String)v3;
                        V v4 = inputAsMap.get("criteriaGroup");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        AudienceCriteriaGroupVO criteriaGroup = AudienceMutations.access$criteriaGroupFromMap(this.this$0, (Map)v4);
                        if (StringsKt.isBlank((CharSequence)id) || StringsKt.isBlank((CharSequence)name)) {
                            throw new BadRequestSGException("Input fields cannot be empty", null, 2, null);
                        }
                        AudienceService audienceService = AudienceMutations.access$getAudienceService$p(this.this$0);
                        AudienceStoreService audienceStoreService = AudienceMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validateByRuleId(audienceService, audienceStoreService, id, (String)var3_3);
                        AudienceRuleVO audienceVO = AudienceMutations.access$getAudienceService$p(this.this$0).updateRule(id, name, description, criteriaGroup);
                        if (env.getSelectionSet().contains("consumers")) {
                            void $this$mapNotNullTo$iv$iv;
                            void $this$mapNotNull$iv;
                            Iterable iterable = audienceVO.getConsumerIds();
                            AudienceMutations audienceMutations = this.this$0;
                            boolean $i$f$mapNotNull = false;
                            void var14_13 = $this$mapNotNull$iv;
                            Collection destination$iv$iv = new ArrayList<E>();
                            boolean $i$f$mapNotNullTo = false;
                            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                            boolean $i$f$forEach = false;
                            Iterator<T> iterator = $this$forEach$iv$iv$iv.iterator();
                            while (iterator.hasNext()) {
                                AudienceConsumerVO it$iv$iv;
                                T element$iv$iv$iv;
                                T element$iv$iv = element$iv$iv$iv = iterator.next();
                                boolean bl = false;
                                String it = (String)element$iv$iv;
                                boolean bl2 = false;
                                if (AudienceMutations.access$getAudienceConsumerService$p(audienceMutations).getConsumerById(it) == null) continue;
                                boolean bl3 = false;
                                destination$iv$iv.add(it$iv$iv);
                            }
                            list = (List)destination$iv$iv;
                        } else {
                            list = CollectionsKt.emptyList();
                        }
                        List consumers = list;
                        return AudienceDTO.Companion.fromAudienceRuleVO(audienceVO, consumers);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> deleteAudience() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        V v = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String id = (String)v;
                        if (((CharSequence)id).length() == 0) {
                            throw new BadRequestSGException("id cannot be blank", null, 2, null);
                        }
                        AudienceService audienceService = AudienceMutations.access$getAudienceService$p(this.this$0);
                        AudienceStoreService audienceStoreService = AudienceMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validateByRuleId(audienceService, audienceStoreService, id, tenantId);
                        AudienceMutations.access$getAudienceService$p(this.this$0).deleteRuleById(id);
                        return id;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<PaginatedAudienceRecordsDTO>> downloadAudience() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PaginatedAudienceRecordsDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        String nextPageToken = (String)inputAsMap.get("nextPageToken");
                        V v = inputAsMap.get("audienceId");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String audienceId = (String)v;
                        AudienceMutations.access$getLogger$p(this.this$0).info((Function0)new Function0<Object>(audienceId, nextPageToken){
                            final /* synthetic */ String $audienceId;
                            final /* synthetic */ String $nextPageToken;
                            {
                                this.$audienceId = $audienceId;
                                this.$nextPageToken = $nextPageToken;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Download audience with id: " + this.$audienceId + ", nextPageToken: " + this.$nextPageToken;
                            }
                        });
                        AudienceService audienceService = AudienceMutations.access$getAudienceService$p(this.this$0);
                        AudienceStoreService audienceStoreService = AudienceMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validateByRuleId(audienceService, audienceStoreService, audienceId, tenantId);
                        int pageSize = 50000;
                        PaginatedAudienceVO records = AudienceService.DefaultImpls.getAudienceByRuleId$default((AudienceService)AudienceMutations.access$getAudienceService$p(this.this$0), (String)audienceId, (int)pageSize, (String)nextPageToken, null, (int)8, null);
                        return new PaginatedAudienceRecordsDTO(AudienceMutations.access$serializeTheRecords(this.this$0, records), records.getHasNextPage() ? records.getNextPageToken() : null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PaginatedAudienceRecordsDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final String serializeTheRecords(PaginatedAudienceVO records) {
        StringBuilder resultBuilder = new StringBuilder();
        String[] stringArray = new String[]{"Email", ",", "Phone", ",", "Madid", ",", "First Name", ",", "Last Name", ",", "First Name Initial", ",", "City", ",", "State", ",", "Country", ",", "Zip Code", ",", "Gender", ",", "Birth Day", ",", "Birth Month", ",", "Birth Year", ",", "SGW Entity Id", ",", "Client Session Id", ",", "External Id"};
        Intrinsics.checkNotNullExpressionValue((Object)StringsKt.append((StringBuilder)resultBuilder, (String[])stringArray).append('\n'), (String)"append(...)");
        for (AudienceRecordVO addedRecord : records.getAddedRecords()) {
            Object[] objectArray = new Object[]{StringEscapeUtils.escapeCsv((String)addedRecord.getEmail()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getPhone()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getMadid()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getFirstName()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getLastName()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getFirstInitial()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getCity()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getState()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getCountry()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getZipCode()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getGender()), ",", addedRecord.getBirthDay(), ",", addedRecord.getBirthMonth(), ",", addedRecord.getBirthYear(), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getSgwEntityId()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getClientSessionId()), ",", StringEscapeUtils.escapeCsv((String)addedRecord.getExternalId())};
            Intrinsics.checkNotNullExpressionValue((Object)StringsKt.append((StringBuilder)resultBuilder, (Object[])objectArray).append('\n'), (String)"append(...)");
        }
        String string = resultBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    public static final /* synthetic */ AudienceCriteriaGroupVO access$criteriaGroupFromMap(AudienceMutations $this, Map input) {
        return $this.criteriaGroupFromMap(input);
    }

    public static final /* synthetic */ AudienceStoreService access$getAudienceStoreService$p(AudienceMutations $this) {
        return $this.audienceStoreService;
    }

    public static final /* synthetic */ AudienceService access$getAudienceService$p(AudienceMutations $this) {
        return $this.audienceService;
    }

    public static final /* synthetic */ AudienceConsumerService access$getAudienceConsumerService$p(AudienceMutations $this) {
        return $this.audienceConsumerService;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(AudienceMutations $this) {
        return $this.logger;
    }

    public static final /* synthetic */ String access$serializeTheRecords(AudienceMutations $this, PaginatedAudienceVO records) {
        return $this.serializeTheRecords(records);
    }
}

