<div align="center">

# 🌌 **SpaceMiningTycoon**
### *Un jeu JavaFX de gestion spatiale*

<img src="https://dummyimage.com/600x180/1a1a1a/ffffff&text=Space+Mining+Tycoon" alt="Logo SpaceMiningTycoon"/>

---

![Java](https://img.shields.io/badge/Java-OpenJDK%2025-red)
![JavaFX](https://img.shields.io/badge/JavaFX-Framework-blue)
![JUnit5](https://img.shields.io/badge/Tests-JUnit5-green)
![Jacoco](https://img.shields.io/badge/Coverage-Jacoco-yellow)
![Gradle](https://img.shields.io/badge/Build-Gradle-02303A)
![Status](https://img.shields.io/badge/Status-En%20Développement-orange)

---

**Créé par : Loic N, Hugo E, et Rewann T**

</div>

---

## 🎮 Concept du Jeu

**SpaceMiningTycoon** est un jeu de **gestion et de stratégie spatiale** développé en Java.  
Votre objectif : bâtir et gérer un **empire minier intergalactique** tout en explorant les mystères de l’espace.

Vous pourrez :

- Explorer des planètes
- Extraire des ressources précieuses
- Gérer vos vaisseaux et infrastructures
- Développer une économie spatiale prospère

---

## ✨ Fonctionnalités Principales

- **Gameplay Tycoon complet** : gestion des ressources, finances, mines et vaisseaux
- **Interface JavaFX moderne**
- **Systèmes de planètes variées** avec défis uniques
- **Économie dynamique** influencée par vos choix
- **Projet collaboratif** réalisé par Loic N, Hugo E, et Rewann T

---

## 🛠️ Technologies Utilisées

### 🔹 Langage & Environnement
- **Java / OpenJDK 25**
- **JavaFX**

### 🔹 Tests & Qualité
- **JUnit 5** (tests unitaires)
- **Jacoco** (couverture de tests)
- **Gradle**

---

## 📁 Arborescence du Projet

```
Suivi_de_stage/
│
├── .idea/
│   ├── workspace.xml
│   ├── vcs.xml
│   ├── uiDesigner.xml
│   ├── misc.xml
│   ├── kotlinc.xml
│   ├── gradle.xml
│   ├── encodings.xml
│   ├── compiler.xml
│   └── modules.xml
│
├── app/
│   ├── build/
│   │   └── ... (fichiers générés automatiquement)
│   │
│   ├── out/
│   │   └── ... (fichiers générés automatiquement)
│   │
│   ├── src/
│   │
│   │   Main.java
│   │
│   │   +---assets
│   │   │   |   assets.txt
│   │   │   |   astronaut.png
│   │   │   |   astronautLeft.png
│   │   │   |   astronautRight.png
│   │   │   |   astronautTop.png
│   │   │   |   contourSpaceship.png
│   │   │   |   default.fnt
│   │   │   |   fenetre.png
│   │   │   |   hubloView.png
│   │   │   |   Planet1.png
│   │   │   |   Planet2.png
│   │   │   |   Planet3.png
│   │   │   |   Player.png
│   │   │   |   roverV1.png
│   │   │   |   roverV2.png
│   │   │   |   space.png
│   │   │   |   spaceMarcket.jpg
│   │   │   |   uiskin.atlas
│   │   │   |   uiskin.json
│   │   │   |   uiskin.png
│   │   │   |   wallwindows.jpg
│   │   │   |
│   │   │   +---images
│   │   │   │   \---planet
│   │   │   │
│   │   │   +---music
│   │   │   │       GameOST.mp3
│   │   │   │
│   │   │   +---ship
│   │   │   │       spaceship.jpg
│   │   │   │       spaceship1.jpg
│   │   │   │       spaceship2.jpg
│   │   │   │
│   │   │   \---videos
│   │   │           Aurea.mp4
│   │   │           Crysalon.mp4
│   │   │           Mercatora.mp4
│   │   │           Orichara.mp4
│   │   │           space-transfert.mp4
│   │   │           travel.mp4
│   │   │           video_menu.mp4
│   │   │           video_menu2.mp4
│   │
│   │   +---entities
│   │   │       Drill.java
│   │   │       IPlayer.java
│   │   │       IRessource.java
│   │   │       IShip.java
│   │   │       ITool.java
│   │   │       Laser.java
│   │   │       Mineral.java
│   │   │       Plasma.java
│   │   │       Player.java
│   │   │       Ressource.java
│   │   │       Ship.java
│   │   │       Tool.java
│   │
│   │   +---game
│   │   │       GameState.java
│   │   │       GameStateTest.java
│   │
│   │   +---screens
│   │   │       GameScene.java
│   │   │       MainMenuScene.java
│   │   │       SettingsScene.java
│   │   │       ShipSelectionScene.java
│   │
│   │   +---ships
│   │   │       Ship_Discount.java
│   │   │       Ship_Speed.java
│   │   │       Ship_Stock.java
│   │
│   │   +---tools
│   │   │       SaveManager.java
│   │   │       wallEditor.java
│   │
│   │   +---ui
│   │   │       GameMenu.java
│   │   │       HUD.java
│   │   │       SellMenu.java
│   │   │       TravelMenu.java
│   │   │       UpgradeMenu.java
│   │   │       VideoBackground.java
│   │   │       VideoFirstGround.java
│   │
│   │   +---utils
│   │   │       InteractiveZone.java
│   │   │       Inventory.java
│   │
│   │   \---world
│   │       │   Wall.java
│   │       │   Zone.java
│   │       │   ZoneView.java
│   │       │
│   │       +---asset
│   │       │       DecorData.java
│   │       │
│   │       \---planet
│   │               InteractiveController.java
│   │               Planet.java
│   │               PlanetAssetsLoader.java
│   │               PlanetAudio.java
│   │               PlanetTest.java
│   │               PlanetView.java
│   │               RoverController.java
│   │               RoverPathEditor.java
│   │
│   ├── .gitignore
│   ├── build.gradle.kts
│   ├── gradle.properties
│   ├── README.md
│   └── settings.gradle.kts
│
├── build.gradle.kts
├── gradlew
├── gradlew.bat
└── settings.gradle.kts

```

---
## Installation

Pour exécuter ce projet, vous devez installer et configurer JavaFX. Suivez les étapes ci-dessous :

1. **Télécharger JavaFX**

   Rendez-vous sur le site officiel de [Gluon JavaFX](https://gluonhq.com/products/javafx/) et téléchargez la version correspondant à votre système d'exploitation (ici un exemple pour Windows).

2. **Installer JavaFX**

    - Décompressez l’archive téléchargée dans un dossier, par exemple :  
      `C:\chemin\vers\javafx-sdk-25.0.1`

3. **Configurer l’exécution**

   Lors du lancement de l’application, ajoutez les options suivantes au lancement Java pour inclure JavaFX :

   ```bash
   --module-path "C:\chemin\vers\javafx-sdk-25.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media,javafx.graphics
4. **Exemple de lancement en ligne de commande**
    ```bash
   java --module-path "C:\chemin\vers\javafx-sdk-25.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media,javafx.graphics -jar votreProjet.jar
5. **Utilisation avec IntelliJ IDEA**

    Allez dans File > Project Structure > Libraries et ajoutez les .jar présents dans le dossier lib de JavaFX.
    
    Dans les configurations d’exécution (Run > Edit Configurations), ajoutez les options VM suivantes :
    ```bash
    java --module-path "C:\chemin\vers\javafx-sdk-25.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.media,javafx.graphics -jar votreProjet.jar
---

## 💡 À propos

    Projet développé en équipe dans un cadre pédagogique, combinant créativité, rigueur technique et passion du développement Java.
