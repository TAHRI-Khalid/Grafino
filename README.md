<div align="center">

<img src="src/main/resources/icons/app-icon.png" alt="Logo Grafino" width="96" height="96" />

# Grafino

**Éditeur, simulateur et outil pédagogique Grafcet (CEI 60848) & SFC (CEI 61131-3)**

[![Release](https://img.shields.io/github/v/release/TAHRI-Khalid/Grafino?color=008184&label=Version)](https://github.com/TAHRI-Khalid/Grafino/releases/latest)
[![Java](https://img.shields.io/badge/Java-27%2B-007396?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![JavaFX](https://img.shields.io/badge/JavaFX-27-008184)](https://openjfx.io/)
[![Normes](https://img.shields.io/badge/Normes-CEI%2060848%20%7C%20CEI%2061131--3-10B981)](#conformité-normative)

*Conçu pour l'enseignement et l'ingénierie des automatismes industriels (BTS CRSA, BTS CIRA, BUT GEII, Licences professionnelles et Écoles d'ingénieurs).*

</div>

---

## Présentation

**Grafino** est une application de bureau open-source multiplateforme (Linux, Windows, macOS) permettant de **modéliser**, **vérifier** et **simuler** des systèmes automatisés séquentiels selon les normes internationales **Grafcet (CEI 60848)** et **SFC — Sequential Function Chart (CEI 61131-3)**.

Son interface combine la simplicité de prise en main de l'**IDE Arduino** et l'ergonomie d'édition structurée de **Siemens TIA Portal (S7-GRAPH)**, afin d'accompagner aussi bien les séances de travaux pratiques (TP) que la projection en cours magistral.

---

## Fonctionnalités principales

### Édition graphique fluide & assistée
- **Barre d'actions contextuelle** avec aperçu fantôme (*Ghost Preview*) : insertion d'étapes, transitions, séquences complètes, divergences/convergences OU et ET, boucles de reprise et insertion directe sur liaison.
- **Aimantation intelligente (*Smart Snapping*)** avec lignes guides, anti-chevauchement automatique et **Auto-Layout hiérarchique** (`Ctrl + L`).
- **Raccordement manuel guidé** par poignées haute et basse avec validation temps réel des règles d'alternance et de convergence.
- **Édition directe sur le schéma** (double-clic sur les étapes et réceptivités) et panneaux latéraux en accordéon.
- **Navigation confortable** : Pan & Zoom centré sur le curseur (`Ctrl + Molette`), boutons de zoom/centrage flottants et **Mode Projecteur** (`Ctrl + Shift + P` : échelles `100 %`, `120 %`, `140 %` pour vidéo-projection en classe).
- **Annuler / Rétablir** (`Ctrl + Z` / `Ctrl + Y`) et multi-sélection au lasso.

### Conformité normative
- **Règles CEI 60848 (Grafcet)** : alternance stricte étape/transition, étapes initiales (double cadre), sélection de séquence (OU, barre simple), parallélisme et synchronisation (ET, double barre), boucles de reprise ascendantes avec flèche `▲` et gouttière latérale automatique.
- **Qualificateurs d'actions CEI 61131-3** : `N`, `S`, `R`, `P`, `P1`, `P0`, `L`, `D`, `SD`, `DS`, `SL`.
- **Table des variables typées** : portées `VAR_INPUT` (`%I`), `VAR_OUTPUT` (`%Q`), `VAR` (`%M`) et `VAR_GLOBAL` (`%G`) ; types `BOOL`, `INT`, `REAL`, `TIME`, etc., avec adressage matériel automatique.
- **Temporisateurs normalisés** : notation Grafcet (`t/X1/5s`, `t1/X2/500ms`) et Structured Text (`X1.t >= T#5s`) avec assistant dédié.
- **Compteurs industriels** : initialisation (`C1 := 0`), incrémentation/décrémentation impulsionnelle (`P` : `C1 := C1 + 1`) et tests de réceptivité (`C1 < 5`, `C1 >= 5`).

### Simulation synchrone & pédagogie visuelle
- **Moteur d'évolution synchrone** respectant les 5 règles fondamentales du Grafcet, exécutable en **temps réel** ou **pas-à-pas** avec vitesse réglable.
- **Pupitre virtuel interactif** : boutons poussoirs et interrupteurs pour les entrées `%I`, voyants LED pour les sorties `%Q` et afficheurs temps réel pour les compteurs.
- **Visualisation tripartite de franchissabilité (Règle 2)** :
  - *Non validée* : étapes amont inactives.
  - *Validée en attente* : halo ambre et badge `⏳` (étapes amont actives, réceptivité fausse).
  - *Franchissable* : halo vert et badge `✓` (prête au franchissement).

### Chronogramme multi-voies interactif
- Enregistrement temps réel des étapes (`Xn`), entrées (`%I`), sorties (`%Q`), compteurs (`Cn`) et instants de franchissement de transitions (`Tn`).
- Affichage type oscilloscope à fenêtre glissante avec zoom temporel.
- **Time Travel pédagogique** : cliquez sur le chronogramme pour restaurer et inspecter l'état exact du Grafcet à cet instant.
- **Mesure différentielle $\Delta t$** entre deux instants et **export CSV** pour les comptes-rendus de TP.

### Diagnostic pédagogique en direct
- Analyse statique et dynamique continue : détection des étapes initiales manquantes, doublons, liaisons ouvertes ou absence de fin de cycle, blocages (*deadlock* OU/ET), erreurs de syntaxe ST, écritures sur `%I`, compteurs sans qualificateur `P` ou conflits `S`/`R` en simulation.
- Fiches explicatives **« Comprendre & Corriger »** avec référence normative et bouton **Localiser** pour centrer l'élément concerné sur le schéma.

### Sauvegarde & export documentaire
- Format de projet ouvert **`.sfc`** (JSON lisible) et rétrocompatibilité avec les fichiers **`.tk`**.
- **Export PNG haute résolution** (`Ctrl + E`) avec cartouche de titre, prêt à être inséré dans un rapport ou un sujet de TP.

---

## Téléchargement & Installation

Des installateurs natifs et archives portables sont disponibles sur la page **[Releases](https://github.com/TAHRI-Khalid/Grafino/releases/latest)** :

| Plateforme | Formats disponibles |
| :--- | :--- |
| **Linux (x64)** | Paquet `.deb` (Debian/Ubuntu), paquet `.rpm` (Fedora/RHEL), archive `.tar.gz` |
| **Windows (x64)** | Installateur `.msi`, archive portable `.zip` |
| **macOS (Apple Silicon & Intel)** | Image disque `.dmg`, archive `.tar.gz` (`arm64` et `x64`) |
| **Multiplateforme** | Archive autonome `Grafino-<version>.jar` *(nécessite Java 27+)* |

---

## Raccourcis clavier principaux

| Raccourci | Action |
| :--- | :--- |
| `T` / `S` / `Entrée` | Insérer une transition ou une étape à la suite |
| `Shift + Entrée` | Insérer une séquence complète (transition + étape) |
| `B` / `C` / `R` | Ouvrir une divergence / converger / créer une boucle de reprise |
| `I` | Créer une étape initiale |
| `Ctrl + L` | Aligner et centrer automatiquement le diagramme (Auto-Layout) |
| `Ctrl + Shift + P` | Changer la taille du texte (Normal / Grand / Mode Projecteur) |
| `Ctrl + N` / `O` / `S` / `Shift + S` | Nouveau / Ouvrir / Enregistrer / Enregistrer sous |
| `Ctrl + E` | Exporter le diagramme en image PNG haute résolution |
| `Ctrl + Z` / `Ctrl + Y` | Annuler / Rétablir |

---

## Compiler et exécuter depuis les sources

### Prérequis
- **JDK 27+** (avec support JavaFX 27)

### Commandes Gradle
```bash
# Cloner le dépôt
git clone https://github.com/TAHRI-Khalid/Grafino.git
cd Grafino

# Lancer l'application
./gradlew run

# Exécuter les tests unitaires (JUnit 5)
./gradlew test

# Générer le JAR autonome (fatJar)
./gradlew fatJar
```

### Empaquetage natif (`jpackage`)
```bash
# Linux / macOS (deb, rpm, dmg ou app-image)
./package-native.sh app-image

# Windows (PowerShell)
.\package-native.ps1 -PackageType msi
```

---

## Architecture du projet

```text
src/main/java/tk/tahri/grafino/
├── model/        # Modèle métier pur CEI 61131-3 (zéro dépendance JavaFX)
├── simulation/   # Moteur de simulation synchrone CEI 60848 & enregistreur de chronogramme
├── storage/      # Sérialisation JSON native (.sfc / .tk) sans dépendance externe
├── component/    # Composants graphiques Grafcet/SFC du Canvas
└── ui/           # Interface JavaFX (Canvas, ActionBar, Simulation, Chronogramme, Diagnostics)
```

---

## Feuille de route

- [x] Modèle métier CEI 61131-3, persistance `.sfc` et validation formelle
- [x] Édition graphique assistée (Smart Snapping, Auto-Layout, Mode Projecteur, temporisateurs et compteurs)
- [x] Simulation synchrone interactive, diagnostics pédagogiques et chronogramme multi-voies (*Time Travel* & export CSV)
- [ ] Génération de code **Structured Text (ST — CEI 61131-3)** pour automates industriels
- [ ] Génération de croquis **Arduino C++ (`.ino`)** avec mappage d'entrées/sorties

---

## Auteur

Développé par **Khalid TAHRI** — [github.com/TAHRI-Khalid/Grafino](https://github.com/TAHRI-Khalid/Grafino)
