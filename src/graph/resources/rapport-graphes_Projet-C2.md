Anthony Wittouck  
Charles Coudé  
Pierre Camplin  
Groupe C   
Projet C2

Version 1
---

### Étude d'un premier exemple


Dans l'exemple 1, tous les appariements acceptables pour les données de l'Exemple 1 sont :

---------------------------------------------------------
|Adonia/Xolag|Bellatrix/Xolag|Callista/Xolag|
|:-------:|:-------:|:---------:|
|**Adonia/Yak**||**Callista/Yak**|
|**Adonia/Zander**|**Bellatrix/Zander**|**Callista/Zander**|
---------------------------------------------------------
Ici Bellatrix et Yak sont incompatibles, car Bellatrix possède une allergie aux animaux, Yak en possède un ce qui fait qu'ils ne peuvent pas être ensemble.

### Optimisation

Pour trouver l'appariement optimal, ils nous suffit de calculer les points et de procéder par élimination selon la compatibilité ou non.

Ici, on voit que Bellatrix ne peut être avec Yak, Se qui ne laisse que deux options. C'est-à-dire que seule, Xolag et Zander peuvent l'accompagner, nous pouvons donc rechercher les seuls points communs qu'ils peuvent avoir avec Bellatrix. Le passe-temps pour la culture que seule Xolag à en commun avec Bellatrix est présente, ils seront ainsi ensemble par défaut. Ensuite par élimination, nous pouvons mettre Callista avec Zander dû à leurs passe-temps en commun, ainsi ici la science et la lecture, ce qui fait deux points en commun. Il ne reste ainsi que Adonia et Yak qui ont tous les deux comme points en commun la passion pour la technologie.
Voici ainsi la raison pour lequel l'affectation optimale est : Bellatrix-Xolag, Adonia-Zander et Callista-Yak.

### Un exemple de graph

Voici donc un dessin d'un graph qui le modélise :

![](Exemple1.4.png)

Ainsi que ça matrice d'adjacence :

-----------------------------
| a | b | c | x | y | z |   |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 1 | 1 | **a** |
| 0 | 0 | 0 | 1 | 0 | 1 | **b** |
| 0 | 0 | 0 | 1 | 1 | 1 | **c** |
| 1 | 1 | 1 | 0 | 0 | 0 | **x** |
| 1 | 0 | 1 | 0 | 0 | 0 | **y** |
| 1 | 1 | 1 | 0 | 0 | 0 | **z** |
-----------------------------

Dans ce dessin qui est modélisé celon l'Exemple 1, sur un graph non-orienté à poids où chaques sommets représente un élève, et chaques arretes relient uniquement un élève avec un autre de nationalité différente. si L'élève à un point en commun avec l'autre (donc ici leurs passe-temps), l'arrêt à un poids plus lourd, d'1 point en plus cumulable celon leur nombre de hobbie en commun. Néanmoins, une autre condition est pris en compte ici, les animaux, si une personne est décrite comme incompatible avec l'autre élève dù à une allergie. Ils ne seront pas lié du tout(/perd 10 points dans leurs poids). Ainsi l'Exemple 1 ou le maximum de hobbie par élève est de 2, le poids peut ainsi varier entre 0 et -2. À l'aide de cela, nous pourrons ainsi trier les meilleurs pairs en recherchant les chemins d'une longueur d'une arrête, avec le pois le plus lourd.


### Description de la 1ʳᵉ Version

L'algorithme passera en revue tous les liens entre *host* et *guest*, il le lui donnera un poids celon les passe-temps en commun, par exemple -1 pour un hobbie en commun -2 pour deux +3 pour trois etc...). Cependant si ils sont incompatibles, la fonction compatibleWithGuest() changera le poids de la fonction avec un nomre absurde, tel que 999 si l'on trie le graph celon les poids faibles.

### Gestion de l'historique 


Version 2
---

### Étude d'un premier exemple pour la gestion de l'historique

Pour cet exemple, nous prendrons huit étudiants de deux pays étudiants, pour créer notre graph, nous prendrons donc en compte seulement les personnes avec le critère HISTORY, avec tous leurs critères avec. Nous ne prendrons pas en compte la gestion des animaux ainsi que leur passe-temps pour uniquement se focaliser sur la gestion de l'historique.
Pour les huits étudiants séléctionné les voicis :
------------------------------
|                            |
------------------------------
|                            |
|                            |
|                            |
|                            |
|                            |
