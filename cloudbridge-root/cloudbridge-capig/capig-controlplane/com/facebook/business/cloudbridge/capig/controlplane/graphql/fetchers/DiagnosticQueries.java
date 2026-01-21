/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationDTO
 *  com.facebook.business.cloudbridge.notification.NotificationFilter
 *  com.facebook.business.cloudbridge.notification.NotificationFilter$Builder
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.notification.NotificationService$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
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
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DiagnosticQueries;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.NotificationUtils;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationDTO;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u0013J\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u0013J<\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015\"\b\b\u0000\u0010\u001a*\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u0002H\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0007H\u0082@\u00a2\u0006\u0002\u0010\u001fJ,\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010%J2\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0006\u0010(\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010)J$\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010+J2\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0006\u0010(\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010)J$\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010+J:\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010(\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010/J.\u00100\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015H\u0082@\u00a2\u0006\u0002\u00102R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DiagnosticQueries;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "dataSourceRulesRepository", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "dataDestinationRulesRepository", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "tenantDbDaoCacheWrapper", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;)V", "getDiagnosticForSubjects", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "Lcom/facebook/business/cloudbridge/notification/NotificationDTO;", "getDiagnosticsForSubject", "getResult", "Lcom/facebook/business/cloudbridge/notification/Notification;", "T", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subject", "rulesRepository", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/Object;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "subjectId", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runDataDestinationRule", "subjectIds", "ruleName", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runDataDestinationRules", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runDataSourceRule", "runDataSourceRules", "runRule", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMessageCenterNotification", "diagnosticNotifications", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDiagnosticQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticQueries.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DiagnosticQueries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1557#2:208\n1628#2,3:209\n774#2:212\n865#2,2:213\n1863#2,2:215\n1557#2:217\n1628#2,3:218\n1557#2:221\n1628#2,3:222\n1557#2:226\n1628#2,3:227\n1#3:225\n*S KotlinDebug\n*F\n+ 1 DiagnosticQueries.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DiagnosticQueries\n*L\n88#1:208\n88#1:209,3\n121#1:212\n121#1:213,2\n122#1:215,2\n153#1:217\n153#1:218,3\n188#1:221\n188#1:222,3\n200#1:226\n200#1:227,3\n*E\n"})
public final class DiagnosticQueries {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final NotificationService notificationService;
    @NotNull
    private CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRulesRepository;
    @NotNull
    private CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRulesRepository;
    @NotNull
    private final TenantDbDaoCacheWrapper tenantDbDaoCacheWrapper;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final DataDestinationManager dataDestinationManager;

    @Inject
    public DiagnosticQueries(@NotNull CloudBridgeScopes scopes, @NotNull NotificationService notificationService, @NotNull CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRulesRepository, @NotNull CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRulesRepository, @NotNull TenantDbDaoCacheWrapper tenantDbDaoCacheWrapper, @NotNull DataSourceManager dataSourceManager, @NotNull DataDestinationManager dataDestinationManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter(dataSourceRulesRepository, (String)"dataSourceRulesRepository");
        Intrinsics.checkNotNullParameter(dataDestinationRulesRepository, (String)"dataDestinationRulesRepository");
        Intrinsics.checkNotNullParameter((Object)tenantDbDaoCacheWrapper, (String)"tenantDbDaoCacheWrapper");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        this.scopes = scopes;
        this.notificationService = notificationService;
        this.dataSourceRulesRepository = dataSourceRulesRepository;
        this.dataDestinationRulesRepository = dataDestinationRulesRepository;
        this.tenantDbDaoCacheWrapper = tenantDbDaoCacheWrapper;
        this.dataSourceManager = dataSourceManager;
        this.dataDestinationManager = dataDestinationManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<List<NotificationDTO>>> getDiagnosticForSubjects() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends NotificationDTO>>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DiagnosticQueries this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                block8: {
                    var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            env = (DataFetchingEnvironment)this.L$0;
                            v0 = env.getArgument("input");
                            Intrinsics.checkNotNull((Object)v0);
                            input = (Map)v0;
                            v1 = input.get("tenantId");
                            Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                            tenantId = (String)v1;
                            v2 = input.get("subjectIds");
                            Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            subjectIds = (List)v2;
                            $this$first$iv = (Iterable)NotificationSubjectType.getEntries();
                            $i$f$first = false;
                            for (T element$iv : $this$first$iv) {
                                it = (NotificationSubjectType)element$iv;
                                $i$a$-first-DiagnosticQueries$getDiagnosticForSubjects$1$subjectType$1 = false;
                                if (!Intrinsics.areEqual((Object)it.name(), input.get("subjectType"))) continue;
                                ** GOTO lbl23
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
lbl23:
                            // 1 sources

                            subjectType = (NotificationSubjectType)element$iv;
                            $i$f$first = input.get("ruleName");
                            Intrinsics.checkNotNull($i$f$first, (String)"null cannot be cast to non-null type kotlin.String");
                            ruleName = (String)$i$f$first;
                            this.L$0 = subjectIds;
                            this.L$1 = subjectType;
                            this.L$2 = ruleName;
                            this.label = 1;
                            v3 = DiagnosticQueries.access$getTenantDbDaoCacheWrapper$p(this.this$0).getByIdFast(tenantId, (Continuation)this);
                            if (v3 == var13_2) {
                                return var13_2;
                            }
                            ** GOTO lbl41
                        }
                        case 1: {
                            ruleName = (String)this.L$2;
                            subjectType = (NotificationSubjectType)this.L$1;
                            subjectIds = (List)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl41:
                            // 2 sources

                            if ((tenant = (Tenant)v3) == null) break;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 2;
                            v4 = DiagnosticQueries.access$runRule(this.this$0, tenant, subjectIds, subjectType, ruleName, (Continuation)this);
                            if (v4 == var13_2) {
                                return var13_2;
                            }
                            ** GOTO lbl53
                        }
                        case 2: {
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl53:
                            // 2 sources

                            v5 = (List)v4;
                            break block8;
                        }
                    }
                    v5 = CollectionsKt.emptyList();
                }
                return v5;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<NotificationDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<List<NotificationDTO>>> getDiagnosticsForSubject() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends NotificationDTO>>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DiagnosticQueries this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                block8: {
                    var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            env = (DataFetchingEnvironment)this.L$0;
                            v0 = env.getArgument("input");
                            Intrinsics.checkNotNull((Object)v0);
                            input = (Map)v0;
                            v1 = input.get("tenantId");
                            Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                            tenantId = (String)v1;
                            v2 = input.get("subjectId");
                            Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                            subjectId = (String)v2;
                            $this$first$iv = (Iterable)NotificationSubjectType.getEntries();
                            $i$f$first = false;
                            for (T element$iv : $this$first$iv) {
                                it = (NotificationSubjectType)element$iv;
                                $i$a$-first-DiagnosticQueries$getDiagnosticsForSubject$1$subjectType$1 = false;
                                if (!Intrinsics.areEqual((Object)it.name(), input.get("subjectType"))) continue;
                                ** GOTO lbl23
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
lbl23:
                            // 1 sources

                            subjectType = (NotificationSubjectType)element$iv;
                            this.L$0 = subjectId;
                            this.L$1 = subjectType;
                            this.label = 1;
                            v3 = DiagnosticQueries.access$getTenantDbDaoCacheWrapper$p(this.this$0).getByIdFast(tenantId, (Continuation)this);
                            if (v3 == var13_2) {
                                return var13_2;
                            }
                            ** GOTO lbl36
                        }
                        case 1: {
                            subjectType = (NotificationSubjectType)this.L$1;
                            subjectId = (String)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl36:
                            // 2 sources

                            if ((tenant = (Tenant)v3) == null) break;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 2;
                            v4 = DiagnosticQueries.access$run(this.this$0, subjectType, tenant, subjectId, (Continuation)this);
                            if (v4 == var13_2) {
                                return var13_2;
                            }
                            ** GOTO lbl47
                        }
                        case 2: {
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl47:
                            // 2 sources

                            v5 = (List)v4;
                            break block8;
                        }
                    }
                    v5 = CollectionsKt.emptyList();
                }
                return v5;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<NotificationDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    private final Object runRule(Tenant var1_1, List<String> var2_2, NotificationSubjectType var3_3, String var4_4, Continuation<? super List<NotificationDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    private final Object updateMessageCenterNotification(Tenant var1_1, String var2_2, List<Notification> var3_3, Continuation<? super Notification> $completion) {
        if (!($completion instanceof updateMessageCenterNotification.1)) ** GOTO lbl-1000
        var16_5 = $completion;
        if ((var16_5.label & -2147483648) != 0) {
            var16_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DiagnosticQueries this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DiagnosticQueries.access$updateMessageCenterNotification(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                messageCenterNotification = NotificationUtils.Companion.createAggregateNotificationForSubject((List<Notification>)diagnosticNotifications);
                if (messageCenterNotification != null) break;
                $continuation.L$0 = this;
                $continuation.L$1 = messageCenterNotification;
                $continuation.label = 1;
                v0 = NotificationService.DefaultImpls.getNotificationsForTenant$default((NotificationService)this.notificationService, (NotificationFilter)new NotificationFilter.Builder(tenant.getId(), var2_2, NotificationChannel.MESSAGE_CENTER, null, NotificationApplication.CAPIG, 8, null).build(), null, (Continuation)$continuation, (int)2, null);
                if (v0 == var17_7) {
                    return var17_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                messageCenterNotification = (Notification)$continuation.L$1;
                this = (DiagnosticQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $this$filter$iv = ((EntityPage)v0).getItems();
                $i$f$filter = false;
                var8_11 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Notification)element$iv$iv;
                    $i$a$-filter-DiagnosticQueries$updateMessageCenterNotification$2 = false;
                    if (!NotificationUtils.Companion.getAGGREGATE_NOTIFICATION_TYPES().contains(it.getNotificationType())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$forEach$iv = (List)destination$iv$iv;
                $i$f$forEach = false;
                var8_11 = $this$forEach$iv.iterator();
lbl41:
                // 3 sources

                while (var8_11.hasNext()) {
                    element$iv = var8_11.next();
                    it = (Notification)element$iv;
                    $i$a$-forEach-DiagnosticQueries$updateMessageCenterNotification$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = messageCenterNotification;
                    $continuation.L$2 = var8_11;
                    $continuation.label = 2;
                    v1 = this.notificationService.dismissNotification(it, (Continuation)$continuation);
                    if (v1 != var17_7) continue;
                    return var17_7;
                }
                ** GOTO lbl72
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-DiagnosticQueries$updateMessageCenterNotification$3 = false;
                var8_11 = (Iterator)$continuation.L$2;
                messageCenterNotification = (Notification)$continuation.L$1;
                this = (DiagnosticQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl41
            }
        }
        $continuation.L$0 = messageCenterNotification;
        $continuation.label = 3;
        v2 = this.notificationService.triggerNotification(messageCenterNotification, (Continuation)$continuation);
        if (v2 == var17_7) {
            return var17_7;
        }
        ** GOTO lbl72
        {
            case 3: {
                messageCenterNotification = (Notification)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl72:
                // 3 sources

                return messageCenterNotification;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object run(NotificationSubjectType var1_1, Tenant var2_2, String var3_3, Continuation<? super List<NotificationDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    private final Object runDataSourceRules(Tenant var1_1, String var2_2, Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof runDataSourceRules.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DiagnosticQueries this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DiagnosticQueries.access$runDataSourceRules(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.label = 1;
                v1 = this.dataSourceManager.getDataSource(v0, (String)subjectId, (Continuation<? super DataSourceDTO>)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                tenant = (Tenant)$continuation.L$1;
                this = (DiagnosticQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                subject = (DataSourceDTO)v1;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = this.getResult(tenant, subject, this.dataSourceRulesRepository, (Continuation<? super List<Notification>>)$continuation);
                if (v2 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl37
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl37:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object runDataDestinationRules(Tenant var1_1, String var2_2, Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof runDataDestinationRules.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DiagnosticQueries this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DiagnosticQueries.access$runDataDestinationRules(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.label = 1;
                v1 = DataDestinationManager.getDataDestination$default(this.dataDestinationManager, v0, (String)subjectId, false, null, (Continuation)$continuation, 12, null);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                tenant = (Tenant)$continuation.L$1;
                this = (DiagnosticQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                subject = (DataDestinationDTO)v1;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = this.getResult(tenant, subject, this.dataDestinationRulesRepository, (Continuation<? super List<Notification>>)$continuation);
                if (v2 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl37
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl37:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final <T> Object getResult(Tenant tenant, T subject, CapigNotificationDiagnosticRuleRepository<T> rulesRepository, Continuation<? super List<Notification>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Notification>>, Object>(rulesRepository, tenant, subject, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ CapigNotificationDiagnosticRuleRepository<T> $rulesRepository;
            final /* synthetic */ Tenant $tenant;
            final /* synthetic */ T $subject;
            {
                this.$rulesRepository = $rulesRepository;
                this.$tenant = $tenant;
                this.$subject = $subject;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$mapTo$iv$iv;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                        Iterable $this$map$iv = this.$rulesRepository.getRules();
                        Tenant tenant = this.$tenant;
                        T t = this.$subject;
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void it;
                            CapigNotificationDiagnosticRule capigNotificationDiagnosticRule = (CapigNotificationDiagnosticRule)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Notification>>, Object>(it, tenant, t, null){
                                int label;
                                final /* synthetic */ CapigNotificationDiagnosticRule<T> $it;
                                final /* synthetic */ Tenant $tenant;
                                final /* synthetic */ T $subject;
                                {
                                    this.$it = $it;
                                    this.$tenant = $tenant;
                                    this.$subject = $subject;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - void declaration
                                 * Enabled force condition propagation
                                 * Lifted jumps to return sites
                                 */
                                public final Object invokeSuspend(Object object) {
                                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)object);
                                            this.label = 1;
                                            Object object3 = this.$it.runWithNotifications(this.$tenant, CollectionsKt.listOf(this.$subject), (Continuation<List<Notification>>)((Continuation)this));
                                            if (object3 != object2) return object3;
                                            return object2;
                                        }
                                        case 1: {
                                            void $result;
                                            ResultKt.throwOnFailure((Object)$result);
                                            Object object3 = $result;
                                            return object3;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super List<Notification>> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        this.label = 1;
                        Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
                        if (object3 != object2) return CollectionsKt.flatten((Iterable)((Iterable)object3));
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return CollectionsKt.flatten((Iterable)((Iterable)object3));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<Notification>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object runDataSourceRule(Tenant var1_1, List<String> var2_2, String var3_3, Continuation<? super List<Notification>> $completion) {
        block13: {
            if (!($completion instanceof runDataSourceRule.1)) ** GOTO lbl-1000
            var17_5 = $completion;
            if ((var17_5.label & -2147483648) != 0) {
                var17_5.label -= -2147483648;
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
                    /* synthetic */ Object result;
                    final /* synthetic */ DiagnosticQueries this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DiagnosticQueries.access$runDataSourceRule(this.this$0, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var18_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$map$iv = (Iterable)subjectIds;
                    $i$f$map = false;
                    var8_11 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    var11_15 = $this$mapTo$iv$iv.iterator();
lbl18:
                    // 2 sources

                    while (var11_15.hasNext()) {
                        item$iv$iv = var11_15.next();
                        var13_18 = (String)item$iv$iv;
                        var15_20 = destination$iv$iv;
                        $i$a$-map-DiagnosticQueries$runDataSourceRule$subjects$1 = false;
                        v0 = tenant.getId();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenant;
                        $continuation.L$2 = ruleName;
                        $continuation.L$3 = destination$iv$iv;
                        $continuation.L$4 = var11_15;
                        $continuation.L$5 = var15_20;
                        $continuation.label = 1;
                        v1 = this.dataSourceManager.getDataSource(v0, (String)it, (Continuation<? super DataSourceDTO>)$continuation);
                        if (v1 == var18_7) {
                            return var18_7;
                        }
                        ** GOTO lbl49
                    }
                    break;
                }
                case 1: {
                    $i$f$map = false;
                    $i$f$mapTo = false;
                    $i$a$-map-DiagnosticQueries$runDataSourceRule$subjects$1 = false;
                    var15_20 = (Collection)$continuation.L$5;
                    var11_15 = (Iterator<T>)$continuation.L$4;
                    destination$iv$iv = (Collection)$continuation.L$3;
                    ruleName = (String)$continuation.L$2;
                    tenant = (Tenant)$continuation.L$1;
                    this = (DiagnosticQueries)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl49:
                    // 2 sources

                    var15_20.add((DataSourceDTO)v1);
                    ** GOTO lbl18
                }
            }
            subjects = (List)destination$iv$iv;
            var8_11 = this.dataSourceRulesRepository.getRules();
            for (T var10_14 : var8_11) {
                it = (CapigNotificationDiagnosticRule)var10_14;
                $i$a$-find-DiagnosticQueries$runDataSourceRule$2 = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)ruleName)) continue;
                v2 = var10_14;
                break block13;
            }
            v2 = null;
        }
        var6_8 = v2;
        if (var6_8 == null) ** GOTO lbl-1000
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 2;
        v3 = var6_8.runWithNotifications(tenant, subjects, (Continuation<List<Notification>>)$continuation);
        if (v3 == var18_7) {
            return var18_7;
        }
        ** GOTO lbl78
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl78:
                // 2 sources

                if ((var7_10 = (List)v3) != null) {
                    v4 = var7_10;
                } else lbl-1000:
                // 2 sources

                {
                    v4 = CollectionsKt.emptyList();
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object runDataDestinationRule(Tenant var1_1, List<String> var2_2, String var3_3, Continuation<? super List<Notification>> $completion) {
        block13: {
            if (!($completion instanceof runDataDestinationRule.1)) ** GOTO lbl-1000
            var17_5 = $completion;
            if ((var17_5.label & -2147483648) != 0) {
                var17_5.label -= -2147483648;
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
                    /* synthetic */ Object result;
                    final /* synthetic */ DiagnosticQueries this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DiagnosticQueries.access$runDataDestinationRule(this.this$0, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var18_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$map$iv = (Iterable)subjectIds;
                    $i$f$map = false;
                    var8_11 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    var11_15 = $this$mapTo$iv$iv.iterator();
lbl18:
                    // 2 sources

                    while (var11_15.hasNext()) {
                        item$iv$iv = var11_15.next();
                        var13_18 = (String)item$iv$iv;
                        var15_20 = destination$iv$iv;
                        $i$a$-map-DiagnosticQueries$runDataDestinationRule$subjects$1 = false;
                        v0 = tenant.getId();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenant;
                        $continuation.L$2 = ruleName;
                        $continuation.L$3 = destination$iv$iv;
                        $continuation.L$4 = var11_15;
                        $continuation.L$5 = var15_20;
                        $continuation.label = 1;
                        v1 = DataDestinationManager.getDataDestination$default(this.dataDestinationManager, v0, (String)it, false, null, (Continuation)$continuation, 12, null);
                        if (v1 == var18_7) {
                            return var18_7;
                        }
                        ** GOTO lbl49
                    }
                    break;
                }
                case 1: {
                    $i$f$map = false;
                    $i$f$mapTo = false;
                    $i$a$-map-DiagnosticQueries$runDataDestinationRule$subjects$1 = false;
                    var15_20 = (Collection)$continuation.L$5;
                    var11_15 = (Iterator<T>)$continuation.L$4;
                    destination$iv$iv = (Collection)$continuation.L$3;
                    ruleName = (String)$continuation.L$2;
                    tenant = (Tenant)$continuation.L$1;
                    this = (DiagnosticQueries)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl49:
                    // 2 sources

                    var15_20.add((DataDestinationDTO)v1);
                    ** GOTO lbl18
                }
            }
            subjects = (List)destination$iv$iv;
            var8_11 = this.dataDestinationRulesRepository.getRules();
            for (T var10_14 : var8_11) {
                it = (CapigNotificationDiagnosticRule)var10_14;
                $i$a$-find-DiagnosticQueries$runDataDestinationRule$2 = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)ruleName)) continue;
                v2 = var10_14;
                break block13;
            }
            v2 = null;
        }
        var6_8 = v2;
        if (var6_8 == null) ** GOTO lbl-1000
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 2;
        v3 = var6_8.runWithNotifications(tenant, subjects, (Continuation<List<Notification>>)$continuation);
        if (v3 == var18_7) {
            return var18_7;
        }
        ** GOTO lbl78
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl78:
                // 2 sources

                if ((var7_10 = (List)v3) != null) {
                    v4 = var7_10;
                } else lbl-1000:
                // 2 sources

                {
                    v4 = CollectionsKt.emptyList();
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ TenantDbDaoCacheWrapper access$getTenantDbDaoCacheWrapper$p(DiagnosticQueries $this) {
        return $this.tenantDbDaoCacheWrapper;
    }

    public static final /* synthetic */ Object access$runRule(DiagnosticQueries $this, Tenant tenant, List subjectIds, NotificationSubjectType subjectType, String ruleName, Continuation $completion) {
        return $this.runRule(tenant, subjectIds, subjectType, ruleName, (Continuation<? super List<NotificationDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$run(DiagnosticQueries $this, NotificationSubjectType subjectType, Tenant tenant, String subjectId, Continuation $completion) {
        return $this.run(subjectType, tenant, subjectId, (Continuation<? super List<NotificationDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$updateMessageCenterNotification(DiagnosticQueries $this, Tenant tenant, String subjectId, List diagnosticNotifications, Continuation $completion) {
        return $this.updateMessageCenterNotification(tenant, subjectId, diagnosticNotifications, (Continuation<? super Notification>)$completion);
    }

    public static final /* synthetic */ Object access$runDataSourceRules(DiagnosticQueries $this, Tenant tenant, String subjectId, Continuation $completion) {
        return $this.runDataSourceRules(tenant, subjectId, (Continuation<? super List<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$runDataDestinationRules(DiagnosticQueries $this, Tenant tenant, String subjectId, Continuation $completion) {
        return $this.runDataDestinationRules(tenant, subjectId, (Continuation<? super List<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$getResult(DiagnosticQueries $this, Tenant tenant, Object subject, CapigNotificationDiagnosticRuleRepository rulesRepository, Continuation $completion) {
        return $this.getResult(tenant, subject, rulesRepository, (Continuation<? super List<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$runDataSourceRule(DiagnosticQueries $this, Tenant tenant, List subjectIds, String ruleName, Continuation $completion) {
        return $this.runDataSourceRule(tenant, subjectIds, ruleName, (Continuation<? super List<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$runDataDestinationRule(DiagnosticQueries $this, Tenant tenant, List subjectIds, String ruleName, Continuation $completion) {
        return $this.runDataDestinationRule(tenant, subjectIds, ruleName, (Continuation<? super List<Notification>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[NotificationSubjectType.values().length];
            try {
                nArray[NotificationSubjectType.DATA_SOURCE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[NotificationSubjectType.DATA_DESTINATION.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

