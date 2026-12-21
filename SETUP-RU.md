# Настройка Minecraft Fabric 1.20.1

1. В TLauncher выбери версию Fabric 1.20.1. Запусти игру один раз и закрой.
2. Открой папку игры через значок папки TLauncher. Обычно это `%APPDATA%\\.minecraft`, но TLauncher может использовать другую папку.
3. Скачай Fabric API, KubeJS **Fabric для 1.20.1** и Architectury API **Fabric для 1.20.1** с официальных страниц Modrinth/CurseForge. Положи их `.jar` в папку `mods`.
4. Запусти игру ещё раз, чтобы KubeJS создал папку `kubejs`, затем закрой игру.
5. В GitHub Actions открой `Package live scripts`, скачай artifact `kubejs-live-scripts`, распакуй внешний zip, затем `kubejs-live-scripts.zip`. Скопируй папку `server_scripts` в `kubejs` в папке Minecraft, объединив папки.
6. Открой одиночный мир с разрешёнными командами. При входе увидишь сообщение `KubeJS live scripts are loaded!`.
7. После изменения серверных скриптов скачай новый пакет и замени файлы в `kubejs/server_scripts`, затем введи `/reload` в мире. Игру перезапускать не нужно.

Важно: репозиторий приватный. GitHub Actions artifacts требуют авторизации; автоматическое получение обновлений клиентом пока НЕ настроено. Не вставляй персональный GitHub token в мод или публичный код. Для полной автоматизации потребуется отдельный защищённый способ доставки обновлений (например, публичный репозиторий только для скриптов). Изменения `startup_scripts` и регистрация блоков/предметов могут требовать перезапуска Minecraft.

Ссылки: https://modrinth.com/mod/kubejs ; https://modrinth.com/mod/fabric-api ; https://modrinth.com/mod/architectury-api
