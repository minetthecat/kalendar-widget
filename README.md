# Kalendář widget (Android 10+)

Widget na plochu, který ukazuje dvě nejbližší události z Kalendáře (včetně právě probíhající).
Čte data ze systémového poskytovatele kalendáře, takže funguje s Google Kalendářem i s ostatními
kalendáři synchronizovanými v telefonu. Žádné externí knihovny ani přihlašování k Googlu.

## Stažení hotové aplikace z GitHubu
Aplikaci sestaví GitHub Actions automaticky po každé změně na větvi `main`
(nebo ručně: Actions → Build APK → Run workflow). Build trvá několik minut.

**Nejjednodušší cesta (bez přihlášení, funguje z telefonu):**
1. Otevřete <https://github.com/minetthecat/kalendar-widget/releases/latest>.
2. V části Assets stáhněte `kalendar-widget.apk` (rovnou k instalaci)
   nebo `kalendar-widget.zip` (stejné APK zabalené do ZIPu; v Souborech ho rozbalíte klepnutím → Extrahovat).
3. Otevřete APK a povolte instalaci z neznámých zdrojů pro prohlížeč nebo správce souborů, který jste použili.

Přímé odkazy:
- APK: <https://github.com/minetthecat/kalendar-widget/releases/download/latest/kalendar-widget.apk>
- ZIP: <https://github.com/minetthecat/kalendar-widget/releases/download/latest/kalendar-widget.zip>

**Alternativa (po přihlášení na GitHub):** Actions → poslední úspěšný běh „Build APK“ →
dole sekce Artifacts → `kalendar-widget-apk`. GitHub ho stáhne jako ZIP s APK uvnitř (uchovává se 90 dní).

Poznámka: build je podepsaný ladicím klíčem, který se při každém běhu liší. Novou verzi proto
nejde nainstalovat přes starou (hlásí „Aplikaci se nepodařilo nainstalovat“). Starou nejdřív odinstalujte
a widget potom na plochu přidejte znovu.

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
