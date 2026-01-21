/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.markers.KMappedMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.util;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u000e\u0010\t\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u000b\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\nR\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/util/PeekIterator;", "T", "", "delegate", "(Ljava/util/Iterator;)V", "cached", "Ljava/lang/Object;", "hasNext", "", "next", "()Ljava/lang/Object;", "peek", "signals.cloudbridge.v2.audience.jar-java17"})
public final class PeekIterator<T>
implements Iterator<T>,
KMappedMarker {
    @NotNull
    private final Iterator<T> delegate;
    @Nullable
    private T cached;

    public PeekIterator(@NotNull Iterator<? extends T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, (String)"delegate");
        this.delegate = delegate;
        this.cached = this.delegate.hasNext() ? this.delegate.next() : null;
    }

    @Override
    public boolean hasNext() {
        return this.cached != null;
    }

    @Override
    public T next() {
        T t = this.cached;
        if (t == null) {
            throw new IndexOutOfBoundsException();
        }
        T res = t;
        this.cached = this.delegate.hasNext() ? this.delegate.next() : null;
        return res;
    }

    public final T peek() {
        T t = this.cached;
        if (t == null) {
            throw new IndexOutOfBoundsException();
        }
        return t;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

