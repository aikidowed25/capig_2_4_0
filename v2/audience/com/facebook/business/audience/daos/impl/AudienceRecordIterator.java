/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData$Action
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.markers.KMappedMarker
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.util.PeekIterator;
import com.facebook.business.cloudbridge.config.access.AudienceRecordData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\tH\u0096\u0002J\t\u0010\n\u001a\u00020\u0002H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceRecordIterator;", "", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordData;", "delegate", "(Ljava/util/Iterator;)V", "buffer", "", "Lcom/facebook/business/audience/util/PeekIterator;", "hasNext", "", "next", "refillBuffer", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceRecordIterator
implements Iterator<AudienceRecordData>,
KMappedMarker {
    @NotNull
    private final PeekIterator<AudienceRecordData> delegate;
    @NotNull
    private List<AudienceRecordData> buffer;

    public AudienceRecordIterator(@NotNull Iterator<AudienceRecordData> delegate) {
        Intrinsics.checkNotNullParameter(delegate, (String)"delegate");
        this.delegate = new PeekIterator<AudienceRecordData>(delegate);
        this.buffer = new ArrayList();
        this.refillBuffer();
    }

    private final void refillBuffer() {
        if (!this.delegate.hasNext()) {
            return;
        }
        while (this.delegate.hasNext() && this.buffer.isEmpty()) {
            String dataId = this.delegate.peek().getDataKey();
            while (this.delegate.hasNext() && Intrinsics.areEqual((Object)this.delegate.peek().getDataKey(), (Object)dataId)) {
                AudienceRecordData audienceRecordData;
                block8: {
                    block7: {
                        AudienceRecordData last;
                        audienceRecordData = this.delegate.next();
                        AudienceRecordData audienceRecordData2 = last = (AudienceRecordData)CollectionsKt.lastOrNull(this.buffer);
                        if ((audienceRecordData2 != null ? audienceRecordData2.getAction() : null) == AudienceRecordData.Action.ADD && audienceRecordData.getAction() == AudienceRecordData.Action.REMOVE) {
                            CollectionsKt.removeLast(this.buffer);
                            continue;
                        }
                        AudienceRecordData audienceRecordData3 = last;
                        if ((audienceRecordData3 != null ? audienceRecordData3.getAction() : null) == AudienceRecordData.Action.REMOVE && audienceRecordData.getAction() == AudienceRecordData.Action.ADD) break block7;
                        AudienceRecordData audienceRecordData4 = last;
                        if ((audienceRecordData4 != null ? audienceRecordData4.getAction() : null) != audienceRecordData.getAction()) break block8;
                    }
                    CollectionsKt.removeLast(this.buffer);
                    this.buffer.add(audienceRecordData);
                    continue;
                }
                this.buffer.add(audienceRecordData);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return !((Collection)this.buffer).isEmpty();
    }

    @Override
    @NotNull
    public AudienceRecordData next() {
        AudienceRecordData nextRecord = (AudienceRecordData)CollectionsKt.removeFirst(this.buffer);
        if (this.buffer.isEmpty()) {
            this.refillBuffer();
        }
        return nextRecord;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

