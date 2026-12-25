# God Is Just — Fabric 1.21.11

Client-side Fabric mod project for Minecraft 1.21.11 (Java 21).

## Implemented in this source package
- Right Shift opens/closes the client menu.
- Menu panel and its controls animate into view with a smooth slide/easing transition; animation can be disabled.
- Navigation tabs for Home, HUD, Cosmetics and Animations.
- HUD, UI animation and button-sound preferences are saved in `config/godisjust.properties`.
- Cosmetic selection state (None/Cape/Hat) is saved locally.
- Credits screen identifies Neves as Owner.
- Rendering deliberately avoids Minecraft's blur pipeline for compatibility with Android launchers.

## Not implemented yet
- Actual in-world cape/hat/accessory rendering on the player model.
- A rendered, movable HUD overlay (the current HUD control stores the preference only).
- Character emote/animation systems.
- PS5-style title-screen server carousel and wallpaper/banner editor.

Those features require separate renderer, HUD, and title-screen integration. Cosmetic options in this build are selection placeholders and do not appear on the player yet.

## Build
Use Java 21 and run `gradle --no-daemon clean build`, or push to GitHub and use the included Actions workflow. The workflow uploads the built JAR as `GodIsJust-Fabric-1.21.11`.


## Personalização adicionada nesta revisão
- Quatro banners fornecidos pelo usuário convertidos para PNG e incluídos em `assets/godisjust/textures/backgrounds/`.
- O menu permite alternar entre os quatro fundos e salva a escolha em `config/godisjust.properties`.
- A tela de créditos exibe o retrato fornecido para Neves e o texto Owner.

## Recursos ainda não implementados
A presença de um item no catálogo não significa que ele já seja renderizado no jogador. Modelos de capas, chapéus, acessórios e pernas cosméticas precisam de modelos/texturas e integração de renderização; HUD móvel, emotes, tela inicial de servidores e módulos de jogo também precisam de implementação e teste próprios.
