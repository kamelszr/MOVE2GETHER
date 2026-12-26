# Move2gether (mini-projet GL2, L3 ISIL B)

Covoiturage entre étudiants de l'USTHB. Java (JDK 21), console, MVC. Rendu : **31/12/2026**.

## Démarrer
1. Envoyer son nom d'utilisateur GitHub à Kamel, puis accepter l'invitation.
2. IntelliJ : File > New > Project from Version Control, coller l'adresse du repo.
3. Choisir le JDK 21 si IntelliJ le demande.

## Travailler
1. **Avant de coder** : Git > Update Project (pull).
2. Modifier seulement ses fichiers.
3. Vérifier : Build > Build Project, sans erreur.
4. Git > Commit, message clair, puis **Commit and Push**.
5. Push refusé : refaire Update Project, puis pousser. En cas de conflit, prévenir le groupe.

Jamais de `push --force`.

## Qui modifie quoi
| Qui | Fichiers |
|---|---|
| Youcef | Trajet, Reservation (jusqu'au 25) |
| Kamel | Etudiant, Vehicule, Avis, BaseDonnees |
| Raouf | CalculPrix, TarifFixe, TarifParKm, TarifPartageFrais, ControleurTrajet, Trajet (dès le 26) |
| Mehdi | ElementTrajet, Etape, Itineraire, VueTrajet |
| Mahio | Observateur, VueNotification, VueEtudiant, VueReservation |
| Nazim | Sujet, ControleurEtudiant, ControleurReservation, Reservation (dès le 26) |
| Nazim et Youcef | Main |

Ce fonctionnement remplace le dossier Drive (pages 13 à 15 du guide).
