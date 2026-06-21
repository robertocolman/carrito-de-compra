package com.example.supermarketapp.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\'J\u0018\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\'J\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/example/supermarketapp/data/dao/CartDao;", "", "deleteCart", "", "cart", "Lcom/example/supermarketapp/data/entities/Cart;", "(Lcom/example/supermarketapp/data/entities/Cart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveCartsByProfile", "Landroidx/lifecycle/LiveData;", "", "profileId", "", "getCartById", "cartId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFinishedCartsByProfile", "insertCart", "updateCart", "app_debug"})
@androidx.room.Dao()
public abstract interface CartDao {
    
    @androidx.room.Query(value = "SELECT * FROM carts WHERE profileId = :profileId AND isFinished = 0 ORDER BY createdAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Cart>> getActiveCartsByProfile(long profileId);
    
    @androidx.room.Query(value = "SELECT * FROM carts WHERE profileId = :profileId AND isFinished = 1 ORDER BY finishedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Cart>> getFinishedCartsByProfile(long profileId);
    
    @androidx.room.Query(value = "SELECT * FROM carts WHERE id = :cartId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCartById(long cartId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.supermarketapp.data.entities.Cart> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertCart(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Cart cart, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCart(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Cart cart, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCart(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Cart cart, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}