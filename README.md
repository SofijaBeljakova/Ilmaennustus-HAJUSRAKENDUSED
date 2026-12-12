# Tallinna ilmaennustus (Yr.no / MET Norway API)

Lihtne Java konsoolirakendus, mis teeb ühe HTTP päringu Yr.no (MET Norway) ilmateenuse API-le ja prindib Tallinna kogu ilmaennustuse: iga prognoosikirje kohta aja ja õhutemperatuuri.

## Kasutatud tehnoloogiad
* **Java 17+** (`java.net.http.HttpClient`) – HTTP päringu tegemiseks
* **org.json** – JSON-vastuse töötlemiseks
* **Maven** – sõltuvuste haldamiseks (`pom.xml`)

## Kuidas töötab
1. Rakendus saadab GET-päringu aadressile
   `https://api.met.no/weatherapi/locationforecast/2.0/compact?lat=59.437&lon=24.7536`
   koos kohustusliku `User-Agent` päisega (ilma selleta API päringu tagasi lükkab).
   `User-Agent` on defineeritud konstandina `USER_AGENT` – enne kasutamist tuleb sinna panna oma kontaktaadress.
2. Saadud JSON-vastusest loetakse `properties -> timeseries` massiiv.
3. Ekraanile prinditakse **kõik** massiivi kirjed (`for`-tsükkel `timeseries[0]` kuni viimaseni), igaühe kohta üks rida:
   * aeg – `timeseries[i].time`;
   * õhutemperatuur – `timeseries[i].data.instant.details.air_temperature`.

Esimene kirje (`timeseries[0]`) on prognoosi esimene ajahetk, tavaliselt ligikaudu praegune tund. Kirjete sammu määrab API: algul on need tunnipõhised, prognoosi lõpu poole harvemad.

Aeg prinditakse nii, nagu see JSON-is tuleb (UTC, lõpus `Z`). Eesti talveaeg on UTC+2.

## Käivitamine (VS Code)
1. Ava projekt kaustana. Java laiendus laeb `org.json` sõltuvuse `pom.xml` põhjal automaatselt.
2. Käivita `Ilmaennustus.java` (`main` meetod).

## Näidisväljund
Kuupäev ja väärtused on näitlikud, päris väljund sõltub hetkeilmast ning on märksa pikem.

```text
2026-12-12T15:00:00Z -1.1C
2026-12-12T16:00:00Z -1.2C
2026-12-12T17:00:00Z -1.4C
2026-12-12T18:00:00Z -1.7C
...
```
# Ilmaennustus-HAJUSRAKENDUSED
