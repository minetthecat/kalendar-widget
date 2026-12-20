# Kalendář widget (Android 10+)

Widget na plochu, který ukazuje dvě nejbližší události z Kalendáře (včetně právě probíhající).
Čte data ze systémového poskytovatele kalendáře, takže funguje s Google Kalendářem i s ostatními
kalendáři synchronizovanými v telefonu. Žádné externí knihovny ani přihlašování k Googlu.

## Sestavení
1. Otevřete složku v Android Studiu (File → Open) a počkejte na Gradle sync.
2. Připojte telefon (ladění přes USB) nebo spusťte emulátor a dejte Run, nebo
   Build → Build APK(s) a APK nainstalujte ručně.

## Použití
1. Spusťte aplikaci „Kalendář widget“ a povolte přístup ke kalendáři.
2. Na ploše dlouze podržte prázdné místo → Widgety → „Kalendář widget“.

## Chování
- Klepnutí na událost otevře ji v aplikaci Kalendář.
- Tlačítko ↻ vynutí okamžitou aktualizaci.
- Widget se obnovuje při změně dat v kalendáři, při změně času/pásma, v okamžiku začátku
  a konce první události a nejméně každých 30 minut.
- Hledá se 30 dní dopředu; skryté kalendáře a odmítnuté události se přeskakují.

## Soubory
- `CalendarRepository.kt` – dotaz na `CalendarContract.Instances` a formátování textu
- `CalendarWidgetProvider.kt` – vykreslení widgetu, obnovování, klepnutí
- `MainActivity.kt` – žádost o oprávnění
- `res/layout/widget_calendar.xml`, `res/xml/calendar_widget_info.xml` – vzhled a nastavení widgetu
