# OmniOS 0.6.0 — Desktop MVP — Minecraft Fabric 26.3

## Blocs
- OmniOS Computer
- Omni Display (carré unique)
- OmniLink Receiver
- OmniWall Controller
- OmniLink Router

## Fonctionnalité ajoutée dans cette version
Le clic droit sur OmniOS Computer ouvre un bureau graphique client intégré à Minecraft.
Le bureau contient des boutons Accueil, Fichiers, Réseau, Écrans, Système et Éteindre.
Les panneaux affichent leur état de prototype et indiquent explicitement les fonctions qui ne sont pas encore reliées à un stockage ou à un réseau réel.

## Fonctions de base conservées
- Onglet créatif OmniOS.
- Diagnostic des composants autour du PC.
- Bascule d'état des écrans et récepteurs.
- Scan par le contrôleur et le routeur.
- Textures des cinq blocs.

## Limites honnêtes
Cette version ajoute un vrai écran d'interface Minecraft ouvert depuis le PC. Elle ne projette pas encore le bureau sur la face du bloc Omni Display. Le stockage, les transferts réseau, les applications réelles et le mur multi-écrans synchronisé restent à développer. Le bureau est actuellement local au client et ne synchronise pas ses actions avec un serveur.

## Compilation
Java 25 et Gradle requis :
`gradle build --no-daemon`

Installer le JAR `build/libs/omnios-0.6.0.jar` dans Fabric 26.3 avec Fabric API.
