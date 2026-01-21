/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.Web2AppRecordAccessPatterns
 *  com.facebook.business.cloudbridge.dao.web2app.Web2AppRecordDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.Web2AppRecord
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.web2app;

import com.facebook.business.cloudbridge.config.access.Web2AppRecordAccessPatterns;
import com.facebook.business.cloudbridge.dao.web2app.Web2AppRecordDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.Web2AppRecord;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/config/access/web2app/Web2AppRecordDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/web2app/Web2AppRecordDao;", "web2AppRecordAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/Web2AppRecordAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/Web2AppRecordAccessPatterns;)V", "getByWebEventId", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/Web2AppRecord;", "dataSourceId", "", "webEventId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "record", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/Web2AppRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class Web2AppRecordDbDaoImpl
implements Web2AppRecordDao {
    @NotNull
    private final Web2AppRecordAccessPatterns web2AppRecordAccessPatterns;

    @Inject
    public Web2AppRecordDbDaoImpl(@NotNull Web2AppRecordAccessPatterns web2AppRecordAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)web2AppRecordAccessPatterns, (String)"web2AppRecordAccessPatterns");
        this.web2AppRecordAccessPatterns = web2AppRecordAccessPatterns;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull Web2AppRecord record, @NotNull Continuation<? super Unit> $completion) {
        this.web2AppRecordAccessPatterns.storeWeb2AppRecord(record);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getByWebEventId(@NotNull String dataSourceId, @NotNull String webEventId, @NotNull Continuation<? super Web2AppRecord> $completion) {
        return this.web2AppRecordAccessPatterns.getWeb2AppRecordByWebEventId(dataSourceId, webEventId);
    }
}

