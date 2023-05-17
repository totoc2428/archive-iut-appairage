Anthony Wittouck
Charles
Pierre
Groupe C 
Projet C2

Version 1
---

### Étude d'un premier exemple

*Énumérer tous les appariements acceptables (c'est à dire qui asocient des adolescents compatibles) pour les données de l'Exemple 1, en supposant que les français rendent visite aux italiens.*


Tout les appariements acceptables pour les données de l'Exemple 1 sont :
---------------------------------------------------------
|Adonia/Xolag|Bellatrix/Xolag|Callista/Xolag|
|:-------:|:-------:|:---------:|
|**Adonia/Yak**||**Callista/Yak**|
|**Adonia/Zander**|**Bellatrix/Zander**|**Callista/Zander**|
---------------------------------------------------------
Ici Bellatrix et Yak sont incompatible car Bellatrix possède une allérgie aux animaux, Yak en possède un ce qui fait qu'il ne peuvent pas être ensemble.


*Justifier pourquoi l'appariement optimal est Bellatrix--Xolag, Adonia--Zander, et Callista--Yak; cette explication ne doit pas parler de graphes, mais se baser uniquement sur les données du problème.*

Ici ont voit que Bellatrix ne peux être avec Yak, Se qui ne laisse que deux options. C'est-à-dire que seule, Xolag et Zander peuvent l'accompagner, nous pouvons donc rechercher le seule points commun qu'il peuvent avoir avec Bellatrix. L'hobbie pour la culture que seule Xolag à en commun avec Bellatrix est présente, il seront donc ensemble par défaut. Ensuite par élimination nous pouvons mettre Callista avec Zander dû à leurs hobbies en commun, donc ici la science et la lecture, ce qui fait deux points en commun. Il ne reste donc que Adonia et Yak qui on tout les deux comme points en commun la passion pour la technologie.
Voici donc la raison pour lequel l'affectation optimale est : Bellatrix-Xolag, Adonia-Zander et Callista-Yak.


*Donner un graphe qui modélise l'Exemple 1, plus précisément, la matrice d'adjacence de ce graphe. Expliquez comment vous avez choisi le poids pour chacune des arêtes.*

![](Exemple1.4.png)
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

Dans se dessin qui est modélisé celon l'Exemple 1, sur un graph non-orienté à poids où chaque sommets représente un élève, et chaque arrêts relie uniquement un élève avec un autre de nationalité différente. si L'élève à un point en commun avec l'autre (donc ici leurs hobbies), l'arrêt à un poids plus lourd, d'1 point en plus cumulable celon leur nombre de hobbie en commun. Néanmoins une autre condition est prit en compte ici, les animaux, si une personne est décrite comme incompatible avec l'autre élève dù à une allergie. Il ne seront pas lié du tout(/perde 10 points dans leurs poids). Donc donc l'Exemple 1 ou le maximum de hobbie par élève est de 2, le poids peux donc varier entre 0 et 2. a l'aide de cela nous pourrons donc trier les meilleurs pairs en recherchant les chemins d'une longueur d'une arrête, avec le pois le plus lourd.


*Décrire une modélisation générale pour la Version 1. C'est à dire, donner une formule ou une description précise qui décrit comment, étant donné un adolescent hôte et un adolescent visiteur, on détermine le poids de l'arête entre ces deux adolescents en fonction des critères considérés dans la Version 1.*

L'algorithme passera en revue tout les liens entre *host* et *guest*, il le lui donnerat un poids celon les hobbies en commun, par exemple +1 pour un hobbie en commun +2 pour deux +3 pour trois etc...). Cependant si ils sont incompatible, la fonction compatibleWithGuest() changera le poids de la fonction avec un nomre absurde, tel que 999 si l'on trie le graph celon les poids faible, ou -999 si on le fait avec les poids lourd peux importe. 



