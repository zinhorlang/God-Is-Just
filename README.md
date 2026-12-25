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
