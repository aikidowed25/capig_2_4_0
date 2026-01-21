/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.DbDao
 *  com.facebook.business.cloudbridge.dao.filters.FilterObject
 *  com.facebook.business.cloudbridge.dao.filters.FilterParam
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  io.micrometer.core.instrument.Timer$Sample
 *  jakarta.persistence.criteria.CriteriaQuery
 *  jakarta.persistence.criteria.Expression
 *  jakarta.persistence.criteria.Selection
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.hibernate.CacheMode
 *  org.hibernate.Filter
 *  org.hibernate.Session
 *  org.hibernate.SessionFactory
 *  org.hibernate.query.Query
 *  org.hibernate.query.criteria.HibernateCriteriaBuilder
 *  org.hibernate.query.criteria.JpaCriteriaQuery
 *  org.hibernate.query.criteria.JpaRoot
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dao;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.DbDao;
import com.facebook.business.cloudbridge.dao.DbDaoImpl;
import com.facebook.business.cloudbridge.dao.filters.FilterObject;
import com.facebook.business.cloudbridge.dao.filters.FilterParam;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import io.micrometer.core.instrument.Timer;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Selection;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.hibernate.CacheMode;
import org.hibernate.Filter;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;
import org.hibernate.query.criteria.JpaRoot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010+J\"\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0086@\u00a2\u0006\u0002\u0010-J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0096@\u00a2\u0006\u0002\u0010/J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0096@\u00a2\u0006\u0002\u0010/J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u00102\u001a\u0004\u0018\u00018\u00002\u0006\u00103\u001a\u000204H\u0096@\u00a2\u0006\u0002\u00105J\u0018\u00106\u001a\u0004\u0018\u00018\u00002\u0006\u00103\u001a\u000204H\u0096@\u00a2\u0006\u0002\u00105J\"\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u00108\u001a\b\u0012\u0004\u0012\u00020409H\u0096@\u00a2\u0006\u0002\u0010:J\"\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u00108\u001a\b\u0012\u0004\u0012\u00020409H\u0096@\u00a2\u0006\u0002\u0010:J$\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010$\u001a\u00020%2\f\u00108\u001a\b\u0012\u0004\u0012\u00020409H\u0002J\"\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0086@\u00a2\u0006\u0002\u0010-J$\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0018\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u001fH\u0096@\u00a2\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020#2\u0006\u0010*\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010D\u001a\u00020#2\u0006\u0010*\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010E\u001a\u00020#2\u0006\u0010*\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010+R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178BX\u0082\u0084\u0002\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006F"}, d2={"Lcom/facebook/business/cloudbridge/dao/DbDaoImpl;", "T", "Lcom/facebook/business/cloudbridge/dao/DbDao;", "sessionFactory", "Lorg/hibernate/SessionFactory;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lorg/hibernate/SessionFactory;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "deleteTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "getAllFastTracker", "getAllTracker", "getByIdFastTracker", "getByIdTracker", "getByIdsFastTracker", "getByIdsTracker", "getFastTracker", "getTotalCountTracker", "getTracker", "insertTracker", "klass", "Ljava/lang/Class;", "getKlass$annotations", "()V", "getKlass", "()Ljava/lang/Class;", "klass$delegate", "Lkotlin/Lazy;", "klassName", "", "saveOrUpdateTracker", "updateTracker", "applyFilters", "", "session", "Lorg/hibernate/Session;", "filters", "", "Lcom/facebook/business/cloudbridge/dao/filters/FilterObject;", "delete", "dbObject", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFast", "getAllInternal", "getById", "key", "Ljava/io/Serializable;", "(Ljava/io/Serializable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByIdFast", "getByIds", "ids", "", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByIdsFast", "getByIdsInternal", "getFast", "getInternal", "getTotalCount", "", "filter", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "saveOrUpdate", "update", "signals.cloudbridge.v2.libs.db.cloudbridge-mariadb.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDbDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DbDaoImpl.kt\ncom/facebook/business/cloudbridge/dao/DbDaoImpl\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n59#2,2:185\n61#2:190\n62#2,2:192\n66#2:195\n59#2,2:196\n61#2:201\n62#2,2:203\n66#2:206\n59#2,2:207\n61#2:212\n62#2,2:214\n66#2:217\n59#2,2:218\n61#2:223\n62#2,2:225\n66#2:228\n59#2,2:229\n61#2:234\n62#2,2:236\n66#2:239\n59#2,2:240\n61#2:245\n62#2,2:247\n66#2:250\n59#2,2:251\n61#2:256\n62#2,2:258\n66#2:261\n59#2,2:262\n61#2:267\n62#2,2:269\n66#2:272\n59#2,2:277\n61#2:282\n62#2,2:284\n66#2:287\n59#2,2:288\n61#2:293\n62#2,2:295\n66#2:298\n59#2,2:299\n61#2:304\n62#2,2:306\n66#2:309\n59#2,2:310\n61#2:315\n62#2,2:317\n66#2:320\n59#2,2:321\n61#2:326\n62#2,2:328\n66#2:331\n55#3,3:187\n59#3:194\n55#3,3:198\n59#3:205\n55#3,3:209\n59#3:216\n55#3,3:220\n59#3:227\n55#3,3:231\n59#3:238\n55#3,3:242\n59#3:249\n55#3,3:253\n59#3:260\n55#3,3:264\n59#3:271\n55#3,3:279\n59#3:286\n55#3,3:290\n59#3:297\n55#3,3:301\n59#3:308\n55#3,3:312\n59#3:319\n55#3,3:323\n59#3:330\n1#4:191\n1#4:202\n1#4:213\n1#4:224\n1#4:235\n1#4:246\n1#4:257\n1#4:268\n1#4:283\n1#4:294\n1#4:305\n1#4:316\n1#4:327\n1#4:342\n1863#5:273\n1863#5,2:274\n1864#5:276\n1611#5,9:332\n1863#5:341\n1864#5:343\n1620#5:344\n*S KotlinDebug\n*F\n+ 1 DbDaoImpl.kt\ncom/facebook/business/cloudbridge/dao/DbDaoImpl\n*L\n31#1:185,2\n31#1:190\n31#1:192,2\n31#1:195\n38#1:196,2\n38#1:201\n38#1:203,2\n38#1:206\n50#1:207,2\n50#1:212\n50#1:214,2\n50#1:217\n67#1:218,2\n67#1:223\n67#1:225,2\n67#1:228\n79#1:229,2\n79#1:234\n79#1:236,2\n79#1:239\n86#1:240,2\n86#1:245\n86#1:247,2\n86#1:250\n93#1:251,2\n93#1:256\n93#1:258,2\n93#1:261\n107#1:262,2\n107#1:267\n107#1:269,2\n107#1:272\n121#1:277,2\n121#1:282\n121#1:284,2\n121#1:287\n133#1:288,2\n133#1:293\n133#1:295,2\n133#1:298\n148#1:299,2\n148#1:304\n148#1:306,2\n148#1:309\n164#1:310,2\n164#1:315\n164#1:317,2\n164#1:320\n176#1:321,2\n176#1:326\n176#1:328,2\n176#1:331\n31#1:187,3\n31#1:194\n38#1:198,3\n38#1:205\n50#1:209,3\n50#1:216\n67#1:220,3\n67#1:227\n79#1:231,3\n79#1:238\n86#1:242,3\n86#1:249\n93#1:253,3\n93#1:260\n107#1:264,3\n107#1:271\n121#1:279,3\n121#1:286\n133#1:290,3\n133#1:297\n148#1:301,3\n148#1:308\n164#1:312,3\n164#1:319\n176#1:323,3\n176#1:330\n31#1:191\n38#1:202\n50#1:213\n67#1:224\n79#1:235\n86#1:246\n93#1:257\n107#1:268\n121#1:283\n133#1:294\n148#1:305\n164#1:316\n176#1:327\n181#1:342\n112#1:273\n114#1:274,2\n112#1:276\n181#1:332,9\n181#1:341\n181#1:343\n181#1:344\n*E\n"})
public abstract class DbDaoImpl<T>
implements DbDao<T> {
    @NotNull
    private final SessionFactory sessionFactory;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final Lazy klass$delegate;
    @NotNull
    private final String klassName;
    @NotNull
    private final CloudbridgeMetricsTracker insertTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getFastTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getByIdTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getByIdFastTracker;
    @NotNull
    private final CloudbridgeMetricsTracker updateTracker;
    @NotNull
    private final CloudbridgeMetricsTracker deleteTracker;
    @NotNull
    private final CloudbridgeMetricsTracker saveOrUpdateTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllFastTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getTotalCountTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getByIdsTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getByIdsFastTracker;

    public DbDaoImpl(@NotNull SessionFactory sessionFactory, @NotNull CloudbridgeMetrics metrics, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)sessionFactory, (String)"sessionFactory");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.sessionFactory = sessionFactory;
        this.scopes = scopes;
        this.klass$delegate = LazyKt.lazy((Function0)new Function0<Class<T>>(this){
            final /* synthetic */ DbDaoImpl<T> this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Class<T> invoke() {
                Type type = this.this$0.getClass().getGenericSuperclass();
                Intrinsics.checkNotNull((Object)type, (String)"null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                String className = ((ParameterizedType)type).getActualTypeArguments()[0].getTypeName();
                Class<?> clazz = Class.forName(className);
                Intrinsics.checkNotNull(clazz, (String)"null cannot be cast to non-null type java.lang.Class<T of com.facebook.business.cloudbridge.dao.DbDaoImpl>");
                return clazz;
            }
        });
        String string = this.getKlass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        String string2 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        this.klassName = string2;
        this.insertTracker = metrics.tracker("db_dao_insert_" + this.klassName, false);
        this.getTracker = metrics.tracker("db_dao_get_" + this.klassName, false);
        this.getFastTracker = metrics.tracker("db_dao_getFast_" + this.klassName, false);
        this.getByIdTracker = metrics.tracker("db_dao_getById_" + this.klassName, false);
        this.getByIdFastTracker = metrics.tracker("db_dao_getByIdFast_" + this.klassName, false);
        this.updateTracker = metrics.tracker("db_dao_update_" + this.klassName, false);
        this.deleteTracker = metrics.tracker("db_dao_delete_" + this.klassName, false);
        this.saveOrUpdateTracker = metrics.tracker("db_dao_saveOrUpdate_" + this.klassName, false);
        this.getAllTracker = metrics.tracker("db_dao_getAll_" + this.klassName, false);
        this.getAllFastTracker = metrics.tracker("db_dao_getAllFast_" + this.klassName, false);
        this.getTotalCountTracker = metrics.tracker("db_dao_getTotalCount_" + this.klassName, false);
        this.getByIdsTracker = metrics.tracker("db_dao_getByIds_" + this.klassName, false);
        this.getByIdsFastTracker = metrics.tracker("db_dao_getByIdsFast_" + this.klassName, false);
    }

    private final Class<T> getKlass() {
        Lazy lazy = this.klass$delegate;
        return (Class)lazy.getValue();
    }

    private static /* synthetic */ void getKlass$annotations() {
    }

    @Nullable
    public Object insert(T dbObject, @NotNull Continuation<? super Unit> $completion) {
        return DbDaoImpl.insert$suspendImpl(this, dbObject, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object insert$suspendImpl(DbDaoImpl<T> var0, T var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof insert.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.insert$suspendImpl(this.this$0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.insertTracker;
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
                $i$a$-track-DbDaoImpl$insert$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<Unit>($this, dbObject){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ T $dbObject;
                    {
                        this.this$0 = $receiver;
                        this.$dbObject = $dbObject;
                        super(0);
                    }

                    public final void invoke() {
                        DbDaoImpl.access$getSessionFactory$p(this.this$0).inTransaction(arg_0 -> insert.2.1.invoke$lambda$0(this.$dbObject, arg_0));
                    }

                    private static final void invoke$lambda$0(Object $dbObject, Session it) {
                        it.persist($dbObject);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$insert$2 = false;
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
        $i$a$-track-DbDaoImpl$insert$2 = false;
        $continuation.label = 2;
        v1 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$insert$2 = false;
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
    public final Object get(@NotNull List<FilterObject> var1_1, @NotNull Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof get.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.get(null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getTracker;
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
                $i$a$-track-DbDaoImpl$get$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends T>>(this, (List<FilterObject>)filters){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ List<FilterObject> $filters;
                    {
                        this.this$0 = $receiver;
                        this.$filters = $filters;
                        super(0);
                    }

                    public final List<T> invoke() {
                        return (List)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> get.2.1.invoke$lambda$0(this.this$0, this.$filters, arg_0));
                    }

                    private static final List invoke$lambda$0(DbDaoImpl this$0, List $filters, Session it) {
                        it.setCacheMode(CacheMode.REFRESH);
                        Intrinsics.checkNotNull((Object)it);
                        return DbDaoImpl.access$getInternal(this$0, it, $filters);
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
                $i$a$-track-DbDaoImpl$get$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((List)v0));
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
        $i$a$-track-DbDaoImpl$get$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$get$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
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
    public final Object getFast(@NotNull List<FilterObject> var1_1, @NotNull Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof getFast.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getFast(null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getFastTracker;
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
                $i$a$-track-DbDaoImpl$getFast$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends T>>(this, (List<FilterObject>)filters){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ List<FilterObject> $filters;
                    {
                        this.this$0 = $receiver;
                        this.$filters = $filters;
                        super(0);
                    }

                    public final List<T> invoke() {
                        return (List)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getFast.2.1.invoke$lambda$0(this.this$0, this.$filters, arg_0));
                    }

                    private static final List invoke$lambda$0(DbDaoImpl this$0, List $filters, Session it) {
                        Intrinsics.checkNotNull((Object)it);
                        return DbDaoImpl.access$getInternal(this$0, it, $filters);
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
                $i$a$-track-DbDaoImpl$getFast$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((List)v0));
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
                    ** GOTO lbl86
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
        $i$a$-track-DbDaoImpl$getFast$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getFast$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (List)v2;
lbl86:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<T> getInternal(Session session, List<FilterObject> filters) {
        this.applyFilters(session, filters);
        HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(this.getKlass());
        JpaRoot root = criteriaQuery.from(this.getKlass());
        criteriaQuery.select((Selection)root);
        Query query = session.createQuery((CriteriaQuery)criteriaQuery);
        List list = query.getResultList();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getResultList(...)");
        return list;
    }

    @Nullable
    public Object getById(@NotNull Serializable key, @NotNull Continuation<? super T> $completion) {
        return DbDaoImpl.getById$suspendImpl(this, key, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getById$suspendImpl(DbDaoImpl<T> var0, Serializable var1_1, Continuation<? super T> $completion) {
        if (!($completion instanceof getById.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getById$suspendImpl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getByIdTracker;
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
                $i$a$-track-DbDaoImpl$getById$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<T>($this, (Serializable)key){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ Serializable $key;
                    {
                        this.this$0 = $receiver;
                        this.$key = $key;
                        super(0);
                    }

                    public final T invoke() {
                        return (T)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getById.2.1.invoke$lambda$0(this.this$0, this.$key, arg_0));
                    }

                    private static final Object invoke$lambda$0(DbDaoImpl this$0, Serializable $key, Session it) {
                        it.setCacheMode(CacheMode.REFRESH);
                        return it.get(DbDaoImpl.access$getKlass(this$0), (Object)$key);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$getById$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)v0);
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
                    ** GOTO lbl87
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
        $i$a$-track-DbDaoImpl$getById$2 = false;
        $continuation.label = 2;
        v1 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl87
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getById$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl87:
                // 3 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getByIdFast(@NotNull Serializable key, @NotNull Continuation<? super T> $completion) {
        return DbDaoImpl.getByIdFast$suspendImpl(this, key, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getByIdFast$suspendImpl(DbDaoImpl<T> var0, Serializable var1_1, Continuation<? super T> $completion) {
        if (!($completion instanceof getByIdFast.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getByIdFast$suspendImpl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getByIdFastTracker;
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
                $i$a$-track-DbDaoImpl$getByIdFast$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<T>($this, (Serializable)key){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ Serializable $key;
                    {
                        this.this$0 = $receiver;
                        this.$key = $key;
                        super(0);
                    }

                    public final T invoke() {
                        return (T)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getByIdFast.2.1.invoke$lambda$0(this.this$0, this.$key, arg_0));
                    }

                    private static final Object invoke$lambda$0(DbDaoImpl this$0, Serializable $key, Session it) {
                        return it.get(DbDaoImpl.access$getKlass(this$0), (Object)$key);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$getByIdFast$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)v0);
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
                    ** GOTO lbl87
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
        $i$a$-track-DbDaoImpl$getByIdFast$2 = false;
        $continuation.label = 2;
        v1 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl87
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getByIdFast$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl87:
                // 3 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object update(T dbObject, @NotNull Continuation<? super Unit> $completion) {
        return DbDaoImpl.update$suspendImpl(this, dbObject, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object update$suspendImpl(DbDaoImpl<T> var0, T var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof update.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.update$suspendImpl(this.this$0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.updateTracker;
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
                $i$a$-track-DbDaoImpl$update$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<Unit>($this, dbObject){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ T $dbObject;
                    {
                        this.this$0 = $receiver;
                        this.$dbObject = $dbObject;
                        super(0);
                    }

                    public final void invoke() {
                        DbDaoImpl.access$getSessionFactory$p(this.this$0).inTransaction(arg_0 -> update.2.1.invoke$lambda$0(this.$dbObject, arg_0));
                    }

                    private static final void invoke$lambda$0(Object $dbObject, Session it) {
                        it.merge($dbObject);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$update$2 = false;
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
        $i$a$-track-DbDaoImpl$update$2 = false;
        $continuation.label = 2;
        v1 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$update$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object delete(T dbObject, @NotNull Continuation<? super Unit> $completion) {
        return DbDaoImpl.delete$suspendImpl(this, dbObject, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object delete$suspendImpl(DbDaoImpl<T> var0, T var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof delete.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.delete$suspendImpl(this.this$0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.deleteTracker;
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
                $i$a$-track-DbDaoImpl$delete$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<Unit>($this, dbObject){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ T $dbObject;
                    {
                        this.this$0 = $receiver;
                        this.$dbObject = $dbObject;
                        super(0);
                    }

                    public final void invoke() {
                        DbDaoImpl.access$getSessionFactory$p(this.this$0).inTransaction(arg_0 -> delete.2.1.invoke$lambda$0(this.$dbObject, arg_0));
                    }

                    private static final void invoke$lambda$0(Object $dbObject, Session it) {
                        it.remove($dbObject);
                        it.flush();
                        it.clear();
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$delete$2 = false;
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
        $i$a$-track-DbDaoImpl$delete$2 = false;
        $continuation.label = 2;
        v1 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$delete$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object saveOrUpdate(T dbObject, @NotNull Continuation<? super Unit> $completion) {
        return DbDaoImpl.saveOrUpdate$suspendImpl(this, dbObject, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object saveOrUpdate$suspendImpl(DbDaoImpl<T> var0, T var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveOrUpdate.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.saveOrUpdate$suspendImpl(this.this$0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.saveOrUpdateTracker;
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
                $i$a$-track-DbDaoImpl$saveOrUpdate$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<Unit>($this, dbObject){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ T $dbObject;
                    {
                        this.this$0 = $receiver;
                        this.$dbObject = $dbObject;
                        super(0);
                    }

                    public final void invoke() {
                        DbDaoImpl.access$getSessionFactory$p(this.this$0).inTransaction(arg_0 -> saveOrUpdate.2.1.invoke$lambda$0(this.$dbObject, arg_0));
                    }

                    private static final void invoke$lambda$0(Object $dbObject, Session it) {
                        it.saveOrUpdate($dbObject);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$saveOrUpdate$2 = false;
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
        $i$a$-track-DbDaoImpl$saveOrUpdate$2 = false;
        $continuation.label = 2;
        v1 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$saveOrUpdate$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void applyFilters(Session session, List<FilterObject> filters) {
        Iterable $this$forEach$iv = filters;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            FilterObject it = (FilterObject)element$iv;
            boolean bl = false;
            Filter filter = session.enableFilter(it.getName());
            Iterable $this$forEach$iv2 = it.getFilterParams();
            boolean $i$f$forEach2 = false;
            for (Object element$iv2 : $this$forEach$iv2) {
                FilterParam params = (FilterParam)element$iv2;
                boolean bl2 = false;
                filter.setParameter(params.getName(), params.getValue());
            }
        }
    }

    @Nullable
    public Object getAll(@NotNull Continuation<? super List<? extends T>> $completion) {
        return DbDaoImpl.getAll$suspendImpl(this, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getAll$suspendImpl(DbDaoImpl<T> var0, Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof getAll.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getAll$suspendImpl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getAllTracker;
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
                $i$a$-track-DbDaoImpl$getAll$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<List<? extends T>>($this){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<T> invoke() {
                        return (List)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getAll.2.1.invoke$lambda$0(this.this$0, arg_0));
                    }

                    private static final List invoke$lambda$0(DbDaoImpl this$0, Session it) {
                        it.setCacheMode(CacheMode.REFRESH);
                        Intrinsics.checkNotNull((Object)it);
                        return DbDaoImpl.access$getAllInternal(this$0, it);
                    }
                }, $continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl53
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-DbDaoImpl$getAll$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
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
                    ** GOTO lbl88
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
        $i$a$-track-DbDaoImpl$getAll$2 = false;
        $continuation.label = 2;
        v2 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getAll$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getAllFast(@NotNull Continuation<? super List<? extends T>> $completion) {
        return DbDaoImpl.getAllFast$suspendImpl(this, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getAllFast$suspendImpl(DbDaoImpl<T> var0, Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof getAllFast.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getAllFast$suspendImpl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getAllFastTracker;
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
                $i$a$-track-DbDaoImpl$getAllFast$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<List<? extends T>>($this){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<T> invoke() {
                        return (List)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getAllFast.2.1.invoke$lambda$0(this.this$0, arg_0));
                    }

                    private static final List invoke$lambda$0(DbDaoImpl this$0, Session it) {
                        Intrinsics.checkNotNull((Object)it);
                        return DbDaoImpl.access$getAllInternal(this$0, it);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$getAllFast$2 = false;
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
        $i$a$-track-DbDaoImpl$getAllFast$2 = false;
        $continuation.label = 2;
        v2 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getAllFast$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (List)v2;
lbl86:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<T> getAllInternal(Session session) {
        JpaCriteriaQuery criteriaQuery = session.getCriteriaBuilder().createQuery(this.getKlass());
        JpaRoot root = criteriaQuery.from(this.getKlass());
        criteriaQuery.select((Selection)root);
        Query query = session.createQuery((CriteriaQuery)criteriaQuery);
        List list = query.getResultList();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getResultList(...)");
        return list;
    }

    @Nullable
    public Object getTotalCount(@Nullable String filter, @NotNull Continuation<? super Long> $completion) {
        return DbDaoImpl.getTotalCount$suspendImpl(this, filter, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getTotalCount$suspendImpl(DbDaoImpl<T> var0, String var1_1, Continuation<? super Long> $completion) {
        if (!($completion instanceof getTotalCount.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getTotalCount$suspendImpl(this.this$0, null, (Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getTotalCountTracker;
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
                $i$a$-track-DbDaoImpl$getTotalCount$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<Long>($this){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final Long invoke() {
                        return (Long)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getTotalCount.2.1.invoke$lambda$0(this.this$0, arg_0));
                    }

                    private static final Long invoke$lambda$0(DbDaoImpl this$0, Session it) {
                        HibernateCriteriaBuilder criteriaBuilder = it.getCriteriaBuilder();
                        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(Long.TYPE);
                        JpaRoot rootCount = criteriaQuery.from(DbDaoImpl.access$getKlass(this$0));
                        criteriaQuery.select((Selection)criteriaBuilder.count((Expression)rootCount));
                        Query query = it.createQuery((CriteriaQuery)criteriaQuery);
                        return (Long)query.getSingleResult();
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$getTotalCount$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((Long)v0));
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
        $i$a$-track-DbDaoImpl$getTotalCount$2 = false;
        $continuation.label = 2;
        v2 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getTotalCount$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (Long)v2;
lbl88:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getByIds(@NotNull Collection<? extends Serializable> ids, @NotNull Continuation<? super List<? extends T>> $completion) {
        return DbDaoImpl.getByIds$suspendImpl(this, ids, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getByIds$suspendImpl(DbDaoImpl<T> var0, Collection<? extends Serializable> var1_1, Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof getByIds.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getByIds$suspendImpl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getByIdsTracker;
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
                $i$a$-track-DbDaoImpl$getByIds$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<List<? extends T>>($this, (Collection<? extends Serializable>)ids){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ Collection<Serializable> $ids;
                    {
                        this.this$0 = $receiver;
                        this.$ids = $ids;
                        super(0);
                    }

                    public final List<T> invoke() {
                        return (List)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getByIds.2.1.invoke$lambda$0(this.this$0, this.$ids, arg_0));
                    }

                    private static final List invoke$lambda$0(DbDaoImpl this$0, Collection $ids, Session it) {
                        it.setCacheMode(CacheMode.REFRESH);
                        Intrinsics.checkNotNull((Object)it);
                        return DbDaoImpl.access$getByIdsInternal(this$0, it, $ids);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$getByIds$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((List)v0));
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
        $i$a$-track-DbDaoImpl$getByIds$2 = false;
        $continuation.label = 2;
        v2 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getByIds$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getByIdsFast(@NotNull Collection<? extends Serializable> ids, @NotNull Continuation<? super List<? extends T>> $completion) {
        return DbDaoImpl.getByIdsFast$suspendImpl(this, ids, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ <T> Object getByIdsFast$suspendImpl(DbDaoImpl<T> var0, Collection<? extends Serializable> var1_1, Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof getByIdsFast.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DbDaoImpl<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbDaoImpl.getByIdsFast$suspendImpl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = $this.getByIdsFastTracker;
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
                $i$a$-track-DbDaoImpl$getByIdsFast$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = $this.scopes.runBlocking((Function0)new Function0<List<? extends T>>($this, (Collection<? extends Serializable>)ids){
                    final /* synthetic */ DbDaoImpl<T> this$0;
                    final /* synthetic */ Collection<Serializable> $ids;
                    {
                        this.this$0 = $receiver;
                        this.$ids = $ids;
                        super(0);
                    }

                    public final List<T> invoke() {
                        return (List)DbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getByIdsFast.2.1.invoke$lambda$0(this.this$0, this.$ids, arg_0));
                    }

                    private static final List invoke$lambda$0(DbDaoImpl this$0, Collection $ids, Session it) {
                        Intrinsics.checkNotNull((Object)it);
                        return DbDaoImpl.access$getByIdsInternal(this$0, it, $ids);
                    }
                }, $continuation);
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
                $i$a$-track-DbDaoImpl$getByIdsFast$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((List)v0));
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
                    ** GOTO lbl86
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
        $i$a$-track-DbDaoImpl$getByIdsFast$2 = false;
        $continuation.label = 2;
        v2 = $this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, $continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DbDaoImpl$getByIdsFast$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (List)v2;
lbl86:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<T> getByIdsInternal(Session session, Collection<? extends Serializable> ids) {
        void $this$mapNotNullTo$iv$iv;
        Iterable $this$mapNotNull$iv = ids;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            Object it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Serializable id = (Serializable)element$iv$iv;
            boolean bl2 = false;
            if (session.get(this.getKlass(), (Object)id) == null) continue;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return CollectionsKt.toList((Iterable)((List)destination$iv$iv));
    }

    public static final /* synthetic */ SessionFactory access$getSessionFactory$p(DbDaoImpl $this) {
        return $this.sessionFactory;
    }

    public static final /* synthetic */ List access$getInternal(DbDaoImpl $this, Session session, List filters) {
        return $this.getInternal(session, filters);
    }

    public static final /* synthetic */ Class access$getKlass(DbDaoImpl $this) {
        return $this.getKlass();
    }

    public static final /* synthetic */ List access$getAllInternal(DbDaoImpl $this, Session session) {
        return $this.getAllInternal(session);
    }

    public static final /* synthetic */ List access$getByIdsInternal(DbDaoImpl $this, Session session, Collection ids) {
        return $this.getByIdsInternal(session, ids);
    }
}

