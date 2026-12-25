# GestureDemo — лабораторная работа №8 «Жесты в Jetpack Compose»

Учебное приложение, демонстрирующее распознавание жестов в Jetpack Compose: клики, нажатия, двойные клики, долгое нажатие, перетаскивание, прокрутку, масштабирование, поворот и перемещение.

## Задание

Выполнить все шаги лабораторной работы по распознаванию жестов и проверить каждый пример в интерактивном режиме.

## Что реализовано

В приложении есть панель вкладок (FilterChip) с семью демонстрациями; каждая вынесена в отдельный файл в `demos/`:

| Вкладка | Файл | Что демонстрирует |
|---------|------|-------------------|
| Click | `ClickDemo.kt` | `Modifier.clickable` — переключение цвета квадрата между синим и тёмно-серым |
| TapPress | `TapPressDemo.kt` | `pointerInput` + `detectTapGestures`: `onPress`, `onDoubleTap`, `onLongPress`, `onTap`; результат выводится в `Text` |
| Drag | `DragDemo.kt` | `Modifier.draggable(orientation = Horizontal)` + `rememberDraggableState` — перемещение квадрата по X |
| Drag 2D | `PointerInputDrag.kt` | `detectDragGestures` — перетаскивание по горизонтали и вертикали (`xOffset`, `yOffset`) |
| Scrollable | `ScrollableModifier.kt` | `Modifier.scrollable` + `rememberScrollableState` — вертикальная прокрутка красного квадрата |
| Scroll + фото | `ScrollModifiers.kt` | `verticalScroll` + `horizontalScroll` — панорамирование изображения `vacation` 360×270 dp в окне 150×150 dp через `Canvas.drawImage` |
| MultiTouch | `MultiTouchDemo.kt` | `rememberTransformableState` + `transformable`: масштаб (`scale`), поворот (`angle`), перемещение (`offset`) через `graphicsLayer` (`scaleX/Y`, `rotationZ`, `translationX/Y`) |

- `MainActivity.kt` содержит `ScreenSetup`, `MainScreen` с переключателем вкладок и `MainScreenPreview`.
- Ресурс `res/drawable-nodpi/vacation.jpg` создан локально (360×270) для демонстрации прокрутки, так как исходный файл из внешнего архива недоступен.

## Как проверять

- **Click** — нажимайте на синий квадрат, цвет должен переключаться.
- **TapPress** — одиночный клик, двойной клик и долгое нажатие выводят разный текст.
- **Drag** — тяните квадрат влево/вправо.
- **Drag 2D** — тяните квадрат в любую сторону.
- **Scrollable** — потяните по экрану вертикально, красный квадрат движется.
- **Scroll + фото** — тяните изображение внутри рамки 150×150.
- **MultiTouch** — на эмуляторе удерживайте Ctrl (Cmd на macOS) и тяните мышью для масштабирования; поворот двумя пальцами на устройстве; перемещение (translation) по условию задания проверяется только на физическом устройстве.

## Технологии

Kotlin 2.2.10, Jetpack Compose (BOM 2026.02.01), Material 3, Gradle 9.6.0, AGP 9.4.1, `compileSdk = 37`, `minSdk = 27`.

```bash
./gradlew assembleDebug
```

## История коммитов

- `Start project` — стартовый шаблон Empty Activity.
- `Добавлен ресурс изображения vacation для демонстрации прокрутки`.
- `Добавлен ClickDemo...`.
- `Добавлен TapPressDemo...`.
- `Добавлен DragDemo...`.
- `Добавлен PointerInputDrag...`.
- `Добавлен ScrollableModifier...`.
- `Добавлен ScrollModifiers...`.
- `Добавлен MultiTouchDemo...`.
- `Создан MainScreen с вкладками для всех демонстраций жестов`.
- `Обновлён README`.
