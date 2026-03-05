# Book list feature — file interaction graph

This diagram documents how the `book_list` feature is currently wired (UI → ViewModel → State/Actions → Domain), based on the code in `composeApp/src/commonMain/...`.

> Notes
> - `BookListScreenRoot` *defaults* to `koinViewModel()`, but `App.kt` currently passes a manually-created `BookListViewModel()`.
> - No Koin modules (`module { ... }`) were found in this repo at the time of writing.

## Static dependencies (imports / calls)

```mermaid
flowchart LR
  %% ===== Groups =====
  subgraph Entry[App entry]
    AppKt[App.kt\nApp()]
  end

  subgraph UI[Presentation — UI]
    ScreenFile[BookListScreen.kt\nBookListScreenRoot() + BookListScreen()]
    SearchBar[components/BookSearchBar.kt\nBookSearchBar()]
  end

  subgraph VM[Presentation — state holder]
    ViewModel[BookListViewModel.kt\nBookListViewModel]
    State[BookListState.kt\nBookListState]
    Action[BookListAction.kt\nBookListAction]
  end

  subgraph Core[Core]
    UiText[Core/presentation/UiText.kt\nUiText]
  end

  subgraph Domain[Domain]
    BookModel[Domain/Model/Book/Book.kt\nBook]
  end

  %% ===== Edges =====
  AppKt -->|calls| ScreenFile
  AppKt -->|creates & passes| ViewModel

  ScreenFile -->|collects state| ViewModel
  ScreenFile -->|dispatches| Action
  ScreenFile -->|renders| SearchBar

  ViewModel -->|exposes StateFlow| State
  ViewModel -->|handles| Action

  State -->|contains lists of| BookModel
  Action -->|OnBookClick(book)| BookModel
  State -->|errorMessage| UiText

  %% DI note
  ScreenFile -.->|default arg uses| Koin[koinViewModel()\n(Koin Compose)]
```

## Runtime event flow (typical user interaction)

```mermaid
sequenceDiagram
  autonumber
  actor User
  participant SearchBar as BookSearchBar()
  participant Screen as BookListScreen()
  participant VM as BookListViewModel
  participant SF as StateFlow<BookListState>

  User->>SearchBar: types query
  SearchBar->>Screen: onSearchQueryChange(query)
  Screen->>VM: onAction(OnSearchQueryChange(query))
  VM->>SF: _state.update(copy(searchQuery = query))
  SF-->>Screen: emits new BookListState
  Screen-->>User: recomposes with new query

  User->>SearchBar: presses IME Search
  SearchBar->>Screen: onImeSearch()
  Screen-->>User: keyboardController.hide()
```

## File list (for quick navigation)

- `composeApp/src/commonMain/kotlin/org/example/demo1/App.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Presentation/book_list/BookListScreen.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Presentation/book_list/BookListViewModel.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Presentation/book_list/BookListState.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Presentation/book_list/BookListAction.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Presentation/book_list/components/BookSearchBar.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Core/presentation/UiText.kt`
- `composeApp/src/commonMain/kotlin/org/example/demo1/Domain/Model/Book/Book.kt`

