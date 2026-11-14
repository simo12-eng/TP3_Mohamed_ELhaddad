Q1-On utilise forward quant le login echoue car il conserve les donnees et affiche le message d'erreur sans creer une nouvelle requeste
Q2-
a- Si doPost fait un forward() vers la liste :

Lorsque l'utilisateur appuie sur F5, le navigateur peut renvoyer la même requête POSt. Le produit risque donc d'être ajouté une deuxième fois (duplication).

b- Si doPost() fait un redirect() vers la liste :

Le navigateur effectue une nouvelle requête GET après le POST. Si l'utilisateur appuie sur F5, seule la requête GET est répétée. Le produit ne sera pas ajouté une deuxième fois.

nom du patterne : PRG (Post/Redirect/Get).

Q3-avec "${produit.nom}"; le navigateur il interprete le message JS il affiche l'alert
par contre si on utilise "<c:out value="${produit.nom}"/>" EL il echape les balise html '<>',
donc le script ne s'execute pas
<br><br>
Q4-
le filtre permet de centraliser le code dans une seule servlet au lieu de repeter dans chaqu'un
Il y a 2 autre avantages :
Logging (journalisation) : enregistrer les requêtes HTTP, les URLs visitées et les erreurs.
Encodage des caractères : imposer UTF-8 aux requêtes pour éviter les problèmes d'accents.
