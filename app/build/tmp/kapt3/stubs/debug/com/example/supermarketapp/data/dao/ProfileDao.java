package com.example.supermarketapp.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/example/supermarketapp/data/dao/ProfileDao;", "", "deleteProfile", "", "profile", "Lcom/example/supermarketapp/data/entities/Profile;", "(Lcom/example/supermarketapp/data/entities/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllProfiles", "Landroidx/lifecycle/LiveData;", "", "getProfileById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProfileCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertProfile", "app_debug"})
@androidx.room.Dao()
public abstract interface ProfileDao {
    
    @androidx.room.Query(value = "SELECT * FROM profiles ORDER BY name ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.example.supermarketapp.data.entities.Profile>> getAllProfiles();
    
    @androidx.room.Query(value = "SELECT * FROM profiles WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfileById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.supermarketapp.data.entities.Profile> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertProfile(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Profile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteProfile(@org.jetbrains.annotations.NotNull()
    com.example.supermarketapp.data.entities.Profile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM profiles")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfileCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}