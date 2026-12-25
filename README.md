# God Is Just — Fabric 1.21.11

Projeto inicial do cliente God Is Just para Minecraft Java 1.21.11 / Fabric / Java 21.

## O que já está nesta base
- Mod Fabric client-side com metadados próprios.
- Tecla **Right Shift** para abrir o menu God Is Just.
- Interface escura com animação curta de entrada.
- Efeito sonoro de clique configurável (botão Som dos botões ON/OFF).
- Cliques sonoros também na navegação de créditos.
- Tela de créditos: **Neves — Owner**.
- GitHub Actions para compilar e publicar o JAR como Artifact.
- Catálogo JSON inicial para organizar futuros cosméticos.

## Estado real
Esta atualização adiciona som de clique configurável e animação de entrada do painel. Os botões de HUD/cosméticos/animações ainda são protótipos visuais. A tela inicial em carrossel estilo PS5 ainda não foi implementada; ela exige integração específica com a tela TitleScreen e precisa de teste no Mojo Launcher.

## Compilar localmente
Requer JDK 21 e Gradle 9.x:
```bash
gradle build
```
O JAR remapeado fica em `build/libs/`.

## Compilar no GitHub
Envie o projeto para um repositório GitHub. O workflow em `.github/workflows/build.yml` compila em cada push e disponibiliza o JAR em Actions → workflow → Artifacts.

## Controles
- `Right Shift`: abrir/fechar o menu.

## Sobre a referência JackalClient
O ZIP fornecido contém um projeto C++/Windows e o README informa que não é um cliente Minecraft Ghost Client e que o repositório disponibiliza apenas parte do código. Por isso, esta base não copia nem converte os fontes do JackalClient; usa apenas a ideia geral de interface modular. Consulte a licença e os avisos de terceiros antes de reutilizar qualquer código ou recurso de outro projeto.
