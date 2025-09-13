# MultiThreadServer Java Project

## Description

Ce projet est un exemple simple de serveur TCP multi-thread en Java.  
Le serveur écoute sur le port **1234** et accepte plusieurs connexions clients simultanées.  
Pour chaque client connecté, une nouvelle thread est créée pour gérer la conversation.

Le serveur reçoit des messages de chaque client, les affiche dans la console, puis renvoie un écho avec la longueur du message.  
La conversation se termine lorsque le client envoie le message `exit`.

---

## Structure du projet

- `server.MultiThreadServer` : classe principale qui démarre le serveur et accepte les connexions entrantes.
- `server.Conversation` : thread qui gère la communication avec un client spécifique.

---

## Fonctionnement

1. Le serveur démarre et écoute sur le port 1234.
2. Lorsqu'un client se connecte, une nouvelle instance de `Conversation` est lancée dans un thread séparé.
3. Le serveur attend les messages du client.
4. Pour chaque message reçu, le serveur renvoie un message d’écho avec la longueur du message.
5. Si le client envoie `exit`, la connexion est fermée.

---

## Simulation - Exemple de session client/serveur
![Simulation de la session serveur](Capture/img.png)
