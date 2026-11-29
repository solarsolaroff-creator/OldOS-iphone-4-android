# OldOS Android (WIP)

Экспериментальная Android-реимплементация идеи [The-OldOS-Project](https://github.com/zzanehip/The-OldOS-Project) (iOS 4, SwiftUI) на **Kotlin + Jetpack Compose**.

> Оригинальный проект: © Zane Kleinberg / zzanehip, лицензия [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).  
> Этот репозиторий — независимая перепись под Android, не аффилирован с Apple.

## Статус

Это ранний MVP-каркас, не полный порт.

Сделано:
- Gradle/Android/Compose каркас проекта
- Базовый экран Home Screen (обои, статусбар, сетка иконок, док)

В планах:
- Lock Screen
- Анимации открытия/закрытия приложений
- Порт ассетов и визуальных деталей iOS 4
- Отдельные приложения (Settings, Clock, Calculator и т.д.)

## Почему не прямой порт

Оригинал написан на SwiftUI + iOS API. Эти технологии не запускаются на Android, поэтому проект переписывается под Android-стек.

## Сборка

Нужен Android SDK + JDK 17 + Gradle/AGP.

```bash
./gradlew assembleDebug
```

В текущем окружении MargyCode Android SDK может отсутствовать — в этом случае проект можно собрать на машине/CI с установленным Android SDK.
