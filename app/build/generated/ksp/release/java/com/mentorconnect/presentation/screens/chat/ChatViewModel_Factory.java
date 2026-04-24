package com.mentorconnect.presentation.screens.chat;

import androidx.lifecycle.SavedStateHandle;
import com.mentorconnect.domain.repository.AuthRepository;
import com.mentorconnect.domain.repository.BookingRepository;
import com.mentorconnect.domain.repository.ChatRepository;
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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<BookingRepository> bookingRepositoryProvider;

  public ChatViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<ChatRepository> chatRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.bookingRepositoryProvider = bookingRepositoryProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(savedStateHandleProvider.get(), authRepositoryProvider.get(), chatRepositoryProvider.get(), bookingRepositoryProvider.get());
  }

  public static ChatViewModel_Factory create(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<ChatRepository> chatRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    return new ChatViewModel_Factory(savedStateHandleProvider, authRepositoryProvider, chatRepositoryProvider, bookingRepositoryProvider);
  }

  public static ChatViewModel newInstance(SavedStateHandle savedStateHandle,
      AuthRepository authRepository, ChatRepository chatRepository,
      BookingRepository bookingRepository) {
    return new ChatViewModel(savedStateHandle, authRepository, chatRepository, bookingRepository);
  }
}
