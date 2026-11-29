# OldOS Android (Port WIP)

Android-переимплементация [The-OldOS-Project](https://github.com/zzanehip/The-OldOS-Project) (iOS 4, SwiftUI) на **Kotlin + Jetpack Compose**.

> Оригинал: © Zane Kleinberg / zzanehip, [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).  
> Независимая перепись под Android, не аффилирована с Apple.

## Что реализовано

- Lock Screen: время/дата, slide-to-unlock
- Home Screen: обои, статусбар, сетка 4x4, пагинация, док, папки, overlay папки
- Home Bar: Home / long-press для multitasking bar
- Multitasking bar (базовый)
- iOS 4-style UI: навбар, grouped lists, tab bars, кнопки
- Экраны приложений: Settings, Notes, Weather, Contacts, Calendar, Mail, Safari, Messages, Phone, iPod, Photos, Camera, Maps, Stocks, App Store, iTunes, Game Center, Compass, Voice Memos, YouTube, Clock, Calculator + Generic

## Сборка

Нужен Android SDK + JDK 17. В проекте есть `local.properties` шаблон локально; `sdk.dir` должен указывать на SDK.

```bash
./gradlew assembleDebug
```

## Статус

Это активный порт, ещё не 1:1. Следующие шаги: реальные ассеты оригинала, точная типографика/размеры, zoom-анимация от иконки, редактирование Home Screen/wiggle, полноценный multitasking, рабочая логика приложений.
