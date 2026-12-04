# Raportti

## Alku

Aluksi kauhistelin, että tämä täytyy tehdä Pythonilla mutta onneksi sain vaihtaa kielen Javaan. Tuttu ympäristö ja mielenkiintoinen ongelma ratkaistavaksi. Valitsin anturi tehtävän paremman arvosanan ja itseni haastamisen toivossa. Tehtävä osoittautui sopivan haastavaksi vaikka tämä ei ensimmäinen backendini olekaan. Melkein koko syksyn pääasiassa Rustia kirjoitellessa oli päässyt Java Spring aiheiset asiat hieman unohtumaan, joten aluksi katsoin mallia Album Collectorista. "Mitenkäs entiteettien notaatio nyt taas menikään" jne. Pian Java alkoi taas luonnistumaan.

Työn kieleksi lopuksi tuli englanti koska se on kieli jota normaalistikkin käytän koodieni commentoimiseen ja dokumentointiin. siksi myös ReadMe.md on englanniksi.

### Arkkitehtuuri
Projektin arkkitehtuuri koostuu seuraavista komponenteista: Controller, Service, Repository ja Entity. Entity määrittelee minkälaisia objekteja käsitellään. Ne tallentuvat tietokantaan. Tietokantaan tallentaminen tapahtuu Repositoryn kautta, johon on pääsy vain Service tasolta. Service tasolla tapahtuu ohjelman "business" logiikka. Jos datalle täytyy esimekiksi tehdä jotain jne. Controller taas päättää endpointit sekä vaadittavat payloadit ja kutsuu niiden pohjalta Service kerrosta. 

Aluksi ajattelin jostain syystä, että en välttämättä tarvitsisi Data Transfer Objecteja (DTO) mutta hyvin pian kävi ilmi, että ne olisivat välttämättömiä. DTO:n tehtävä on välittää ulospäin ja ottaa sisään vain tarpeellinen data. Esimerkiksi kun olet kirjautunut johonkin palveluun, jossa näet käyttäjätunnuksesi yläkulmassa, on tämä yläkulman käyttäjätunnus vain osa käyttäjätietojasi ja siihen on hyvä käyttää DTO:ta joka tuo frontendille vain käyttäjätunnuksesi eikä mitään muuta. Esimerkiksi salasanaasi. DTO:ta voi myös käyttää datan yhdistämiseen useammasta eri entiteetistä. Tässä kohtaa on hyvä käyttää erillistä "mapper" komponenttia jolle voidaan ulkoistaa entiteettien ja DTO:n käännökset. Tällöin voidaan selkeyttää Service ja Controller komponenttien vastuita. Aluksi pyrin tekemään käännökset Controller tasossa, mutta lopuksi ne näköjään päätyivät tapahtumaan Service tasolla.


### Ensimmäiset ongelmat
Ensimmäinen ongelma esiintyi heti projektin luonnissa ja hello worldin kanssa. SQLite ei ole virallisesti tuettu Java Springiä käytettäessä ja vaatii hieman enemmän säätöä kuin esimerkiksi PostgeSQL. Tämän jälkeen Java oli muutenvain hukassa. Kun sain entiteetit alulle ja ensimmäiset endpointit testaukseen yksi ongelma alkoi tulemaan yhä useammin esiin: `Row was already updated or deleted by another transaction for entity`. Käsittääkseni ongelma johtui siitä, että entiteetin kysely POST requestissa vaati ID kentän, joka generoidaan tietokannassa. Tällöin ID kentät ovat ristiriidassa keskenään. Tämän ongelman ratkaisu on DTO. Pyydetään vaadittavat tiedot DTO:lla muutetaan DTO entiteetiksi service tasolla ja loput tiedot generoidaan kun entiteetti tallenetaan tietokantaan.

## Työn keskivaihe
Työn keskivaiheessa homma sujui melko mutkattomasti. DTO:t osoittautuivat erittäin hyödyllisiksi kun olin siirtänyt niiden muunnokset mapper luokkaan jota kaikki servicet pystyivät käyttämään. Alunperin muunnos tapahtui controllerissa ja samoin myös muunnoksen metodit olivat siellä. Kun muunnoksissa alkoi olla enemmän liikkuvia osia tämä ei enää ollut kannattavaa. Esimerkiksi kun haluaa palauttaa Anturin lämpötiloineen joudutaan kaksi eri entiteettiä muussamaan yhdeksi palautukseksi. Kumpaan controlleriin tämä muunnos silloin kuuluu?

Suurimmat ongelmat tulivat eteen kun aloin miettimään mitenkä eri servicet tarvitsevat toisiaan ja näin erinäisten "looppien" syntymisen välttämiset. Tässä käytin tekoälyä. Tekoälyn käytöstä lisää alempana. Ihanteellinen datan kulku olisi niin, että pyynty tulee Controllerille -> Controller lähettää pyynnön payloadin kanssa Serviceen -> Service kutsuu repositoryä tallentaa/hakee dataa ja ketju menee samoin päin toiseen suuntaan. Todellisuudessa kun data pääsee service kerrokseen voi olla, että service kerros joutuu kutsumaan toista service kerrosta jotta, saadaan oikeat asiat tapahtumaan. Tässä voi helposti käydä niin, että kutsuu serviceen A servicen B ja toisinpäin jolloin servicet kutsuvat toisiaan ja saadaan aikaiseksi "looppi".

Esimerkiksi anturiservice tarvitsee tiedon siitä, mihin lohkoon anturi kuuluu. Koska BlockService kutsuu AnturiServiceä muunmuassa kun luodaan uutta lohkoa, ei BlockServiceä voida tuoda AnturiServicelle. Tällöin täytyy alkaa hieman luovaksi. Ehkä. Block entiteetti voidaan silti ottaa käyttöön AnturiServicessä jolloin voimme hakea blockin etsimällä blockreposta mihissä anturilistissä on valitun anturin id. Katso AnturiService.java rivi 37 jossa kyseinen temppu on apumetodina tai rivi 118 jossa se esiintyy muistaakseni ensimmäisen kerran.

Toinen paljon käytetty teknologia on listojen stream() ja map() ominaisuudet. Repositoryt tietävät vain entiteeteistä, mutta viimeistään controllerit haluavat DTO:n. Repot myös palauttavat enimmäkseen listoja. List<Anturi> ei tietenkään voi pitää sisällän List<AnturiDTO>:ta tai jotain sen varianttia. Tällöin lista täytyy käydä läpi ja kartoittaa Anturi entiteetit AnturiDTO:ksi.

## Loppu
Loppu vaiheessa ongelmiksi nousi jälleen kerran SQLite. Se ei ole Javan ystävä, mutta ei ilmeisesti myöskään kontti teknologioiden. Aluksi tietokantaa ei voitu luoda, sitten siihen ei voida kirjoittaa. Kun siihen voidaan kirjoittaa, ei voida tehdä pakollista loki tiedostoa asiasta. Ainoa epämukava ratkaisu oli `chmod 777 ./` tämä tarkoittaa sitä, että kaikki käyttäjät voivat lukea, kirjoittaa ja suorittaa juuressa olevia tiedostoja. Ei sinänsä mikään maailmanloppu kun se on kontti ympäristössä, mutta ei todellakaan "best practices" meininkiä. 

Endpointtien testaus onnistui kivasti Postmanilla kun ne olivat valmiita ja pientä hienosäädön tarvetta alkoi ilmetä sielä täällä.



## AI-käyttö tehtävässä
Tehtävässä en käyttänyt tekoälyä koodin generoimiseen. Hyödynsin Lumo.ai:ta kun piti selvittää miksi SQLite ei toiminut odotetulla tavalla. Kuten jo aikaisemmin totesin, se ei ole virallisesti tuettu Java Spring ympäristössä. Ratkaisuksi osoittautui Community Dialect. Muuta käyttöä tekoälyllä on ollut muun muassa arkkitehtuurin pohtimiseen ja bugien metsästykseen. Arkkitehtuurissa eniten askarrutti kerrosten välíllä hyppiminen jossa tekoäly osasi näyttää osviittaa mikä voisi olla paras lähestymistapa.

Tietenkin muitakin tiedonlähteitä oli, kuten StackOverflow, GeeksForGeeks sekä Baeldung.