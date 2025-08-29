package com.example.e_book.repo;

import com.google.firebase.database.FirebaseDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class repo_Factory implements Factory<repo> {
  private final Provider<FirebaseDatabase> firebaseDatabaseProvider;

  public repo_Factory(Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    this.firebaseDatabaseProvider = firebaseDatabaseProvider;
  }

  @Override
  public repo get() {
    return newInstance(firebaseDatabaseProvider.get());
  }

  public static repo_Factory create(Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    return new repo_Factory(firebaseDatabaseProvider);
  }

  public static repo newInstance(FirebaseDatabase firebaseDatabase) {
    return new repo(firebaseDatabase);
  }
}
