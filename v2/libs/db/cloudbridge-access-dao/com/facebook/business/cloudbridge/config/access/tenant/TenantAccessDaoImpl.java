/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequenceScope
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.tenant;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.BaseAccessDao;
import com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantValue;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import io.micrometer.core.instrument.Timer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0018JF\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020$H\u0096@\u00a2\u0006\u0002\u0010%J8\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0&2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010 2\b\u0010(\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020$H\u0096@\u00a2\u0006\u0002\u0010)J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0096@\u00a2\u0006\u0002\u0010+J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0-H\u0002J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030-H\u0002J\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0096@\u00a2\u0006\u0002\u0010+J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0096@\u00a2\u0006\u0002\u0010+J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0096@\u00a2\u0006\u0002\u0010+J\u0018\u00102\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u000204H\u0096@\u00a2\u0006\u0002\u00105J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u00107\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u00108J\u0018\u00109\u001a\u00020:2\b\u0010\"\u001a\u0004\u0018\u00010 H\u0096@\u00a2\u0006\u0002\u00108J\u0016\u0010;\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0018J\f\u0010<\u001a\u00020\u0016*\u00020\u0003H\u0002J<\u0010=\u001a\b\u0012\u0004\u0012\u0002H>0\u001a\"\u0004\b\u0000\u0010>*\b\u0012\u0004\u0012\u0002H>0\u001a2\u0006\u0010?\u001a\u00020$2\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u0002H>\u0012\u0006\u0012\u0004\u0018\u00010 0AH\u0002J\f\u0010B\u001a\u00020\u0003*\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006C"}, d2={"Lcom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "Lcom/facebook/business/cloudbridge/config/access/BaseAccessDao;", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "coreAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/core/CoreAccessPatterns;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/config/access/core/CoreAccessPatterns;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "deleteTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "getAfterCursorTracker", "getAllPartnerAllowedTenantIdsTracker", "getAllPartnerAllowedTenantsTracker", "getAllTenantIdsTracker", "getAllTracker", "getByIdTracker", "getTenantsByNameTracker", "insertTracker", "delete", "", "dbObject", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAfterCursor", "", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "offset", "", "limit", "order", "", "sort", "filter", "canPartnerManage", "", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "lastEvaluatedKey", "tenantNameFilter", "(ILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCore", "Lkotlin/sequences/Sequence;", "getAllInner", "getAllPartnerAllowedTenantIds", "getAllPartnerAllowedTenants", "getAllTenantIds", "getById", "key", "Ljava/io/Serializable;", "(Ljava/io/Serializable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantsByName", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalCount", "", "insert", "loadLinks", "sorted", "E", "ascending", "sorter", "Lkotlin/Function1;", "withoutLinks", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantAccessDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoImpl\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 4 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n1272#2,3:212\n59#3,2:215\n61#3:220\n62#3,2:222\n66#3:225\n59#3,2:226\n61#3:231\n62#3,2:233\n66#3:236\n59#3,2:237\n61#3:242\n62#3,2:244\n66#3:247\n59#3,2:248\n61#3:253\n62#3,2:255\n66#3:258\n59#3,2:259\n61#3:264\n62#3,2:266\n66#3:269\n59#3,2:270\n61#3:275\n62#3,2:277\n66#3:280\n59#3,2:281\n61#3:286\n62#3,2:288\n66#3:291\n59#3,2:292\n61#3:297\n62#3,2:299\n66#3:302\n59#3,2:303\n61#3:308\n62#3,5:324\n59#3,2:332\n61#3:337\n62#3,2:339\n66#3:342\n55#4,3:217\n59#4:224\n55#4,3:228\n59#4:235\n55#4,3:239\n59#4:246\n55#4,3:250\n59#4:257\n55#4,3:261\n59#4:268\n55#4,3:272\n59#4:279\n55#4,3:283\n59#4:290\n55#4,3:294\n59#4:301\n55#4,3:305\n59#4:323\n55#4,3:334\n59#4:341\n1#5:221\n1#5:232\n1#5:243\n1#5:254\n1#5:265\n1#5:276\n1#5:287\n1#5:298\n1#5:309\n1#5:320\n1#5:338\n1611#6,9:310\n1863#6:319\n1864#6:321\n1620#6:322\n1863#6,2:329\n1620#6:331\n1053#6,10:343\n1863#6,2:353\n1557#6:355\n1628#6,3:356\n*S KotlinDebug\n*F\n+ 1 TenantAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoImpl\n*L\n27#1:212,3\n37#1:215,2\n37#1:220\n37#1:222,2\n37#1:225\n47#1:226,2\n47#1:231\n47#1:233,2\n47#1:236\n54#1:237,2\n54#1:242\n54#1:244,2\n54#1:247\n84#1:248,2\n84#1:253\n84#1:255,2\n84#1:258\n91#1:259,2\n91#1:264\n91#1:266,2\n91#1:269\n104#1:270,2\n104#1:275\n104#1:277,2\n104#1:280\n115#1:281,2\n115#1:286\n115#1:288,2\n115#1:291\n133#1:292,2\n133#1:297\n133#1:299,2\n133#1:302\n158#1:303,2\n158#1:308\n158#1:324,5\n185#1:332,2\n185#1:337\n185#1:339,2\n185#1:342\n37#1:217,3\n37#1:224\n47#1:228,3\n47#1:235\n54#1:239,3\n54#1:246\n84#1:250,3\n84#1:257\n91#1:261,3\n91#1:268\n104#1:272,3\n104#1:279\n115#1:283,3\n115#1:290\n133#1:294,3\n133#1:301\n158#1:305,3\n158#1:323\n185#1:334,3\n185#1:341\n37#1:221\n47#1:232\n54#1:243\n84#1:254\n91#1:265\n104#1:276\n115#1:287\n133#1:298\n158#1:309\n177#1:320\n185#1:338\n177#1:310,9\n177#1:319\n177#1:321\n177#1:322\n177#1:329,2\n177#1:331\n190#1:343,10\n193#1:353,2\n200#1:355\n200#1:356,3\n*E\n"})
public final class TenantAccessDaoImpl
extends BaseAccessDao<Tenant>
implements TenantDbDao {
    @NotNull
    private final CoreAccessPatterns coreAccessPatterns;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeMetricsTracker getAllPartnerAllowedTenantsTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllPartnerAllowedTenantIdsTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllTenantIdsTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getByIdTracker;
    @NotNull
    private final CloudbridgeMetricsTracker insertTracker;
    @NotNull
    private final CloudbridgeMetricsTracker deleteTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAfterCursorTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getTenantsByNameTracker;

    @Inject
    public TenantAccessDaoImpl(@NotNull CoreAccessPatterns coreAccessPatterns, @NotNull CloudbridgeMetrics metrics, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)coreAccessPatterns, (String)"coreAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.coreAccessPatterns = coreAccessPatterns;
        this.scopes = scopes;
        this.getAllPartnerAllowedTenantsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAllPartnerAllowedTenants", (boolean)false, (int)2, null);
        this.getAllPartnerAllowedTenantIdsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAllPartnerAllowedTenantIds", (boolean)false, (int)2, null);
        this.getAllTenantIdsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAllTenantIds", (boolean)false, (int)2, null);
        this.getAllTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAll", (boolean)false, (int)2, null);
        this.getByIdTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getById", (boolean)false, (int)2, null);
        this.insertTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_insert", (boolean)false, (int)2, null);
        this.deleteTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_delete", (boolean)false, (int)2, null);
        this.getAfterCursorTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAfterCursor", (boolean)false, (int)2, null);
        this.getTenantsByNameTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getTenantsByName", (boolean)false, (int)2, null);
    }

    @Override
    @Nullable
    public Object getTotalCount(@Nullable String filter, @NotNull Continuation<? super Long> $completion) {
        long l;
        CharSequence charSequence = filter;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            l = this.coreAccessPatterns.countAllTenantsConfig(Reflection.getOrCreateKotlinClass(TenantValue.class));
        } else {
            Sequence<Tenant> $this$count$iv = this.getAllInner();
            boolean $i$f$count = false;
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Tenant it = (Tenant)element$iv;
                boolean bl = false;
                String string = it.getName();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getName(...)");
                if (!(StringsKt.indexOf$default((CharSequence)string, (String)filter, (int)0, (boolean)false, (int)6, null) != -1) || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            l = count$iv;
        }
        return Boxing.boxLong((long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAllPartnerAllowedTenants(@NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getAllPartnerAllowedTenants.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllPartnerAllowedTenants((Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllPartnerAllowedTenantsTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var8_15 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var8_15 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenants$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>(this){
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant> invoke() {
                        return SequencesKt.toList((Sequence)SequencesKt.filter((Sequence)TenantAccessDaoImpl.access$getAllCore(this.this$0), (Function1)getAllPartnerAllowedTenants.2.1.INSTANCE));
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenants$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var9_16 = Result.constructor-impl((Object)((List)v0));
                    {
                        catch (Throwable var10_19) {
                            var9_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_19));
                        }
                    }
                    var8_15 /* !! */  = var9_16;
                    if (Result.exceptionOrNull-impl((Object)var8_15 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var8_15 /* !! */ );
                    var13_25 /* !! */  = var8_15 /* !! */ ;
                    v1 = var13_25 /* !! */ ;
                    ** GOTO lbl86
                }
                catch (Throwable var13_26) {
                    throw var13_26;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenants$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenants$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (List)v2;
lbl86:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAllPartnerAllowedTenantIds(@NotNull Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getAllPartnerAllowedTenantIds.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllPartnerAllowedTenantIds((Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllPartnerAllowedTenantIdsTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var8_15 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var8_15 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Sequence<? extends Tenant>>(this){
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final Sequence<Tenant> invoke() {
                        return SequencesKt.filter((Sequence)TenantAccessDaoImpl.access$getAllInner(this.this$0), (Function1)getAllPartnerAllowedTenantIds.2.1.INSTANCE);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var9_16 = Result.constructor-impl((Object)SequencesKt.toList((Sequence)SequencesKt.map((Sequence)((Sequence)v0), (Function1)getAllPartnerAllowedTenantIds.2.2.INSTANCE)));
                    {
                        catch (Throwable var10_19) {
                            var9_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_19));
                        }
                    }
                    var8_15 /* !! */  = var9_16;
                    if (Result.exceptionOrNull-impl((Object)var8_15 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var8_15 /* !! */ );
                    var13_25 /* !! */  = var8_15 /* !! */ ;
                    v1 = var13_25 /* !! */ ;
                    ** GOTO lbl86
                }
                catch (Throwable var13_26) {
                    throw var13_26;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = SequencesKt.toList((Sequence)SequencesKt.map((Sequence)((Sequence)v2), (Function1)getAllPartnerAllowedTenantIds.2.2.INSTANCE));
lbl86:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAllTenantIds(@NotNull Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getAllTenantIds.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllTenantIds((Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllTenantIdsTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var8_15 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var8_15 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$getAllTenantIds$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Sequence<? extends Tenant>>(this){
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final Sequence<Tenant> invoke() {
                        return TenantAccessDaoImpl.access$getAllInner(this.this$0);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$getAllTenantIds$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var9_16 = Result.constructor-impl((Object)SequencesKt.map((Sequence)((Sequence)v0), (Function1)getAllTenantIds.2.2.INSTANCE));
                    {
                        catch (Throwable var10_19) {
                            var9_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_19));
                        }
                    }
                    var8_15 /* !! */  = var9_16;
                    if (Result.exceptionOrNull-impl((Object)var8_15 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var8_15 /* !! */ );
                    var13_25 /* !! */  = var8_15 /* !! */ ;
                    v1 = var13_25 /* !! */ ;
                    ** GOTO lbl86
                }
                catch (Throwable var13_26) {
                    throw var13_26;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$getAllTenantIds$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$getAllTenantIds$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = SequencesKt.map((Sequence)((Sequence)v2), (Function1)getAllTenantIds.2.2.INSTANCE);
lbl86:
                // 2 sources

                return SequencesKt.toList((Sequence)v1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Sequence<Tenant> getAllInner() {
        return SequencesKt.sequence((Function2)((Function2)new Function2<SequenceScope<? super Tenant>, Continuation<? super Unit>, Object>(this, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ TenantAccessDaoImpl this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var21_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$sequence = (SequenceScope)this.L$0;
                        lastKey = null;
                        while (true) {
                            page = CoreAccessPatterns.DefaultImpls.loadAllTenantsConfig$default((CoreAccessPatterns)TenantAccessDaoImpl.access$getCoreAccessPatterns$p(this.this$0), (KClass)Reflection.getOrCreateKotlinClass(TenantValue.class), (int)5000, (String)lastKey, null, (boolean)false, (int)24, null);
                            var5_6 = page.getItems();
                            var20_21 = $this$sequence;
                            $i$f$mapNotNull = false;
                            var7_8 = $this$mapNotNull$iv;
                            destination$iv$iv = new ArrayList<E>();
                            $i$f$mapNotNullTo = false;
                            $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                            $i$f$forEach = false;
                            var12_13 = $this$forEach$iv$iv$iv.iterator();
                            while (var12_13.hasNext()) {
                                element$iv$iv = element$iv$iv$iv = var12_13.next();
                                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                it = (TenantValue)element$iv$iv;
                                $i$a$-mapNotNull-TenantAccessDaoImpl$getAllInner$1$1 = false;
                                if (it.getTenant() == null) continue;
                                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                                destination$iv$iv.add(it$iv$iv);
                            }
                            this.L$0 = $this$sequence;
                            this.L$1 = page;
                            this.label = 1;
                            v0 = var20_21.yieldAll((Iterable)((List)destination$iv$iv), (Continuation)this);
                            if (v0 != var21_2) continue;
                            return var21_2;
                        }
                    }
                    case 1: {
                        page = (EntityPage)this.L$1;
                        $this$sequence = (SequenceScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
                        if ((lastKey = page.getLastEvaluatedKey()) != null) ** continue;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(SequenceScope<? super Tenant> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Sequence<com.facebook.business.cloudbridge.datamodel.tenant.Tenant> getAllCore() {
        return SequencesKt.map(this.getAllInner(), (Function1)getAllCore.1.INSTANCE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object getAll(@NotNull Continuation<? super List<? extends Tenant>> $completion) {
        if (!($completion instanceof getAll.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAll((Continuation<? super List<? extends Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var8_15 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var8_15 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$getAll$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends Tenant>>(this){
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<Tenant> invoke() {
                        return SequencesKt.toList((Sequence)SequencesKt.onEach((Sequence)TenantAccessDaoImpl.access$getAllInner(this.this$0), (Function1)((Function1)new Function1<Tenant, Unit>(this.this$0){
                            final /* synthetic */ TenantAccessDaoImpl this$0;
                            {
                                this.this$0 = $receiver;
                                super(1);
                            }

                            public final void invoke(Tenant it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                TenantAccessDaoImpl.access$loadLinks(this.this$0, it);
                            }
                        })));
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$getAll$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var9_16 = Result.constructor-impl((Object)((List)v0));
                    {
                        catch (Throwable var10_19) {
                            var9_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_19));
                        }
                    }
                    var8_15 /* !! */  = var9_16;
                    if (Result.exceptionOrNull-impl((Object)var8_15 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var8_15 /* !! */ );
                    var13_25 /* !! */  = var8_15 /* !! */ ;
                    v1 = var13_25 /* !! */ ;
                    ** GOTO lbl86
                }
                catch (Throwable var13_26) {
                    throw var13_26;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$getAll$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$getAll$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (List)v2;
lbl86:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getById(@NotNull Serializable var1_1, @NotNull Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getById.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getById(null, (Continuation<? super Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getByIdTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$getById$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Tenant>((Serializable)key, this){
                    final /* synthetic */ Serializable $key;
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    {
                        this.$key = $key;
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final Tenant invoke() {
                        Tenant tenant;
                        TenantValue config;
                        Serializable serializable = this.$key;
                        Intrinsics.checkNotNull((Object)serializable, (String)"null cannot be cast to non-null type kotlin.String");
                        String tenantId = (String)((Object)serializable);
                        TenantValue tenantValue = config = (TenantValue)TenantAccessDaoImpl.access$getCoreAccessPatterns$p(this.this$0).loadTenantConfig(Reflection.getOrCreateKotlinClass(TenantValue.class), tenantId, true);
                        Object object = tenant = tenantValue != null ? tenantValue.getTenant() : null;
                        if (tenant != null) {
                            TenantAccessDaoImpl.access$loadLinks(this.this$0, tenant);
                        }
                        return tenant;
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl53
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$getById$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((Tenant)v0));
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    v1 = var14_26 /* !! */ ;
                    ** GOTO lbl88
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$getById$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$getById$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (Tenant)v2;
lbl88:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object insert(@NotNull Tenant var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof insert.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.insert(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.insertTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$insert$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Unit>((Tenant)dbObject, this){
                    final /* synthetic */ Tenant $dbObject;
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    {
                        this.$dbObject = $dbObject;
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final void invoke() {
                        String tenantId = this.$dbObject.getId();
                        TenantValue config = new TenantValue(TenantAccessDaoImpl.access$withoutLinks(this.this$0, this.$dbObject));
                        CoreAccessPatterns coreAccessPatterns = TenantAccessDaoImpl.access$getCoreAccessPatterns$p(this.this$0);
                        TenantSpecificConfigObject tenantSpecificConfigObject = config;
                        Intrinsics.checkNotNull((Object)tenantId);
                        coreAccessPatterns.storeTenantConfig(tenantSpecificConfigObject, tenantId);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$insert$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    ** GOTO lbl84
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$insert$2 = false;
        $continuation.label = 2;
        v1 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$insert$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object delete(@NotNull Tenant var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof delete.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.delete(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.deleteTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$delete$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Unit>(this, (Tenant)dbObject){
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    final /* synthetic */ Tenant $dbObject;
                    {
                        this.this$0 = $receiver;
                        this.$dbObject = $dbObject;
                        super(0);
                    }

                    public final void invoke() {
                        CoreAccessPatterns coreAccessPatterns = TenantAccessDaoImpl.access$getCoreAccessPatterns$p(this.this$0);
                        KClass kClass = Reflection.getOrCreateKotlinClass(TenantValue.class);
                        String string = this.$dbObject.getId();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getId(...)");
                        coreAccessPatterns.deleteTenantConfig(kClass, string);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$delete$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    ** GOTO lbl84
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$delete$2 = false;
        $continuation.label = 2;
        v1 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$delete$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAfterCursor(int var1_1, int var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, boolean var6_6, @NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getAfterCursor.1)) ** GOTO lbl-1000
        var21_8 = $completion;
        if ((var21_8.label & -2147483648) != 0) {
            var21_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAfterCursor(0, 0, null, null, null, false, (Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAfterCursorTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var14_21 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var14_21 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantAccessDaoImpl$getAfterCursor$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>(this, (String)sort, (int)offset, (int)limit, canPartnerManage != false, (String)filter, (String)order){
                    final /* synthetic */ TenantAccessDaoImpl this$0;
                    final /* synthetic */ String $sort;
                    final /* synthetic */ int $offset;
                    final /* synthetic */ int $limit;
                    final /* synthetic */ boolean $canPartnerManage;
                    final /* synthetic */ String $filter;
                    final /* synthetic */ String $order;
                    {
                        this.this$0 = $receiver;
                        this.$sort = $sort;
                        this.$offset = $offset;
                        this.$limit = $limit;
                        this.$canPartnerManage = $canPartnerManage;
                        this.$filter = $filter;
                        this.$order = $order;
                        super(0);
                    }

                    public final List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant> invoke() {
                        return CollectionsKt.take((Iterable)CollectionsKt.drop((Iterable)TenantAccessDaoImpl.access$sorted(this.this$0, SequencesKt.toList((Sequence)SequencesKt.filter((Sequence)SequencesKt.filter((Sequence)TenantAccessDaoImpl.access$getAllCore(this.this$0), (Function1)((Function1)new Function1<com.facebook.business.cloudbridge.datamodel.tenant.Tenant, Boolean>(this.$canPartnerManage){
                            final /* synthetic */ boolean $canPartnerManage;
                            {
                                this.$canPartnerManage = $canPartnerManage;
                                super(1);
                            }

                            public final Boolean invoke(com.facebook.business.cloudbridge.datamodel.tenant.Tenant it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return !this.$canPartnerManage || it.getCanPartnerManage();
                            }
                        })), (Function1)((Function1)new Function1<com.facebook.business.cloudbridge.datamodel.tenant.Tenant, Boolean>(this.$filter){
                            final /* synthetic */ String $filter;
                            {
                                this.$filter = $filter;
                                super(1);
                            }

                            public final Boolean invoke(com.facebook.business.cloudbridge.datamodel.tenant.Tenant it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return this.$filter == null || StringsKt.contains((CharSequence)it.getName(), (CharSequence)this.$filter, (boolean)true);
                            }
                        }))), !Intrinsics.areEqual((Object)this.$sort, (Object)"desc"), (Function1)new Function1<com.facebook.business.cloudbridge.datamodel.tenant.Tenant, String>(this.$order){
                            final /* synthetic */ String $order;
                            {
                                this.$order = $order;
                                super(1);
                            }

                            public final String invoke(com.facebook.business.cloudbridge.datamodel.tenant.Tenant it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return switch (this.$order) {
                                    case "ID" -> it.getId();
                                    case "NAME" -> it.getName();
                                    case "STATUS" -> it.getStatus().toString();
                                    default -> it.getId();
                                };
                            }
                        }), (int)this.$offset), (int)this.$limit);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var22_10) goto lbl37
lbl36:
                // 1 sources

                return var22_10;
lbl37:
                // 1 sources

                ** GOTO lbl53
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantAccessDaoImpl$getAfterCursor$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var15_22 = Result.constructor-impl((Object)((List)v0));
                    {
                        catch (Throwable var16_25) {
                            var15_22 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var16_25));
                        }
                    }
                    var14_21 /* !! */  = var15_22;
                    if (Result.exceptionOrNull-impl((Object)var14_21 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var14_21 /* !! */ );
                    var19_31 /* !! */  = var14_21 /* !! */ ;
                    v1 = var19_31 /* !! */ ;
                    ** GOTO lbl88
                }
                catch (Throwable var19_32) {
                    throw var19_32;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantAccessDaoImpl$getAfterCursor$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var22_10) {
            return var22_10;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantAccessDaoImpl$getAfterCursor$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * WARNING - void declaration
     */
    @Nullable
    public Object getAfterCursor(int limit, @Nullable String lastEvaluatedKey, @Nullable String tenantNameFilter, boolean canPartnerManage, @NotNull Continuation<? super EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        block10: {
            CloudbridgeMetricsTracker this_$iv = this.getAfterCursorTracker;
            boolean $i$f$track = false;
            if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
                void $this$mapNotNullTo$iv$iv;
                MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
                boolean $i$f$record = false;
                Timer.Sample sample$iv$iv = this_$iv$iv.start();
                boolean bl = false;
                Object object = this_$iv;
                CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object;
                boolean bl22222 = false;
                CloudbridgeMetricsTracker it = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                boolean bl3 = false;
                boolean hasSearchFilter = tenantNameFilter != null && !StringsKt.isBlank((CharSequence)tenantNameFilter);
                EntityPage tenantsPage2 = this.coreAccessPatterns.loadAllTenantsConfig(Reflection.getOrCreateKotlinClass(TenantValue.class), limit, lastEvaluatedKey, (Function1)new Function1<TenantValue, Boolean>(canPartnerManage, tenantNameFilter){
                    final /* synthetic */ boolean $canPartnerManage;
                    final /* synthetic */ String $tenantNameFilter;
                    {
                        this.$canPartnerManage = $canPartnerManage;
                        this.$tenantNameFilter = $tenantNameFilter;
                        super(1);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Boolean invoke(TenantValue tenant) {
                        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
                        if (!this.$canPartnerManage) ** GOTO lbl-1000
                        v0 = tenant.getTenant();
                        if (v0 != null ? v0.getCanPartnerManage() : false) lbl-1000:
                        // 2 sources

                        {
                            v1 = true;
                        } else {
                            v1 = partnerFilter = false;
                        }
                        nameFilter = this.$tenantNameFilter == null || ((v2 /* !! */  = tenant.getTenant()) != null && (v2 /* !! */  = v2 /* !! */ .getName()) != null ? StringsKt.contains((CharSequence)((CharSequence)v2 /* !! */ ), (CharSequence)this.$tenantNameFilter, (boolean)true) : false) != false;
                        return partnerFilter != false && nameFilter != false;
                    }
                }, hasSearchFilter);
                Iterable $this$mapNotNull$iv = tenantsPage2.getItems();
                boolean $i$f$mapNotNull = false;
                Iterable iterable = $this$mapNotNull$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$mapNotNullTo = false;
                void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                boolean $i$f$forEach = false;
                Iterator iterator = $this$forEach$iv$iv$iv.iterator();
                while (iterator.hasNext()) {
                    com.facebook.business.cloudbridge.datamodel.tenant.Tenant it$iv$iv;
                    Object element$iv$iv$iv;
                    Object element$iv$iv = element$iv$iv$iv = iterator.next();
                    boolean bl4 = false;
                    TenantValue it2 = (TenantValue)((Object)element$iv$iv);
                    boolean bl5 = false;
                    Tenant tenant = it2.getTenant();
                    if ((tenant != null ? TenantEntityUtilKt.toTenant((Tenant)tenant) : null) == null) continue;
                    it$iv$iv = it$iv$iv;
                    boolean bl6 = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                String string = tenantsPage2.getLastEvaluatedKey();
                List list = (List)destination$iv$iv;
                EntityPage entityPage = new EntityPage(list, string);
                this_$iv$iv.stop(sample$iv$iv);
                return entityPage;
                {
                    catch (Throwable bl22222) {
                        try {
                            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl22222));
                            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
                            if (throwable != null) {
                                Throwable it$iv = throwable;
                                boolean bl7 = false;
                                this_$iv.getMeters().errorCounter().increment();
                            }
                            ResultKt.throwOnFailure((Object)object);
                            Object object2 = object;
                            break block10;
                        }
                        catch (Throwable throwable) {
                            throw throwable;
                        }
                        finally {
                            this_$iv$iv.stop(sample$iv$iv);
                        }
                    }
                }
            }
            CloudbridgeMetricsTracker it = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            boolean bl = false;
            boolean hasSearchFilter = tenantNameFilter != null && !StringsKt.isBlank((CharSequence)tenantNameFilter);
            EntityPage tenantsPage3 = this.coreAccessPatterns.loadAllTenantsConfig(Reflection.getOrCreateKotlinClass(TenantValue.class), limit, lastEvaluatedKey, (Function1)new /* invalid duplicate definition of identical inner class */, hasSearchFilter);
            Iterable $this$mapNotNull$iv = tenantsPage3.getItems();
            boolean $i$f$mapNotNull = false;
            Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv$iv$iv.iterator();
            while (iterator.hasNext()) {
                com.facebook.business.cloudbridge.datamodel.tenant.Tenant it$iv$iv;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator.next();
                boolean bl8 = false;
                TenantValue it3 = (TenantValue)((Object)element$iv$iv);
                boolean bl9 = false;
                Tenant tenant = it3.getTenant();
                if ((tenant != null ? TenantEntityUtilKt.toTenant((Tenant)tenant) : null) == null) continue;
                it$iv$iv = it$iv$iv;
                boolean bl10 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            String string = tenantsPage3.getLastEvaluatedKey();
            List list = (List)destination$iv$iv;
            return new EntityPage(list, string);
        }
        throw new KotlinNothingValueException();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public Object getTenantsByName(@NotNull String name, @NotNull Continuation<? super List<? extends Tenant>> $completion) {
        List list;
        CloudbridgeMetricsTracker this_$iv = this.getTenantsByNameTracker;
        boolean $i$f$track = false;
        if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
            MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
            boolean $i$f$record = false;
            Timer.Sample sample$iv$iv = this_$iv$iv.start();
            try {
                Object object;
                boolean bl = false;
                Object object2 = this_$iv;
                try {
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                    boolean bl2 = false;
                    CloudbridgeMetricsTracker it = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    object = Result.constructor-impl((Object)SequencesKt.toList((Sequence)SequencesKt.onEach((Sequence)SequencesKt.filter(this.getAllInner(), (Function1)((Function1)new Function1<Tenant, Boolean>(name){
                        final /* synthetic */ String $name;
                        {
                            this.$name = $name;
                            super(1);
                        }

                        public final Boolean invoke(Tenant it) {
                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                            return Intrinsics.areEqual((Object)it.getName(), (Object)this.$name);
                        }
                    })), (Function1)((Function1)new Function1<Tenant, Unit>(this){
                        final /* synthetic */ TenantAccessDaoImpl this$0;
                        {
                            this.this$0 = $receiver;
                            super(1);
                        }

                        public final void invoke(Tenant it) {
                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                            TenantAccessDaoImpl.access$loadLinks(this.this$0, it);
                        }
                    }))));
                }
                catch (Throwable bl2) {
                    object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable != null) {
                    Throwable it$iv = throwable;
                    boolean bl4 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object2);
                Object object3 = object2;
                list = object3;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker it = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        list = SequencesKt.toList((Sequence)SequencesKt.onEach((Sequence)SequencesKt.filter(this.getAllInner(), (Function1)((Function1)new /* invalid duplicate definition of identical inner class */)), (Function1)((Function1)new /* invalid duplicate definition of identical inner class */)));
        return list;
    }

    private final <E> List<E> sorted(List<? extends E> $this$sorted, boolean ascending, Function1<? super E, String> sorter) {
        List list;
        if (ascending) {
            Iterable $this$sortedBy$iv = $this$sorted;
            boolean $i$f$sortedBy = false;
            list = CollectionsKt.sortedWith((Iterable)$this$sortedBy$iv, (Comparator)new Comparator(sorter){
                final /* synthetic */ Function1 $selector;
                {
                    this.$selector = $selector;
                }

                public final int compare(T a, T b) {
                    Function1 function1 = this.$selector;
                    return ComparisonsKt.compareValues((Comparable)((Comparable)function1.invoke(a)), (Comparable)((Comparable)function1.invoke(b)));
                }
            });
        } else {
            Iterable $this$sortedByDescending$iv = $this$sorted;
            boolean $i$f$sortedByDescending = false;
            list = CollectionsKt.sortedWith((Iterable)$this$sortedByDescending$iv, (Comparator)new Comparator(sorter){
                final /* synthetic */ Function1 $selector;
                {
                    this.$selector = $selector;
                }

                public final int compare(T a, T b) {
                    Function1 function1 = this.$selector;
                    return ComparisonsKt.compareValues((Comparable)((Comparable)function1.invoke(b)), (Comparable)((Comparable)function1.invoke(a)));
                }
            });
        }
        return list;
    }

    private final void loadLinks(Tenant $this$loadLinks) {
        List list = $this$loadLinks.getIngressDomains();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getIngressDomains(...)");
        Iterable $this$forEach$iv = list;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            TenantIngressDomain it = (TenantIngressDomain)element$iv;
            boolean bl = false;
            it.setTenant($this$loadLinks);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final Tenant withoutLinks(Tenant $this$withoutLinks) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Tenant copy = new Tenant($this$withoutLinks.getId(), $this$withoutLinks.getName(), $this$withoutLinks.getStatus(), $this$withoutLinks.getCanPartnerManage(), $this$withoutLinks.getIsSGWTermsAccepted());
        List list = $this$withoutLinks.getIngressDomains();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getIngressDomains(...)");
        Iterable iterable = list;
        Tenant tenant = copy;
        boolean $i$f$map = false;
        void var5_6 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            TenantIngressDomain tenantIngressDomain = (TenantIngressDomain)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new TenantIngressDomain(it.getIngressDomain(), null, it.getCertificateIdentifier(), it.getDomainManageStatus()));
        }
        tenant.setIngressDomains((List)destination$iv$iv);
        return copy;
    }

    public static final /* synthetic */ CoreAccessPatterns access$getCoreAccessPatterns$p(TenantAccessDaoImpl $this) {
        return $this.coreAccessPatterns;
    }

    public static final /* synthetic */ Sequence access$getAllCore(TenantAccessDaoImpl $this) {
        return $this.getAllCore();
    }

    public static final /* synthetic */ Sequence access$getAllInner(TenantAccessDaoImpl $this) {
        return $this.getAllInner();
    }

    public static final /* synthetic */ void access$loadLinks(TenantAccessDaoImpl $this, Tenant $receiver) {
        $this.loadLinks($receiver);
    }

    public static final /* synthetic */ Tenant access$withoutLinks(TenantAccessDaoImpl $this, Tenant $receiver) {
        return $this.withoutLinks($receiver);
    }

    public static final /* synthetic */ List access$sorted(TenantAccessDaoImpl $this, List $receiver, boolean ascending, Function1 sorter) {
        return $this.sorted($receiver, ascending, sorter);
    }
}

