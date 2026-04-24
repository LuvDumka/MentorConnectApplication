package com.mentorconnect.presentation.screens.mentordetail;

import androidx.lifecycle.SavedStateHandle;
import com.mentorconnect.domain.repository.UserRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "deprecation"
})
public final class MentorDetailViewModel_Factory implements Factory<MentorDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public MentorDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public MentorDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), userRepositoryProvider.get());
  }

  public static MentorDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new MentorDetailViewModel_Factory(savedStateHandleProvider, userRepositoryProvider);
  }

  public static MentorDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      UserRepository userRepository) {
    return new MentorDetailViewModel(savedStateHandle, userRepository);
  }
}
