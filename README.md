Tässä lyhyesti compose-tilanhallinnasta:
Jetpack Compose käyttää reaktiivista tilanhallintaa. Tämä tarkoittaa, että käyttöliittymä kuvaa miten näkymä näyttää tietyn tilan perusteella, eikä sitä päivitetä käsin.
Täsä sovelluksesa on (List<Task>). Tämä tila kun muuttuu niin compose huolehtii automaattisesti käyttöliittymän päivittämisestä.
Compose seuraa tilaa, joka on määritelty tässä sovelluksesa mutableStateOf-muuttujalla. Kun muuttujaan asetetaan uusi arvo, kaikki sitä käyttävät Composable-funktiot piirretään uudelleen.

Miksi viewmodel eikä remember?

rememberissä tilä häviää, jos näkymä luodaan uudelleen (esim. rotaatiossa)
Tämä ei skaalaudu isoon projektiin kovin hyvin